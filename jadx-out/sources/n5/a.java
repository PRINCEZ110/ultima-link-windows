package n5;

import java.lang.reflect.Method;
import s5.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f9271a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        d.d(methods, "throwableMethods");
        int length = methods.length;
        int i3 = 0;
        while (true) {
            method = null;
            if (i3 >= length) {
                break;
            }
            Method method2 = methods[i3];
            if (d.a(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                d.d(parameterTypes, "it.parameterTypes");
                if (d.a(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i3++;
        }
        f9271a = method;
        int length2 = methods.length;
        for (int i6 = 0; i6 < length2 && !d.a(methods[i6].getName(), "getSuppressed"); i6++) {
        }
    }
}
