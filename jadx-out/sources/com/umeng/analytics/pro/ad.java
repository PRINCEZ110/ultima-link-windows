package com.umeng.analytics.pro;

import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ad extends ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6965b;

    public ad(String str, ArrayList<ac> arrayList) {
        super(str, arrayList);
        this.f6964a = "";
        this.f6965b = "";
    }

    @Override // com.umeng.analytics.pro.ab, com.umeng.analytics.pro.aj
    public JSONObject a(String str, JSONObject jSONObject) {
        JSONObject jSONObjectA = super.a(str, jSONObject);
        if (jSONObjectA != null) {
            try {
                jSONObjectA.put(com.umeng.ccg.a.f7639v, this.f6964a);
                jSONObjectA.put(com.umeng.ccg.a.f7640w, this.f6965b);
            } catch (Throwable unused) {
            }
        }
        return jSONObjectA;
    }

    @Override // com.umeng.analytics.pro.ab, com.umeng.analytics.pro.aj
    public void b(String str, JSONObject jSONObject) {
        super.b(str, jSONObject);
        if (jSONObject.has(com.umeng.ccg.a.f7640w)) {
            d(jSONObject.optString(com.umeng.ccg.a.f7640w));
        }
        if (jSONObject.has(com.umeng.ccg.a.f7639v)) {
            c(jSONObject.optString(com.umeng.ccg.a.f7639v));
        }
    }

    public void c(String str) {
        this.f6964a = str;
    }

    public String d() {
        return this.f6964a;
    }

    public String e() {
        return this.f6965b;
    }

    public void d(String str) {
        this.f6965b = str;
    }
}
