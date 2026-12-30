package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class bl implements bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7178a = "cache_domain";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile String f7179b = "";

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final bl f7180a = new bl();

        private a() {
        }
    }

    public static bl b() {
        return a.f7180a;
    }

    private void d() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(UMGlobalContext.getAppContext());
        if (sharedPreferences != null) {
            f7179b = sharedPreferences.getString(f7178a, "");
        }
    }

    private void e() {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(UMGlobalContext.getAppContext());
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(f7178a, f7179b).commit();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.analytics.pro.bk
    public void a() {
    }

    public String c() {
        return f7179b;
    }

    private bl() {
        d();
    }

    @Override // com.umeng.analytics.pro.bk
    public void a(Throwable th) {
    }

    @Override // com.umeng.analytics.pro.bk
    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("Status") && jSONObject.getInt("Status") == 0 && jSONObject.has("Answer")) {
                String strOptString = jSONObject.optString("Answer");
                String strOptString2 = "";
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                if (jSONObject.has("ip")) {
                    strOptString2 = jSONObject.optString("ip");
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> domain下发结果：" + strOptString);
                if (!TextUtils.isEmpty(strOptString2)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 对应domain下发请求ip：" + strOptString2);
                }
                f7179b = strOptString;
                e();
            }
        } catch (Throwable unused) {
        }
    }
}
