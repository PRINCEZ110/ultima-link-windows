package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7027a = "cl_count";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f7028b = "interval_";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f7029c = "config_ts";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f7030d = "iucc_s1";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f7031e = "iucc_s2";
    public static final String f = "sdk_type_ver";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f7032g = "should_fetch";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f7033h = "last_type_index";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f7034i = "ccg_sp_config_file";

    private au() {
    }

    public static SharedPreferences a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(f7034i, 0);
        } catch (Throwable unused) {
            return null;
        }
    }
}
