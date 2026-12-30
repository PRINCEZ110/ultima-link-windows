package a;

import android.util.Log;
import com.tencent.bugly.crashreport.crash.BuglyBroadcastRecevier;
import i2.c;
import java.util.List;
import okhttp3.u;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f0a;

    public /* synthetic */ a(int i3) {
        this.f0a = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f0a) {
            case 0:
                try {
                    Thread.sleep(BuglyBroadcastRecevier.UPLOADLIMITED);
                    return;
                } catch (InterruptedException e7) {
                    throw new RuntimeException(e7);
                }
            default:
                try {
                    List list = u.f9568x;
                    m2.a.s(c.f8637a);
                    return;
                } catch (Throwable th) {
                    Log.d("CodeLocator", "Error " + th);
                    return;
                }
        }
    }
}
