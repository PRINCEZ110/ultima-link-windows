package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends j0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f2242q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f2243r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0(Object obj, Context context, int i3) {
        super(context);
        this.f2242q = i3;
        this.f2243r = obj;
    }

    @Override // androidx.recyclerview.widget.j0
    public int b(View view, int i3) {
        switch (this.f2242q) {
            case 1:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) this.f2243r;
                return (int) (carouselLayoutManager.f4166p - carouselLayoutManager.E0(carouselLayoutManager.f4171u.f8562a, d1.E(view)));
            default:
                return super.b(view, i3);
        }
    }

    @Override // androidx.recyclerview.widget.j0
    public float c(DisplayMetrics displayMetrics) {
        switch (this.f2242q) {
            case 0:
                return 100.0f / displayMetrics.densityDpi;
            default:
                return super.c(displayMetrics);
        }
    }

    @Override // androidx.recyclerview.widget.j0
    public int d(int i3) {
        switch (this.f2242q) {
            case 0:
                return Math.min(100, super.d(i3));
            default:
                return super.d(i3);
        }
    }

    @Override // androidx.recyclerview.widget.j0
    public PointF e(int i3) {
        switch (this.f2242q) {
            case 1:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) this.f2243r;
                h4.f fVar = carouselLayoutManager.f4171u;
                if (fVar == null) {
                    return null;
                }
                return new PointF(carouselLayoutManager.E0(fVar.f8562a, i3) - carouselLayoutManager.f4166p, 0.0f);
            default:
                return super.e(i3);
        }
    }

    @Override // androidx.recyclerview.widget.j0
    public void g(View view, n1 n1Var) {
        switch (this.f2242q) {
            case 0:
                p0 p0Var = (p0) this.f2243r;
                int[] iArrB = p0Var.b(p0Var.f2256a.getLayoutManager(), view);
                int i3 = iArrB[0];
                int i6 = iArrB[1];
                int iCeil = (int) Math.ceil(((double) d(Math.max(Math.abs(i3), Math.abs(i6)))) / 0.3356d);
                if (iCeil > 0) {
                    n1Var.f2231a = i3;
                    n1Var.f2232b = i6;
                    n1Var.f2233c = iCeil;
                    n1Var.f2235e = this.f2194j;
                    n1Var.f = true;
                }
                break;
            default:
                super.g(view, n1Var);
                break;
        }
    }
}
