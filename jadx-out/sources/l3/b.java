package l3;

import android.os.Build;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import c3.m;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f8939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f8940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f8941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f8942d;

    static {
        Method method;
        Method method2;
        Method method3;
        Class cls = Integer.TYPE;
        Process.myUid();
        Method method4 = null;
        try {
            method = WorkSource.class.getMethod("add", cls);
        } catch (Exception unused) {
            method = null;
        }
        f8939a = method;
        try {
            method2 = WorkSource.class.getMethod("add", cls, String.class);
        } catch (Exception unused2) {
            method2 = null;
        }
        f8940b = method2;
        try {
            method3 = WorkSource.class.getMethod("size", null);
        } catch (Exception unused3) {
            method3 = null;
        }
        f8941c = method3;
        try {
            WorkSource.class.getMethod("get", cls);
        } catch (Exception unused4) {
        }
        try {
            WorkSource.class.getMethod("getName", cls);
        } catch (Exception unused5) {
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                WorkSource.class.getMethod("createWorkChain", null);
            } catch (Exception e7) {
                Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e7);
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", cls, String.class);
            } catch (Exception e8) {
                Log.w("WorkSourceUtil", "Missing WorkChain class", e8);
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                method4 = WorkSource.class.getMethod("isEmpty", null);
                method4.setAccessible(true);
            } catch (Exception unused6) {
            }
        }
        f8942d = method4;
    }

    public static boolean a(WorkSource workSource) {
        int iIntValue;
        Method method = f8942d;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(workSource, null);
                m.d(objInvoke);
                return ((Boolean) objInvoke).booleanValue();
            } catch (Exception e7) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e7);
            }
        }
        Method method2 = f8941c;
        if (method2 != null) {
            try {
                Object objInvoke2 = method2.invoke(workSource, null);
                m.d(objInvoke2);
                iIntValue = ((Integer) objInvoke2).intValue();
            } catch (Exception e8) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e8);
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        return iIntValue == 0;
    }
}
