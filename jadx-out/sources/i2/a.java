package i2;

import android.content.IntentFilter;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IntentFilter f8636a;

    public a(IntentFilter intentFilter) {
        this.f8636a = intentFilter;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (Build.VERSION.SDK_INT >= 26) {
            c.f8637a.registerReceiver(c.f8639c, this.f8636a, null, c.f8645j, 2);
        } else {
            c.f8637a.registerReceiver(c.f8639c, this.f8636a, null, c.f8645j);
        }
        if (c.f8641e.h()) {
            Log.d("CodeLocator", "CodeLocator已注册Receiver, 现在可以使用插件抓取");
        }
    }
}
