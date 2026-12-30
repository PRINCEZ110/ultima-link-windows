package a0;

import android.os.AsyncTask;
import androidx.core.app.JobIntentService;

/* JADX INFO: loaded from: classes.dex */
public final class m extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JobIntentService f19a;

    public m(JobIntentService jobIntentService) {
        this.f19a = jobIntentService;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        p pVarB;
        while (true) {
            JobIntentService jobIntentService = this.f19a;
            r rVar = jobIntentService.f1441a;
            if (rVar != null) {
                pVarB = rVar.b();
            } else {
                synchronized (jobIntentService.f1445e) {
                    try {
                        pVarB = jobIntentService.f1445e.size() > 0 ? (p) jobIntentService.f1445e.remove(0) : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (pVarB == null) {
                return null;
            }
            JobIntentService jobIntentService2 = this.f19a;
            pVarB.getIntent();
            jobIntentService2.b();
            pVarB.a();
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        this.f19a.c();
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        this.f19a.c();
    }
}
