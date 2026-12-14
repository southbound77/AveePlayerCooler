package com.daaw;

/* JADX INFO: renamed from: com.daaw.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3031a implements ParticleCollider {
    public float speed = 1.0f;
    public float speedRandom = 0.0f;
    public float c = 0.0f;
    public float trailLength = 0.0f;
    public float e;

    @Override // com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        this.speed = propertyGroup.getFloat("Speed", 100.0f);
        this.speedRandom = propertyGroup.getFloat("speedRandom", 60.0f);
        this.trailLength = propertyGroup.getFloat("trailLength", 0.0f);
    }

    @Override // com.daaw.ParticleCollider
    public float b() {
        return this.trailLength;
    }

    public void c(float f) {
        this.speed = f;
    }

    public void j(float f) {
        this.speedRandom = f;
    }

    @Override // com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        propertyGroup.putFloat("Speed", this.speed, "behaviour", -300.0f, 300.0f);
        propertyGroup.putFloat("speedRandom", this.speedRandom, "behaviour", -300.0f, 300.0f);
        propertyGroup.putFloat("trailLength", this.trailLength, "appearance", 0.0f, 1.0f);
    }

    public void s(float f) {
        this.trailLength = f;
    }
}
