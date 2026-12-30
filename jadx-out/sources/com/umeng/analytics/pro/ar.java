package com.umeng.analytics.pro;

import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ar implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7013a = "https://ucc.umeng.com/v2/inn/fetch";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f7016d;

    public ar(String str, JSONObject jSONObject, String str2) {
        this.f7014b = str;
        this.f7015c = jSONObject.toString();
        this.f7016d = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = null;
        try {
            byte[] bArrA = ap.a(this.f7014b, this.f7015c);
            if (bArrA != null) {
                JSONObject jSONObject2 = new JSONObject(new String(bArrA));
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("sourceIucc", this.f7016d);
                    jSONObject3.put("config", jSONObject2);
                } catch (Throwable unused) {
                }
                jSONObject = jSONObject3;
            }
        } catch (Throwable unused2) {
        }
        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f7652c, com.umeng.ccg.d.a(), jSONObject);
    }
}
