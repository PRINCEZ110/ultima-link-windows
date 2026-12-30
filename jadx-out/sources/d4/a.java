package d4;

import a0.g;
import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.j0;

/* JADX INFO: loaded from: classes.dex */
public final class a extends m2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8343i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f8344j;

    public a(SwipeDismissBehavior swipeDismissBehavior) {
        this.f8344j = swipeDismissBehavior;
    }

    @Override // m2.a
    public final void J(View view, int i3) {
        this.f8343i = i3;
        this.f8342h = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.f8344j;
            swipeDismissBehavior.f4018c = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f4018c = false;
        }
    }

    @Override // m2.a
    public final void L(View view, int i3, int i6) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f8344j;
        float f = width * swipeDismissBehavior.f4020e;
        float width2 = view.getWidth() * swipeDismissBehavior.f;
        float fAbs = Math.abs(i3 - this.f8342h);
        if (fAbs <= f) {
            view.setAlpha(1.0f);
        } else if (fAbs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f) / (width2 - f))), 1.0f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    @Override // m2.a
    public final void M(View view, float f, float f3) {
        int i3;
        int left;
        int i6;
        this.f8343i = -1;
        int width = view.getWidth();
        boolean z4 = false;
        SwipeDismissBehavior swipeDismissBehavior = this.f8344j;
        if (f != 0.0f) {
            WeakHashMap weakHashMap = a1.f9068a;
            boolean z6 = j0.d(view) == 1;
            int i7 = swipeDismissBehavior.f4019d;
            if (i7 != 2 && (i7 != 0 ? i7 != 1 || (!z6 ? f < 0.0f : f > 0.0f) : !z6 ? f > 0.0f : f < 0.0f)) {
                i3 = this.f8342h;
            } else {
                if (f >= 0.0f) {
                    left = view.getLeft();
                    i6 = this.f8342h;
                    if (left < i6) {
                        i3 = this.f8342h - width;
                    } else {
                        i3 = i6 + width;
                    }
                } else {
                    i3 = this.f8342h - width;
                }
                z4 = true;
            }
        } else {
            if (Math.abs(view.getLeft() - this.f8342h) >= Math.round(view.getWidth() * 0.5f)) {
                if (f >= 0.0f) {
                    left = view.getLeft();
                    i6 = this.f8342h;
                    if (left < i6) {
                        i3 = this.f8342h - width;
                    } else {
                        i3 = i6 + width;
                    }
                } else {
                    i3 = this.f8342h - width;
                }
                z4 = true;
            } else {
                i3 = this.f8342h;
            }
        }
        if (swipeDismissBehavior.f4016a.q(i3, view.getTop())) {
            g gVar = new g(swipeDismissBehavior, view, z4);
            WeakHashMap weakHashMap2 = a1.f9068a;
            i0.m(view, gVar);
        }
    }

    @Override // m2.a
    public final boolean Q(View view, int i3) {
        int i6 = this.f8343i;
        return (i6 == -1 || i6 == i3) && this.f8344j.s(view);
    }

    @Override // m2.a
    public final int e(View view, int i3) {
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = a1.f9068a;
        boolean z4 = j0.d(view) == 1;
        int i6 = this.f8344j.f4019d;
        if (i6 == 0) {
            if (z4) {
                width = this.f8342h - view.getWidth();
                width2 = this.f8342h;
            } else {
                width = this.f8342h;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i6 != 1) {
            width = this.f8342h - view.getWidth();
            width2 = view.getWidth() + this.f8342h;
        } else if (z4) {
            width = this.f8342h;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.f8342h - view.getWidth();
            width2 = this.f8342h;
        }
        return Math.min(Math.max(width, i3), width2);
    }

    @Override // m2.a
    public final int f(View view, int i3) {
        return view.getTop();
    }

    @Override // m2.a
    public final int y(View view) {
        return view.getWidth();
    }

    @Override // m2.a
    public final void K(int i3) {
    }
}
