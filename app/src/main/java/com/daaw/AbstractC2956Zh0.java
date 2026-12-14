package com.daaw;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;

/* JADX INFO: renamed from: com.daaw.Zh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2956Zh0 {
    public static final b a = new b(null);

    /* JADX INFO: renamed from: com.daaw.Zh0$a */
    public static final class a extends AbstractC2956Zh0 {
        public final AbstractC2852Yh0 b;

        /* JADX INFO: renamed from: com.daaw.Zh0$a$a, reason: collision with other inner class name */
        public static final class C0142a extends SuspendLambda implements KFunction2 {
            public int F;

            public C0142a(AbstractC3584bz abstractC3584bz, KContinuation kContinuation) {
                super(2, kContinuation);
            }

            @Override // com.daaw.BaseContinuationImpl
            public final KContinuation a(Object obj, KContinuation kContinuation) {
                return a.this.new C0142a(null, kContinuation);
            }

            @Override // com.daaw.BaseContinuationImpl
            public final Object q(Object obj) throws Throwable {
                Object objC = I10.c();
                int i = this.F;
                if (i == 0) {
                    AbstractC4801gJ0.b(obj);
                    AbstractC2852Yh0 abstractC2852Yh0 = a.this.b;
                    this.F = 1;
                    if (abstractC2852Yh0.a(null, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4801gJ0.b(obj);
                }
                return Unit.a;
            }

            @Override // com.daaw.KFunction2
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC7484pt interfaceC7484pt, KContinuation kContinuation) {
                return ((C0142a) a(interfaceC7484pt, kContinuation)).q(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.daaw.Zh0$a$b */
        public static final class b extends SuspendLambda implements KFunction2 {
            public int F;

            public b(KContinuation kContinuation) {
                super(2, kContinuation);
            }

            @Override // com.daaw.BaseContinuationImpl
            public final KContinuation a(Object obj, KContinuation kContinuation) {
                return a.this.new b(kContinuation);
            }

            @Override // com.daaw.BaseContinuationImpl
            public final Object q(Object obj) throws Throwable {
                Object objC = I10.c();
                int i = this.F;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4801gJ0.b(obj);
                    return obj;
                }
                AbstractC4801gJ0.b(obj);
                AbstractC2852Yh0 abstractC2852Yh0 = a.this.b;
                this.F = 1;
                Object objB = abstractC2852Yh0.b(this);
                return objB == objC ? objC : objB;
            }

            @Override // com.daaw.KFunction2
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC7484pt interfaceC7484pt, KContinuation kContinuation) {
                return ((b) a(interfaceC7484pt, kContinuation)).q(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.daaw.Zh0$a$c */
        public static final class c extends SuspendLambda implements KFunction2 {
            public int F;
            public final /* synthetic */ Uri H;
            public final /* synthetic */ InputEvent I;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Uri uri, InputEvent inputEvent, KContinuation kContinuation) {
                super(2, kContinuation);
                this.H = uri;
                this.I = inputEvent;
            }

            @Override // com.daaw.BaseContinuationImpl
            public final KContinuation a(Object obj, KContinuation kContinuation) {
                return a.this.new c(this.H, this.I, kContinuation);
            }

            @Override // com.daaw.BaseContinuationImpl
            public final Object q(Object obj) throws Throwable {
                Object objC = I10.c();
                int i = this.F;
                if (i == 0) {
                    AbstractC4801gJ0.b(obj);
                    AbstractC2852Yh0 abstractC2852Yh0 = a.this.b;
                    Uri uri = this.H;
                    InputEvent inputEvent = this.I;
                    this.F = 1;
                    if (abstractC2852Yh0.c(uri, inputEvent, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4801gJ0.b(obj);
                }
                return Unit.a;
            }

            @Override // com.daaw.KFunction2
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC7484pt interfaceC7484pt, KContinuation kContinuation) {
                return ((c) a(interfaceC7484pt, kContinuation)).q(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.daaw.Zh0$a$d */
        public static final class d extends SuspendLambda implements KFunction2 {
            public int F;
            public final /* synthetic */ Uri H;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Uri uri, KContinuation kContinuation) {
                super(2, kContinuation);
                this.H = uri;
            }

            @Override // com.daaw.BaseContinuationImpl
            public final KContinuation a(Object obj, KContinuation kContinuation) {
                return a.this.new d(this.H, kContinuation);
            }

            @Override // com.daaw.BaseContinuationImpl
            public final Object q(Object obj) throws Throwable {
                Object objC = I10.c();
                int i = this.F;
                if (i == 0) {
                    AbstractC4801gJ0.b(obj);
                    AbstractC2852Yh0 abstractC2852Yh0 = a.this.b;
                    Uri uri = this.H;
                    this.F = 1;
                    if (abstractC2852Yh0.d(uri, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4801gJ0.b(obj);
                }
                return Unit.a;
            }

            @Override // com.daaw.KFunction2
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC7484pt interfaceC7484pt, KContinuation kContinuation) {
                return ((d) a(interfaceC7484pt, kContinuation)).q(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.daaw.Zh0$a$e */
        public static final class e extends SuspendLambda implements KFunction2 {
            public int F;

            public e(AbstractC1266Jg1 abstractC1266Jg1, KContinuation kContinuation) {
                super(2, kContinuation);
            }

            @Override // com.daaw.BaseContinuationImpl
            public final KContinuation a(Object obj, KContinuation kContinuation) {
                return a.this.new e(null, kContinuation);
            }

            @Override // com.daaw.BaseContinuationImpl
            public final Object q(Object obj) throws Throwable {
                Object objC = I10.c();
                int i = this.F;
                if (i == 0) {
                    AbstractC4801gJ0.b(obj);
                    AbstractC2852Yh0 abstractC2852Yh0 = a.this.b;
                    this.F = 1;
                    if (abstractC2852Yh0.e(null, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4801gJ0.b(obj);
                }
                return Unit.a;
            }

            @Override // com.daaw.KFunction2
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC7484pt interfaceC7484pt, KContinuation kContinuation) {
                return ((e) a(interfaceC7484pt, kContinuation)).q(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.daaw.Zh0$a$f */
        public static final class f extends SuspendLambda implements KFunction2 {
            public int F;

            public f(AbstractC1370Kg1 abstractC1370Kg1, KContinuation kContinuation) {
                super(2, kContinuation);
            }

            @Override // com.daaw.BaseContinuationImpl
            public final KContinuation a(Object obj, KContinuation kContinuation) {
                return a.this.new f(null, kContinuation);
            }

            @Override // com.daaw.BaseContinuationImpl
            public final Object q(Object obj) throws Throwable {
                Object objC = I10.c();
                int i = this.F;
                if (i == 0) {
                    AbstractC4801gJ0.b(obj);
                    AbstractC2852Yh0 abstractC2852Yh0 = a.this.b;
                    this.F = 1;
                    if (abstractC2852Yh0.f(null, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4801gJ0.b(obj);
                }
                return Unit.a;
            }

            @Override // com.daaw.KFunction2
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC7484pt interfaceC7484pt, KContinuation kContinuation) {
                return ((f) a(interfaceC7484pt, kContinuation)).q(Unit.a);
            }
        }

        public a(AbstractC2852Yh0 abstractC2852Yh0) {
            KotlinIntrinsics.g(abstractC2852Yh0, "mMeasurementManager");
            this.b = abstractC2852Yh0;
        }

        @Override // com.daaw.AbstractC2956Zh0
        public InterfaceFutureC8236sc0 b() {
            return AbstractC4395et.c(AbstractC9104vh.b(AbstractC7763qt.a(C7850rC.a()), null, null, new b(null), 3, null), null, 1, null);
        }

        @Override // com.daaw.AbstractC2956Zh0
        public InterfaceFutureC8236sc0 c(Uri uri, InputEvent inputEvent) {
            KotlinIntrinsics.g(uri, "attributionSource");
            return AbstractC4395et.c(AbstractC9104vh.b(AbstractC7763qt.a(C7850rC.a()), null, null, new c(uri, inputEvent, null), 3, null), null, 1, null);
        }

        public InterfaceFutureC8236sc0 e(AbstractC3584bz abstractC3584bz) {
            KotlinIntrinsics.g(abstractC3584bz, "deletionRequest");
            return AbstractC4395et.c(AbstractC9104vh.b(AbstractC7763qt.a(C7850rC.a()), null, null, new C0142a(abstractC3584bz, null), 3, null), null, 1, null);
        }

        public InterfaceFutureC8236sc0 f(Uri uri) {
            KotlinIntrinsics.g(uri, "trigger");
            return AbstractC4395et.c(AbstractC9104vh.b(AbstractC7763qt.a(C7850rC.a()), null, null, new d(uri, null), 3, null), null, 1, null);
        }

        public InterfaceFutureC8236sc0 g(AbstractC1266Jg1 abstractC1266Jg1) {
            KotlinIntrinsics.g(abstractC1266Jg1, "request");
            return AbstractC4395et.c(AbstractC9104vh.b(AbstractC7763qt.a(C7850rC.a()), null, null, new e(abstractC1266Jg1, null), 3, null), null, 1, null);
        }

        public InterfaceFutureC8236sc0 h(AbstractC1370Kg1 abstractC1370Kg1) {
            KotlinIntrinsics.g(abstractC1370Kg1, "request");
            return AbstractC4395et.c(AbstractC9104vh.b(AbstractC7763qt.a(C7850rC.a()), null, null, new f(abstractC1370Kg1, null), 3, null), null, 1, null);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Zh0$b */
    public static final class b {
        public /* synthetic */ b(AbstractC2911Yw abstractC2911Yw) {
            this();
        }

        public final AbstractC2956Zh0 a(Context context) {
            KotlinIntrinsics.g(context, "context");
            AbstractC2852Yh0 abstractC2852Yh0A = AbstractC2852Yh0.a.a(context);
            if (abstractC2852Yh0A != null) {
                return new a(abstractC2852Yh0A);
            }
            return null;
        }

        public b() {
        }
    }

    public static final AbstractC2956Zh0 a(Context context) {
        return a.a(context);
    }

    public abstract InterfaceFutureC8236sc0 b();

    public abstract InterfaceFutureC8236sc0 c(Uri uri, InputEvent inputEvent);
}
