package com.southbound.vizengine;

import android.content.Context;
import com.daaw.avee.comp.Visualizer.CustomScene;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/** Loads the built-in Avee templates and user .viz / .json files. */
public final class VizTemplates {
    public static final int BUILT_IN_COUNT = 18;

    private VizTemplates() {}

    public static CustomScene loadBuiltIn(Context ctx, int index) throws IOException {
        int i = Math.max(0, Math.min(BUILT_IN_COUNT - 1, index));
        try (InputStream is = ctx.getAssets().open("templates/visualizer_" + i + ".json")) {
            CustomScene scene = CustomScene.deserialize(readUtf8(is));
            if (scene == null) throw new IOException("Built-in template " + i + " could not be read");
            return scene;
        }
    }

    /**
     * Reads a .viz (zip with scene.json + images) or a plain .json template.
     * Images are unpacked into [workspace], which is emptied first.
     */
    public static CustomScene loadFromStream(InputStream in, File workspace) throws IOException {
        byte[] data = readAll(in);
        boolean isZip = data.length > 4 && data[0] == 'P' && data[1] == 'K';
        if (!isZip) {
            CustomScene scene = CustomScene.deserialize(new String(data, StandardCharsets.UTF_8));
            if (scene == null) throw new IOException("This file isn't a visualizer template");
            return scene;
        }
        clearDir(workspace);
        workspace.mkdirs();
        String sceneJson = null;
        String fallbackJson = null;
        try (ZipInputStream zis = new ZipInputStream(new java.io.ByteArrayInputStream(data))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                if (entry.isDirectory()) continue;
                String base = new File(entry.getName()).getName();
                if (base.isEmpty()) continue;
                if ("scene.json".equalsIgnoreCase(base)) {
                    sceneJson = readUtf8(zis);
                } else if (base.toLowerCase().endsWith(".json") && fallbackJson == null) {
                    fallbackJson = readUtf8(zis);
                } else {
                    try (FileOutputStream out = new FileOutputStream(new File(workspace, base))) {
                        byte[] buf = new byte[16384];
                        int n;
                        while ((n = zis.read(buf)) > 0) out.write(buf, 0, n);
                    }
                }
                zis.closeEntry();
            }
        }
        String chosen = sceneJson != null ? sceneJson : fallbackJson;
        if (chosen == null) throw new IOException("No scene.json inside this .viz");
        CustomScene scene = CustomScene.deserialize(chosen);
        if (scene == null) throw new IOException("The scene.json in this .viz is broken");
        return scene;
    }

    private static void clearDir(File dir) {
        File[] files = dir.listFiles();
        if (files == null) return;
        for (File f : files) {
            if (f.isDirectory()) clearDir(f);
            //noinspection ResultOfMethodCallIgnored
            f.delete();
        }
    }

    private static String readUtf8(InputStream is) throws IOException {
        return new String(readAll(is), StandardCharsets.UTF_8);
    }

    private static byte[] readAll(InputStream is) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buf = new byte[16384];
        int n;
        while ((n = is.read(buf)) > 0) out.write(buf, 0, n);
        return out.toByteArray();
    }
}
