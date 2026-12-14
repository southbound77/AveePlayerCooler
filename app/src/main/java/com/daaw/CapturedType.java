package com.daaw;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.Rn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class CapturedType implements InterfaceC0539Cj {
    public final InterfaceC6440m81 a;
    public KFunction0 b;
    public final CapturedType c;
    public final Z71 d;
    public final KLazy e;

    public CapturedType(InterfaceC6440m81 interfaceC6440m81, KFunction0 lq, CapturedType capturedType, Z71 z71) {
        KotlinIntrinsics.g(interfaceC6440m81, "projection");
        this.a = interfaceC6440m81;
        this.b = lq;
        this.c = capturedType;
        this.d = z71;
        this.e = LazyKt.b(LazyThreadSafetyMode.C, new C1708Nn0(this));
    }

    public static final List f(List list) {
        KotlinIntrinsics.g(list, "$supertypes");
        return list;
    }

    public static final List g(CapturedType capturedType) {
        KotlinIntrinsics.g(capturedType, "this$0");
        KFunction0 lq = capturedType.b;
        if (lq != null) {
            return (List) lq.invoke();
        }
        return null;
    }

    public static final List o(List list) {
        KotlinIntrinsics.g(list, "$supertypes");
        return list;
    }

    public static final List r(CapturedType capturedType, Q80 q80) {
        KotlinIntrinsics.g(capturedType, "this$0");
        KotlinIntrinsics.g(q80, "$kotlinTypeRefiner");
        List listB = capturedType.b();
        ArrayList arrayList = new ArrayList(AbstractC1703Nm.v(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC5708ja1) it.next()).X0(q80));
        }
        return arrayList;
    }

    @Override // com.daaw.C71
    public InterfaceC10240zl c() {
        return null;
    }

    @Override // com.daaw.C71
    public boolean d() {
        return false;
    }

    @Override // com.daaw.InterfaceC0539Cj
    public InterfaceC6440m81 e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!KotlinIntrinsics.c(CapturedType.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        KotlinIntrinsics.e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        CapturedType capturedType = (CapturedType) obj;
        CapturedType capturedType2 = this.c;
        if (capturedType2 == null) {
            capturedType2 = this;
        }
        CapturedType capturedType3 = capturedType.c;
        if (capturedType3 != null) {
            obj = capturedType3;
        }
        return capturedType2 == obj;
    }

    @Override // com.daaw.C71
    public List getParameters() {
        return AbstractC1599Mm.k();
    }

    public int hashCode() {
        CapturedType capturedType = this.c;
        return capturedType != null ? capturedType.hashCode() : super.hashCode();
    }

    @Override // com.daaw.C71
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public List b() {
        List listM = m();
        return listM == null ? AbstractC1599Mm.k() : listM;
    }

    public final List m() {
        return (List) this.e.getValue();
    }

    public final void n(List list) {
        KotlinIntrinsics.g(list, "supertypes");
        this.b = new C1916Pn0(list);
    }

    @Override // com.daaw.C71
    public AbstractC8670u80 p() {
        I80 type = e().getType();
        KotlinIntrinsics.f(type, "getType(...)");
        return H81.n(type);
    }

    @Override // com.daaw.C71
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public CapturedType a(Q80 q80) {
        KotlinIntrinsics.g(q80, "kotlinTypeRefiner");
        InterfaceC6440m81 interfaceC6440m81A = e().a(q80);
        KotlinIntrinsics.f(interfaceC6440m81A, "refine(...)");
        C2042Qn0 c2042Qn0 = this.b != null ? new C2042Qn0(this, q80) : null;
        CapturedType capturedType = this.c;
        if (capturedType == null) {
            capturedType = this;
        }
        return new CapturedType(interfaceC6440m81A, c2042Qn0, capturedType, this.d);
    }

    public String toString() {
        return "CapturedType(" + e() + ')';
    }

    public /* synthetic */ CapturedType(InterfaceC6440m81 interfaceC6440m81, KFunction0 lq, CapturedType capturedType, Z71 z71, int i, AbstractC2911Yw abstractC2911Yw) {
        this(interfaceC6440m81, (i & 2) != 0 ? null : lq, (i & 4) != 0 ? null : capturedType, (i & 8) != 0 ? null : z71);
    }

    public /* synthetic */ CapturedType(InterfaceC6440m81 interfaceC6440m81, List list, CapturedType capturedType, int i, AbstractC2911Yw abstractC2911Yw) {
        this(interfaceC6440m81, list, (i & 4) != 0 ? null : capturedType);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CapturedType(InterfaceC6440m81 interfaceC6440m81, List list, CapturedType capturedType) {
        this(interfaceC6440m81, new C1812On0(list), capturedType, null, 8, null);
        KotlinIntrinsics.g(interfaceC6440m81, "projection");
        KotlinIntrinsics.g(list, "supertypes");
    }
}
