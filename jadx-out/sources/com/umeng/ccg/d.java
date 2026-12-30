package com.umeng.ccg;

import a3.n;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.ab;
import com.umeng.analytics.pro.ac;
import com.umeng.analytics.pro.ad;
import com.umeng.analytics.pro.ae;
import com.umeng.analytics.pro.af;
import com.umeng.analytics.pro.ag;
import com.umeng.analytics.pro.ah;
import com.umeng.analytics.pro.ai;
import com.umeng.analytics.pro.ak;
import com.umeng.analytics.pro.am;
import com.umeng.analytics.pro.ao;
import com.umeng.analytics.pro.aq;
import com.umeng.analytics.pro.ar;
import com.umeng.analytics.pro.as;
import com.umeng.analytics.pro.au;
import com.umeng.analytics.pro.av;
import com.umeng.analytics.pro.aw;
import com.umeng.analytics.pro.ax;
import com.umeng.analytics.pro.ay;
import com.umeng.analytics.pro.bc;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d implements com.umeng.ccg.c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7670a = "iucc";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7671b = ay.b().b(ay.C);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static JSONObject f7672c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f7673d = {com.umeng.ccg.a.f, com.umeng.ccg.a.f7625g, com.umeng.ccg.a.f7626h};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f7674e = {com.umeng.ccg.a.f, com.umeng.ccg.a.f7625g, com.umeng.ccg.a.f7626h, com.umeng.ccg.a.f7627i};
    private static ArrayList<ac> f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ArrayList<ac> f7675g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static ArrayList<ac> f7676h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static ArrayList<ac> f7677i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static ab f7678j = null;
    private static e m = new e();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile String f7679k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map<String, b> f7680l = new HashMap();

    public static class a extends BroadcastReceiver {
        public long a(ArrayList<ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return 0L;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ac acVar = arrayList.get(i3);
                if (acVar instanceof af) {
                    return ((af) acVar).c();
                }
            }
            return 0L;
        }

        public boolean b(ArrayList<ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return false;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (arrayList.get(i3).b()) {
                    return false;
                }
            }
            return true;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                String action = intent.getAction();
                if (!TextUtils.isEmpty(action) && action.equals("android.intent.action.SCREEN_ON") && d.f7678j != null && (d.f7678j instanceof ae)) {
                    if (!b(d.f7677i)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "don't send INVOKE_APPACT_WHEN_SCREEN_ON msg.");
                    } else {
                        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f7665r, d.a(), null, a(d.f7677i) * 1000);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private JSONArray f7686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f7687c;

        public b(JSONArray jSONArray, String str) {
            this.f7686b = jSONArray;
            this.f7687c = str;
        }

        public JSONArray a() {
            return this.f7686b;
        }

        public String b() {
            return this.f7687c;
        }
    }

    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f7688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7690c;

        public c(String str, int i3, int i6) {
            this.f7688a = str;
            this.f7689b = i3;
            this.f7690c = i6;
        }
    }

    /* JADX INFO: renamed from: com.umeng.ccg.d$d, reason: collision with other inner class name */
    public static class C0008d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f7692a = new d();

        private C0008d() {
        }
    }

    public static class e extends BroadcastReceiver {
        public long a(ArrayList<ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return 0L;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ac acVar = arrayList.get(i3);
                if (acVar instanceof af) {
                    return ((af) acVar).c();
                }
            }
            return 0L;
        }

        public boolean b(ArrayList<ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return false;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (arrayList.get(i3).b()) {
                    return false;
                }
            }
            return true;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (action.equals("android.intent.action.SCREEN_ON")) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_SCREEN_ON");
                    if (b(d.f)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "report screen_on event.");
                        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f7662o, d.a(), null, a(d.f) * 1000);
                    } else {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "don't report screen_on event.");
                    }
                }
                if (action.equals("android.intent.action.SCREEN_OFF")) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_SCREEN_OFF");
                    if (b(d.f7675g)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "report screen_off event.");
                        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f7663p, d.a(), null, a(d.f7675g) * 1000);
                    } else {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "don't report screen_off event.");
                    }
                }
                if (action.equals("android.intent.action.USER_PRESENT")) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_USER_PRESENT");
                    if (!b(d.f7676h)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "don't report screen_unlock event.");
                        return;
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "report screen_unlock event.");
                    com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f7664q, d.a(), null, a(d.f7676h) * 1000);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(Context context, String str, BroadcastReceiver broadcastReceiver) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(str);
        context.registerReceiver(broadcastReceiver, intentFilter);
    }

    private boolean g() {
        SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
        if (sharedPreferencesA != null) {
            String string = sharedPreferencesA.getString(au.f, "");
            if (TextUtils.isEmpty(string)) {
                h();
                return false;
            }
            try {
                if (!as.a().keySet().equals(as.a(new JSONObject(string)).keySet())) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private void h() {
        try {
            SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
            if (sharedPreferencesA != null) {
                sharedPreferencesA.edit().putString(au.f, new JSONObject(as.a()).toString()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    private boolean i() {
        try {
            SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
            return (sharedPreferencesA == null || TextUtils.isEmpty(sharedPreferencesA.getString(au.f7032g, ""))) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private JSONObject j() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ax.b(UMUtils.genUmc(), byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ax.a(byteArray, UMUtils.genSin());
            String str = new String(byteArray);
            byteArrayOutputStream.reset();
            return new JSONObject(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private long b(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("ts")) {
            return 0L;
        }
        try {
            return jSONObject.optLong("ts");
        } catch (Throwable unused) {
            return 0L;
        }
    }

    private void c(Context context) {
        ImprintHandler.getImprintService(context).registImprintCallback(f7670a, new UMImprintChangeCallback() { // from class: com.umeng.ccg.d.1
            @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
            public void onImprintValueChanged(String str, String str2) {
                com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f7656h, d.a(), str2);
            }
        });
    }

    private Long d(Context context) {
        try {
            SharedPreferences sharedPreferencesA = au.a(context);
            if (sharedPreferencesA != null) {
                return Long.valueOf(sharedPreferencesA.getLong(au.f7030d, 0L));
            }
        } catch (Throwable unused) {
        }
        return 0L;
    }

    private String e(Context context) {
        try {
            SharedPreferences sharedPreferencesA = au.a(context);
            if (sharedPreferencesA != null) {
                return sharedPreferencesA.getString(au.f7031e, "");
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    private void c(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has(com.umeng.ccg.a.f7620a)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.umeng.ccg.a.f7620a);
            ab abVarA = null;
            ab abVarA2 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f7621b) ? a(com.umeng.ccg.a.f7621b, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f7621b)) : null;
            ab abVarA3 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f7622c) ? a(com.umeng.ccg.a.f7622c, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f7622c)) : null;
            ab abVarA4 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f7623d) ? a(com.umeng.ccg.a.f7623d, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f7623d)) : null;
            ab abVarA5 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f7624e) ? a(com.umeng.ccg.a.f7624e, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f7624e)) : null;
            ab abVarA6 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f) ? a(com.umeng.ccg.a.f, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f)) : null;
            ab abVarA7 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f7625g) ? a(com.umeng.ccg.a.f7625g, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f7625g)) : null;
            ab abVarA8 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f7626h) ? a(com.umeng.ccg.a.f7626h, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f7626h)) : null;
            if (jSONObjectOptJSONObject.has(com.umeng.ccg.a.f7627i)) {
                abVarA = a(com.umeng.ccg.a.f7627i, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f7627i));
                f7678j = abVarA;
            }
            ArrayList arrayList = new ArrayList();
            if (abVarA2 != null) {
                arrayList.add(abVarA2);
            }
            if (abVarA3 != null) {
                arrayList.add(abVarA3);
            }
            if (abVarA4 != null) {
                arrayList.add(abVarA4);
            }
            if (abVarA5 != null) {
                arrayList.add(abVarA5);
            }
            if (abVarA6 != null) {
                arrayList.add(abVarA6);
            }
            if (abVarA7 != null) {
                arrayList.add(abVarA7);
            }
            if (abVarA8 != null) {
                arrayList.add(abVarA8);
            }
            if (abVarA != null) {
                arrayList.add(abVarA);
            }
            com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.m, a(), arrayList);
        } catch (Throwable unused) {
        }
    }

    public static d a() {
        return C0008d.f7692a;
    }

    public synchronized JSONObject b(Context context) {
        FileInputStream fileInputStreamOpenFileInput;
        JSONObject jSONObject = null;
        try {
            File filesDir = context.getFilesDir();
            String str = f7671b;
            if (!new File(filesDir, str).exists()) {
                return null;
            }
            try {
                fileInputStreamOpenFileInput = context.openFileInput(str);
                try {
                    JSONObject jSONObject2 = new JSONObject(new String(ax.a(HelperUtils.readStreamToByteArray(fileInputStreamOpenFileInput), UMConfigure.sAppkey.getBytes())));
                    try {
                        as.a(fileInputStreamOpenFileInput);
                    } catch (Throwable unused) {
                    }
                    jSONObject = jSONObject2;
                } catch (Throwable unused2) {
                    as.a(fileInputStreamOpenFileInput);
                }
            } catch (Throwable unused3) {
                fileInputStreamOpenFileInput = null;
            }
        } catch (Throwable unused4) {
        }
        return jSONObject;
    }

    public void a(Context context) {
        com.umeng.ccg.c.a(context, com.umeng.ccg.c.f, a(), null);
    }

    private boolean a(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("code")) {
            return false;
        }
        try {
            return 200 == jSONObject.optInt("code") && jSONObject.has(com.umeng.ccg.a.f7620a) && jSONObject.has("ts");
        } catch (Throwable unused) {
            return false;
        }
    }

    private synchronized void a(Context context, JSONObject jSONObject, String str) {
        try {
            long jB = b(jSONObject);
            byte[] bArrA = ax.a(jSONObject.toString().getBytes(), UMConfigure.sAppkey.getBytes());
            if (bArrA != null && bArrA.length > 1) {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(context.getFilesDir(), f7671b));
                try {
                    fileOutputStream.write(bArrA);
                    fileOutputStream.flush();
                    as.a(fileOutputStream);
                    a(context, str, jB);
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "saveConfigFile success.");
                } catch (Throwable th) {
                    as.a(fileOutputStream);
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void b(String str) {
        String strH = n.h(au.f7028b, str);
        SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
        if (sharedPreferencesA != null) {
            sharedPreferencesA.edit().putLong(strH, System.currentTimeMillis()).commit();
        }
    }

    private void a(String str, ac acVar) {
        if (com.umeng.ccg.a.f.equalsIgnoreCase(str)) {
            if (f == null) {
                f = new ArrayList<>();
            }
            f.add(acVar);
        }
        if (com.umeng.ccg.a.f7625g.equalsIgnoreCase(str)) {
            if (f7675g == null) {
                f7675g = new ArrayList<>();
            }
            f7675g.add(acVar);
        }
        if (com.umeng.ccg.a.f7626h.equalsIgnoreCase(str)) {
            if (f7676h == null) {
                f7676h = new ArrayList<>();
            }
            f7676h.add(acVar);
        }
        if (com.umeng.ccg.a.f7627i.equalsIgnoreCase(str)) {
            if (f7677i == null) {
                f7677i = new ArrayList<>();
            }
            f7677i.add(acVar);
        }
    }

    private ab a(String str, JSONObject jSONObject) {
        ab abVar;
        JSONArray jSONArrayOptJSONArray;
        ab abVar2;
        JSONArray jSONArrayOptJSONArray2;
        String str2 = com.umeng.ccg.a.f7638u;
        if (jSONObject == null) {
            return null;
        }
        try {
            if (!jSONObject.has(com.umeng.ccg.a.f7630l) || (jSONArrayOptJSONArray = jSONObject.optJSONArray(com.umeng.ccg.a.f7630l)) == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(0);
            boolean zHas = jSONObject2.has(com.umeng.ccg.a.m);
            boolean zHas2 = jSONObject2.has(com.umeng.ccg.a.f7633p);
            boolean zHas3 = jSONObject2.has(com.umeng.ccg.a.f7634q);
            if (!zHas || !zHas2 || !zHas3) {
                return null;
            }
            int iOptInt = jSONObject2.optInt(com.umeng.ccg.a.m);
            long jOptLong = jSONObject2.optLong(com.umeng.ccg.a.f7633p);
            long jOptLong2 = jSONObject2.optLong(com.umeng.ccg.a.f7634q);
            String strOptString = jSONObject2.optString(com.umeng.ccg.a.f7635r);
            ArrayList arrayList = new ArrayList();
            abVar = null;
            if (!jSONObject2.has(com.umeng.ccg.a.f7631n)) {
                str2 = com.umeng.ccg.a.f7638u;
            } else {
                try {
                    JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray(com.umeng.ccg.a.f7631n);
                    HashSet hashSet = new HashSet();
                    if (jSONArrayOptJSONArray3 != null) {
                        int i3 = 0;
                        for (int length = jSONArrayOptJSONArray3.length(); i3 < length; length = length) {
                            hashSet.add(Integer.valueOf(jSONArrayOptJSONArray3.getInt(i3)));
                            i3++;
                        }
                    }
                    if (hashSet.size() > 0) {
                        am amVar = new am(hashSet);
                        if (Arrays.asList(f7673d).contains(str)) {
                            a(str, amVar);
                        } else {
                            arrayList.add(amVar);
                            if (com.umeng.ccg.a.f7627i.equalsIgnoreCase(str)) {
                                a(str, amVar);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            if (jSONObject2.has(com.umeng.ccg.a.f7632o)) {
                String strOptString2 = jSONObject2.optString(com.umeng.ccg.a.f7632o);
                if (!TextUtils.isEmpty(strOptString2)) {
                    ak akVar = new ak(strOptString2);
                    HashSet hashSet2 = new HashSet();
                    for (int i6 = 1; i6 <= 24; i6++) {
                        if (akVar.a(i6)) {
                            hashSet2.add(Integer.valueOf(i6));
                        }
                    }
                    if (hashSet2.size() > 0) {
                        ag agVar = new ag(hashSet2);
                        if (Arrays.asList(f7673d).contains(str)) {
                            a(str, agVar);
                        } else {
                            arrayList.add(agVar);
                        }
                        if (com.umeng.ccg.a.f7627i.equalsIgnoreCase(str)) {
                            a(str, agVar);
                        }
                    }
                }
            }
            arrayList.add(new ai(iOptInt));
            ah ahVar = new ah(str, jOptLong);
            String[] strArr = f7673d;
            if (Arrays.asList(strArr).contains(str)) {
                a(str, ahVar);
            } else {
                arrayList.add(ahVar);
            }
            if (com.umeng.ccg.a.f7627i.equalsIgnoreCase(str)) {
                a(str, ahVar);
            }
            af afVar = new af(jOptLong2);
            if (Arrays.asList(strArr).contains(str)) {
                a(str, afVar);
                arrayList.add(afVar);
            } else {
                arrayList.add(afVar);
            }
            if (com.umeng.ccg.a.f7627i.equalsIgnoreCase(str)) {
                a(str, afVar);
            }
            if (com.umeng.ccg.a.f7624e.equals(str)) {
                abVar2 = new ad(str, arrayList);
            } else if (com.umeng.ccg.a.f7627i.equals(str)) {
                abVar2 = new ae(str, arrayList);
            } else {
                abVar2 = new ab(str, arrayList);
            }
            ab abVar3 = abVar2;
            try {
                abVar3.b(str, jSONObject2);
                abVar3.a(strOptString);
                String str3 = "";
                String str4 = str2;
                if (jSONObject.has(str4) && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray(str4)) != null) {
                    Map<String, b> map = this.f7680l;
                    if (map != null && !map.containsKey(str)) {
                        this.f7680l.put(str, new b(new JSONArray(jSONArrayOptJSONArray2.toString()), strOptString));
                    }
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i7 = 0; i7 < jSONArrayOptJSONArray2.length(); i7++) {
                        str3 = str3 + jSONArrayOptJSONArray2.getString(i7);
                        if (i7 < length2 - 1) {
                            str3 = str3 + ",";
                        }
                    }
                }
                abVar3.b(str3);
                return abVar3;
            } catch (Throwable unused2) {
                return abVar3;
            }
        } catch (Throwable unused3) {
            abVar = null;
        }
        return abVar;
    }

    private void a(Context context, String str, long j2) {
        SharedPreferences sharedPreferencesA;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length != 4 || (sharedPreferencesA = au.a(context)) == null) {
                return;
            }
            long j5 = Long.parseLong(strArrSplit[0]);
            String str2 = strArrSplit[1];
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putLong(au.f7029c, j2);
            editorEdit.putLong(au.f7030d, j5);
            editorEdit.putString(au.f7031e, str2).commit();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "updateTsS1S2 : ts = " + j2 + "; s1 = " + j5 + "; s2 = " + str2);
        } catch (Throwable unused) {
        }
    }

    private void a(String str) {
        try {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length != 4) {
                return;
            }
            long j2 = Long.parseLong(strArrSplit[0]);
            String str2 = strArrSplit[1];
            if (!TextUtils.isEmpty(this.f7679k)) {
                String[] strArrSplit2 = this.f7679k.split("@");
                if (strArrSplit2.length == 2) {
                    long j5 = Long.parseLong(strArrSplit2[0]);
                    String str3 = strArrSplit2[1];
                    if (j5 == j2 && str3.equalsIgnoreCase(str2)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "重复的iucc S1 and S2, 忽略本次更新，不发起fetch。");
                        return;
                    }
                }
            }
            SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
            if (sharedPreferencesA != null) {
                if (sharedPreferencesA.getLong(au.f7029c, 0L) != j2) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "local config ts != iuccS1, send FETCH_NEW_CONFIG msg.");
                    this.f7679k = String.valueOf(j2) + "@" + str2;
                    com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 101, a(), str);
                    return;
                }
                d(UMGlobalContext.getAppContext());
                if (e(UMGlobalContext.getAppContext()).equalsIgnoreCase(str2)) {
                    return;
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "local S2 != iuccS2, send FETCH_NEW_CONFIG msg.");
                this.f7679k = String.valueOf(j2) + "@" + str2;
                com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 101, a(), str);
            }
        } catch (Throwable unused) {
        }
    }

    private void a(boolean z4) {
        try {
            SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
            if (sharedPreferencesA != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                if (z4) {
                    editorEdit.putString(au.f7032g, SdkVersion.MINI_VERSION).commit();
                } else {
                    editorEdit.putString(au.f7032g, "").commit();
                }
            }
        } catch (Throwable unused) {
        }
    }

    private JSONObject a(String str, int i3, int i6) {
        b bVar;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("id", "$$_umc_ev1");
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put("tt", str);
            jSONObject.put(com.umeng.ccg.a.B, i3);
            jSONObject.put("result", i6);
            if (!this.f7680l.containsKey(com.umeng.ccg.a.f7627i) || (bVar = this.f7680l.get(com.umeng.ccg.a.f7627i)) == null) {
                return null;
            }
            JSONObject jSONObjectA = ao.a(UMGlobalContext.getAppContext(), bVar.a(), bVar.b());
            JSONObject jSONObjectA2 = ao.a(UMGlobalContext.getAppContext(), jSONObject);
            if (jSONObjectA == null || jSONObjectA2 == null) {
                return null;
            }
            return ao.a(jSONObjectA, jSONObjectA2);
        } catch (Throwable unused) {
            return null;
        }
    }

    public JSONObject a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("id", "$$_umc_ev2");
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put("tt", str);
            jSONObject.put("flag", str2);
            jSONObject.put("ss", str3);
            JSONObject jSONObjectA = ao.a(UMGlobalContext.getAppContext(), new JSONArray(), "");
            JSONObject jSONObjectA2 = ao.a(UMGlobalContext.getAppContext(), jSONObject);
            if (jSONObjectA == null || jSONObjectA2 == null) {
                return null;
            }
            return ao.a(jSONObjectA, jSONObjectA2);
        } catch (Throwable unused) {
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    private void a(Context context, String str, JSONObject jSONObject) {
        Object objA;
        try {
            b(com.umeng.ccg.a.f7627i);
            String strOptString = "";
            if (jSONObject.has(com.umeng.ccg.a.A)) {
                strOptString = jSONObject.optString(com.umeng.ccg.a.A);
            }
            final String str2 = strOptString;
            if (TextUtils.isEmpty(str2)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> target is empty, ignore umc_cfg process");
                return;
            }
            final int iOptInt = jSONObject.has(com.umeng.ccg.a.B) ? jSONObject.optInt(com.umeng.ccg.a.B) : 0;
            if (iOptInt == 0) {
                JSONObject jSONObjectJ = j();
                if (jSONObjectJ == null || (objA = aw.a(jSONObjectJ.optString(bc.aL), jSONObjectJ.optString(bc.aH), new Class[]{String.class}, context, new Object[]{jSONObjectJ.optString(bc.aB)})) == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("ss", Base64.encodeToString(ax.a(DeviceConfig.getPackageName(context).getBytes(), UMUtils.genSin()), 0).trim());
                aw.a(jSONObjectJ.optString("m"), jSONObjectJ.optString("x"), new Class[]{String.class, String.class, String[].class, Bundle.class, Activity.class, aw.a(jSONObjectJ.optString(bc.aJ)), Handler.class}, objA, new Object[]{str2, com.umeng.ccg.a.f7629k, null, bundle, null, new AccountManagerCallback<Bundle>() { // from class: com.umeng.ccg.d.2
                    @Override // android.accounts.AccountManagerCallback
                    public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
                        int i3 = 1;
                        try {
                            accountManagerFuture.getResult();
                            i3 = 0;
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> umc_cfg p s!");
                        } catch (Throwable unused) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> umc_cfg p f!");
                        }
                        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f7666s, d.a(), d.this.new c(str2, iOptInt, i3));
                    }
                }, null});
                return;
            }
            JSONObject jSONObjectA = a(str2, iOptInt, 0);
            if (jSONObjectA != null) {
                av.a(new aq(aq.f7010b, jSONObjectA), 0L, TimeUnit.SECONDS);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x03a4 A[Catch: all -> 0x0553, TryCatch #4 {all -> 0x0553, blocks: (B:9:0x0046, B:11:0x0054, B:17:0x0075, B:19:0x008b, B:21:0x0093, B:24:0x009e, B:26:0x00a9, B:28:0x00b3, B:31:0x00ea, B:33:0x00f5, B:35:0x00ff, B:38:0x0136, B:40:0x0141, B:42:0x014b, B:44:0x017f, B:46:0x0183, B:48:0x01a0, B:50:0x01b5, B:52:0x01c5, B:55:0x01cd, B:56:0x01db, B:58:0x01e1, B:59:0x01f1, B:61:0x01f7, B:62:0x0207, B:64:0x020d, B:66:0x0213, B:68:0x0219, B:72:0x0224, B:74:0x0231, B:76:0x023a, B:80:0x0247, B:82:0x0253, B:84:0x0259, B:87:0x0292, B:85:0x027c, B:89:0x029a, B:91:0x02a2, B:93:0x02a9, B:95:0x02ad, B:99:0x02b8, B:101:0x02c8, B:103:0x02d5, B:105:0x02db, B:108:0x02ef, B:110:0x02f8, B:112:0x0302, B:114:0x0308, B:115:0x030e, B:116:0x0338, B:117:0x033e, B:119:0x0345, B:121:0x0349, B:133:0x0380, B:135:0x0388, B:137:0x0392, B:139:0x0398, B:141:0x03a0, B:142:0x03a4, B:143:0x03a7, B:145:0x03ad, B:147:0x03cc, B:177:0x0482, B:179:0x0490, B:181:0x0496, B:182:0x04a2, B:188:0x04b9, B:190:0x04c5, B:192:0x04d3, B:201:0x0509, B:202:0x052c, B:204:0x0532), top: B:218:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0433  */
    @Override // com.umeng.ccg.c.a
    public void a(Object obj, int i3) {
        JSONObject jSONObjectB;
        int i6;
        ArrayList arrayList;
        int size;
        JSONObject jSONObject;
        b bVar;
        b bVar2;
        b bVar3;
        JSONObject jSONObject2 = null;
        try {
            switch (i3) {
                case 101:
                    if (obj != null && (obj instanceof String)) {
                        String str = (String) obj;
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_NEW_CONFIG msg. source iucc is: ".concat(str));
                        JSONObject jSONObjectA = ao.a(UMGlobalContext.getAppContext(), str);
                        if (jSONObjectA != null) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "[imprint] send request. body: " + jSONObjectA.toString());
                            av.a(new ar(ar.f7013a, jSONObjectA, str), 0L, TimeUnit.SECONDS);
                        }
                        if (i()) {
                            c(UMGlobalContext.getAppContext());
                            String strImprintProperty = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), f7670a, "");
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "manual check iucc value: " + strImprintProperty);
                            a(strImprintProperty);
                        }
                        break;
                    }
                    break;
                case com.umeng.ccg.c.f7652c /* 102 */:
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_RESPONSE msg.");
                    this.f7679k = "";
                    if (obj != null && (obj instanceof JSONObject)) {
                        JSONObject jSONObject3 = (JSONObject) obj;
                        if (a(jSONObject3.optJSONObject("config"))) {
                            com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f7653d, a(), jSONObject3);
                        } else {
                            com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f7654e, a(), null);
                        }
                    } else {
                        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f7654e, a(), null);
                    }
                    break;
                case com.umeng.ccg.c.f7653d /* 103 */:
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_SUCCESS msg.");
                    Context appContext = UMGlobalContext.getAppContext();
                    if (obj != null && (obj instanceof JSONObject)) {
                        JSONObject jSONObject4 = (JSONObject) obj;
                        JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject("config");
                        String strOptString = jSONObject4.optString("sourceIucc");
                        if (jSONObjectOptJSONObject != null) {
                            if (i()) {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 成功拉取云配参数后，检测到should fetch标志，清除此标志。更新SDK类型集缓存值");
                                h();
                                a(false);
                            }
                            a(appContext, jSONObjectOptJSONObject, strOptString);
                            CcgAgent.notifyConfigChanged(jSONObjectOptJSONObject);
                        }
                        break;
                    }
                    break;
                case com.umeng.ccg.c.f7654e /* 104 */:
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_FAILED msg.");
                    break;
                case com.umeng.ccg.c.f /* 105 */:
                    for (String str2 : CcgAgent.getCollectItemList()) {
                        ArrayList<String> forbidSdkArray = CcgAgent.getForbidSdkArray(str2);
                        StringBuilder sbR = n.r("[forbid_sdk] 采集项: ", str2, "; 值: ");
                        sbR.append(forbidSdkArray.toString());
                        UMRTLog.i(UMRTLog.RTLOG_TAG, sbR.toString());
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv LOAD_CONFIG msg.");
                    try {
                        jSONObjectB = b(UMGlobalContext.getAppContext());
                        if (jSONObjectB == null) {
                            i6 = 0;
                        } else {
                            try {
                                if (!a(jSONObjectB)) {
                                    i6 = 0;
                                } else {
                                    i6 = 1;
                                }
                            } catch (Throwable unused) {
                                JSONObject jSONObject5 = new JSONObject();
                                try {
                                    jSONObject5.put("result", (Object) 0);
                                    if (jSONObjectB != null) {
                                        jSONObject5.put("config", jSONObjectB);
                                    }
                                    break;
                                } catch (Throwable unused2) {
                                }
                                com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f7655g, a(), jSONObject5);
                                return;
                            }
                        }
                        JSONObject jSONObject6 = new JSONObject();
                        try {
                            jSONObject6.put("result", i6);
                            if (jSONObjectB != null) {
                                jSONObject6.put("config", jSONObjectB);
                            }
                            break;
                        } catch (Throwable unused3) {
                        }
                        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f7655g, a(), jSONObject6);
                    } catch (Throwable unused4) {
                        jSONObjectB = null;
                    }
                    break;
                case com.umeng.ccg.c.f7655g /* 106 */:
                    if (obj != null && (obj instanceof JSONObject)) {
                        JSONObject jSONObject7 = (JSONObject) obj;
                        if (jSONObject7.has("result")) {
                            if ((jSONObject7.optInt("result") & 1) != 0 && jSONObject7.has("config")) {
                                JSONObject jSONObjectOptJSONObject2 = jSONObject7.optJSONObject("config");
                                f7672c = jSONObjectOptJSONObject2;
                                if (jSONObjectOptJSONObject2 != null) {
                                    CcgAgent.notifyConfigReady(jSONObjectOptJSONObject2);
                                } else {
                                    CcgAgent.notifyConfigReady(null);
                                }
                            } else {
                                CcgAgent.notifyConfigReady(null);
                            }
                        }
                        if (g()) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 检测到集成的SDK类型集合发生变化，发起云配参数拉取请求(设置本地should fetch标志).");
                            String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), f7670a, "");
                            a(true);
                            com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 101, a(), strImprintProperty2);
                        } else {
                            c(UMGlobalContext.getAppContext());
                            String strImprintProperty3 = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), f7670a, "");
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "manual check iucc value: " + strImprintProperty3);
                            a(strImprintProperty3);
                        }
                        break;
                    }
                    break;
                case com.umeng.ccg.c.f7656h /* 107 */:
                    if (obj != null) {
                        try {
                            if (obj instanceof String) {
                                String str3 = (String) obj;
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "[IMPRINT_IUCC_CHANGED] iucc : ".concat(str3));
                                a(str3);
                            }
                        } catch (Throwable th) {
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "[imprint] process error " + th.getMessage());
                            return;
                        }
                    }
                    break;
                default:
                    switch (i3) {
                        case com.umeng.ccg.c.f7660l /* 201 */:
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "recv PARSE_CONFIG msg.");
                            if (obj != null && (obj instanceof JSONObject)) {
                                c((JSONObject) obj);
                                break;
                            }
                            break;
                        case com.umeng.ccg.c.m /* 202 */:
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "recv COLLECTION_JUDGMENT msg.");
                            if (obj != null && (obj instanceof ArrayList) && (size = (arrayList = (ArrayList) obj).size()) > 0) {
                                int i7 = 0;
                                while (i7 < size) {
                                    ab abVar = (ab) arrayList.get(i7);
                                    String strA = abVar.a();
                                    if (com.umeng.ccg.a.f7627i.equalsIgnoreCase(strA)) {
                                        jSONObject = new JSONObject();
                                        jSONObject.put(com.umeng.ccg.a.f7628j, com.umeng.ccg.c.m);
                                    } else {
                                        jSONObject = jSONObject2;
                                    }
                                    JSONObject jSONObjectA2 = abVar.a(strA, jSONObject);
                                    if (jSONObjectA2 != null) {
                                        long jOptLong = !Arrays.asList(f7673d).contains(abVar.a()) ? jSONObjectA2.optLong("delay") * 1000 : 0L;
                                        if (com.umeng.ccg.a.f7627i.equalsIgnoreCase(abVar.a()) && jSONObjectA2.optInt(com.umeng.ccg.a.f7643z) == 0) {
                                            jOptLong = jSONObjectA2.optLong("delay") * 1000;
                                        }
                                        long j2 = jOptLong;
                                        jSONObjectA2.remove("delay");
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "send START_COLLECT msg, delayTs = " + j2);
                                        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f7661n, a(), jSONObjectA2, j2);
                                    }
                                    i7++;
                                    jSONObject2 = jSONObject;
                                }
                                break;
                            }
                            break;
                        case com.umeng.ccg.c.f7661n /* 203 */:
                            if (obj != null && (obj instanceof JSONObject)) {
                                JSONObject jSONObject8 = (JSONObject) obj;
                                String strOptString2 = jSONObject8.optString("actionName");
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "recv START_COLLECT msg. name is : " + strOptString2);
                                if (com.umeng.ccg.b.a(strOptString2)) {
                                    String string = jSONObject8.toString();
                                    if (Arrays.asList(f7674e).contains(strOptString2)) {
                                        if (com.umeng.ccg.a.f.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_SCREEN_ON");
                                            a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_ON", m);
                                        }
                                        if (com.umeng.ccg.a.f7625g.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_SCREEN_OFF");
                                            a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_OFF", m);
                                        }
                                        if (com.umeng.ccg.a.f7626h.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_USER_PRESENT");
                                            a(UMGlobalContext.getAppContext(), "android.intent.action.USER_PRESENT", m);
                                        }
                                        if (com.umeng.ccg.a.f7627i.equalsIgnoreCase(strOptString2) && jSONObject8.has(com.umeng.ccg.a.f7643z)) {
                                            int iOptInt = jSONObject8.optInt(com.umeng.ccg.a.f7643z);
                                            if (iOptInt == 0) {
                                                a(UMGlobalContext.getAppContext(), strOptString2, jSONObject8);
                                            } else if (iOptInt == 1) {
                                                a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_ON", new a());
                                            }
                                            break;
                                        }
                                    } else {
                                        b(strOptString2);
                                        if (CcgAgent.hasRegistedActionInfo()) {
                                            boolean z4 = CcgAgent.getActionInfo("anti") != null;
                                            String strOptString3 = jSONObject8.optString(com.umeng.ccg.a.f7636s);
                                            if (TextUtils.isEmpty(strOptString3)) {
                                                UMRTLog.i(UMRTLog.RTLOG_TAG, "忽略 本次采集项[" + strOptString2 + "]采集请求.");
                                            } else {
                                                ActionInfo actionInfo = CcgAgent.getActionInfo(strOptString3);
                                                if (actionInfo != null) {
                                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "调用[" + strOptString3 + "] onCommand接口方法, 参数: " + jSONObject8.toString());
                                                    actionInfo.onCommand(UMGlobalContext.getAppContext(), strOptString2, jSONObject8);
                                                }
                                            }
                                            if (!z4) {
                                                as.a(UMGlobalContext.getAppContext(), string);
                                            }
                                        } else {
                                            as.a(UMGlobalContext.getAppContext(), string);
                                        }
                                        break;
                                    }
                                } else {
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Local switch of [" + strOptString2 + "] is off, ignore this command.");
                                    break;
                                }
                            }
                            break;
                        default:
                            switch (i3) {
                                case com.umeng.ccg.c.f7662o /* 301 */:
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_ON msg.");
                                    b(com.umeng.ccg.a.f);
                                    if (this.f7680l.containsKey(com.umeng.ccg.a.f) && (bVar = this.f7680l.get(com.umeng.ccg.a.f)) != null) {
                                        JSONObject jSONObjectA3 = ao.a(UMGlobalContext.getAppContext(), 1, bVar.a(), bVar.b());
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "screen_on event param: " + jSONObjectA3.toString());
                                        av.a(new aq(aq.f7009a, jSONObjectA3), 0L, TimeUnit.SECONDS);
                                        break;
                                    }
                                    break;
                                case com.umeng.ccg.c.f7663p /* 302 */:
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_OFF msg.");
                                    b(com.umeng.ccg.a.f7625g);
                                    if (this.f7680l.containsKey(com.umeng.ccg.a.f7625g) && (bVar2 = this.f7680l.get(com.umeng.ccg.a.f7625g)) != null) {
                                        JSONObject jSONObjectA4 = ao.a(UMGlobalContext.getAppContext(), 3, bVar2.a(), bVar2.b());
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "screen_off event param: " + jSONObjectA4.toString());
                                        av.a(new aq(aq.f7009a, jSONObjectA4), 0L, TimeUnit.SECONDS);
                                        break;
                                    }
                                    break;
                                case com.umeng.ccg.c.f7664q /* 303 */:
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_UNLOCK msg.");
                                    b(com.umeng.ccg.a.f7626h);
                                    if (this.f7680l.containsKey(com.umeng.ccg.a.f7626h) && (bVar3 = this.f7680l.get(com.umeng.ccg.a.f7626h)) != null) {
                                        JSONObject jSONObjectA5 = ao.a(UMGlobalContext.getAppContext(), 2, bVar3.a(), bVar3.b());
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "screen_unlock event param: " + jSONObjectA5.toString());
                                        av.a(new aq(aq.f7009a, jSONObjectA5), 0L, TimeUnit.SECONDS);
                                        break;
                                    }
                                    break;
                                case com.umeng.ccg.c.f7665r /* 304 */:
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv INVOKE_APPACT_WHEN_SC_ON msg.");
                                    if (!com.umeng.ccg.b.a(com.umeng.ccg.a.f7627i)) {
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "Local switch of [umc_cfg] is off, ignore this command.");
                                    } else {
                                        JSONObject jSONObject9 = new JSONObject();
                                        jSONObject9.put(com.umeng.ccg.a.f7628j, com.umeng.ccg.c.f7665r);
                                        ab abVar2 = f7678j;
                                        JSONObject jSONObjectA6 = abVar2.a(abVar2.a(), jSONObject9);
                                        if (jSONObjectA6 != null) {
                                            a(UMGlobalContext.getAppContext(), com.umeng.ccg.a.f7627i, jSONObjectA6);
                                        } else {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "appActAction.process return null !");
                                        }
                                    }
                                    break;
                                case com.umeng.ccg.c.f7666s /* 305 */:
                                    c cVar = (c) obj;
                                    JSONObject jSONObjectA7 = a(cVar.f7688a, cVar.f7689b, cVar.f7690c);
                                    if (jSONObjectA7 != null) {
                                        av.a(new aq(aq.f7010b, jSONObjectA7), 0L, TimeUnit.SECONDS);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } catch (Throwable unused5) {
        }
    }
}
