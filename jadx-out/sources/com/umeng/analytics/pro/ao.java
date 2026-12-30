package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static JSONObject f7007a;

    public static JSONObject a(Context context, JSONArray jSONArray, String str) {
        JSONObject jSONObject = f7007a;
        if (jSONObject != null && jSONObject.length() > 0) {
            return f7007a;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(bc.f7094x, AnalyticsConstants.SDK_TYPE);
            jSONObject2.put("dm", Build.MODEL);
            jSONObject2.put("av", DeviceConfig.getAppVersionName(context));
            jSONObject2.put(bc.f7078g, UMUtils.getUMId(context));
            jSONObject2.put("ov", Build.VERSION.RELEASE);
            jSONObject2.put("chn", UMUtils.getChannel(context));
            jSONObject2.put(bc.al, UMUtils.getZid(context));
            jSONObject2.put("sv", "9.7.4.1+000");
            jSONObject2.put("ak", UMUtils.getAppkey(context));
            String idfa = DeviceConfig.getIdfa(context);
            if (!TextUtils.isEmpty(idfa)) {
                jSONObject2.put("tk_idfa", idfa);
            }
            jSONObject2.put("db", Build.BRAND);
            jSONObject2.put("tk_aid", DeviceConfig.getAndroidId(context));
            String oaid = DeviceConfig.getOaid(context);
            if (!TextUtils.isEmpty(oaid)) {
                jSONObject2.put("tk_oaid", oaid);
            }
            String imeiNew = DeviceConfig.getImeiNew(context);
            if (!TextUtils.isEmpty(imeiNew)) {
                jSONObject2.put("tk_imei", imeiNew);
            }
            jSONObject2.put("boa", Build.BOARD);
            jSONObject2.put("mant", Build.TIME);
            String[] localeInfo = DeviceConfig.getLocaleInfo(context);
            jSONObject2.put("ct", localeInfo[0]);
            jSONObject2.put("lang", localeInfo[1]);
            jSONObject2.put("tz", DeviceConfig.getTimeZone(context));
            jSONObject2.put("pkg", DeviceConfig.getPackageName(context));
            jSONObject2.put("disn", DeviceConfig.getAppName(context));
            String[] networkAccessMode = DeviceConfig.getNetworkAccessMode(context);
            if ("Wi-Fi".equals(networkAccessMode[0])) {
                jSONObject2.put("ac", "wifi");
            } else if ("2G/3G".equals(networkAccessMode[0])) {
                jSONObject2.put("ac", "2G/3G");
            } else {
                jSONObject2.put("ac", "unknown");
            }
            if (!"".equals(networkAccessMode[1])) {
                jSONObject2.put("ast", networkAccessMode[1]);
            }
            jSONObject2.put("nt", DeviceConfig.getNetworkType(context));
            String deviceToken = UMUtils.getDeviceToken(context);
            if (!TextUtils.isEmpty(deviceToken)) {
                jSONObject2.put(bc.f7073a, deviceToken);
            }
            int[] resolutionArray = DeviceConfig.getResolutionArray(context);
            if (resolutionArray != null) {
                jSONObject2.put("rl", resolutionArray[1] + "*" + resolutionArray[0]);
            }
            jSONObject2.put("car", DeviceConfig.getNetworkOperatorName(context));
            jSONObject2.put(bc.f7074b, "9.7.4.1+000");
            if (DeviceConfig.isHarmony(context)) {
                jSONObject2.put("oos", "harmony");
            } else {
                jSONObject2.put("oos", AnalyticsConstants.SDK_TYPE);
            }
            jSONObject2.put(com.umeng.ccg.a.f7635r, str);
            jSONObject2.put(com.umeng.ccg.a.f7638u, jSONArray);
            f7007a = jSONObject2;
        } catch (Throwable unused) {
        }
        return f7007a;
    }

    public static JSONObject a(Context context, JSONObject jSONObject) {
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("ekv", jSONArray);
                return jSONObject2;
            } catch (Throwable unused) {
                return jSONObject2;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("header", jSONObject);
            jSONObject3.put("analytics", jSONObject2);
        } catch (Throwable unused) {
        }
        return jSONObject3;
    }

    public static JSONObject a(Context context, String str) {
        JSONObject jSONObject = null;
        try {
            an anVar = new an();
            String uMId = UMUtils.getUMId(context);
            if (!TextUtils.isEmpty(uMId)) {
                anVar.a(uMId);
                String appkey = UMUtils.getAppkey(context);
                if (!TextUtils.isEmpty(appkey)) {
                    anVar.b(appkey);
                    anVar.c(UMUtils.getAppVersionName(context));
                    anVar.d("9.7.4.1+000");
                    anVar.e(UMUtils.getChannel(context));
                    anVar.f(Build.VERSION.SDK_INT + "");
                    anVar.g(Build.BRAND);
                    anVar.h(Build.MODEL);
                    String[] localeInfo = DeviceConfig.getLocaleInfo(context);
                    anVar.i(localeInfo[1]);
                    anVar.j(localeInfo[0]);
                    int[] resolutionArray = DeviceConfig.getResolutionArray(context);
                    anVar.b(Integer.valueOf(resolutionArray[1]));
                    anVar.a(Integer.valueOf(resolutionArray[0]));
                    anVar.k(as.a(context, "install_datetime", ""));
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put(an.f6983a, anVar.a());
                            jSONObject2.put(an.f6985c, anVar.c());
                            jSONObject2.put(an.f6984b, anVar.b());
                            jSONObject2.put(an.f6986d, anVar.d());
                            jSONObject2.put(an.f6987e, anVar.e());
                            jSONObject2.put(an.f, anVar.f());
                            jSONObject2.put(an.f6988g, anVar.g());
                            jSONObject2.put(an.f6989h, anVar.h());
                            jSONObject2.put(an.f6992k, anVar.k());
                            jSONObject2.put(an.f6991j, anVar.j());
                            jSONObject2.put(an.f6993l, anVar.l());
                            jSONObject2.put(an.f6990i, anVar.i());
                            jSONObject2.put(an.m, anVar.m());
                            jSONObject2.put(bc.al, UMUtils.getZid(context));
                            jSONObject2.put("platform", "android");
                            jSONObject2.put("optional", new JSONObject(as.a()));
                            String[] strArrSplit = str.split("@");
                            if (strArrSplit.length == 4) {
                                try {
                                    long j2 = Long.parseLong(strArrSplit[0]);
                                    String str2 = strArrSplit[1];
                                    jSONObject2.put("s1", j2);
                                    jSONObject2.put("s2", str2);
                                } catch (Throwable unused) {
                                }
                            }
                            try {
                                String str3 = Build.BRAND;
                                String strA = at.a(str3);
                                String strB = at.b(str3);
                                if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strB)) {
                                    jSONObject2.put(an.f6994n, strA);
                                    jSONObject2.put(an.f6995o, strB);
                                } else {
                                    jSONObject2.put(an.f6994n, AnalyticsConstants.SDK_TYPE);
                                    jSONObject2.put(an.f6995o, Build.VERSION.RELEASE);
                                }
                            } catch (Throwable unused2) {
                            }
                            return jSONObject2;
                        } catch (JSONException e7) {
                            e = e7;
                            jSONObject = jSONObject2;
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "[getCloudConfigParam] error " + e.getMessage());
                            return jSONObject;
                        } catch (Throwable th) {
                            th = th;
                            jSONObject = jSONObject2;
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "[getCloudConfigParam] error " + th.getMessage());
                            return jSONObject;
                        }
                    } catch (JSONException e8) {
                        e = e8;
                    }
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static JSONObject a(Context context, int i3, JSONArray jSONArray, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                String zid = UMUtils.getZid(context);
                if (!TextUtils.isEmpty(zid)) {
                    jSONObject.put("atoken", zid);
                    String deviceToken = UMUtils.getDeviceToken(context);
                    if (!TextUtils.isEmpty(deviceToken)) {
                        jSONObject.put("device_token", deviceToken);
                    }
                    jSONObject.put("model", Build.MODEL);
                    jSONObject.put(bc.f7094x, "android");
                    jSONObject.put(bc.f7095y, Build.VERSION.RELEASE);
                    jSONObject.put(com.umeng.ccg.a.f7635r, str);
                    jSONObject.put(com.umeng.ccg.a.f7638u, jSONArray);
                    jSONObject.put("e", i3);
                }
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }
}
