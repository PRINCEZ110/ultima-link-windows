package com.google.android.material.behavior;

import a2.c;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import d4.a;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import o0.g;
import s0.d;
import y.b;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f4016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4019d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4020e = 0.0f;
    public float f = 0.5f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f4021g = new a(this);

    @Override // y.b
    public boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zT = this.f4017b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zT = coordinatorLayout.t(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f4017b = zT;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f4017b = false;
        }
        if (zT) {
            if (this.f4016a == null) {
                this.f4016a = new d(coordinatorLayout.getContext(), coordinatorLayout, this.f4021g);
            }
            if (!this.f4018c && this.f4016a.r(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // y.b
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
        WeakHashMap weakHashMap = a1.f9068a;
        if (i0.c(view) == 0) {
            i0.s(view, 1);
            a1.m(view, 1048576);
            a1.i(view, 0);
            if (s(view)) {
                a1.n(view, g.f9370l, null, new c(16, this));
            }
        }
        return false;
    }

    @Override // y.b
    public final boolean r(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f4016a == null) {
            return false;
        }
        if (this.f4018c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f4016a.k(motionEvent);
        return true;
    }

    public boolean s(View view) {
        return true;
    }
}
