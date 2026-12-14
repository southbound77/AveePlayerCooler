package com.daaw;

/* JADX INFO: renamed from: com.daaw.nu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6931nu {

    /* JADX INFO: renamed from: com.daaw.nu$a */
    public static class a extends AbstractC6652mu {
        public a(String str) {
            super(str);
        }

        @Override // com.daaw.AbstractC6652mu
        public boolean b(InterfaceC6094ku interfaceC6094ku) {
            CronField cronFieldP = interfaceC6094ku.p(EnumC8325su.DAY_OF_YEAR);
            CronField cronFieldP2 = interfaceC6094ku.p(EnumC8325su.DAY_OF_MONTH);
            CronField cronFieldP3 = interfaceC6094ku.p(EnumC8325su.DAY_OF_WEEK);
            if (cronFieldP == null || (cronFieldP.d() instanceof QuestionMark)) {
                return (cronFieldP2 == null || (cronFieldP2.d() instanceof QuestionMark)) ? (cronFieldP3 == null || (cronFieldP3.d() instanceof QuestionMark)) ? false : true : cronFieldP3 != null && (cronFieldP3.d() instanceof QuestionMark);
            }
            return true;
        }
    }

    public static AbstractC6652mu a() {
        return new a("Both, a day-of-week AND a day-of-month parameter, are not supported.");
    }
}
