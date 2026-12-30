package androidx.emoji2.text;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.n0;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1587c;

    public g(d1 d1Var) {
        this.f1585a = Integer.MIN_VALUE;
        this.f1587c = new Rect();
        this.f1586b = d1Var;
    }

    public static g a(d1 d1Var, int i3) {
        if (i3 == 0) {
            return new n0(d1Var, 0);
        }
        if (i3 == 1) {
            return new n0(d1Var, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m(View view);

    public abstract int n(View view);

    public abstract void o(int i3);

    public g(j jVar) {
        this.f1585a = 0;
        this.f1587c = new d();
        this.f1586b = jVar;
    }
}
