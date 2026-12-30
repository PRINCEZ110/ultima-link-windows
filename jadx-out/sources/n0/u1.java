package n0;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class u1 extends y1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f9141e = null;
    public static boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Constructor f9142g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f9143h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WindowInsets f9144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e0.c f9145d;

    public u1() {
        this.f9144c = i();
    }

    private static WindowInsets i() {
        if (!f) {
            try {
                f9141e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e7) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e7);
            }
            f = true;
        }
        Field field = f9141e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e8) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e8);
            }
        }
        if (!f9143h) {
            try {
                f9142g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e9) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e9);
            }
            f9143h = true;
        }
        Constructor constructor = f9142g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e10) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e10);
            }
        }
        return null;
    }

    @Override // n0.y1
    public g2 b() {
        a();
        g2 g2VarH = g2.h(null, this.f9144c);
        e0.c[] cVarArr = this.f9154b;
        e2 e2Var = g2VarH.f9096a;
        e2Var.o(cVarArr);
        e2Var.q(this.f9145d);
        return g2VarH;
    }

    @Override // n0.y1
    public void e(e0.c cVar) {
        this.f9145d = cVar;
    }

    @Override // n0.y1
    public void g(e0.c cVar) {
        WindowInsets windowInsets = this.f9144c;
        if (windowInsets != null) {
            this.f9144c = windowInsets.replaceSystemWindowInsets(cVar.f8373a, cVar.f8374b, cVar.f8375c, cVar.f8376d);
        }
    }

    public u1(g2 g2Var) {
        super(g2Var);
        this.f9144c = g2Var.g();
    }
}
