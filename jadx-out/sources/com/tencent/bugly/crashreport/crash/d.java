package com.tencent.bugly.crashreport.crash;

import android.content.Context;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.ae;
import com.tencent.bugly.proguard.af;
import com.tencent.bugly.proguard.v;
import com.tencent.bugly.proguard.w;
import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static af f6548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ae f6549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static com.tencent.bugly.crashreport.crash.h5.b f6550c;

    public static /* synthetic */ void a() {
        com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a();
        try {
            Class<?> cls = Class.forName("com.tencent.bugly.unity.UnityAgent");
            aVarA.getClass();
            try {
                Field declaredField = cls.getDeclaredField("sdkPackageName");
                declaredField.setAccessible(true);
                declaredField.set(null, "com.tencent.bugly");
            } catch (Exception unused) {
            }
        } catch (Throwable unused2) {
            w.a("no unity agent", new Object[0]);
        }
        try {
            Class<?> cls2 = Class.forName("com.tencent.bugly.cocos.Cocos2dxAgent");
            aVarA.getClass();
            try {
                Field declaredField2 = cls2.getDeclaredField("sdkPackageName");
                declaredField2.setAccessible(true);
                declaredField2.set(null, "com.tencent.bugly");
            } catch (Exception unused3) {
            }
        } catch (Throwable unused4) {
            w.a("no cocos agent", new Object[0]);
        }
    }

    public static void a(Context context) {
        c cVarA = c.a();
        if (cVarA == null) {
            return;
        }
        f6548a = new af(context, cVarA.f6533k, com.tencent.bugly.crashreport.common.strategy.a.a(), com.tencent.bugly.crashreport.common.info.a.a(), cVarA.f6534l);
        f6549b = new ae(context, cVarA.f6533k, com.tencent.bugly.crashreport.common.strategy.a.a(), com.tencent.bugly.crashreport.common.info.a.a(), cVarA.f6534l);
        f6550c = new com.tencent.bugly.crashreport.crash.h5.b(context, cVarA.f6533k, com.tencent.bugly.crashreport.common.strategy.a.a(), com.tencent.bugly.crashreport.common.info.a.a(), cVarA.f6534l);
        v.a().b(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.d.1
            @Override // java.lang.Runnable
            public final void run() {
                d.a();
            }
        });
    }

    public static void a(StrategyBean strategyBean) {
        if (f6549b != null) {
            boolean z4 = strategyBean.f6438i;
        }
    }

    public static void a(final Thread thread, final String str, final String str2, final String str3) {
        if (f6548a == null) {
            return;
        }
        v.a().b(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.d.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    d.f6548a.a(thread, str, str2, str3);
                } catch (Throwable th) {
                    if (!w.b(th)) {
                        th.printStackTrace();
                    }
                    w.e("u3d crash error %s %s %s", str, str2, str3);
                }
            }
        });
    }

    public static void a(final Thread thread, final int i3, final String str, final String str2, final String str3) {
        if (f6549b == null) {
            return;
        }
        v.a().b(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.d.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    d.f6549b.a(thread, i3, str, str2, str3);
                } catch (Throwable th) {
                    if (!w.b(th)) {
                        th.printStackTrace();
                    }
                    w.e("cocos2d-x crash error %s %s %s", str, str2, str3);
                }
            }
        });
    }

    public static void a(final Thread thread, final String str, final String str2, final String str3, final Map<String, String> map) {
        if (f6550c == null) {
            return;
        }
        v.a().b(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.d.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    d.f6550c.a(thread, str, str2, str3, map);
                } catch (Throwable th) {
                    if (!w.b(th)) {
                        th.printStackTrace();
                    }
                    w.e("H5 crash error %s %s %s", str, str2, str3);
                }
            }
        });
    }
}
