package com.daaw;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes.dex */
public class Y30 implements InterfaceC1689Ni1 {
    public final Context a;
    public final XH b;
    public final AbstractC9018vN0 c;

    public Y30(Context context, XH xh, AbstractC9018vN0 abstractC9018vN0) {
        this.a = context;
        this.b = xh;
        this.c = abstractC9018vN0;
    }

    @Override // com.daaw.InterfaceC1689Ni1
    public void a(TransportContext transportContext, int i) {
        b(transportContext, i, false);
    }

    @Override // com.daaw.InterfaceC1689Ni1
    public void b(TransportContext transportContext, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.a.getSystemService("jobscheduler");
        int iC = c(transportContext);
        if (!z && d(jobScheduler, iC, i)) {
            AbstractC2732Xd0.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", transportContext);
            return;
        }
        long jI0 = this.b.I0(transportContext);
        JobInfo.Builder builderC = this.c.c(new JobInfo.Builder(iC, componentName), transportContext.d(), jI0, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", transportContext.b());
        persistableBundle.putInt("priority", AbstractC9748xz0.a(transportContext.d()));
        if (transportContext.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(transportContext.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        AbstractC2732Xd0.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", transportContext, Integer.valueOf(iC), Long.valueOf(this.c.g(transportContext.d(), jI0, i)), Long.valueOf(jI0), Integer.valueOf(i));
        jobScheduler.schedule(builderC.build());
    }

    public int c(TransportContext transportContext) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(transportContext.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(AbstractC9748xz0.a(transportContext.d())).array());
        if (transportContext.c() != null) {
            adler32.update(transportContext.c());
        }
        return (int) adler32.getValue();
    }

    public final boolean d(JobScheduler jobScheduler, int i, int i2) {
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i3 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == i) {
                if (i3 >= i2) {
                    return true;
                }
            }
        }
        return false;
    }
}
