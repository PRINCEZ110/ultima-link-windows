package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f1940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f1941b;

    static {
        List listAsList = Arrays.asList(Application.class, h0.class);
        s5.d.d(listAsList, "asList(this)");
        f1940a = listAsList;
        List listSingletonList = Collections.singletonList(h0.class);
        s5.d.d(listSingletonList, "singletonList(element)");
        f1941b = listSingletonList;
    }

    public static final Constructor a(List list, Class cls) {
        List listSingletonList;
        s5.d.e(list, com.umeng.ccg.a.f7641x);
        Constructor<?>[] constructors = cls.getConstructors();
        s5.d.d(constructors, "modelClass.constructors");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            s5.d.d(parameterTypes, "constructor.parameterTypes");
            int length = parameterTypes.length;
            if (length == 0) {
                listSingletonList = EmptyList.f8888a;
            } else if (length != 1) {
                listSingletonList = new ArrayList(new l5.c(0, parameterTypes));
            } else {
                listSingletonList = Collections.singletonList(parameterTypes[0]);
                s5.d.d(listSingletonList, "singletonList(element)");
            }
            if (list.equals(listSingletonList)) {
                return constructor;
            }
            if (list.size() == listSingletonList.size() && listSingletonList.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final n0 b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (n0) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("Failed to access " + cls, e7);
        } catch (InstantiationException e8) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e8);
        } catch (InvocationTargetException e9) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e9.getCause());
        }
    }
}
