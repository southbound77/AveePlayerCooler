package com.daaw;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.daaw.kS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C5955kS1 {
    public final InterfaceC5485im a;
    public final RS1 b;
    public final String seqNum;
    public final String slotid;
    public final Object d = new Object();
    public long timp = -1;
    public long tload = -1;
    public long pcc = 0;
    public long treq = -1;
    public long tresponse = -1;
    public final LinkedList c = new LinkedList();

    public C5955kS1(InterfaceC5485im interfaceC5485im, RS1 rs1, String str, String str2) {
        this.a = interfaceC5485im;
        this.b = rs1;
        this.seqNum = str;
        this.slotid = str2;
    }

    public final Bundle a() {
        Bundle bundle;
        synchronized (this.d) {
            try {
                bundle = new Bundle();
                bundle.putString("seq_num", this.seqNum);
                bundle.putString("slotid", this.slotid);
                bundle.putBoolean("ismediation", false);
                bundle.putLong("treq", this.treq);
                bundle.putLong("tresponse", this.tresponse);
                bundle.putLong("timp", this.timp);
                bundle.putLong("tload", this.tload);
                bundle.putLong("pcc", this.pcc);
                bundle.putLong("tfetch", -1L);
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C5676jS1) it.next()).b());
                }
                bundle.putParcelableArrayList("tclick", arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundle;
    }

    public final String c() {
        return this.seqNum;
    }

    public final void d() {
        synchronized (this.d) {
            try {
                if (this.tresponse != -1) {
                    C5676jS1 c5676jS1 = new C5676jS1(this);
                    c5676jS1.d();
                    this.c.add(c5676jS1);
                    this.pcc++;
                    this.b.e();
                    this.b.d(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        synchronized (this.d) {
            try {
                if (this.tresponse != -1 && !this.c.isEmpty()) {
                    C5676jS1 c5676jS1 = (C5676jS1) this.c.getLast();
                    if (c5676jS1.a() == -1) {
                        c5676jS1.c();
                        this.b.d(this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        synchronized (this.d) {
            try {
                if (this.tresponse != -1 && this.timp == -1) {
                    this.timp = this.a.b();
                    this.b.d(this);
                }
                this.b.f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        synchronized (this.d) {
            this.b.g();
        }
    }

    public final void h(boolean z) {
        synchronized (this.d) {
            try {
                if (this.tresponse != -1) {
                    this.tload = this.a.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        synchronized (this.d) {
            this.b.h();
        }
    }

    public final void j(zzl zzlVar) {
        synchronized (this.d) {
            long jB = this.a.b();
            this.treq = jB;
            this.b.i(zzlVar, jB);
        }
    }

    public final void k(long j) {
        synchronized (this.d) {
            try {
                this.tresponse = j;
                if (j != -1) {
                    this.b.d(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
