package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.c;
import com.tencent.bugly.crashreport.crash.d;
import com.tencent.bugly.crashreport.inner.InnerAPI;
import com.tencent.bugly.proguard.m;
import com.tencent.bugly.proguard.w;

/* JADX INFO: loaded from: classes.dex */
public class CrashModule extends a {
    public static final int MODULE_ID = 1004;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f6345c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f6346d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static CrashModule f6347e = new CrashModule();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f6348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BuglyStrategy.a f6349b;

    private synchronized void a(Context context, BuglyStrategy buglyStrategy) {
        if (buglyStrategy == null) {
            return;
        }
        try {
            String libBuglySOFilePath = buglyStrategy.getLibBuglySOFilePath();
            if (!TextUtils.isEmpty(libBuglySOFilePath)) {
                com.tencent.bugly.crashreport.common.info.a.a(context).f6411k = libBuglySOFilePath;
                w.a("setted libBugly.so file path :%s", libBuglySOFilePath);
            }
            if (buglyStrategy.getCrashHandleCallback() != null) {
                this.f6349b = buglyStrategy.getCrashHandleCallback();
                w.a("setted CrashHanldeCallback", new Object[0]);
            }
            if (buglyStrategy.getAppReportDelay() > 0) {
                long appReportDelay = buglyStrategy.getAppReportDelay();
                this.f6348a = appReportDelay;
                w.a("setted delay: %d", Long.valueOf(appReportDelay));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static CrashModule getInstance() {
        CrashModule crashModule = f6347e;
        crashModule.id = MODULE_ID;
        return crashModule;
    }

    public static boolean hasInitialized() {
        return f6346d;
    }

    @Override // com.tencent.bugly.a
    public String[] getTables() {
        return new String[]{"t_cr"};
    }

    @Override // com.tencent.bugly.a
    public void init(Context context, boolean z4, BuglyStrategy buglyStrategy) {
        if (context == null || f6346d) {
            return;
        }
        m mVarA = m.a();
        int i3 = f6345c + 1;
        f6345c = i3;
        mVarA.a(MODULE_ID, i3);
        f6346d = true;
        CrashReport.setContext(context);
        a(context, buglyStrategy);
        c.a(MODULE_ID, context, z4, this.f6349b, null, null);
        c cVarA = c.a();
        cVarA.e();
        if (buglyStrategy == null || buglyStrategy.isEnableNativeCrashMonitor()) {
            cVarA.g();
        } else {
            w.a("[crash] Closed native crash monitor!", new Object[0]);
            cVarA.f();
        }
        if (buglyStrategy == null || buglyStrategy.isEnableANRCrashMonitor()) {
            cVarA.h();
        } else {
            w.a("[crash] Closed ANR monitor!", new Object[0]);
            cVarA.i();
        }
        if (buglyStrategy == null || !buglyStrategy.isEnableBlockCrashMonitor()) {
            cVarA.j();
        } else {
            cVarA.a(buglyStrategy.getBlockThresholdTime());
        }
        InnerAPI.context = context;
        d.a(context);
        c.a().b(this.f6348a);
        m mVarA2 = m.a();
        int i6 = f6345c - 1;
        f6345c = i6;
        mVarA2.a(MODULE_ID, i6);
    }

    @Override // com.tencent.bugly.a
    public void onServerStrategyChanged(StrategyBean strategyBean) {
        if (strategyBean == null) {
            return;
        }
        c cVarA = c.a();
        if (cVarA != null) {
            cVarA.a(strategyBean);
        }
        d.a(strategyBean);
    }
}
