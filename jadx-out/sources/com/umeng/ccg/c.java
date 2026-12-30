package com.umeng.ccg;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Handler f7650a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7651b = 101;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7652c = 102;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f7653d = 103;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7654e = 104;
    public static final int f = 105;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f7655g = 106;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f7656h = 107;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f7657i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f7658j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f7659k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f7660l = 201;
    public static final int m = 202;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f7661n = 203;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f7662o = 301;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f7663p = 302;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f7664q = 303;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f7665r = 304;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f7666s = 305;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static HandlerThread f7667t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static HashMap<Integer, a> f7668u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f7669v = 256;

    public interface a {
        void a(Object obj, int i3);
    }

    private c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Message message) {
        int i3 = message.arg1;
        Object obj = message.obj;
        Integer numValueOf = Integer.valueOf(i3 / 100);
        HashMap<Integer, a> map = f7668u;
        if (map == null) {
            return;
        }
        a aVar = map.containsKey(numValueOf) ? f7668u.get(numValueOf) : null;
        if (aVar != null) {
            aVar.a(obj, i3);
        }
    }

    public static void a(Context context, int i3, int i6, a aVar, Object obj, long j2) {
        if (context == null || aVar == null) {
            return;
        }
        if (f7668u == null) {
            f7668u = new HashMap<>();
        }
        Integer numValueOf = Integer.valueOf(i6 / 100);
        if (!f7668u.containsKey(numValueOf)) {
            f7668u.put(numValueOf, aVar);
        }
        if (f7667t == null || f7650a == null) {
            a();
        }
        try {
            Handler handler = f7650a;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = i3;
                messageObtainMessage.arg1 = i6;
                messageObtainMessage.obj = obj;
                f7650a.sendMessageDelayed(messageObtainMessage, j2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, int i3, a aVar, Object obj) {
        a(context, 256, i3, aVar, obj, 0L);
    }

    public static void a(Context context, int i3, a aVar, Object obj, long j2) {
        a(context, 256, i3, aVar, obj, j2);
    }

    private static synchronized void a() {
        try {
            if (f7667t == null) {
                HandlerThread handlerThread = new HandlerThread("ccg_dispatch");
                f7667t = handlerThread;
                handlerThread.start();
                if (f7650a == null) {
                    f7650a = new Handler(f7667t.getLooper()) { // from class: com.umeng.ccg.c.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            if (message.what != 256) {
                                return;
                            }
                            c.b(message);
                        }
                    };
                }
            }
        } catch (Throwable unused) {
        }
    }
}
