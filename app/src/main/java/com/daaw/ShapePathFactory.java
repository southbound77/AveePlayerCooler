package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public abstract class ShapePathFactory {
    public static final String[] a = {"HorizontalLine", "Circle", "SidedPolygon", "Letter"};
    public static final String[] b = {"HorizontalLine", "Circle", "SidedPolygon", "Letter", "Year"};
    public static final String[] c = {"None", "Circle", "SidedPolygon"};

    public static ShapePath create(String str, ShapePath ax) {
        if (b(ax).equals(str)) {
            return ax;
        }
        str.getClass();
        // 1.2.252 code: jadx left these cases empty; rebuilt from the APK bytecode (string -> class it creates).
        switch (str) {
            case "Letter":
                return new UO0();
            case "None":
                return null;
            case "Year":
                return new XO0();
            case "SidedPolygon":
                return new VO0();
            case "HorizontalLine":
                return new TO0();
            case "Circle":
                return new CircleShapePath();
            default:
                AbstractC0441Bk1.c("unknown typeName: " + str);
                break;
        }
        return ax;
    }

    public static String b(ShapePath ax) {
        if (ax == null) {
            return "None";
        }
        if (ax instanceof TO0) {
            return "HorizontalLine";
        }
        if (ax instanceof CircleShapePath) {
            return "Circle";
        }
        if (ax instanceof VO0) {
            return "SidedPolygon";
        }
        if (ax instanceof UO0) {
            return "Letter";
        }
        if (ax instanceof XO0) {
            return "Year";
        }
        AbstractC0441Bk1.c("unknown instance type");
        return "unk";
    }
}
