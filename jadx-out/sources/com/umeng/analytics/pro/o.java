package com.umeng.analytics.pro;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public class o implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static o f7479a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7480b = BluetoothConstant.DEFAULT_SEND_CMD_TIMEOUT;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7481c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7482d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f7483e = new Handler(Looper.getMainLooper());
    private ArrayList<p> f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f7484g = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!o.this.f7481c || !o.this.f7482d) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> still foreground.");
                return;
            }
            o.this.f7481c = false;
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> went background.");
            for (int i3 = 0; i3 < o.this.f.size(); i3++) {
                ((p) o.this.f.get(i3)).n();
            }
        }
    }

    private o() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f7482d = true;
        a aVar = this.f7484g;
        if (aVar != null) {
            this.f7483e.removeCallbacks(aVar);
            this.f7483e.postDelayed(this.f7484g, 3000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f7482d = false;
        this.f7481c = true;
        a aVar = this.f7484g;
        if (aVar != null) {
            this.f7483e.removeCallbacks(aVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public synchronized void b(p pVar) {
        if (pVar != null) {
            for (int i3 = 0; i3 < this.f.size(); i3++) {
                try {
                    if (this.f.get(i3) == pVar) {
                        this.f.remove(i3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(f7479a);
        }
    }

    public static o a() {
        return f7479a;
    }

    public synchronized void a(p pVar) {
        if (pVar != null) {
            this.f.add(pVar);
        }
    }
}
