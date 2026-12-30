package n0;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g2 f9117a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f9118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f9119c;

    public n0(View view, y yVar) {
        this.f9118b = view;
        this.f9119c = yVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        g2 g2VarH = g2.h(view, windowInsets);
        int i3 = Build.VERSION.SDK_INT;
        y yVar = this.f9119c;
        if (i3 < 30) {
            o0.a(windowInsets, this.f9118b);
            if (g2VarH.equals(this.f9117a)) {
                return yVar.g(view, g2VarH).g();
            }
        }
        this.f9117a = g2VarH;
        g2 g2VarG = yVar.g(view, g2VarH);
        if (i3 >= 30) {
            return g2VarG.g();
        }
        WeakHashMap weakHashMap = a1.f9068a;
        m0.c(view);
        return g2VarG.g();
    }
}
