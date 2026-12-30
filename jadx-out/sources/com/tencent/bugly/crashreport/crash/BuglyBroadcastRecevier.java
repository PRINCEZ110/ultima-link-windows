package com.tencent.bugly.crashreport.crash;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.tencent.bugly.proguard.t;
import com.tencent.bugly.proguard.v;
import com.tencent.bugly.proguard.w;

/* JADX INFO: loaded from: classes.dex */
public class BuglyBroadcastRecevier extends BroadcastReceiver {
    public static String ACTION_PROCESS_CRASHED = "com.tencent.feedback.A02";
    public static String ACTION_PROCESS_LAUNCHED = "com.tencent.feedback.A01";
    public static final long UPLOADLIMITED = 60000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static BuglyBroadcastRecevier f6458d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IntentFilter f6459a = new IntentFilter();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f6460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6461c;

    private synchronized boolean a(Context context, Intent intent) {
        if (context != null && intent != null) {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                String strE = com.tencent.bugly.crashreport.common.info.b.e(this.f6460b);
                w.c("is Connect BC " + strE, new Object[0]);
                w.a("network %s changed to %s", this.f6461c, strE);
                if (strE == null) {
                    this.f6461c = null;
                    return true;
                }
                String str = this.f6461c;
                this.f6461c = strE;
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.tencent.bugly.crashreport.common.strategy.a aVarA = com.tencent.bugly.crashreport.common.strategy.a.a();
                t tVarA = t.a();
                com.tencent.bugly.crashreport.common.info.a aVarA2 = com.tencent.bugly.crashreport.common.info.a.a(context);
                if (aVarA != null && tVarA != null && aVarA2 != null) {
                    if (!strE.equals(str)) {
                        if (jCurrentTimeMillis - tVarA.a(c.f6523a) > UPLOADLIMITED) {
                            w.a("try to upload crash on network changed.", new Object[0]);
                            c.a().b(0L);
                        }
                        if (jCurrentTimeMillis - tVarA.a(1001) > UPLOADLIMITED) {
                            w.a("try to upload userinfo on network changed.", new Object[0]);
                            v.a().b(new Runnable(this) { // from class: com.tencent.bugly.crashreport.crash.BuglyBroadcastRecevier.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.tencent.bugly.crashreport.biz.b.f6385a.b();
                                }
                            });
                        }
                    }
                    return true;
                }
                w.d("not inited BC not work", new Object[0]);
                return true;
            }
        }
        return false;
    }

    public static synchronized BuglyBroadcastRecevier getInstance() {
        try {
            if (f6458d == null) {
                f6458d = new BuglyBroadcastRecevier();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6458d;
    }

    public synchronized void addFilter(String str) {
        try {
            if (!this.f6459a.hasAction(str)) {
                this.f6459a.addAction(str);
            }
            w.c("add action %s", str);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        Context context = this.f6460b;
        if (context != null) {
            context.unregisterReceiver(this);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            a(context, intent);
        } catch (Throwable th) {
            if (w.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    public synchronized void regist(Context context, b bVar) {
        try {
            w.a("regis BC", new Object[0]);
            this.f6460b = context;
            context.registerReceiver(this, this.f6459a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public synchronized void unregist(Context context) {
        try {
            w.a("unregis BC", new Object[0]);
            context.unregisterReceiver(this);
            this.f6460b = context;
        } catch (Throwable th) {
            if (w.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }
}
