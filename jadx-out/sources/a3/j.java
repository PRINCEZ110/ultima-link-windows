package a3;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f116a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f117b;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f116a) {
            case 0:
                this.f117b.post(runnable);
                break;
            default:
                ((p3.e) this.f117b).post(runnable);
                break;
        }
    }

    public j() {
        p3.e eVar = new p3.e(Looper.getMainLooper());
        Looper.getMainLooper();
        this.f117b = eVar;
    }
}
