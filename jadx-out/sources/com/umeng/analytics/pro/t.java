package com.umeng.analytics.pro;

import android.content.Context;
import com.tencent.bugly.crashreport.crash.BuglyBroadcastRecevier;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f7546a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f7547b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f7548c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f7549d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f7550e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final t f7551a = new t();

        private a() {
        }
    }

    public static t a() {
        return a.f7551a;
    }

    private JSONArray c() {
        JSONArray jSONArray = new JSONArray();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", aa.a().d(UMGlobalContext.getAppContext(null)));
            jSONObject.put(f.f7340p, jCurrentTimeMillis);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    public void b(JSONObject jSONObject, Context context) {
        int iA = a(context);
        if (iA == 1) {
            if (jSONObject.has(f.L)) {
                jSONObject.remove(f.L);
            }
            if (jSONObject.has(f.f7338n)) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray(f.f7338n);
                    int length = jSONArray.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                        if (jSONObject2.has(f.aA)) {
                            jSONObject2.remove(f.aA);
                        }
                        if (jSONObject2.has(f.aB)) {
                            jSONObject2.remove(f.aB);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            k.a(context).a(false, true);
            return;
        }
        if (iA == 2) {
            if (jSONObject.has(f.L)) {
                jSONObject.remove(f.L);
            }
            if (jSONObject.has(f.f7338n)) {
                jSONObject.remove(f.f7338n);
            }
            try {
                jSONObject.put(f.f7338n, c());
            } catch (Exception unused2) {
            }
            k.a(context).a(false, true);
            return;
        }
        if (iA == 3) {
            if (jSONObject.has(f.L)) {
                jSONObject.remove(f.L);
            }
            jSONObject.remove(f.f7338n);
            k.a(context).a(false, true);
        }
    }

    private t() {
        this.f7550e = BuglyBroadcastRecevier.UPLOADLIMITED;
    }

    public int a(Context context) {
        return Integer.valueOf(UMEnvelopeBuild.imprintProperty(context, "defcon", String.valueOf(0))).intValue();
    }

    private void a(JSONObject jSONObject, boolean z4) {
        if (!z4 && jSONObject.has(f.f7338n)) {
            jSONObject.remove(f.f7338n);
        }
        if (jSONObject.has(f.L)) {
            jSONObject.remove(f.L);
        }
        if (jSONObject.has(f.U)) {
            jSONObject.remove(f.U);
        }
        if (jSONObject.has("ekv")) {
            jSONObject.remove("ekv");
        }
        if (jSONObject.has(f.Z)) {
            jSONObject.remove(f.Z);
        }
        if (jSONObject.has(f.L)) {
            jSONObject.remove(f.L);
        }
        if (jSONObject.has("userlevel")) {
            jSONObject.remove("userlevel");
        }
    }

    public void a(JSONObject jSONObject, Context context) {
        int iA = a(context);
        if (iA == 1) {
            a(jSONObject, true);
            k.a(context).b(false, true);
        } else {
            if (iA == 2) {
                jSONObject.remove(f.f7338n);
                try {
                    jSONObject.put(f.f7338n, b());
                } catch (Exception unused) {
                }
                a(jSONObject, true);
                k.a(context).b(false, true);
                return;
            }
            if (iA == 3) {
                a(jSONObject, false);
                k.a(context).b(false, true);
            }
        }
    }

    private JSONArray b() {
        JSONArray jSONArray = new JSONArray();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", aa.a().a(UMGlobalContext.getAppContext(null)));
            jSONObject.put(f.f7340p, jCurrentTimeMillis);
            jSONObject.put(f.f7341q, jCurrentTimeMillis + BuglyBroadcastRecevier.UPLOADLIMITED);
            jSONObject.put("duration", BuglyBroadcastRecevier.UPLOADLIMITED);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }
}
