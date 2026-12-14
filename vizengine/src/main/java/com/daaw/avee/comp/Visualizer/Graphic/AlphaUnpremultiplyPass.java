package com.daaw.avee.comp.Visualizer.Graphic;

import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * Fullscreen GPU shader pass converting premultiplied FBO pixels into straight
 * (unpremultiplied) RGBA with optional Y-flip, ensuring fringe-free transparent PNGs
 * and FFmpeg {@code yuva420p} encodes.
 */
public final class AlphaUnpremultiplyPass implements AutoCloseable {
    private static final String VERT_SRC =
            "attribute vec2 aPos;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform float uFlipY;\n"
                    + "void main() {\n"
                    + "  float u = (aPos.x + 1.0) * 0.5;\n"
                    + "  float v = (aPos.y + 1.0) * 0.5;\n"
                    + "  vUv = vec2(u, uFlipY > 0.5 ? (1.0 - v) : v);\n"
                    + "  gl_Position = vec4(aPos, 0.0, 1.0);\n"
                    + "}\n";

    private static final String FRAG_SRC =
            "varying vec2 vUv;\n"
                    + "uniform sampler2D uTex;\n"
                    + "void main() {\n"
                    + "  vec4 c = texture2D(uTex, vUv);\n"
                    + "  float a = c.a;\n"
                    + "  vec3 rgb = a > 0.0019 ? clamp(c.rgb / a, 0.0, 1.0) : vec3(0.0);\n"
                    + "  gl_FragColor = vec4(rgb, a);\n"
                    + "}\n";

    private int program = 0;
    private int vbo = 0;
    private int aPosLoc = -1;
    private int uTexLoc = -1;
    private int uFlipYLoc = -1;

    private void ensureInit() {
        if (program != 0) return;

        int vs = compile(GLES20.GL_VERTEX_SHADER, VERT_SRC);
        int fs = compile(GLES20.GL_FRAGMENT_SHADER, FRAG_SRC);
        int prog = GLES20.glCreateProgram();
        GLES20.glAttachShader(prog, vs);
        GLES20.glAttachShader(prog, fs);
        GLES20.glLinkProgram(prog);
        GLES20.glDeleteShader(vs);
        GLES20.glDeleteShader(fs);
        int[] linkOk = new int[1];
        GLES20.glGetProgramiv(prog, GLES20.GL_LINK_STATUS, linkOk, 0);
        if (linkOk[0] == 0) {
            String log = GLES20.glGetProgramInfoLog(prog);
            GLES20.glDeleteProgram(prog);
            throw new IllegalStateException("AlphaUnpremultiplyPass link failed: " + log);
        }

        program = prog;
        aPosLoc = GLES20.glGetAttribLocation(prog, "aPos");
        uTexLoc = GLES20.glGetUniformLocation(prog, "uTex");
        uFlipYLoc = GLES20.glGetUniformLocation(prog, "uFlipY");

        float[] quad = {
                -1f, -1f,
                 1f, -1f,
                 1f,  1f,
                -1f, -1f,
                 1f,  1f,
                -1f,  1f
        };
        FloatBuffer fb = ByteBuffer.allocateDirect(quad.length * 4)
                .order(ByteOrder.nativeOrder())
                .asFloatBuffer();
        fb.put(quad).flip();

        int[] ids = new int[1];
        GLES20.glGenBuffers(1, ids, 0);
        vbo = ids[0];
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, vbo);
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, quad.length * 4, fb, GLES20.GL_STATIC_DRAW);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
    }

    private static int compile(int type, String src) {
        int s = GLES20.glCreateShader(type);
        GLES20.glShaderSource(s, src);
        GLES20.glCompileShader(s);
        int[] ok = new int[1];
        GLES20.glGetShaderiv(s, GLES20.GL_COMPILE_STATUS, ok, 0);
        if (ok[0] == 0) {
            String log = GLES20.glGetShaderInfoLog(s);
            GLES20.glDeleteShader(s);
            throw new IllegalStateException("AlphaUnpremultiplyPass shader compile failed: " + log);
        }
        return s;
    }

    public void blit(int srcTex, int dstFbo, int width, int height, boolean flipY) {
        if (srcTex == 0 || width <= 0 || height <= 0) return;
        ensureInit();

        boolean wasBlend = GLES20.glIsEnabled(GLES20.GL_BLEND);
        boolean wasDepth = GLES20.glIsEnabled(GLES20.GL_DEPTH_TEST);
        boolean wasCull = GLES20.glIsEnabled(GLES20.GL_CULL_FACE);

        if (wasBlend) GLES20.glDisable(GLES20.GL_BLEND);
        if (wasDepth) GLES20.glDisable(GLES20.GL_DEPTH_TEST);
        if (wasCull) GLES20.glDisable(GLES20.GL_CULL_FACE);

        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, width, height);
        GLES20.glClearColor(0f, 0f, 0f, 0f);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);

        GLES20.glUseProgram(program);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, srcTex);
        if (uTexLoc >= 0) GLES20.glUniform1i(uTexLoc, 0);
        if (uFlipYLoc >= 0) GLES20.glUniform1f(uFlipYLoc, flipY ? 1.0f : 0.0f);

        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, vbo);
        if (aPosLoc >= 0) {
            GLES20.glEnableVertexAttribArray(aPosLoc);
            GLES20.glVertexAttribPointer(aPosLoc, 2, GLES20.GL_FLOAT, false, 0, 0);
        }
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        if (aPosLoc >= 0) {
            GLES20.glDisableVertexAttribArray(aPosLoc);
        }

        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, ScreenTarget.fbo);

        if (wasCull) GLES20.glEnable(GLES20.GL_CULL_FACE);
        if (wasDepth) GLES20.glEnable(GLES20.GL_DEPTH_TEST);
        if (wasBlend) GLES20.glEnable(GLES20.GL_BLEND);
    }

    public void dispose() {
        if (vbo != 0) {
            GLES20.glDeleteBuffers(1, new int[]{vbo}, 0);
            vbo = 0;
        }
        if (program != 0) {
            GLES20.glDeleteProgram(program);
            program = 0;
        }
        aPosLoc = -1;
        uTexLoc = -1;
        uFlipYLoc = -1;
    }

    @Override
    public void close() {
        dispose();
    }
}
