package androidx.activity;

import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.p;
import androidx.lifecycle.r;

/* JADX INFO: loaded from: classes.dex */
final class ImmLeaksCleaner implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f218a;

    @Override // androidx.lifecycle.p
    public final void b(r rVar, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event != Lifecycle$Event.ON_DESTROY) {
            return;
        }
        if (f218a == 0) {
            try {
                f218a = 2;
                InputMethodManager.class.getDeclaredField("mServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mNextServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mH").setAccessible(true);
                f218a = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f218a == 1) {
            throw null;
        }
    }
}
