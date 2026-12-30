package z1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.j;
import com.airbnb.lottie.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import y1.m;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b {
    public final t1.e C;
    public final c D;

    public g(w wVar, e eVar, c cVar, j jVar) {
        super(wVar, eVar);
        this.D = cVar;
        t1.e eVar2 = new t1.e(wVar, this, new m("__container", eVar.f11108a, false), jVar);
        this.C = eVar2;
        List list = Collections.EMPTY_LIST;
        eVar2.c(list, list);
    }

    @Override // z1.b, t1.f
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        super.a(rectF, matrix, z4);
        this.C.a(rectF, this.f11095n, z4);
    }

    @Override // z1.b
    public final void k(Canvas canvas, Matrix matrix, int i3) {
        this.C.e(canvas, matrix, i3);
    }

    @Override // z1.b
    public final t4.b l() {
        t4.b bVar = this.f11097p.f11128w;
        return bVar != null ? bVar : this.D.f11097p.f11128w;
    }

    @Override // z1.b
    public final b2.i m() {
        b2.i iVar = this.f11097p.f11129x;
        return iVar != null ? iVar : this.D.f11097p.f11129x;
    }

    @Override // z1.b
    public final void q(w1.e eVar, int i3, ArrayList arrayList, w1.e eVar2) {
        this.C.h(eVar, i3, arrayList, eVar2);
    }
}
