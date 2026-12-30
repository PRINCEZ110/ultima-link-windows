package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.ay;
import com.umeng.commonsdk.config.FieldManager;

/* JADX INFO: loaded from: classes.dex */
public class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7972a = ay.b().b(ay.f7049l);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f7973b = "key_umeng_sp_honor_oaid";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f7974c = "honor_oaid";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f7975d;

    public c(Context context) {
        super(f7974c);
        this.f7975d = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        if (!FieldManager.allow(com.umeng.commonsdk.utils.d.G)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = this.f7975d.getSharedPreferences(f7972a, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString(f7973b, "");
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
