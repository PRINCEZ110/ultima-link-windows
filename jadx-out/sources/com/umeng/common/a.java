package com.umeng.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.ay;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f7693a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7694b = "umeng+";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f7695c = "ek__id";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f7696d = "ek_key";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f7697e = "";
    private static final String f = ay.b().b(ay.f7050n);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f7698g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f7699h;

    private a() {
    }

    public static a a() {
        if (f7699h == null) {
            synchronized (a.class) {
                try {
                    if (f7699h == null) {
                        f7699h = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f7699h;
    }

    private String c(String str) {
        String string = "";
        try {
            String strSubstring = str.substring(1, 9);
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < strSubstring.length(); i3++) {
                char cCharAt = strSubstring.charAt(i3);
                if (!Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                } else if (Integer.parseInt(Character.toString(cCharAt)) == 0) {
                    sb.append(0);
                } else {
                    sb.append(10 - Integer.parseInt(Character.toString(cCharAt)));
                }
            }
            string = sb.toString();
            return string + new StringBuilder(string).reverse().toString();
        } catch (Throwable unused) {
            return string;
        }
    }

    public String b(String str) {
        try {
            return TextUtils.isEmpty(f7693a) ? str : new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f7693a.getBytes()));
        } catch (Exception unused) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败!");
            String str2 = null;
            if (TextUtils.isEmpty(f7697e)) {
                return null;
            }
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试");
            try {
                String str3 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f7697e.getBytes()));
                try {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试成功。");
                    return str3;
                } catch (Exception unused2) {
                    str2 = str3;
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，换老秘钥重试失败。换子进程备份key重试。");
                    try {
                        String str4 = new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f7698g.getBytes()));
                        try {
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试成功。");
                            return str4;
                        } catch (Throwable unused3) {
                            str2 = str4;
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程事件数据解密失败，子进程备份key重试失败。");
                            return str2;
                        }
                    } catch (Throwable unused4) {
                    }
                }
            } catch (Exception unused5) {
            }
        }
    }

    public void a(Context context) {
        try {
            if (TextUtils.isEmpty(f7693a)) {
                String multiProcessSP = UMUtils.getMultiProcessSP(context, f7695c);
                if (!TextUtils.isEmpty(multiProcessSP)) {
                    f7697e = c(multiProcessSP);
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>> primaryKey: " + f7697e);
                }
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f, 0);
                if (sharedPreferences != null) {
                    f7698g = sharedPreferences.getString(f7695c, null);
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 子进程备份秘钥：主进程key: " + f7698g);
                }
                f7693a = c(UMUtils.genId());
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>> 正式秘钥：key: " + f7693a);
            }
        } catch (Throwable unused) {
        }
    }

    public String a(String str) {
        try {
            return TextUtils.isEmpty(f7693a) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), f7693a.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }
}
