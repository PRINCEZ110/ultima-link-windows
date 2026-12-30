package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h1 f1723a = new h1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j1 f1724b;

    static {
        j1 j1Var = null;
        try {
            j1Var = (j1) m1.k.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1724b = j1Var;
    }

    public static void a(Fragment fragment, Fragment fragment2, boolean z4) {
        if (z4) {
            fragment2.getEnterTransitionCallback();
        } else {
            fragment.getEnterTransitionCallback();
        }
    }

    public static void b(int i3, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i3);
        }
    }
}
