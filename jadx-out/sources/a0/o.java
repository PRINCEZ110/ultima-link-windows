package a0;

import android.content.Intent;
import androidx.core.app.JobIntentService;

/* JADX INFO: loaded from: classes.dex */
public final class o implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f23a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JobIntentService f25c;

    public o(JobIntentService jobIntentService, Intent intent, int i3) {
        this.f25c = jobIntentService;
        this.f23a = intent;
        this.f24b = i3;
    }

    @Override // a0.p
    public final void a() {
        this.f25c.stopSelf(this.f24b);
    }

    @Override // a0.p
    public final Intent getIntent() {
        return this.f23a;
    }
}
