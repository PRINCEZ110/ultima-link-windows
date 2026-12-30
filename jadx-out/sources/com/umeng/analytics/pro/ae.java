package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ae extends ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<Pair<String, Integer>> f6969d;

    public ae(String str, ArrayList<ac> arrayList) {
        super(str, arrayList);
    }

    public void a(int i3) {
        this.f6966a = i3;
    }

    public void b(int i3) {
        this.f6967b = i3;
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(new String(ax.a(Base64.decode(str, 0), UMUtils.genSin())));
            int length = jSONArray.length();
            if (length > 0) {
                this.f6969d = new ArrayList<>();
            }
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                String strOptString = jSONObject.has(f.f7349y) ? jSONObject.optString(f.f7349y) : "";
                int iValueOf = jSONObject.has(com.umeng.ccg.a.B) ? Integer.valueOf(jSONObject.optInt(com.umeng.ccg.a.B)) : 1;
                if (!TextUtils.isEmpty(strOptString)) {
                    this.f6969d.add(new Pair<>(strOptString, iValueOf));
                }
            }
            this.f6968c = this.f6969d.size();
        } catch (Throwable unused) {
        }
    }

    public int d() {
        return this.f6968c;
    }

    public int e() {
        return this.f6966a;
    }

    public int f() {
        return this.f6967b;
    }

    public ArrayList<Pair<String, Integer>> g() {
        return this.f6969d;
    }

    @Override // com.umeng.analytics.pro.ab
    public String a() {
        return super.a();
    }

    @Override // com.umeng.analytics.pro.ab
    public String b() {
        return super.b();
    }

    @Override // com.umeng.analytics.pro.ab
    public void a(String str) {
        super.a(str);
    }

    @Override // com.umeng.analytics.pro.ab
    public void b(String str) {
        super.b(str);
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                int i3 = this.f6966a;
                int i6 = 0;
                if (i3 != 0) {
                    if (i3 == 1) {
                        int randNumber = DeviceConfig.getRandNumber(0, this.f6968c - 1);
                        String str = (String) this.f6969d.get(randNumber).first;
                        int iIntValue = ((Integer) this.f6969d.get(randNumber).second).intValue();
                        jSONObject.put(com.umeng.ccg.a.A, str);
                        jSONObject.put(com.umeng.ccg.a.B, iIntValue);
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "selPoclicy: 1, currIndex: " + randNumber);
                        return;
                    }
                    return;
                }
                SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
                if (sharedPreferencesA != null) {
                    int i7 = sharedPreferencesA.getInt(au.f7033h, 0);
                    if (i7 < this.f6968c) {
                        String str2 = (String) this.f6969d.get(i7).first;
                        int iIntValue2 = ((Integer) this.f6969d.get(i7).second).intValue();
                        jSONObject.put(com.umeng.ccg.a.A, str2);
                        jSONObject.put(com.umeng.ccg.a.B, iIntValue2);
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "selPoclicy: 0, currIndex: " + i7);
                        if (i7 < this.f6968c - 1) {
                            i6 = i7 + 1;
                        }
                    } else {
                        String str3 = (String) this.f6969d.get(0).first;
                        int iIntValue3 = ((Integer) this.f6969d.get(0).second).intValue();
                        jSONObject.put(com.umeng.ccg.a.A, str3);
                        jSONObject.put(com.umeng.ccg.a.B, iIntValue3);
                    }
                    sharedPreferencesA.edit().putInt(au.f7033h, i6).commit();
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.umeng.analytics.pro.ab, com.umeng.analytics.pro.aj
    public void b(String str, JSONObject jSONObject) {
        super.b(str, jSONObject);
        if (jSONObject.has(com.umeng.ccg.a.f7642y)) {
            a(jSONObject.optInt(com.umeng.ccg.a.f7642y));
        }
        if (jSONObject.has(com.umeng.ccg.a.f7643z)) {
            b(jSONObject.optInt(com.umeng.ccg.a.f7643z));
        }
        if (jSONObject.has(com.umeng.ccg.a.f7641x)) {
            c(jSONObject.optString(com.umeng.ccg.a.f7641x));
        }
    }

    @Override // com.umeng.analytics.pro.ab
    public String c() {
        return super.c();
    }

    @Override // com.umeng.analytics.pro.ab, com.umeng.analytics.pro.aj
    public JSONObject a(String str, JSONObject jSONObject) {
        JSONObject jSONObjectA = super.a(str, jSONObject);
        if (this.f6968c == 0) {
            return null;
        }
        if (jSONObject != null) {
            try {
                jSONObjectA.put(com.umeng.ccg.a.f7643z, this.f6967b);
                jSONObjectA.put(com.umeng.ccg.a.f7642y, this.f6966a);
                int iOptInt = jSONObject.optInt(com.umeng.ccg.a.f7628j);
                if (this.f6967b == 0 && iOptInt == 202) {
                    a(jSONObjectA);
                }
                if (this.f6967b == 1 && iOptInt == 304) {
                    a(jSONObjectA);
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObjectA;
    }
}
