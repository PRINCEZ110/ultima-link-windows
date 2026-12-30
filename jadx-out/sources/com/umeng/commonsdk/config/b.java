package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, Boolean> f7723a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f7724b = new Object();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f7725a = new b();

        private a() {
        }
    }

    public static b b() {
        return a.f7725a;
    }

    public void a() {
        synchronized (f7724b) {
            f7723a.clear();
        }
    }

    private b() {
    }

    public static boolean a(String str) {
        if (!d.a(str)) {
            return false;
        }
        synchronized (f7724b) {
            try {
                if (!f7723a.containsKey(str)) {
                    return true;
                }
                return f7723a.get(str).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.umeng.commonsdk.config.f
    public void a(String str, Boolean bool) {
        if (d.a(str)) {
            synchronized (f7724b) {
                try {
                    Map<String, Boolean> map = f7723a;
                    if (map != null) {
                        map.put(str, bool);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
