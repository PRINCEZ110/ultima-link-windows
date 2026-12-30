package t1;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g implements n, u1.a, l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f10230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u1.j f10231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u1.e f10232e;
    public final y1.a f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10234h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f10228a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f10233g = new c();

    public g(w wVar, z1.b bVar, y1.a aVar) {
        this.f10229b = aVar.f10822a;
        this.f10230c = wVar;
        u1.e eVarA = aVar.f10824c.a();
        this.f10231d = (u1.j) eVarA;
        u1.e eVarA2 = aVar.f10823b.a();
        this.f10232e = eVarA2;
        this.f = aVar;
        bVar.d(eVarA);
        bVar.d(eVarA2);
        eVarA.a(this);
        eVarA2.a(this);
    }

    @Override // u1.a
    public final void b() {
        this.f10234h = false;
        this.f10230c.invalidateSelf();
    }

    @Override // t1.d
    public final void c(List list, List list2) {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i3 >= arrayList.size()) {
                return;
            }
            d dVar = (d) arrayList.get(i3);
            if (dVar instanceof u) {
                u uVar = (u) dVar;
                if (uVar.f10326c == ShapeTrimPath$Type.f3026a) {
                    this.f10233g.f10217a.add(uVar);
                    uVar.d(this);
                }
            }
            i3++;
        }
    }

    @Override // t1.n
    public final Path f() {
        boolean z4 = this.f10234h;
        Path path = this.f10228a;
        if (z4) {
            return path;
        }
        path.reset();
        y1.a aVar = this.f;
        if (aVar.f10826e) {
            this.f10234h = true;
            return path;
        }
        PointF pointF = (PointF) this.f10231d.f();
        float f = pointF.x / 2.0f;
        float f3 = pointF.y / 2.0f;
        float f7 = f * 0.55228f;
        float f8 = f3 * 0.55228f;
        path.reset();
        if (aVar.f10825d) {
            float f9 = -f3;
            path.moveTo(0.0f, f9);
            float f10 = 0.0f - f7;
            float f11 = -f;
            float f12 = 0.0f - f8;
            path.cubicTo(f10, f9, f11, f12, f11, 0.0f);
            float f13 = f8 + 0.0f;
            path.cubicTo(f11, f13, f10, f3, 0.0f, f3);
            float f14 = f7 + 0.0f;
            path.cubicTo(f14, f3, f, f13, f, 0.0f);
            path.cubicTo(f, f12, f14, f9, 0.0f, f9);
        } else {
            float f15 = -f3;
            path.moveTo(0.0f, f15);
            float f16 = f7 + 0.0f;
            float f17 = 0.0f - f8;
            path.cubicTo(f16, f15, f, f17, f, 0.0f);
            float f18 = f8 + 0.0f;
            path.cubicTo(f, f18, f16, f3, 0.0f, f3);
            float f19 = 0.0f - f7;
            float f20 = -f;
            path.cubicTo(f19, f3, f20, f18, f20, 0.0f);
            path.cubicTo(f20, f17, f19, f15, 0.0f, f15);
        }
        PointF pointF2 = (PointF) this.f10232e.f();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.f10233g.d(path);
        this.f10234h = true;
        return path;
    }

    @Override // w1.f
    public final void g(a0.u uVar, Object obj) {
        if (obj == z.f) {
            this.f10231d.k(uVar);
        } else if (obj == z.f3121i) {
            this.f10232e.k(uVar);
        }
    }

    @Override // t1.d
    public final String getName() {
        return this.f10229b;
    }

    @Override // w1.f
    public final void h(w1.e eVar, int i3, ArrayList arrayList, w1.e eVar2) {
        d2.f.e(eVar, i3, arrayList, eVar2, this);
    }
}
