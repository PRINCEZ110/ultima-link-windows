package com.umeng.commonsdk.stateless;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.IntentFilter;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.bc;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.File;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f7896a = 273;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f7897b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static HandlerThread f7898c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Handler f7899d = null;
    private static final int f = 274;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f7901g = 275;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f7902h = 512;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static a f7903i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static IntentFilter f7904j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile boolean f7905k = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Object f7900e = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static LinkedList<String> f7906l = new LinkedList<>();

    public static class a extends FileObserver {
        public a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i3, String str) {
            if ((i3 & 8) != 8) {
                return;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            b.a(b.f);
        }
    }

    public b(Context context) {
        synchronized (f7900e) {
            if (context != null) {
                try {
                    try {
                        Context applicationContext = context.getApplicationContext();
                        f7897b = applicationContext;
                        if (applicationContext != null && f7898c == null) {
                            HandlerThread handlerThread = new HandlerThread("SL-NetWorkSender");
                            f7898c = handlerThread;
                            handlerThread.start();
                            if (f7903i == null) {
                                String str = f7897b.getFilesDir() + File.separator + com.umeng.commonsdk.stateless.a.f;
                                File file = new File(str);
                                if (!file.exists()) {
                                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓目录不存在，创建之。");
                                    file.mkdir();
                                }
                                a aVar = new a(str);
                                f7903i = aVar;
                                aVar.startWatching();
                                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓File Monitor启动.");
                            }
                            if (f7899d == null) {
                                f7899d = new Handler(f7898c.getLooper()) { // from class: com.umeng.commonsdk.stateless.b.1
                                    @Override // android.os.Handler
                                    public void handleMessage(Message message) {
                                        int i3 = message.what;
                                        if (i3 != 512) {
                                            switch (i3) {
                                                case b.f7896a /* 273 */:
                                                    b.l();
                                                    return;
                                                case b.f /* 274 */:
                                                    b.n();
                                                    return;
                                                case b.f7901g /* 275 */:
                                                    b.p();
                                                    break;
                                                default:
                                                    return;
                                            }
                                        }
                                        b.q();
                                    }
                                };
                            }
                        }
                    } catch (Throwable th) {
                        UMCrashManager.reportCrash(context, th);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static void a(boolean z4) {
        f7905k = z4;
        if (!z4) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>网络断连： 2号数据仓");
        } else {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>网络可用： 触发2号数据仓信封消费动作。");
            b(f);
        }
    }

    public static void b(int i3) {
        Handler handler;
        try {
            if (!f7905k || (handler = f7899d) == null || handler.hasMessages(i3)) {
                return;
            }
            Message messageObtainMessage = f7899d.obtainMessage();
            messageObtainMessage.what = i3;
            f7899d.sendMessage(messageObtainMessage);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f7897b, th);
        }
    }

    public static void c() {
        b(f7901g);
    }

    public static void d() {
        b(512);
    }

    private static void i() {
        File[] fileArrC = d.c(f7897b);
        if (fileArrC != null) {
            if (f7906l.size() > 0) {
                f7906l.clear();
            }
            for (File file : fileArrC) {
                f7906l.add(file.getAbsolutePath());
            }
        }
    }

    private static String j() {
        try {
            String strPeek = f7906l.peek();
            if (strPeek == null) {
                return strPeek;
            }
            try {
                f7906l.removeFirst();
                return strPeek;
            } catch (Throwable unused) {
                return strPeek;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    @TargetApi(9)
    private static void k() {
        String strPollFirst;
        byte[] bArrA;
        if (f7906l.size() <= 0) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> todoList无内容，无需处理。");
            return;
        }
        do {
            strPollFirst = f7906l.pollFirst();
            if (!TextUtils.isEmpty(strPollFirst)) {
                File file = new File(strPollFirst);
                if (file.exists()) {
                    c cVar = new c(f7897b);
                    try {
                        bArrA = d.a(strPollFirst);
                    } catch (Exception unused) {
                        bArrA = null;
                    }
                    String name = file.getName();
                    String strSubstring = !TextUtils.isEmpty(name) ? name.substring(0, 1) : bc.aN;
                    String strC = d.c(d.d(name));
                    if (SdkVersion.SDK_TYPE == 0) {
                        cVar.a();
                    } else {
                        com.umeng.commonsdk.stateless.a.f7892g = com.umeng.commonsdk.stateless.a.f7895j;
                        cVar.b();
                    }
                    if (cVar.a(bArrA, strC, com.umeng.commonsdk.vchannel.a.f8155c.equalsIgnoreCase(strC) ? com.umeng.commonsdk.vchannel.a.f8153a : com.umeng.commonsdk.stateless.a.f7893h, strSubstring) && !file.delete()) {
                        file.delete();
                    }
                } else {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 信封文件不存在，处理下一个文件。");
                }
            }
        } while (strPollFirst != null);
        f7906l.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l() {
        File fileA;
        byte[] bArrA;
        if (!f7905k || f7897b == null) {
            return;
        }
        do {
            try {
                fileA = d.a(f7897b);
                if (fileA != null && fileA.getParentFile() != null && !TextUtils.isEmpty(fileA.getParentFile().getName())) {
                    c cVar = new c(f7897b);
                    String str = new String(Base64.decode(fileA.getParentFile().getName(), 0));
                    if (com.umeng.commonsdk.internal.a.f7838a.equalsIgnoreCase(str) || com.umeng.commonsdk.internal.a.f7839b.equalsIgnoreCase(str) || com.umeng.commonsdk.internal.a.H.equalsIgnoreCase(str)) {
                        new File(fileA.getAbsolutePath()).delete();
                    } else {
                        ULog.i("walle", "[stateless] handleProcessNext, pathUrl is " + str);
                        try {
                            bArrA = d.a(fileA.getAbsolutePath());
                        } catch (Exception unused) {
                            bArrA = null;
                        }
                        String str2 = bc.aN;
                        if (UMServerURL.PATH_SHARE.equalsIgnoreCase(str)) {
                            str2 = bc.aH;
                        }
                        if (UMServerURL.PATH_PUSH_LAUNCH.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_REGIST.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_LOG.equalsIgnoreCase(str)) {
                            str2 = bc.aD;
                        }
                        if (SdkVersion.SDK_TYPE == 0) {
                            cVar.a();
                        } else {
                            com.umeng.commonsdk.stateless.a.f7892g = com.umeng.commonsdk.stateless.a.f7895j;
                            cVar.b();
                        }
                        if (!cVar.a(bArrA, str, com.umeng.commonsdk.vchannel.a.f8155c.equalsIgnoreCase(str) ? com.umeng.commonsdk.vchannel.a.f8153a : com.umeng.commonsdk.stateless.a.f7893h, str2)) {
                            ULog.i("walle", "[stateless] Send envelope file failed, abandon and wait next trigger!");
                            return;
                        }
                        ULog.i("walle", "[stateless] Send envelope file success, delete it.");
                        File file = new File(fileA.getAbsolutePath());
                        if (!file.delete()) {
                            ULog.i("walle", "[stateless] Failed to delete already processed file. We try again after delete failed.");
                            file.delete();
                        }
                    }
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f7897b, th);
            }
        } while (fileA != null);
        m();
    }

    private static void m() {
        try {
            File file = new File(f7897b.getFilesDir() + File.separator + com.umeng.commonsdk.stateless.a.f7891e);
            if (file.exists() && file.isDirectory()) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓：删除stateless目录。");
                d.a(file);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n() {
        if (!f7905k || f7897b == null) {
            return;
        }
        i();
        k();
        c();
    }

    private static void o() {
        try {
            File file = new File(f7897b.getFilesDir() + File.separator + com.umeng.commonsdk.stateless.a.f7891e);
            if (file.exists() && file.isDirectory()) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>2号数据仓：检测到stateless目录。");
                b(f7896a);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p() {
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q() {
    }

    public static boolean a() {
        synchronized (f7900e) {
            try {
                return f7903i != null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b() {
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>信封构建成功： 触发2号数据仓信封消费动作。");
        b(f);
    }

    public static void a(int i3) {
        Handler handler;
        if (!f7905k || (handler = f7899d) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i3;
        f7899d.sendMessage(messageObtainMessage);
    }
}
