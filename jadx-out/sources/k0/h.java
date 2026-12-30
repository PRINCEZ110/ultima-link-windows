package k0;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class h extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8879a;

    public h(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f8879a = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f8879a);
        super.run();
    }
}
