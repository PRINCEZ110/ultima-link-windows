package com.umeng.ccg;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f7644a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f7645b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f7646c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile boolean f7647d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile boolean f7648e = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Map<String, Boolean> f7649g = new HashMap();
    private static Object f = new Object();

    public static boolean a() {
        boolean z4;
        synchronized (f) {
            z4 = f7644a;
        }
        return z4;
    }

    public static boolean b() {
        boolean z4;
        synchronized (f) {
            z4 = f7645b;
        }
        return z4;
    }

    public static boolean c() {
        boolean z4;
        synchronized (f) {
            z4 = f7646c;
        }
        return z4;
    }

    public static boolean d() {
        boolean z4;
        synchronized (f) {
            z4 = f7647d;
        }
        return z4;
    }

    public static void a(boolean z4) {
        synchronized (f) {
            f7647d = z4;
            f7649g.put(a.f7624e, Boolean.valueOf(z4));
        }
    }

    public static void b(boolean z4) {
        synchronized (f) {
            f7648e = z4;
            f7649g.put(a.f7627i, Boolean.valueOf(z4));
        }
    }

    public static boolean a(String str) {
        boolean zBooleanValue;
        synchronized (f) {
            try {
                zBooleanValue = f7649g.containsKey(str) ? f7649g.get(str).booleanValue() : true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }
}
