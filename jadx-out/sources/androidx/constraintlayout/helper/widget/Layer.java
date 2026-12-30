package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.constraintlayout.widget.q;
import u.d;

/* JADX INFO: loaded from: classes.dex */
public class Layer extends ConstraintHelper {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1043i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1044j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ConstraintLayout f1045k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1046l;
    public float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1047n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f1048o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1049p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1050q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f1051r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f1052s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f1053t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View[] f1054u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f1055v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f1056w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1057x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1058y;

    public Layer(Context context) {
        super(context);
        this.f1042h = Float.NaN;
        this.f1043i = Float.NaN;
        this.f1044j = Float.NaN;
        this.f1046l = 1.0f;
        this.m = 1.0f;
        this.f1047n = Float.NaN;
        this.f1048o = Float.NaN;
        this.f1049p = Float.NaN;
        this.f1050q = Float.NaN;
        this.f1051r = Float.NaN;
        this.f1052s = Float.NaN;
        this.f1053t = true;
        this.f1054u = null;
        this.f1055v = 0.0f;
        this.f1056w = 0.0f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f1392b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 6) {
                    this.f1057x = true;
                } else if (index == 13) {
                    this.f1058y = true;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void j() {
        n();
        this.f1047n = Float.NaN;
        this.f1048o = Float.NaN;
        d dVar = ((c) getLayoutParams()).f1277l0;
        dVar.z(0);
        dVar.w(0);
        m();
        layout(((int) this.f1051r) - getPaddingLeft(), ((int) this.f1052s) - getPaddingTop(), getPaddingRight() + ((int) this.f1049p), getPaddingBottom() + ((int) this.f1050q));
        if (Float.isNaN(this.f1044j)) {
            return;
        }
        o();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void k(ConstraintLayout constraintLayout) {
        this.f1045k = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.f1044j = rotation;
        } else {
            if (Float.isNaN(this.f1044j)) {
                return;
            }
            this.f1044j = rotation;
        }
    }

    public final void m() {
        if (this.f1045k == null) {
            return;
        }
        if (this.f1053t || Float.isNaN(this.f1047n) || Float.isNaN(this.f1048o)) {
            if (!Float.isNaN(this.f1042h) && !Float.isNaN(this.f1043i)) {
                this.f1048o = this.f1043i;
                this.f1047n = this.f1042h;
                return;
            }
            View[] viewArrF = f(this.f1045k);
            int left = viewArrF[0].getLeft();
            int top = viewArrF[0].getTop();
            int right = viewArrF[0].getRight();
            int bottom = viewArrF[0].getBottom();
            for (int i3 = 0; i3 < this.f1238b; i3++) {
                View view = viewArrF[i3];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.f1049p = right;
            this.f1050q = bottom;
            this.f1051r = left;
            this.f1052s = top;
            if (Float.isNaN(this.f1042h)) {
                this.f1047n = (left + right) / 2;
            } else {
                this.f1047n = this.f1042h;
            }
            if (Float.isNaN(this.f1043i)) {
                this.f1048o = (top + bottom) / 2;
            } else {
                this.f1048o = this.f1043i;
            }
        }
    }

    public final void n() {
        int i3;
        if (this.f1045k == null || (i3 = this.f1238b) == 0) {
            return;
        }
        View[] viewArr = this.f1054u;
        if (viewArr == null || viewArr.length != i3) {
            this.f1054u = new View[i3];
        }
        for (int i6 = 0; i6 < this.f1238b; i6++) {
            this.f1054u[i6] = this.f1045k.getViewById(this.f1237a[i6]);
        }
    }

    public final void o() {
        if (this.f1045k == null) {
            return;
        }
        if (this.f1054u == null) {
            n();
        }
        m();
        double radians = Math.toRadians(this.f1044j);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f = this.f1046l;
        float f3 = f * fCos;
        float f7 = this.m;
        float f8 = (-f7) * fSin;
        float f9 = f * fSin;
        float f10 = f7 * fCos;
        for (int i3 = 0; i3 < this.f1238b; i3++) {
            View view = this.f1054u[i3];
            int right = (view.getRight() + view.getLeft()) / 2;
            int bottom = (view.getBottom() + view.getTop()) / 2;
            float f11 = right - this.f1047n;
            float f12 = bottom - this.f1048o;
            float f13 = (((f8 * f12) + (f3 * f11)) - f11) + this.f1055v;
            float f14 = (((f10 * f12) + (f11 * f9)) - f12) + this.f1056w;
            view.setTranslationX(f13);
            view.setTranslationY(f14);
            view.setScaleY(this.m);
            view.setScaleX(this.f1046l);
            view.setRotation(this.f1044j);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1045k = (ConstraintLayout) getParent();
        if (this.f1057x || this.f1058y) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i3 = 0; i3 < this.f1238b; i3++) {
                View viewById = this.f1045k.getViewById(this.f1237a[i3]);
                if (viewById != null) {
                    if (this.f1057x) {
                        viewById.setVisibility(visibility);
                    }
                    if (this.f1058y && elevation > 0.0f) {
                        viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        c();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.f1042h = f;
        o();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.f1043i = f;
        o();
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this.f1044j = f;
        o();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.f1046l = f;
        o();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.m = f;
        o();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.f1055v = f;
        o();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.f1056w = f;
        o();
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        c();
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1042h = Float.NaN;
        this.f1043i = Float.NaN;
        this.f1044j = Float.NaN;
        this.f1046l = 1.0f;
        this.m = 1.0f;
        this.f1047n = Float.NaN;
        this.f1048o = Float.NaN;
        this.f1049p = Float.NaN;
        this.f1050q = Float.NaN;
        this.f1051r = Float.NaN;
        this.f1052s = Float.NaN;
        this.f1053t = true;
        this.f1054u = null;
        this.f1055v = 0.0f;
        this.f1056w = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f1042h = Float.NaN;
        this.f1043i = Float.NaN;
        this.f1044j = Float.NaN;
        this.f1046l = 1.0f;
        this.m = 1.0f;
        this.f1047n = Float.NaN;
        this.f1048o = Float.NaN;
        this.f1049p = Float.NaN;
        this.f1050q = Float.NaN;
        this.f1051r = Float.NaN;
        this.f1052s = Float.NaN;
        this.f1053t = true;
        this.f1054u = null;
        this.f1055v = 0.0f;
        this.f1056w = 0.0f;
    }
}
