package androidx.appcompat.widget;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends d0.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f952i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ WeakReference f953j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ z0 f954k;

    public u0(z0 z0Var, int i3, int i6, WeakReference weakReference) {
        this.f954k = z0Var;
        this.f951h = i3;
        this.f952i = i6;
        this.f953j = weakReference;
    }

    @Override // d0.b
    public final void g(int i3) {
    }

    @Override // d0.b
    public final void h(Typeface typeface) {
        int i3;
        if (Build.VERSION.SDK_INT >= 28 && (i3 = this.f951h) != -1) {
            typeface = y0.a(typeface, i3, (this.f952i & 2) != 0);
        }
        z0 z0Var = this.f954k;
        if (z0Var.m) {
            z0Var.f1018l = typeface;
            TextView textView = (TextView) this.f953j.get();
            if (textView != null) {
                WeakHashMap weakHashMap = n0.a1.f9068a;
                if (n0.l0.b(textView)) {
                    textView.post(new androidx.activity.d(textView, typeface, z0Var.f1016j));
                } else {
                    textView.setTypeface(typeface, z0Var.f1016j);
                }
            }
        }
    }
}
