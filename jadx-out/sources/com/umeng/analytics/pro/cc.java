package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class cc implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map<Class<? extends bq>, Map<? extends bx, cc>> f7214d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f7216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cd f7217c;

    public cc(String str, byte b3, cd cdVar) {
        this.f7215a = str;
        this.f7216b = b3;
        this.f7217c = cdVar;
    }

    public static void a(Class<? extends bq> cls, Map<? extends bx, cc> map) {
        f7214d.put(cls, map);
    }

    public static Map<? extends bx, cc> a(Class<? extends bq> cls) {
        if (!f7214d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e7) {
                throw new RuntimeException("IllegalAccessException for TBase class: " + cls.getName() + ", message: " + e7.getMessage());
            } catch (InstantiationException e8) {
                throw new RuntimeException("InstantiationException for TBase class: " + cls.getName() + ", message: " + e8.getMessage());
            }
        }
        return f7214d.get(cls);
    }
}
