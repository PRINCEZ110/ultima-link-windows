package y4;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f11011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11012e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f11013g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f11014h = new ArrayList();

    public z() {
        e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public final void a(float f, float f3, float f7, float f8, float f9, float f10) {
        v vVar = new v(f, f3, f7, f8);
        vVar.f = f9;
        vVar.f11002g = f10;
        this.f11013g.add(vVar);
        t tVar = new t(vVar);
        float f11 = f9 + f10;
        boolean z4 = f10 < 0.0f;
        if (z4) {
            f9 = (f9 + 180.0f) % 360.0f;
        }
        float f12 = z4 ? (180.0f + f11) % 360.0f : f11;
        b(f9);
        this.f11014h.add(tVar);
        this.f11012e = f12;
        double d3 = f11;
        this.f11010c = (((f7 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d3)))) + ((f + f7) * 0.5f);
        this.f11011d = (((f8 - f3) / 2.0f) * ((float) Math.sin(Math.toRadians(d3)))) + ((f3 + f8) * 0.5f);
    }

    public final void b(float f) {
        float f3 = this.f11012e;
        if (f3 == f) {
            return;
        }
        float f7 = ((f - f3) + 360.0f) % 360.0f;
        if (f7 > 180.0f) {
            return;
        }
        float f8 = this.f11010c;
        float f9 = this.f11011d;
        v vVar = new v(f8, f9, f8, f9);
        vVar.f = this.f11012e;
        vVar.f11002g = f7;
        this.f11014h.add(new t(vVar));
        this.f11012e = f;
    }

    public final void c(Matrix matrix, Path path) {
        ArrayList arrayList = this.f11013g;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((x) arrayList.get(i3)).a(matrix, path);
        }
    }

    public final void d(float f, float f3) {
        w wVar = new w();
        wVar.f11003b = f;
        wVar.f11004c = f3;
        this.f11013g.add(wVar);
        u uVar = new u(wVar, this.f11010c, this.f11011d);
        float fB = uVar.b() + 270.0f;
        float fB2 = uVar.b() + 270.0f;
        b(fB);
        this.f11014h.add(uVar);
        this.f11012e = fB2;
        this.f11010c = f;
        this.f11011d = f3;
    }

    public final void e(float f, float f3, float f7, float f8) {
        this.f11008a = f;
        this.f11009b = f3;
        this.f11010c = f;
        this.f11011d = f3;
        this.f11012e = f7;
        this.f = (f7 + f8) % 360.0f;
        this.f11013g.clear();
        this.f11014h.clear();
    }
}
