package com.daaw;

/* JADX INFO: renamed from: com.daaw.zP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class StatTextElement extends TextElement {
    public static int Q = -2136997888;
    public static int R = 4;

    public StatTextElement() {
        setColor(Q);
        setBlendMode(R);
        setFontSize(28);
        setPosition(0.05f, 1.0f);
        setAlignment(0.0f, 1.7f);
        P(true, false);
        setText("fps:{Fps} flush:{StatFlush} res:{WaitResLoad},{ResLoad},{GradualResLoad} rt:{RTSwitch}");
    }

    @Override // com.daaw.TextElement, com.daaw.VisualElement
    public String getTypeName() {
        return "StatText";
    }

    @Override // com.daaw.TextElement, com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
    }
}
