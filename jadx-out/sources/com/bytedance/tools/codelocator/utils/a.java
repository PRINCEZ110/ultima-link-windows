package com.bytedance.tools.codelocator.utils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f3271a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f3272b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f3273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f3274d;

    static {
        f3273c = null;
        f3274d = null;
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            f3274d = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Throwable unused) {
        }
        try {
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            f3273c = declaredMethod2;
            declaredMethod2.setAccessible(true);
        } catch (Throwable unused2) {
        }
        new HashSet<String>() { // from class: com.bytedance.tools.codelocator.utils.ReflectUtils$1
            {
                add("int");
                add("boolean");
                add("byte");
                add("float");
                add("long");
                add("double");
                add("short");
                add("char");
                add("java.lang.String");
                add("java.lang.CharSequence");
            }
        };
    }

    public static Field a(Class cls, String str) {
        String str2 = cls.getName() + "." + str;
        HashMap map = f3271a;
        if (map.containsKey(str2)) {
            return (Field) map.get(str2);
        }
        Field declaredField = null;
        while (cls != null && cls != Object.class) {
            try {
                Method method = f3273c;
                declaredField = method != null ? (Field) method.invoke(cls, str) : cls.getDeclaredField(str);
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
            }
            if (declaredField != null) {
                map.put(str2, declaredField);
                return declaredField;
            }
            cls = cls.getSuperclass();
        }
        map.put(str2, null);
        return null;
    }

    public static Method b(Class cls, String str, Class... clsArr) {
        if (str == null) {
            return null;
        }
        String str2 = cls.getName() + "." + str;
        HashMap map = f3272b;
        if (map.containsKey(str2)) {
            return (Method) map.get(str2);
        }
        Method declaredMethod = null;
        while (cls != null && cls != Object.class) {
            try {
                Method method = f3274d;
                declaredMethod = method != null ? (Method) method.invoke(cls, str, clsArr) : cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused) {
            }
            if (declaredMethod != null) {
                map.put(str2, declaredMethod);
                return declaredMethod;
            }
            cls = cls.getSuperclass();
        }
        map.put(str2, null);
        return null;
    }
}
