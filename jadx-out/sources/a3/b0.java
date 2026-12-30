package a3;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.material.appbar.AppBarLayout;
import n0.i0;
import n0.n1;
import n0.s1;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f81b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f82c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f83d;

    public /* synthetic */ b0() {
        this.f80a = 3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        OverScroller overScroller;
        switch (this.f80a) {
            case 0:
                LifecycleCallback lifecycleCallback = (LifecycleCallback) this.f81b;
                c0 c0Var = (c0) this.f83d;
                if (c0Var.f103b > 0) {
                    Bundle bundle = c0Var.f104c;
                    lifecycleCallback.d(bundle != null ? bundle.getBundle((String) this.f82c) : null);
                }
                if (c0Var.f103b >= 2) {
                    lifecycleCallback.g();
                }
                if (c0Var.f103b >= 3) {
                    lifecycleCallback.e();
                }
                if (c0Var.f103b >= 4) {
                    lifecycleCallback.h();
                }
                break;
            case 1:
                LifecycleCallback lifecycleCallback2 = (LifecycleCallback) this.f81b;
                d0 d0Var = (d0) this.f83d;
                if (d0Var.f107b > 0) {
                    Bundle bundle2 = d0Var.f108c;
                    lifecycleCallback2.d(bundle2 != null ? bundle2.getBundle((String) this.f82c) : null);
                }
                if (d0Var.f107b >= 2) {
                    lifecycleCallback2.g();
                }
                if (d0Var.f107b >= 3) {
                    lifecycleCallback2.e();
                }
                if (d0Var.f107b >= 4) {
                    lifecycleCallback2.h();
                }
                break;
            case 2:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f81b;
                b4.i iVar = (b4.i) this.f83d;
                View view = (View) this.f82c;
                if (view != null && (overScroller = iVar.f2662d) != null) {
                    if (!overScroller.computeScrollOffset()) {
                        AppBarLayout appBarLayout = (AppBarLayout) view;
                        ((AppBarLayout.BaseBehavior) iVar).C(coordinatorLayout, appBarLayout);
                        if (appBarLayout.f3927l) {
                            appBarLayout.f(appBarLayout.g(AppBarLayout.BaseBehavior.z(coordinatorLayout)));
                        }
                    } else {
                        iVar.w(coordinatorLayout, view, iVar.f2662d.getCurrY());
                        i0.m(view, this);
                    }
                    break;
                }
                break;
            case 3:
                try {
                    objCall = ((k0.c) this.f81b).call();
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.f83d).post(new a0.g(9, (k0.d) this.f82c, objCall));
                break;
            default:
                n1.h((View) this.f81b, (a0.u) this.f82c);
                ((ValueAnimator) this.f83d).start();
                break;
        }
    }

    public /* synthetic */ b0(Object obj, Object obj2, Object obj3, int i3) {
        this.f80a = i3;
        this.f83d = obj;
        this.f81b = obj2;
        this.f82c = obj3;
    }

    public b0(View view, s1 s1Var, a0.u uVar, ValueAnimator valueAnimator) {
        this.f80a = 4;
        this.f81b = view;
        this.f82c = uVar;
        this.f83d = valueAnimator;
    }
}
