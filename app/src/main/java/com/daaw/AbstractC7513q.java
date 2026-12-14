package com.daaw;

import com.daaw.C5024h60;
import com.daaw.MemberSignature;
import com.daaw.InterfaceC10072z80;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.daaw.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC7513q extends r implements F7 {
    public final InterfaceC5471ij0 c;

    /* JADX INFO: renamed from: com.daaw.q$a */
    public static final class a implements InterfaceC10072z80.d {
        public final /* synthetic */ HashMap b;
        public final /* synthetic */ InterfaceC10072z80 c;
        public final /* synthetic */ HashMap d;
        public final /* synthetic */ HashMap e;

        /* JADX INFO: renamed from: com.daaw.q$a$a, reason: collision with other inner class name */
        public final class C0224a extends b implements InterfaceC10072z80.e {
            public final /* synthetic */ a d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0224a(a aVar, MemberSignature memberSignature) {
                super(aVar, memberSignature);
                KotlinIntrinsics.g(memberSignature, "signature");
                this.d = aVar;
            }

            @Override // com.daaw.InterfaceC10072z80.e
            public InterfaceC10072z80.a b(int i, C6607ml c6607ml, RU0 ru0) {
                KotlinIntrinsics.g(c6607ml, "classId");
                KotlinIntrinsics.g(ru0, "source");
                MemberSignature memberSignatureE = MemberSignature.b.e(d(), i);
                List arrayList = (List) this.d.b.get(memberSignatureE);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.d.b.put(memberSignatureE, arrayList);
                }
                return AbstractC7513q.this.y(c6607ml, ru0, arrayList);
            }
        }

        /* JADX INFO: renamed from: com.daaw.q$a$b */
        public class b implements InterfaceC10072z80.c {
            public final MemberSignature a;
            public final ArrayList b;
            public final /* synthetic */ a c;

            public b(a aVar, MemberSignature memberSignature) {
                KotlinIntrinsics.g(memberSignature, "signature");
                this.c = aVar;
                this.a = memberSignature;
                this.b = new ArrayList();
            }

            @Override // com.daaw.InterfaceC10072z80.c
            public void a() {
                if (this.b.isEmpty()) {
                    return;
                }
                this.c.b.put(this.a, this.b);
            }

            @Override // com.daaw.InterfaceC10072z80.c
            public InterfaceC10072z80.a c(C6607ml c6607ml, RU0 ru0) {
                KotlinIntrinsics.g(c6607ml, "classId");
                KotlinIntrinsics.g(ru0, "source");
                return AbstractC7513q.this.y(c6607ml, ru0, this.b);
            }

            public final MemberSignature d() {
                return this.a;
            }
        }

        public a(HashMap map, InterfaceC10072z80 interfaceC10072z80, HashMap map2, HashMap map3) {
            this.b = map;
            this.c = interfaceC10072z80;
            this.d = map2;
            this.e = map3;
        }

        @Override // com.daaw.InterfaceC10072z80.d
        public InterfaceC10072z80.c a(C2352Tm0 c2352Tm0, String str, Object obj) {
            Object objI;
            KotlinIntrinsics.g(c2352Tm0, "name");
            KotlinIntrinsics.g(str, "desc");
            MemberSignature.a aVar = MemberSignature.b;
            String strC = c2352Tm0.c();
            KotlinIntrinsics.f(strC, "asString(...)");
            MemberSignature memberSignatureA = aVar.a(strC, str);
            if (obj != null && (objI = AbstractC7513q.this.I(str, obj)) != null) {
                this.e.put(memberSignatureA, objI);
            }
            return new b(this, memberSignatureA);
        }

        @Override // com.daaw.InterfaceC10072z80.d
        public InterfaceC10072z80.e b(C2352Tm0 c2352Tm0, String str) {
            KotlinIntrinsics.g(c2352Tm0, "name");
            KotlinIntrinsics.g(str, "desc");
            MemberSignature.a aVar = MemberSignature.b;
            String strC = c2352Tm0.c();
            KotlinIntrinsics.f(strC, "asString(...)");
            return new C0224a(this, aVar.d(strC, str));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7513q(InterfaceC10174zX0 interfaceC10174zX0, InterfaceC8956v80 interfaceC8956v80) {
        super(interfaceC8956v80);
        KotlinIntrinsics.g(interfaceC10174zX0, "storageManager");
        KotlinIntrinsics.g(interfaceC8956v80, "kotlinClassFinder");
        this.c = interfaceC10174zX0.g(new C6676n(this));
    }

    public static final Object G(C3351b8 c3351b8, MemberSignature memberSignature) {
        KotlinIntrinsics.g(c3351b8, "$this$loadConstantFromProperty");
        KotlinIntrinsics.g(memberSignature, "it");
        return c3351b8.b().get(memberSignature);
    }

    public static final Object K(C3351b8 c3351b8, MemberSignature memberSignature) {
        KotlinIntrinsics.g(c3351b8, "$this$loadConstantFromProperty");
        KotlinIntrinsics.g(memberSignature, "it");
        return c3351b8.c().get(memberSignature);
    }

    public static final C3351b8 L(AbstractC7513q abstractC7513q, InterfaceC10072z80 interfaceC10072z80) {
        KotlinIntrinsics.g(abstractC7513q, "this$0");
        KotlinIntrinsics.g(interfaceC10072z80, "kotlinClass");
        return abstractC7513q.H(interfaceC10072z80);
    }

    @Override // com.daaw.r
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public C3351b8 q(InterfaceC10072z80 interfaceC10072z80) {
        KotlinIntrinsics.g(interfaceC10072z80, "binaryClass");
        return (C3351b8) this.c.invoke(interfaceC10072z80);
    }

    public final boolean F(C6607ml c6607ml, Map map) {
        KotlinIntrinsics.g(c6607ml, "annotationClassId");
        KotlinIntrinsics.g(map, "arguments");
        if (!KotlinIntrinsics.c(c6607ml, C6812nV0.a.a())) {
            return false;
        }
        Object obj = map.get(C2352Tm0.l("value"));
        C5024h60 c5024h60 = obj instanceof C5024h60 ? (C5024h60) obj : null;
        if (c5024h60 == null) {
            return false;
        }
        Object objB = c5024h60.b();
        C5024h60.b.NormalClass c0182b = objB instanceof C5024h60.b.NormalClass ? (C5024h60.b.NormalClass) objB : null;
        if (c0182b == null) {
            return false;
        }
        return w(c0182b.b());
    }

    public final C3351b8 H(InterfaceC10072z80 interfaceC10072z80) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        interfaceC10072z80.b(new a(map, interfaceC10072z80, map3, map2), r(interfaceC10072z80));
        return new C3351b8(map, map2, map3);
    }

    public abstract Object I(String str, Object obj);

    public final Object J(TA0 ta0, HA0 ha0, B7 b7, I80 i80, KFunction2 kFunction2) {
        Object objInvoke;
        InterfaceC10072z80 interfaceC10072z80P = p(ta0, r.b.a(ta0, true, true, SM.B.d(ha0.e0()), C7540q50.f(ha0), v(), u()));
        if (interfaceC10072z80P == null) {
            return null;
        }
        MemberSignature memberSignatureS = s(ha0, ta0.b(), ta0.d(), b7, interfaceC10072z80P.a().d().d(ZA.b.a()));
        if (memberSignatureS == null || (objInvoke = kFunction2.invoke(this.c.invoke(interfaceC10072z80P), memberSignatureS)) == null) {
            return null;
        }
        return C4302ea1.d(i80) ? M(objInvoke) : objInvoke;
    }

    public abstract Object M(Object obj);

    @Override // com.daaw.F7
    public Object e(TA0 ta0, HA0 ha0, I80 i80) {
        KotlinIntrinsics.g(ta0, "container");
        KotlinIntrinsics.g(ha0, "proto");
        KotlinIntrinsics.g(i80, "expectedType");
        return J(ta0, ha0, B7.PROPERTY_GETTER, i80, C6955o.B);
    }

    @Override // com.daaw.F7
    public Object g(TA0 ta0, HA0 ha0, I80 i80) {
        KotlinIntrinsics.g(ta0, "container");
        KotlinIntrinsics.g(ha0, "proto");
        KotlinIntrinsics.g(i80, "expectedType");
        return J(ta0, ha0, B7.PROPERTY, i80, C7234p.B);
    }
}
