package com.daaw;

/* JADX INFO: renamed from: com.daaw.xK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9563xK {
    public static AbstractC9284wK a(CronField cronField, int i, int i2) {
        AbstractC3958dK abstractC3958dKD = cronField.d();
        return (!(abstractC3958dKD instanceof C2676Wp0) || EnumC5128hV0.NONE.equals(((C2676Wp0) abstractC3958dKD).g().a())) ? e(cronField) : new C6633mq0(cronField, i, i2);
    }

    public static AbstractC9284wK b(CronField cronField, int i, int i2, C2329Tg1 c2329Tg1) {
        AbstractC3958dK abstractC3958dKD = cronField.d();
        return abstractC3958dKD instanceof C2676Wp0 ? new C6912nq0(cronField, i, i2, c2329Tg1) : abstractC3958dKD instanceof C4325ef ? new C4893gf(cronField, i, i2, c2329Tg1) : abstractC3958dKD instanceof C5013h4 ? new C5292i4(cronField, i, i2, c2329Tg1) : abstractC3958dKD instanceof C5631jI ? new C5913kI(cronField, i, i2, c2329Tg1) : e(cronField);
    }

    public static AbstractC9284wK c(CronField cronField, int i) {
        return e(cronField);
    }

    public static AbstractC9284wK d(CronField cronField) {
        return e(cronField);
    }

    public static AbstractC9284wK e(CronField cronField) {
        AbstractC3958dK abstractC3958dKD = cronField.d();
        if (abstractC3958dKD instanceof Q3) {
            return new R3(cronField);
        }
        if (abstractC3958dKD instanceof C5013h4) {
            return new C6139l4(cronField);
        }
        if (abstractC3958dKD instanceof C4325ef) {
            return new C5172hf(cronField);
        }
        if (abstractC3958dKD instanceof C5631jI) {
            return new C6201lI(cronField);
        }
        if (!(abstractC3958dKD instanceof C2676Wp0)) {
            return new C2046Qo0(cronField);
        }
        C2676Wp0 c2676Wp0 = (C2676Wp0) abstractC3958dKD;
        if (EnumC5128hV0.NONE.equals(c2676Wp0.g().a())) {
            return new C7749qq0(cronField);
        }
        throw new IllegalArgumentException(String.format("Cannot create instance for On instance with %s value", c2676Wp0.g()));
    }
}
