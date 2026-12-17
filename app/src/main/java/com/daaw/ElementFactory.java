package com.daaw;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public abstract class ElementFactory {
    public static final Map typeNameToClass;
    /** Vizee's "Extra features" switch: whether the editor offers the parts 1.2 does not have. Templates that use them always load. */
    public static volatile boolean extras = false;
    private static final java.util.List<String> EXTRA_NAMES = Arrays.asList("AudioProviderAE", "ColorCorrection");

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        typeNameToClass = linkedHashMap;
        linkedHashMap.put("None", null);
        linkedHashMap.put("Root", new Supplier() { // from class: com.daaw.yF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new RootElement();
            }
        });
        linkedHashMap.put("Composition", new Supplier() { // from class: com.daaw.HF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new CompositionElement();
            }
        });
        linkedHashMap.put("Text", new Supplier() { // from class: com.daaw.IF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new TextElement();
            }
        });
        linkedHashMap.put("Bars", new Supplier() { // from class: com.daaw.JF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new BarsElement();
            }
        });
        linkedHashMap.put("Particles", new Supplier() { // from class: com.daaw.KF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ParticlesElement();
            }
        });
        linkedHashMap.put("Image", new Supplier() { // from class: com.daaw.LF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ImageElement();
            }
        });
        linkedHashMap.put("AudioProvider", new Supplier() { // from class: com.daaw.zF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new AudioProviderElement();
            }
        });
        linkedHashMap.put("BlurEffect", new Supplier() { // from class: com.daaw.AF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new BlurEffectElement();
            }
        });
        linkedHashMap.put("RgbSplitEffect", new Supplier() { // from class: com.daaw.BF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new RgbSplitEffectElement();
            }
        });
        linkedHashMap.put("MotionBlurEffect", new Supplier() { // from class: com.daaw.CF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new MotionBlurEffectElement();
            }
        });
        linkedHashMap.put("MirrorEffect", new Supplier() { // from class: com.daaw.DF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new MirrorEffectElement();
            }
        });
        linkedHashMap.put("AppLogo", new Supplier() { // from class: com.daaw.EF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new AppLogoElement();
            }
        });
        linkedHashMap.put("StatText", new Supplier() { // from class: com.daaw.FF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new StatTextElement();
            }
        });
        linkedHashMap.put("CustomShader", new Supplier() { // from class: com.daaw.GF
            @Override // java.util.function.Supplier
            public final Object get() {
                return new CustomShaderElement();
            }
        });
        linkedHashMap.put("AudioProviderAE", (Supplier) AeAudioProviderElement::new);
        linkedHashMap.put("ColorCorrection", (Supplier) ColorCorrectionElement::new);
    }

    public static VisualElement create(String str, String str2, VisualElement visualElement) {
        if ("None".equals(str)) {
            return null;
        }
        Supplier supplier = (Supplier) typeNameToClass.get(str);
        if (supplier != null && !str.equals(getTypeName(visualElement))) {
            try {
                return (VisualElement) supplier.get();
            } catch (Exception unused) {
                AbstractC0441Bk1.a("Failed to create element for typeName: " + str);
            }
        } else if (supplier == null) {
            AbstractC0441Bk1.a("Unknown typeName: " + str);
        }
        return visualElement;
    }

    public static String[] getTypeNames() {
        String[] strArr = {"Root", "AppLogo", "StatText"};
        ArrayList arrayList = new ArrayList();
        for (String str : (Iterable<String>) (Iterable) typeNameToClass.keySet()) {
            if (!extras && EXTRA_NAMES.contains(str)) continue;
            if (!str.equals("None") && !Arrays.asList(strArr).contains(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static String getTypeName(VisualElement visualElement) {
        if (visualElement == null) {
            return "None";
        }
        if (EXTRA_NAMES.contains(visualElement.getTypeName())) return visualElement.getTypeName(); // they extend 1.2's parts
        for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) typeNameToClass.entrySet()) {
            Supplier supplier = (Supplier) entry.getValue();
            if (supplier != null && ((VisualElement) supplier.get()).getClass().isInstance(visualElement)) {
                return (String) entry.getKey();
            }
        }
        AbstractC0441Bk1.c("Unknown instance type");
        return "unk";
    }
}
