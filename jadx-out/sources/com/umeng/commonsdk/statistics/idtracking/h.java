package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.ay;
import com.umeng.commonsdk.config.FieldManager;

/* JADX INFO: loaded from: classes.dex */
public class h extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7993a = ay.b().b(ay.f7049l);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f7994b = "key_umeng_sp_oaid";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f7995c = "key_umeng_sp_oaid_required_time";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f7996d = "oaid";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f7997e;

    public h(Context context) {
        super(f7996d);
        this.f7997e = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        if (!FieldManager.allow(com.umeng.commonsdk.utils.d.G)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = this.f7997e.getSharedPreferences(f7993a, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString(f7994b, "");
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
