package com.daaw;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.view.Surface;
import java.util.Objects;
import android.media.MediaCrypto;
import android.os.Build;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.daaw.Hd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1046Hd1 {
    public Surface a;
    public C8824ui0 b;
    public MediaCodec c;
    public MediaCodec.BufferInfo d = new MediaCodec.BufferInfo();
    public int e;

    /** 1.2.252 code: jadx could not decompile this; rebuilt by hand from the APK bytecode (com.daaw.Hd1.<init>). */
    public C1046Hd1(C8824ui0 muxer, int width, int height, int bitrate, int fps, int iFrameInterval, String codecName, String mime, int profile) throws Exception {
        String type = mime == null ? "video/avc" : mime;
        boolean automatic = codecName == null || codecName.equals("default");
        MediaFormat format = MediaFormat.createVideoFormat(type, width, height);
        format.setInteger("color-format", 0x7f000789);
        format.setInteger("bitrate", bitrate);
        format.setInteger("i-frame-interval", iFrameInterval);
        format.setString("frame-rate", null);
        String name = null;
        if (automatic) {
            name = new MediaCodecList(0).findEncoderForFormat(format);
        } else {
            MediaCodecInfo info = f(codecName);
            if (info == null) {
                info = e(type);
            }
            if (info == null) {
                info = e("video/avc");
            }
            if (info != null) {
                name = info.getName();
            }
        }
        if (Build.VERSION.SDK_INT > 23) {
            if (profile == 1) {
                format.setInteger("profile", 2);
                format.setInteger("level", 512);
            } else if (profile == 2) {
                if (Build.VERSION.SDK_INT >= 27) {
                    format.setInteger("profile", 0x80000);
                }
                format.setInteger("level", 0x8000);
            }
        }
        format.setInteger("frame-rate", fps);
        if (name == null) {
            MediaCodecInfo info = e("video/avc");
            if (info == null) {
                throw new Exception("MediaCodec not available for " + codecName);
            }
            name = info.getName();
        }
        this.c = MediaCodec.createByCodecName(name);
        this.c.configure(format, (Surface) null, (MediaCrypto) null, 1);
        this.a = this.c.createInputSurface();
        this.c.start();
        this.b = muxer;
        this.e = -1;
    }

    public static void c() {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                codecInfoAt.getName();
                for (String str : codecInfoAt.getSupportedTypes()) {
                }
            }
        }
    }

    public static MediaCodecInfo e(String str) {
        c();
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(str)) {
                        codecInfoAt.getName();
                        return codecInfoAt;
                    }
                }
            }
        }
        return null;
    }

    public static MediaCodecInfo f(String str) {
        c();
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder() && codecInfoAt.getName().equalsIgnoreCase(str)) {
                codecInfoAt.getName();
                return codecInfoAt;
            }
        }
        return null;
    }

    public void a(boolean z) {
        if (z) {
            this.c.signalEndOfInputStream();
        }
        ByteBuffer[] outputBuffers = this.c.getOutputBuffers();
        while (true) {
            int iDequeueOutputBuffer = this.c.dequeueOutputBuffer(this.d, 10000L);
            if (iDequeueOutputBuffer == -1) {
                if (!z) {
                    return;
                }
            } else if (iDequeueOutputBuffer == -3) {
                outputBuffers = this.c.getOutputBuffers();
            } else if (iDequeueOutputBuffer == -2) {
                MediaFormat outputFormat = this.c.getOutputFormat();
                Objects.toString(outputFormat);
                this.e = this.b.a(outputFormat, "video");
            } else if (iDequeueOutputBuffer >= 0) {
                ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                if (byteBuffer == null) {
                    throw new RuntimeException("encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                }
                MediaCodec.BufferInfo bufferInfo = this.d;
                if ((bufferInfo.flags & 2) != 0) {
                    bufferInfo.size = 0;
                }
                int i = bufferInfo.size;
                if (i > 0) {
                    if (i < 0 || bufferInfo.offset < 0 || bufferInfo.presentationTimeUs < 0) {
                        MediaCodec.BufferInfo bufferInfo2 = this.d;
                        int i2 = bufferInfo2.size;
                        int i3 = bufferInfo2.offset;
                        long j = bufferInfo2.presentationTimeUs;
                    }
                    byteBuffer.position(this.d.offset);
                    MediaCodec.BufferInfo bufferInfo3 = this.d;
                    byteBuffer.limit(bufferInfo3.offset + bufferInfo3.size);
                    this.b.d(this.e, byteBuffer, this.d);
                }
                this.c.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((this.d.flags & 4) != 0) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    public Surface b() {
        return this.a;
    }

    public void d() {
        MediaCodec mediaCodec = this.c;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.c.release();
            this.c = null;
        }
    }
}
