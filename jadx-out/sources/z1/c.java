package z1;

import a0.u;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.airbnb.lottie.j;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import java.util.ArrayList;
import java.util.List;
import u1.r;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {
    public u1.e C;
    public final ArrayList D;
    public final RectF E;
    public final RectF F;
    public final Paint G;
    public boolean H;

    public c(w wVar, e eVar, List list, j jVar) {
        int i3;
        b bVar;
        b cVar;
        super(wVar, eVar);
        this.D = new ArrayList();
        this.E = new RectF();
        this.F = new RectF();
        this.G = new Paint();
        this.H = true;
        x1.b bVar2 = eVar.f11124s;
        if (bVar2 != null) {
            u1.e eVarA = bVar2.a();
            this.C = eVarA;
            d(eVarA);
            this.C.a(this);
        } else {
            this.C = null;
        }
        p.e eVar2 = new p.e(jVar.f2992i.size());
        int size = list.size() - 1;
        b bVar3 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            e eVar3 = (e) list.get(size);
            int iOrdinal = eVar3.f11112e.ordinal();
            if (iOrdinal == 0) {
                cVar = new c(wVar, eVar3, (List) jVar.f2987c.get(eVar3.f11113g), jVar);
            } else if (iOrdinal == 1) {
                cVar = new d(wVar, eVar3, 1);
            } else if (iOrdinal == 2) {
                cVar = new d(wVar, eVar3, 0);
            } else if (iOrdinal == 3) {
                cVar = new f(wVar, eVar3);
            } else if (iOrdinal == 4) {
                cVar = new g(wVar, eVar3, this, jVar);
            } else if (iOrdinal != 5) {
                d2.c.b("Unknown layer type " + eVar3.f11112e);
                cVar = null;
            } else {
                cVar = new i(wVar, eVar3);
            }
            if (cVar != null) {
                eVar2.e(cVar.f11097p.f11111d, cVar);
                if (bVar3 != null) {
                    bVar3.f11100s = cVar;
                    bVar3 = null;
                } else {
                    this.D.add(0, cVar);
                    int iOrdinal2 = eVar3.f11126u.ordinal();
                    if (iOrdinal2 == 1 || iOrdinal2 == 2) {
                        bVar3 = cVar;
                    }
                }
            }
            size--;
        }
        for (i3 = 0; i3 < eVar2.g(); i3++) {
            b bVar4 = (b) eVar2.c(eVar2.d(i3), null);
            if (bVar4 != null && (bVar = (b) eVar2.c(bVar4.f11097p.f, null)) != null) {
                bVar4.f11101t = bVar;
            }
        }
    }

    @Override // z1.b, t1.f
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        super.a(rectF, matrix, z4);
        ArrayList arrayList = this.D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.E;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((b) arrayList.get(size)).a(rectF2, this.f11095n, true);
            rectF.union(rectF2);
        }
    }

    @Override // z1.b, w1.f
    public final void g(u uVar, Object obj) {
        super.g(uVar, obj);
        if (obj == z.f3137z) {
            r rVar = new r(uVar, null);
            this.C = rVar;
            rVar.a(this);
            d(this.C);
        }
    }

    @Override // z1.b
    public final void k(Canvas canvas, Matrix matrix, int i3) {
        e eVar = this.f11097p;
        float f = eVar.f11120o;
        float f3 = eVar.f11121p;
        RectF rectF = this.F;
        rectF.set(0.0f, 0.0f, f, f3);
        matrix.mapRect(rectF);
        boolean z4 = this.f11096o.f3103t;
        ArrayList arrayList = this.D;
        boolean z6 = z4 && arrayList.size() > 1 && i3 != 255;
        if (z6) {
            Paint paint = this.G;
            paint.setAlpha(i3);
            d2.g.e(canvas, rectF, paint);
        } else {
            canvas.save();
        }
        if (z6) {
            i3 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((this.H || !"__container".equals(eVar.f11110c)) && !rectF.isEmpty()) ? canvas.clipRect(rectF) : true) {
                ((b) arrayList.get(size)).e(canvas, matrix, i3);
            }
        }
        canvas.restore();
        u3.f.m();
    }

    @Override // z1.b
    public final void q(w1.e eVar, int i3, ArrayList arrayList, w1.e eVar2) {
        int i6 = 0;
        while (true) {
            ArrayList arrayList2 = this.D;
            if (i6 >= arrayList2.size()) {
                return;
            }
            ((b) arrayList2.get(i6)).h(eVar, i3, arrayList, eVar2);
            i6++;
        }
    }

    @Override // z1.b
    public final void r(boolean z4) {
        super.r(z4);
        ArrayList arrayList = this.D;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((b) obj).r(z4);
        }
    }

    @Override // z1.b
    public final void s(float f) {
        super.s(f);
        u1.e eVar = this.C;
        e eVar2 = this.f11097p;
        if (eVar != null) {
            j jVar = this.f11096o.f3086a;
            f = ((((Float) eVar.f()).floatValue() * eVar2.f11109b.m) - eVar2.f11109b.f2994k) / ((jVar.f2995l - jVar.f2994k) + 0.01f);
        }
        if (this.C == null) {
            float f3 = eVar2.f11119n;
            j jVar2 = eVar2.f11109b;
            f -= f3 / (jVar2.f2995l - jVar2.f2994k);
        }
        if (eVar2.m != 0.0f && !"__container".equals(eVar2.f11110c)) {
            f /= eVar2.m;
        }
        ArrayList arrayList = this.D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((b) arrayList.get(size)).s(f);
        }
    }
}
