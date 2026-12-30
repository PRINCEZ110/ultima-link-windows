package t1;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;

/* JADX INFO: loaded from: classes.dex */
public final class t extends b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final z1.b f10319r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f10320s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f10321t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final u1.f f10322u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public u1.r f10323v;

    /* JADX WARN: Illegal instructions before constructor call */
    public t(w wVar, z1.b bVar, y1.o oVar) {
        int iOrdinal = oVar.f10889g.ordinal();
        Paint.Cap cap = iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iOrdinal2 = oVar.f10890h.ordinal();
        super(wVar, bVar, cap, iOrdinal2 != 0 ? iOrdinal2 != 1 ? iOrdinal2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, oVar.f10891i, oVar.f10888e, oVar.f, oVar.f10886c, oVar.f10885b);
        this.f10319r = bVar;
        this.f10320s = oVar.f10884a;
        this.f10321t = oVar.f10892j;
        u1.e eVarA = oVar.f10887d.a();
        this.f10322u = (u1.f) eVarA;
        eVarA.a(this);
        bVar.d(eVarA);
    }

    @Override // t1.b, t1.f
    public final void e(Canvas canvas, Matrix matrix, int i3) {
        if (this.f10321t) {
            return;
        }
        u1.f fVar = this.f10322u;
        int iL = fVar.l(fVar.b(), fVar.d());
        s1.a aVar = this.f10209i;
        aVar.setColor(iL);
        u1.r rVar = this.f10323v;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.f());
        }
        super.e(canvas, matrix, i3);
    }

    @Override // t1.b, w1.f
    public final void g(a0.u uVar, Object obj) {
        super.g(uVar, obj);
        PointF pointF = z.f3114a;
        u1.f fVar = this.f10322u;
        if (obj == 2) {
            fVar.k(uVar);
            return;
        }
        if (obj == z.F) {
            u1.r rVar = this.f10323v;
            z1.b bVar = this.f10319r;
            if (rVar != null) {
                bVar.p(rVar);
            }
            u1.r rVar2 = new u1.r(uVar, null);
            this.f10323v = rVar2;
            rVar2.a(this);
            bVar.d(fVar);
        }
    }

    @Override // t1.d
    public final String getName() {
        return this.f10320s;
    }
}
