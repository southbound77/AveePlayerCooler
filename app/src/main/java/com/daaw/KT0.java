package com.daaw;

import com.daaw.EventAction3;
import com.daaw.EventAction4;
import com.daaw.EventFunc0;
import com.daaw.EventAction1;
import com.daaw.EventAction0;
import com.daaw.avee.MainActivity;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class KT0 {
    public List a = new LinkedList();

    public class a implements EventAction1.Listener {
        public a() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num) {
            SleepTimer sleepTimerC;
            MainActivity mainActivityE1 = MainActivity.e1();
            if (mainActivityE1 == null || mainActivityE1.getFragmentManager() == null) {
                return;
            }
            if (num.intValue() == 1) {
                LT0.g();
            } else {
                if (num.intValue() != 10 || (sleepTimerC = SleepTimer.getInstance()) == null) {
                    return;
                }
                IT0 it0E = sleepTimerC.e();
                sleepTimerC.b(false, it0E.b, sleepTimerC.g(), it0E.c);
            }
        }
    }

    public class b implements EventFunc0.Listener {
        public b() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IT0 invoke() {
            SleepTimer sleepTimerC = SleepTimer.getInstance();
            return sleepTimerC == null ? new IT0() : sleepTimerC.e();
        }
    }

    public class c implements EventAction3.Listener {
        public c() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Boolean bool, Integer num, Boolean bool2) {
            IT0 it0 = new IT0();
            it0.a = bool.booleanValue();
            it0.b = num.intValue();
            it0.c = bool2.booleanValue();
            MainActivity mainActivityE1 = MainActivity.e1();
            if (mainActivityE1 != null) {
                mainActivityE1.N1(it0.a, false);
            }
        }
    }

    public class d implements EventAction0.Listener {
        public d() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            com.daaw.avee.comp.playback.PlaybackCommands.f.a(3);
        }
    }

    public class e implements EventAction4.Listener {
        public e() {
        }

        @Override // com.daaw.C0529Cg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(Boolean bool, Integer num, Date date, Boolean bool2) {
            SleepTimer sleepTimerC = SleepTimer.getInstance();
            if (sleepTimerC == null) {
                return;
            }
            sleepTimerC.b(bool.booleanValue(), num.intValue(), date, bool2.booleanValue());
        }
    }

    public class f implements EventFunc0.Listener {
        public f() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IT0 invoke() {
            SleepTimer sleepTimerC = SleepTimer.getInstance();
            return sleepTimerC == null ? new IT0() : sleepTimerC.e();
        }
    }

    public class g implements EventFunc0.Listener {
        public g() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke() {
            SleepTimer sleepTimerC = SleepTimer.getInstance();
            if (sleepTimerC == null) {
                return 0;
            }
            return Integer.valueOf(sleepTimerC.f());
        }
    }

    public KT0() {
        MainActivity.T0.subscribe(new a(), this.a);
        MainActivity.V0.subscribe(new b(), this.a);
        SleepTimer.f.subscribe(new c(), this.a);
        SleepTimer.g.subscribe(new d(), this.a);
        LT0.J.subscribe(new e(), this.a);
        LT0.K.subscribe(new f(), this.a);
        LT0.L.subscribe(new g(), this.a);
        LT0.M.subscribe(new EventFunc0.Listener() { // from class: com.daaw.JT0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return KT0.a();
            }
        }, this.a);
    }

    public static /* synthetic */ ObjectPair a() {
        SleepTimer sleepTimerC = SleepTimer.getInstance();
        return sleepTimerC == null ? new ObjectPair(new Date(), Boolean.FALSE) : new ObjectPair(sleepTimerC.g(), Boolean.valueOf(sleepTimerC.e().a));
    }
}
