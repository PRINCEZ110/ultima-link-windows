package a0;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JobWorkItem f26a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f27b;

    public q(r rVar, JobWorkItem jobWorkItem) {
        this.f27b = rVar;
        this.f26a = jobWorkItem;
    }

    @Override // a0.p
    public final void a() {
        synchronized (this.f27b.f29b) {
            try {
                JobParameters jobParameters = this.f27b.f30c;
                if (jobParameters != null) {
                    jobParameters.completeWork(this.f26a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a0.p
    public final Intent getIntent() {
        return this.f26a.getIntent();
    }
}
