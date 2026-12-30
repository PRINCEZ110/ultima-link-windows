package com.umeng.commonsdk.vchannel;

import a3.n;
import android.content.Context;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8163b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8162a = "_$unknown";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f8164c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f8165d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f8166e = a.f8161j;
    private Map<String, Object> f = null;

    public b(Context context) {
        this.f8163b = UMGlobalContext.getInstance(context).getProcessName(context);
    }

    public String a() {
        return this.f8162a;
    }

    public long b() {
        return this.f8164c;
    }

    public Map<String, Object> c() {
        return this.f;
    }

    public JSONObject d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", this.f8162a);
            jSONObject.put("pn", this.f8163b);
            jSONObject.put("ds", this.f8165d);
            jSONObject.put("ts", this.f8164c);
            Map<String, Object> map = this.f;
            if (map != null && map.size() > 0) {
                for (String str : this.f.keySet()) {
                    jSONObject.put(str, this.f.get(str));
                }
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(this.f8166e, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ekv", jSONArray2);
            return jSONObject3;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append("id:" + this.f8162a + ",");
        sb.append("pn:" + this.f8163b + ",");
        sb.append("ts:" + this.f8164c + ",");
        Map<String, Object> map = this.f;
        if (map != null && map.size() > 0) {
            for (String str : this.f.keySet()) {
                Object obj = this.f.get(str);
                sb.append(obj == null ? n.y(str, ": null,") : str + ": " + obj.toString() + ",");
            }
        }
        sb.append("ds:" + this.f8165d + "]");
        return sb.toString();
    }

    public void a(String str) {
        this.f8162a = str;
    }

    public void a(long j2) {
        this.f8164c = j2;
    }

    public void a(Map<String, Object> map) {
        this.f = map;
    }
}
