package com.daaw;

/* JADX INFO: renamed from: com.daaw.za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class SpawnAreaFactory {
    public static final String[] a = {"HorizontalLine", "Rectangle"};
    public static final String[] b = {"None", "HorizontalLine", "Rectangle"};

    public static SpawnArea create(String str, SpawnArea hw) {
        if (b(hw).equals(str)) {
            return hw;
        }
        str.getClass();
        // 1.2.252 code: jadx left these cases empty; rebuilt from the APK bytecode (string -> class it creates).
        switch (str) {
            case "HorizontalLineRandom":
                return new C0399Ba();
            case "Rectangle":
                return new DirectionalSpawnVector();
            case "Line":
                return new C0720Ea();
            case "None":
                return null;
            case "VerticalLine":
                return new C0720Ea();
            case "Rectangle3D":
                return new C0503Ca();
            case "HorizontalLine":
                return new C0295Aa();
            default:
                AbstractC0441Bk1.c("unknown typeName: " + str);
                break;
        }
        return hw;
    }

    public static String b(SpawnArea hw) {
        if (hw == null) {
            return "None";
        }
        if (hw instanceof C0295Aa) {
            return "HorizontalLine";
        }
        if (hw instanceof C0399Ba) {
            return "HorizontalLineRandom";
        }
        if (hw instanceof C0720Ea) {
            return "Line";
        }
        if (hw instanceof DirectionalSpawnVector) {
            return "Rectangle";
        }
        if (hw instanceof C0503Ca) {
            return "Rectangle3D";
        }
        AbstractC0441Bk1.c("unknown instance type");
        return "unk";
    }
}
