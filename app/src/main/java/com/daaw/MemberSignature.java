package com.daaw;

import com.daaw.AbstractC4451f50;
import com.daaw.AbstractC7261p50;

/* JADX INFO: renamed from: com.daaw.hj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class MemberSignature {
    public static final a b = new a(null);
    public final String a;

    /* JADX INFO: renamed from: com.daaw.hj0$a */
    public static final class a {
        public /* synthetic */ a(AbstractC2911Yw abstractC2911Yw) {
            this();
        }

        public final MemberSignature a(String str, String str2) {
            KotlinIntrinsics.g(str, "name");
            KotlinIntrinsics.g(str2, "desc");
            return new MemberSignature(str + '#' + str2, null);
        }

        public final MemberSignature b(AbstractC4451f50 abstractC4451f50) {
            KotlinIntrinsics.g(abstractC4451f50, "signature");
            if (abstractC4451f50 instanceof AbstractC4451f50.b) {
                AbstractC4451f50.b bVar = (AbstractC4451f50.b) abstractC4451f50;
                return d(bVar.e(), bVar.d());
            }
            if (!(abstractC4451f50 instanceof AbstractC4451f50.a)) {
                throw new C6902no0();
            }
            AbstractC4451f50.a aVar = (AbstractC4451f50.a) abstractC4451f50;
            return a(aVar.e(), aVar.d());
        }

        public final MemberSignature c(InterfaceC2664Wm0 interfaceC2664Wm0, AbstractC7261p50.c cVar) {
            KotlinIntrinsics.g(interfaceC2664Wm0, "nameResolver");
            KotlinIntrinsics.g(cVar, "signature");
            return d(interfaceC2664Wm0.getString(cVar.A()), interfaceC2664Wm0.getString(cVar.z()));
        }

        public final MemberSignature d(String str, String str2) {
            KotlinIntrinsics.g(str, "name");
            KotlinIntrinsics.g(str2, "desc");
            return new MemberSignature(str + str2, null);
        }

        public final MemberSignature e(MemberSignature memberSignature, int i) {
            KotlinIntrinsics.g(memberSignature, "signature");
            return new MemberSignature(memberSignature.a() + '@' + i, null);
        }

        public a() {
        }
    }

    public /* synthetic */ MemberSignature(String str, AbstractC2911Yw abstractC2911Yw) {
        this(str);
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MemberSignature) && KotlinIntrinsics.c(this.a, ((MemberSignature) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "MemberSignature(signature=" + this.a + ')';
    }

    public MemberSignature(String str) {
        this.a = str;
    }
}
