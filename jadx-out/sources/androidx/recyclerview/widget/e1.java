package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class e1 extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s1 f2138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f2139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2141d;

    public e1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2139b = new Rect();
        this.f2140c = true;
        this.f2141d = false;
    }

    public e1(int i3, int i6) {
        super(i3, i6);
        this.f2139b = new Rect();
        this.f2140c = true;
        this.f2141d = false;
    }

    public e1(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f2139b = new Rect();
        this.f2140c = true;
        this.f2141d = false;
    }

    public e1(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f2139b = new Rect();
        this.f2140c = true;
        this.f2141d = false;
    }

    public e1(e1 e1Var) {
        super((ViewGroup.LayoutParams) e1Var);
        this.f2139b = new Rect();
        this.f2140c = true;
        this.f2141d = false;
    }
}
