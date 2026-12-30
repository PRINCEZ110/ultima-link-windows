package a0;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.os.IBinder;
import androidx.core.app.JobIntentService;

/* JADX INFO: loaded from: classes.dex */
public final class r extends JobServiceEngine {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JobIntentService f28a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f29b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JobParameters f30c;

    public r(JobIntentService jobIntentService) {
        super(jobIntentService);
        this.f29b = new Object();
        this.f28a = jobIntentService;
    }

    public final IBinder a() {
        return getBinder();
    }

    public final q b() {
        synchronized (this.f29b) {
            try {
                JobParameters jobParameters = this.f30c;
                if (jobParameters == null) {
                    return null;
                }
                JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                if (jobWorkItemDequeueWork == null) {
                    return null;
                }
                jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.f28a.getClassLoader());
                return new q(this, jobWorkItemDequeueWork);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        this.f30c = jobParameters;
        this.f28a.a(false);
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        m mVar = this.f28a.f1443c;
        if (mVar != null) {
            mVar.cancel(false);
        }
        synchronized (this.f29b) {
            this.f30c = null;
        }
        return true;
    }
}
