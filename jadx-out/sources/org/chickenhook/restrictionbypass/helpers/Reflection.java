package org.chickenhook.restrictionbypass.helpers;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class Reflection {
    public static <T> T getReflective(Object obj, String str) throws IllegalAccessException, NoSuchFieldException {
        return (T) getReflective(obj, obj.getClass(), str);
    }

    public static void setReflective(Object obj, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException {
        setReflective(obj, obj.getClass(), str, obj2);
    }

    public static <T> T getReflective(Object obj, Class<?> cls, String str) throws IllegalAccessException, NoSuchFieldException {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        return (T) declaredField.get(obj);
    }

    public static void setReflective(Object obj, Class<?> cls, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        declaredField.set(obj, obj2);
    }
}
