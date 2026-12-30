package com.umeng.analytics.pro;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class aq implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7009a = "https://aspect-upush.umeng.com/occa/v1/event/report";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f7010b = "https://cnlogs.umeng.com/ext_event";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f7012d;

    public aq(String str, JSONObject jSONObject) {
        this.f7011c = str;
        this.f7012d = jSONObject.toString();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (TextUtils.isEmpty(this.f7012d)) {
                return;
            }
            ap.b(this.f7011c, this.f7012d.getBytes());
        } catch (Throwable unused) {
        }
    }
}
