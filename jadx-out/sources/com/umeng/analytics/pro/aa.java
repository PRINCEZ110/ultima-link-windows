package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class aa {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile aa f6954c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y f6955a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6956b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<a> f6957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f6958e;

    public interface a {
        void a(String str, long j2, long j5, long j6);

        void a(String str, String str2, long j2, long j5, long j6);
    }

    private aa() {
    }

    public static aa a() {
        if (f6954c == null) {
            synchronized (aa.class) {
                try {
                    if (f6954c == null) {
                        f6954c = new aa();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f6954c;
    }

    private String f(Context context) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putString(w.f7563d, d(context));
            editorEdit.commit();
        } catch (Exception unused) {
        }
        long jH = h(context);
        long jI = i(context);
        String str = this.f6956b;
        long jA = w.a(context);
        long j2 = jA * 5000;
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count 值完成，count次数：" + jA);
        if (!FieldManager.allow(com.umeng.commonsdk.utils.d.E)) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** foreground count druation云控参数关闭。");
        } else if (UMWorkDispatch.eventHasExist()) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，终止checker timer.");
            UMWorkDispatch.removeEvent();
        } else {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，无未处理check timer事件。");
        }
        a(jI, jH, j2, str, false);
        this.f6956b = this.f6955a.a(context);
        a(jI, jH, j2, str, true);
        this.f6955a.a(context, this.f6956b);
        return this.f6956b;
    }

    private boolean g(Context context) {
        return !TextUtils.isEmpty(this.f6956b) && k.a(context).a(this.f6956b) > 0;
    }

    private long h(Context context) {
        return a(context, w.f);
    }

    private long i(Context context) {
        return a(context, w.f7560a);
    }

    private boolean j(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(appContext);
            long j2 = sharedPreferences.getLong(w.f7564e, 0L);
            long j5 = sharedPreferences.getLong(w.f, 0L);
            if (FieldManager.allow(com.umeng.commonsdk.utils.d.E) && j2 > 0 && j5 == 0) {
                long jA = w.a(appContext);
                if (jA > 0) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> last session end time stamp = 0, reconstruct it by foreground count value.");
                    j5 = j2 + (jA * 5000);
                }
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> interval of last session is: " + (j5 - j2));
            return this.f6955a.a(j2, j5);
        } catch (Exception unused) {
            return false;
        }
    }

    public long b() {
        return this.f6955a.a();
    }

    public String c(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        try {
            this.f6956b = f(appContext);
        } catch (Exception unused) {
        }
        return this.f6956b;
    }

    public String d(Context context) {
        if (TextUtils.isEmpty(this.f6956b)) {
            try {
                this.f6956b = PreferenceWrapper.getDefault(context).getString("session_id", null);
            } catch (Exception unused) {
            }
        }
        return this.f6956b;
    }

    public boolean e(Context context) {
        if (TextUtils.isEmpty(this.f6956b)) {
            this.f6956b = d(context);
        }
        return TextUtils.isEmpty(this.f6956b) || j(context) || g(context);
    }

    public synchronized String b(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        this.f6956b = d(appContext);
        if (e(appContext)) {
            try {
                this.f6956b = f(appContext);
            } catch (Exception unused) {
            }
        }
        return this.f6956b;
    }

    public void a(long j2) {
        this.f6955a.a(j2);
    }

    public String a(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        String string = "";
        try {
            synchronized (aa.class) {
                string = PreferenceWrapper.getDefault(appContext).getString(w.f7563d, "");
            }
            return string;
        } catch (Exception unused) {
            return string;
        }
    }

    public void b(a aVar) {
        List<a> list;
        if (aVar == null || (list = this.f6957d) == null || list.size() == 0) {
            return;
        }
        this.f6957d.remove(aVar);
    }

    public String a(Context context, long j2) {
        if (TextUtils.isEmpty(this.f6958e)) {
            String str = "SUB" + j2;
            StringBuilder sbQ = a3.n.q(str);
            sbQ.append(String.format("%0" + (32 - str.length()) + "d", 0));
            this.f6958e = sbQ.toString();
        }
        return this.f6958e;
    }

    private long a(Context context, String str) {
        long j2;
        try {
            j2 = PreferenceWrapper.getDefault(context).getLong(str, 0L);
        } catch (Exception unused) {
            j2 = 0;
        }
        return j2 <= 0 ? System.currentTimeMillis() : j2;
    }

    private void a(long j2, long j5, long j6, String str, boolean z4) {
        List<a> list = this.f6957d;
        if (list != null) {
            for (a aVar : list) {
                if (z4) {
                    try {
                        aVar.a(str, this.f6956b, j2, j5, j6);
                    } catch (Exception unused) {
                    }
                } else {
                    aVar.a(this.f6956b, j2, j5, j6);
                }
            }
        }
    }

    public void a(a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.f6957d == null) {
            this.f6957d = new ArrayList();
        }
        if (this.f6957d.contains(aVar)) {
            return;
        }
        this.f6957d.add(aVar);
    }
}
