package com.daaw;

/* JADX INFO: renamed from: com.daaw.gN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4819gN2 extends LruCache {
    public final /* synthetic */ QO2 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4819gN2(QO2 qo2, int i) {
        super(20);
        this.i = qo2;
    }

    @Override // com.daaw.LruCache
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        String str = (String) obj;
        AbstractC7506py0.f(str);
        return QO2.o(this.i, str);
    }
}
