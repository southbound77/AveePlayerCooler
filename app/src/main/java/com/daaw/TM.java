package com.daaw;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public final class TM implements KP0 {
    public final KP0 a;
    public final KFunction1 b;
    public final KFunction1 c;

    public static final class a implements Iterator, InterfaceC9783y60 {
        public final Iterator B;
        public Iterator C;
        public int D;

        public a() {
            this.B = TM.this.a.iterator();
        }

        public final boolean b() {
            Iterator it = this.C;
            if (it != null && it.hasNext()) {
                this.D = 1;
                return true;
            }
            while (this.B.hasNext()) {
                Iterator it2 = (Iterator) TM.this.c.invoke(TM.this.b.invoke(this.B.next()));
                if (it2.hasNext()) {
                    this.C = it2;
                    this.D = 1;
                    return true;
                }
            }
            this.D = 2;
            this.C = null;
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i = this.D;
            if (i == 1) {
                return true;
            }
            if (i == 2) {
                return false;
            }
            return b();
        }

        @Override // java.util.Iterator
        public Object next() {
            int i = this.D;
            if (i == 2) {
                throw new NoSuchElementException();
            }
            if (i == 0 && !b()) {
                throw new NoSuchElementException();
            }
            this.D = 0;
            Iterator it = this.C;
            KotlinIntrinsics.d(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public TM(KP0 kp0, KFunction1 nq, KFunction1 nq2) {
        KotlinIntrinsics.g(kp0, "sequence");
        KotlinIntrinsics.g(nq, "transformer");
        KotlinIntrinsics.g(nq2, "iterator");
        this.a = kp0;
        this.b = nq;
        this.c = nq2;
    }

    @Override // com.daaw.KP0
    public Iterator iterator() {
        return new a();
    }
}
