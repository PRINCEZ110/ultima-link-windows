package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.process.UMProcessDBDatasSender;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class w implements aa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7560a = "session_start_time";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f7561b = "session_end_time";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f7562c = "session_id";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f7563d = "pre_session_id";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f7564e = "a_start_time";
    public static final String f = "a_end_time";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f7565g = "fg_count";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f7566h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Context f7567i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f7568j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static long f7569k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f7570l = true;
    private static long m;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final w f7571a = new w();

        private a() {
        }
    }

    public static w a() {
        return a.f7571a;
    }

    public static void b(Context context) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f7567i);
        if (sharedPreferences != null) {
            long j2 = sharedPreferences.getLong(f7565g, 0L);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (editorEdit != null) {
                editorEdit.putLong(f7565g, j2 + 1);
                editorEdit.commit();
            }
        }
    }

    private void d(Context context) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putLong(f7565g, 0L);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    private String e(Context context) {
        if (f7567i == null && context != null) {
            f7567i = context.getApplicationContext();
        }
        String strD = aa.a().d(f7567i);
        try {
            f(context);
            q.a(f7567i).d((Object) null);
        } catch (Throwable unused) {
        }
        return strD;
    }

    private void f(Context context) {
        q.a(context).b(context);
        q.a(context).d();
    }

    public void c(Context context, Object obj) {
        try {
            if (f7567i == null && context != null) {
                f7567i = context.getApplicationContext();
            }
            long jLongValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences == null) {
                return;
            }
            if (sharedPreferences.getLong(f7564e, 0L) == 0) {
                MLog.e("onPause called before onResume");
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onEndSessionInternal: write activity end time = " + jLongValue);
            editorEdit.putLong(f, jLongValue);
            editorEdit.putLong(f7561b, jLongValue);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    private w() {
        aa.a().a(this);
    }

    public static long a(Context context) {
        try {
            return PreferenceWrapper.getDefault(context).getLong(f7565g, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public void a(Context context, long j2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f7567i);
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putLong(f7560a, j2);
        editorEdit.commit();
    }

    public void b(Context context, Object obj) {
        long jLongValue;
        try {
            if (f7567i == null) {
                f7567i = UMGlobalContext.getAppContext(context);
            }
            if (obj == null) {
                jLongValue = System.currentTimeMillis();
            } else {
                jLongValue = ((Long) obj).longValue();
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f7567i);
            if (sharedPreferences == null) {
                return;
            }
            f7569k = sharedPreferences.getLong(f, 0L);
            UMRTLog.i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime: " + f7569k);
            String string = sharedPreferences.getString(f.aF, "");
            String appVersionName = UMUtils.getAppVersionName(f7567i);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (editorEdit == null) {
                return;
            }
            if (!TextUtils.isEmpty(string) && !string.equals(appVersionName)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> requestNewInstantSessionIf: version upgrade");
                editorEdit.putLong(f7560a, jLongValue);
                editorEdit.commit();
                q.a(f7567i).a((Object) null, true);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> force generate new session: session id = " + aa.a().c(f7567i));
                f7568j = true;
                a(f7567i, jLongValue, true);
                return;
            }
            if (aa.a().e(f7567i)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> More then 30 sec from last session.");
                f7568j = true;
                editorEdit.putLong(f7560a, jLongValue);
                editorEdit.commit();
                a(f7567i, jLongValue, false);
                return;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> less then 30 sec from last session, do nothing.");
            f7568j = false;
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, Object obj) {
        SharedPreferences.Editor editorEdit;
        try {
            if (f7567i == null && context != null) {
                f7567i = context.getApplicationContext();
            }
            long jLongValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f7567i);
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
                String string = sharedPreferences.getString(f.aF, "");
                String appVersionName = UMUtils.getAppVersionName(f7567i);
                if (TextUtils.isEmpty(string)) {
                    editorEdit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                    editorEdit.putString(f.aF, appVersionName);
                    editorEdit.commit();
                } else if (!string.equals(appVersionName)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onStartSessionInternal: upgrade version: " + string + "-> " + appVersionName);
                    int i3 = sharedPreferences.getInt("versioncode", 0);
                    String string2 = sharedPreferences.getString("pre_date", "");
                    String string3 = sharedPreferences.getString("pre_version", "");
                    String string4 = sharedPreferences.getString(f.aF, "");
                    editorEdit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                    editorEdit.putString(f.aF, appVersionName);
                    editorEdit.putString("vers_date", string2);
                    editorEdit.putString("vers_pre_version", string3);
                    editorEdit.putString("cur_version", string4);
                    editorEdit.putInt("vers_code", i3);
                    editorEdit.putString("vers_name", string);
                    editorEdit.commit();
                    if (f7570l) {
                        f7570l = false;
                    }
                    if (f7568j) {
                        f7568j = false;
                        b(f7567i, jLongValue, true);
                        b(f7567i, jLongValue);
                        return;
                    }
                    return;
                }
                if (f7568j) {
                    f7568j = false;
                    if (f7570l) {
                        f7570l = false;
                    }
                    f7566h = e(context);
                    MLog.d("创建新会话: " + f7566h);
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "mSessionChanged flag has been set, Start new session: " + f7566h);
                    return;
                }
                f7566h = sharedPreferences.getString("session_id", null);
                editorEdit.putLong(f7564e, jLongValue);
                editorEdit.putLong(f, 0L);
                editorEdit.commit();
                MLog.d("延续上一个会话: " + f7566h);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "Extend current session: " + f7566h);
                if (f7570l) {
                    f7570l = false;
                    if (FieldManager.allow(com.umeng.commonsdk.utils.d.E)) {
                        Context context2 = f7567i;
                        UMWorkDispatch.sendEventEx(context2, q.a.E, CoreProtocol.getInstance(context2), null, 0L);
                    }
                }
                f(context);
                q.a(f7567i).a(false);
            }
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    public String c(Context context) {
        try {
            if (f7566h == null) {
                return PreferenceWrapper.getDefault(context).getString("session_id", null);
            }
        } catch (Throwable unused) {
        }
        return f7566h;
    }

    @Deprecated
    public String c() {
        return c(f7567i);
    }

    public boolean b(Context context, long j2, boolean z4) {
        String strA;
        long j5;
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences != null && (strA = aa.a().a(f7567i)) != null) {
                long j6 = sharedPreferences.getLong(f7564e, 0L);
                long j7 = sharedPreferences.getLong(f, 0L);
                if (j6 <= 0 || j7 != 0) {
                    return false;
                }
                try {
                    if (z4) {
                        j5 = f7569k;
                        if (j5 == 0) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime = 0, In-app upgrade, use currentTime: = " + j2);
                            j5 = j2;
                        } else {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime != 0, app upgrade, use lastActivityEndTime: = " + f7569k);
                        }
                        c(f7567i, Long.valueOf(j5));
                    } else {
                        c(f7567i, Long.valueOf(j2));
                        j5 = j2;
                    }
                    JSONObject jSONObject = new JSONObject();
                    if (z4) {
                        jSONObject.put(g.d.a.f7395g, j5);
                    } else {
                        jSONObject.put(g.d.a.f7395g, j2);
                    }
                    JSONObject jSONObjectB = com.umeng.analytics.b.a().b();
                    if (jSONObjectB != null && jSONObjectB.length() > 0) {
                        jSONObject.put("__sp", jSONObjectB);
                    }
                    JSONObject jSONObjectC = com.umeng.analytics.b.a().c();
                    if (jSONObjectC != null && jSONObjectC.length() > 0) {
                        jSONObject.put("__pp", jSONObjectC);
                    }
                    if (FieldManager.allow(com.umeng.commonsdk.utils.d.E)) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** foregroundCount = " + m);
                        jSONObject.put(g.d.a.f7396h, m);
                        m = 0L;
                    } else {
                        jSONObject.put(g.d.a.f7396h, 0L);
                    }
                    k.a(context).a(strA, jSONObject, k.a.END);
                    q.a(f7567i).e();
                } catch (Throwable unused) {
                }
                return true;
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public String a(Context context, long j2, boolean z4) {
        String strB = aa.a().b(context);
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onInstantSessionInternal: current session id = " + strB);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__e", j2);
            JSONObject jSONObjectB = com.umeng.analytics.b.a().b();
            if (jSONObjectB != null && jSONObjectB.length() > 0) {
                jSONObject.put("__sp", jSONObjectB);
            }
            JSONObject jSONObjectC = com.umeng.analytics.b.a().c();
            if (jSONObjectC != null && jSONObjectC.length() > 0) {
                jSONObject.put("__pp", jSONObjectC);
            }
            k.a(context).a(strB, jSONObject, k.a.INSTANTSESSIONBEGIN);
            q.a(context).a(jSONObject, z4);
        } catch (Throwable unused) {
        }
        return strB;
    }

    public void b(Context context, long j2) {
        if (PreferenceWrapper.getDefault(context) == null) {
            return;
        }
        try {
            q.a(f7567i).c((Object) null);
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    public String b() {
        return f7566h;
    }

    @Override // com.umeng.analytics.pro.aa.a
    public void a(String str, String str2, long j2, long j5, long j6) {
        a(f7567i, str2, j2, j5, j6);
        UMRTLog.i(UMRTLog.RTLOG_TAG, "saveSessionToDB: complete");
        if (AnalyticsConstants.SUB_PROCESS_EVENT) {
            Context context = f7567i;
            UMWorkDispatch.sendEvent(context, UMProcessDBDatasSender.UM_PROCESS_EVENT_KEY, UMProcessDBDatasSender.getInstance(context), Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.umeng.analytics.pro.aa.a
    public void a(String str, long j2, long j5, long j6) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(str, j2);
    }

    private void a(Context context, String str, long j2, long j5, long j6) {
        if (TextUtils.isEmpty(f7566h)) {
            f7566h = aa.a().a(f7567i);
        }
        if (TextUtils.isEmpty(str) || str.equals(f7566h)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(g.d.a.f7395g, j5);
            jSONObject.put(g.d.a.f7396h, j6);
            JSONObject jSONObjectB = com.umeng.analytics.b.a().b();
            if (jSONObjectB != null && jSONObjectB.length() > 0) {
                jSONObject.put("__sp", jSONObjectB);
            }
            JSONObject jSONObjectC = com.umeng.analytics.b.a().c();
            if (jSONObjectC != null && jSONObjectC.length() > 0) {
                jSONObject.put("__pp", jSONObjectC);
            }
            k.a(context).a(f7566h, jSONObject, k.a.END);
        } catch (Exception unused) {
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__e", j2);
            k.a(context).a(str, jSONObject2, k.a.BEGIN);
            if (FieldManager.allow(com.umeng.commonsdk.utils.d.E)) {
                m = j6;
                d(context);
                Context context2 = f7567i;
                UMWorkDispatch.sendEventEx(context2, q.a.E, CoreProtocol.getInstance(context2), null, 0L);
            }
        } catch (Exception unused2) {
        }
        f7566h = str;
    }

    private void a(String str, long j2) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f7567i);
        if (sharedPreferences == null) {
            return;
        }
        long j5 = sharedPreferences.getLong(f7561b, 0L);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__ii", str);
            jSONObject.put("__e", j2);
            jSONObject.put(g.d.a.f7395g, j5);
            double[] location = AnalyticsConfig.getLocation();
            if (location != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(f.C, location[0]);
                jSONObject2.put(f.D, location[1]);
                jSONObject2.put("ts", System.currentTimeMillis());
                jSONObject.put(g.d.a.f7394e, jSONObject2);
            }
            Class<?> cls = Class.forName("android.net.TrafficStats");
            Class cls2 = Integer.TYPE;
            Method method = cls.getMethod("getUidRxBytes", cls2);
            Method method2 = cls.getMethod("getUidTxBytes", cls2);
            int i3 = f7567i.getApplicationInfo().uid;
            if (i3 == -1) {
                return;
            }
            long jLongValue = ((Long) method.invoke(null, Integer.valueOf(i3))).longValue();
            long jLongValue2 = ((Long) method2.invoke(null, Integer.valueOf(i3))).longValue();
            if (jLongValue > 0 && jLongValue2 > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(f.H, jLongValue);
                jSONObject3.put(f.G, jLongValue2);
                jSONObject.put(g.d.a.f7393d, jSONObject3);
            }
            k.a(f7567i).a(str, jSONObject, k.a.NEWSESSION);
            x.a(f7567i);
            n.c(f7567i);
        } catch (Throwable unused) {
        }
    }
}
