package com.umeng.commonsdk.framework;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.jieli.bluetooth.tool.DeviceReconnectManagerModify;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.umeng.analytics.pro.bh;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.c;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.yscoco.lib.util.LicenseUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class a implements UMImprintChangeCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HandlerThread f7814a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Handler f7815b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f7816c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f7817d = 200;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f7818e = 273;
    private static final int f = 274;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f7819g = 512;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f7820h = 769;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static FileObserverC0010a f7821i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static ConnectivityManager f7822j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static IntentFilter f7823k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile boolean f7824l = false;
    private static ArrayList<UMSenderStateNotify> m = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f7827p = "report_policy";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f7828q = "report_interval";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f7830s = 15;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f7831t = 3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f7832u = 90;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static BroadcastReceiver f7835x;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Object f7825n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static ReentrantLock f7826o = new ReentrantLock();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static boolean f7829r = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static int f7833v = 15;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static Object f7834w = new Object();

    /* JADX INFO: renamed from: com.umeng.commonsdk.framework.a$a, reason: collision with other inner class name */
    public static class FileObserverC0010a extends FileObserver {
        public FileObserverC0010a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i3, String str) {
            if ((i3 & 8) != 8) {
                return;
            }
            ULog.d("--->>> envelope file created >>> " + str);
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            a.c(273);
        }
    }

    static {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            f7822j = (ConnectivityManager) appContext.getSystemService("connectivity");
        }
        f7835x = new BroadcastReceiver() { // from class: com.umeng.commonsdk.framework.a.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.E, b.a(context).a(), null);
                }
            }
        };
    }

    public a(Context context, Handler handler) {
        if (f7822j == null) {
            Context appContext = UMGlobalContext.getAppContext();
            if (f7822j != null) {
                f7822j = (ConnectivityManager) appContext.getSystemService("connectivity");
            }
        }
        f7816c = handler;
        try {
            if (f7814a == null) {
                HandlerThread handlerThread = new HandlerThread("NetWorkSender");
                f7814a = handlerThread;
                handlerThread.start();
                if (f7821i == null) {
                    FileObserverC0010a fileObserverC0010a = new FileObserverC0010a(UMFrUtils.getEnvelopeDirPath(context));
                    f7821i = fileObserverC0010a;
                    fileObserverC0010a.startWatching();
                    ULog.d("--->>> FileMonitor has already started!");
                }
                j();
                if (f7815b == null) {
                    f7815b = new Handler(f7814a.getLooper()) { // from class: com.umeng.commonsdk.framework.a.3
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            int i3 = message.what;
                            if (i3 == 273) {
                                ULog.d("--->>> handleMessage: recv MSG_PROCESS_NEXT msg.");
                                try {
                                    a.f7826o.tryLock(1L, TimeUnit.SECONDS);
                                    try {
                                        a.n();
                                    } catch (Throwable unused) {
                                    }
                                    a.f7826o.unlock();
                                    return;
                                } catch (Throwable unused2) {
                                    return;
                                }
                            }
                            if (i3 == a.f) {
                                a.l();
                            } else {
                                if (i3 != 512) {
                                    return;
                                }
                                a.m();
                            }
                        }
                    };
                }
                ImprintHandler.getImprintService(context).registImprintCallback(f7827p, this);
                ImprintHandler.getImprintService(context).registImprintCallback(f7828q, this);
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
    }

    public static int b() {
        int i3;
        synchronized (f7834w) {
            i3 = f7833v;
        }
        return i3;
    }

    public static void c() {
    }

    public static void d() {
        if (f7826o.tryLock()) {
            try {
                b(273);
            } finally {
                f7826o.unlock();
            }
        }
    }

    public static void e() {
        a(f, BluetoothConstant.DEFAULT_SEND_CMD_TIMEOUT);
    }

    private void j() {
        synchronized (f7834w) {
            try {
                if ("11".equals(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f7827p, ""))) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                    f7829r = true;
                    f7833v = 15;
                    int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f7828q, "15")).intValue();
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + iIntValue);
                    if (iIntValue < 3 || iIntValue > f7832u) {
                        f7833v = 15;
                    } else {
                        f7833v = iIntValue * LicenseUtil.VALIDATE_LINE;
                    }
                } else {
                    f7829r = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void k() {
        if (f7814a != null) {
            f7814a = null;
        }
        if (f7815b != null) {
            f7815b = null;
        }
        if (f7816c != null) {
            f7816c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l() {
        int size;
        synchronized (f7825n) {
            try {
                ArrayList<UMSenderStateNotify> arrayList = m;
                if (arrayList != null && (size = arrayList.size()) > 0) {
                    for (int i3 = 0; i3 < size; i3++) {
                        m.get(i3).onSenderIdle();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n() {
        ULog.d("--->>> handleProcessNext: Enter...");
        if (f7824l) {
            Context appContext = UMModuleRegister.getAppContext();
            try {
                if (UMFrUtils.envelopeFileNumber(appContext) > 0) {
                    ULog.d("--->>> The envelope file exists.");
                    if (UMFrUtils.envelopeFileNumber(appContext) > 200) {
                        ULog.d("--->>> Number of envelope files is greater than 200, remove old files first.");
                        UMFrUtils.removeRedundantEnvelopeFiles(appContext, 200);
                    }
                    File envelopeFile = UMFrUtils.getEnvelopeFile(appContext);
                    if (envelopeFile != null) {
                        String path = envelopeFile.getPath();
                        ULog.d("--->>> Ready to send envelope file [" + path + "].");
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> send envelope file [ " + path + "].");
                        if (!new c(appContext).a(envelopeFile)) {
                            ULog.d("--->>> Send envelope file failed, abandon and wait next trigger!");
                            return;
                        }
                        ULog.d("--->>> Send envelope file success, delete it.");
                        if (!UMFrUtils.removeEnvelopeFile(envelopeFile)) {
                            ULog.d("--->>> Failed to delete already processed file. We try again after delete failed.");
                            UMFrUtils.removeEnvelopeFile(envelopeFile);
                        }
                        c(273);
                        return;
                    }
                }
                e();
            } catch (Throwable th) {
                UMCrashManager.reportCrash(appContext, th);
            }
        }
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        synchronized (f7834w) {
            try {
                if (f7827p.equals(str)) {
                    if ("11".equals(str2)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                        f7829r = true;
                    } else {
                        f7829r = false;
                    }
                }
                if (f7828q.equals(str)) {
                    int iIntValue = Integer.valueOf(str2).intValue();
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + iIntValue);
                    if (iIntValue < 3 || iIntValue > f7832u) {
                        f7833v = bh.f7155b;
                    } else {
                        f7833v = iIntValue * LicenseUtil.VALIDATE_LINE;
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> really set report_interval value to: " + f7833v);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(Context context) {
        if (f7822j != null || context == null) {
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        f7822j = connectivityManager;
        if (connectivityManager != null) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> createCMIfNeeded:注册网络状态监听器。");
            b(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(int i3) {
        Handler handler;
        if (!f7824l || (handler = f7815b) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i3;
        f7815b.sendMessage(messageObtainMessage);
    }

    @SuppressLint({"NewApi", "MissingPermission"})
    public static void b(Context context) {
        if (context == null) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> registerNetReceiver: context is null, registerNetReceiver failed.");
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (DeviceConfig.checkPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
                NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).addTransportType(1).build();
                if (f7822j != null) {
                    final Context applicationContext = context.getApplicationContext();
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 注册网络状态监听器:registerNetworkCallback");
                    f7822j.registerNetworkCallback(networkRequestBuild, new ConnectivityManager.NetworkCallback() { // from class: com.umeng.commonsdk.framework.a.1
                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public void onAvailable(Network network) {
                            Context context2 = applicationContext;
                            UMWorkDispatch.sendEvent(context2, com.umeng.commonsdk.internal.a.E, b.a(context2).a(), null);
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                            super.onCapabilitiesChanged(network, networkCapabilities);
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public void onLost(Network network) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onLost");
                            Context context2 = applicationContext;
                            UMWorkDispatch.sendEvent(context2, com.umeng.commonsdk.internal.a.E, b.a(context2).a(), null, DeviceReconnectManagerModify.f5836l);
                        }
                    });
                    return;
                }
                return;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> ACCESS_NETWORK_STATE permission access denied.");
            return;
        }
        if (DeviceConfig.checkPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
            if (f7822j == null || f7823k != null) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            f7823k = intentFilter;
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            if (f7835x != null) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 注册网络状态监听器:registerReceiver");
                context.registerReceiver(f7835x, f7823k);
                return;
            }
            return;
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> ACCESS_NETWORK_STATE permission access denied.");
    }

    public static void a(UMSenderStateNotify uMSenderStateNotify) {
        synchronized (f7825n) {
            try {
                if (m == null) {
                    m = new ArrayList<>();
                }
                if (uMSenderStateNotify != null) {
                    for (int i3 = 0; i3 < m.size(); i3++) {
                        if (uMSenderStateNotify == m.get(i3)) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> addConnStateObserver: input item has exist.");
                            return;
                        }
                    }
                    m.add(uMSenderStateNotify);
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(UMModuleRegister.getAppContext(), th);
            }
        }
    }

    public static boolean a() {
        boolean z4;
        synchronized (f7834w) {
            z4 = f7829r;
        }
        return z4;
    }

    public static void a(boolean z4) {
        int size;
        f7824l = z4;
        if (z4) {
            synchronized (f7825n) {
                try {
                    ArrayList<UMSenderStateNotify> arrayList = m;
                    if (arrayList != null && (size = arrayList.size()) > 0) {
                        for (int i3 = 0; i3 < size; i3++) {
                            m.get(i3).onConnectionAvailable();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            UMRTLog.e(UMRTLog.RTLOG_TAG, "网络状态通知：尝试发送 MSG_PROCESS_NEXT");
            d();
            return;
        }
        ULog.i("--->>> network disconnected.");
        f7824l = false;
    }

    private static void b(int i3) {
        Handler handler;
        if (!f7824l || (handler = f7815b) == null || handler.hasMessages(i3)) {
            return;
        }
        Message messageObtainMessage = f7815b.obtainMessage();
        messageObtainMessage.what = i3;
        f7815b.sendMessage(messageObtainMessage);
    }

    private static void a(int i3, long j2) {
        Handler handler;
        if (!f7824l || (handler = f7815b) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i3;
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> sendMsgDelayed: " + j2);
        f7815b.sendMessageDelayed(messageObtainMessage, j2);
    }

    private static void a(int i3, int i6) {
        Handler handler;
        if (!f7824l || (handler = f7815b) == null) {
            return;
        }
        handler.removeMessages(i3);
        Message messageObtainMessage = f7815b.obtainMessage();
        messageObtainMessage.what = i3;
        f7815b.sendMessageDelayed(messageObtainMessage, i6);
    }
}
