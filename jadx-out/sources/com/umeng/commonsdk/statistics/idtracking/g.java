package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: loaded from: classes.dex */
public class g extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7991a = "mac";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f7992b;

    public g(Context context) {
        super("mac");
        this.f7992b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        try {
            return DeviceConfig.getMac(this.f7992b);
        } catch (Exception e7) {
            if (AnalyticsConstants.UM_DEBUG) {
                e7.printStackTrace();
            }
            UMCrashManager.reportCrash(this.f7992b, e7);
            return null;
        }
    }
}
