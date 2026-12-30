package androidx.appcompat.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f391a = new m0(new n0());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f392b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static j0.i f393c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static j0.i f394d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f395e = null;
    public static boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p.c f396g = new p.c(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f397h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f398i = new Object();

    public static boolean c(Context context) {
        if (f395e == null) {
            try {
                int i3 = AppLocalesMetadataHolderService.f275a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), k0.a() | 128).metaData;
                if (bundle != null) {
                    f395e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f395e = Boolean.FALSE;
            }
        }
        return f395e.booleanValue();
    }

    public static void f(g0 g0Var) {
        synchronized (f397h) {
            try {
                Iterator it = f396g.iterator();
                while (true) {
                    p.g gVar = (p.g) it;
                    if (gVar.hasNext()) {
                        q qVar = (q) ((WeakReference) gVar.next()).get();
                        if (qVar == g0Var || qVar == null) {
                            gVar.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void m(int i3) {
        if (i3 != -1 && i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
            return;
        }
        if (f392b != i3) {
            f392b = i3;
            synchronized (f397h) {
                try {
                    Iterator it = f396g.iterator();
                    while (true) {
                        p.g gVar = (p.g) it;
                        if (gVar.hasNext()) {
                            q qVar = (q) ((WeakReference) gVar.next()).get();
                            if (qVar != null) {
                                ((g0) qVar).p(true, true);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void d();

    public abstract void e();

    public abstract boolean g(int i3);

    public abstract void h(int i3);

    public abstract void i(View view);

    public abstract void l(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void n(CharSequence charSequence);

    public abstract i.b o(i.a aVar);
}
