package u1;

import a0.u;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class o extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f10501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PointF f10502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f10503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f10504l;
    public u m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u f10505n;

    public o(i iVar, i iVar2) {
        super(Collections.EMPTY_LIST);
        this.f10501i = new PointF();
        this.f10502j = new PointF();
        this.f10503k = iVar;
        this.f10504l = iVar2;
        j(this.f10478d);
    }

    @Override // u1.e
    public final Object f() {
        return l(0.0f);
    }

    @Override // u1.e
    public final /* bridge */ /* synthetic */ Object g(e2.a aVar, float f) {
        return l(f);
    }

    @Override // u1.e
    public final void j(float f) {
        i iVar = this.f10503k;
        iVar.j(f);
        i iVar2 = this.f10504l;
        iVar2.j(f);
        this.f10501i.set(((Float) iVar.f()).floatValue(), ((Float) iVar2.f()).floatValue());
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f10475a;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((a) arrayList.get(i3)).b();
            i3++;
        }
    }

    public final PointF l(float f) {
        float f3;
        Float f7;
        i iVar;
        e2.a aVarB;
        i iVar2;
        e2.a aVarB2;
        Float f8 = null;
        if (this.m == null || (aVarB2 = (iVar2 = this.f10503k).b()) == null) {
            f3 = f;
            f7 = null;
        } else {
            float fD = iVar2.d();
            Float f9 = aVarB2.f8404h;
            u uVar = this.m;
            float f10 = aVarB2.f8403g;
            f3 = f;
            f7 = (Float) uVar.u(f10, f9 == null ? f10 : f9.floatValue(), (Float) aVarB2.f8399b, (Float) aVarB2.f8400c, f, f, fD);
        }
        if (this.f10505n != null && (aVarB = (iVar = this.f10504l).b()) != null) {
            float fD2 = iVar.d();
            Float f11 = aVarB.f8404h;
            u uVar2 = this.f10505n;
            float f12 = aVarB.f8403g;
            f8 = (Float) uVar2.u(f12, f11 == null ? f12 : f11.floatValue(), (Float) aVarB.f8399b, (Float) aVarB.f8400c, f3, f3, fD2);
        }
        PointF pointF = this.f10501i;
        PointF pointF2 = this.f10502j;
        if (f7 == null) {
            pointF2.set(pointF.x, 0.0f);
        } else {
            pointF2.set(f7.floatValue(), 0.0f);
        }
        if (f8 == null) {
            pointF2.set(pointF2.x, pointF.y);
            return pointF2;
        }
        pointF2.set(pointF2.x, f8.floatValue());
        return pointF2;
    }
}
