package u;

import androidx.constraintlayout.solver.SolverVariable$Type;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f10381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintAnchor$Type f10382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f10383d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t.i f10385g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet f10380a = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10384e = 0;
    public int f = -1;

    public c(d dVar, ConstraintAnchor$Type constraintAnchor$Type) {
        this.f10381b = dVar;
        this.f10382c = constraintAnchor$Type;
    }

    public final void a(c cVar, int i3) {
        b(cVar, i3, -1, false);
    }

    public final boolean b(c cVar, int i3, int i6, boolean z4) {
        if (cVar == null) {
            h();
            return true;
        }
        if (!z4 && !g(cVar)) {
            return false;
        }
        this.f10383d = cVar;
        if (cVar.f10380a == null) {
            cVar.f10380a = new HashSet();
        }
        this.f10383d.f10380a.add(this);
        if (i3 > 0) {
            this.f10384e = i3;
        } else {
            this.f10384e = 0;
        }
        this.f = i6;
        return true;
    }

    public final int c() {
        c cVar;
        if (this.f10381b.X == 8) {
            return 0;
        }
        int i3 = this.f;
        return (i3 <= -1 || (cVar = this.f10383d) == null || cVar.f10381b.X != 8) ? this.f10384e : i3;
    }

    public final c d() {
        ConstraintAnchor$Type constraintAnchor$Type = this.f10382c;
        int iOrdinal = constraintAnchor$Type.ordinal();
        d dVar = this.f10381b;
        switch (iOrdinal) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return dVar.A;
            case 2:
                return dVar.B;
            case 3:
                return dVar.f10414y;
            case 4:
                return dVar.f10415z;
            default:
                throw new AssertionError(constraintAnchor$Type.name());
        }
    }

    public final boolean e() {
        HashSet hashSet = this.f10380a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).d().f()) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        return this.f10383d != null;
    }

    public final boolean g(c cVar) {
        if (cVar == null) {
            return false;
        }
        d dVar = cVar.f10381b;
        ConstraintAnchor$Type constraintAnchor$Type = cVar.f10382c;
        ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.f1152e;
        ConstraintAnchor$Type constraintAnchor$Type3 = this.f10382c;
        if (constraintAnchor$Type == constraintAnchor$Type3) {
            return constraintAnchor$Type3 != constraintAnchor$Type2 || (dVar.f10412w && this.f10381b.f10412w);
        }
        int iOrdinal = constraintAnchor$Type3.ordinal();
        ConstraintAnchor$Type constraintAnchor$Type4 = ConstraintAnchor$Type.f1153g;
        ConstraintAnchor$Type constraintAnchor$Type5 = ConstraintAnchor$Type.f1154h;
        switch (iOrdinal) {
            case 0:
            case 5:
            case 7:
            case 8:
                return false;
            case 1:
            case 3:
                boolean z4 = constraintAnchor$Type == ConstraintAnchor$Type.f1148a || constraintAnchor$Type == ConstraintAnchor$Type.f1150c;
                if (dVar instanceof h) {
                    return z4 || constraintAnchor$Type == constraintAnchor$Type4;
                }
                return z4;
            case 2:
            case 4:
                boolean z6 = constraintAnchor$Type == ConstraintAnchor$Type.f1149b || constraintAnchor$Type == ConstraintAnchor$Type.f1151d;
                if (dVar instanceof h) {
                    return z6 || constraintAnchor$Type == constraintAnchor$Type5;
                }
                return z6;
            case 6:
                return (constraintAnchor$Type == constraintAnchor$Type2 || constraintAnchor$Type == constraintAnchor$Type4 || constraintAnchor$Type == constraintAnchor$Type5) ? false : true;
            default:
                throw new AssertionError(constraintAnchor$Type3.name());
        }
    }

    public final void h() {
        HashSet hashSet;
        c cVar = this.f10383d;
        if (cVar != null && (hashSet = cVar.f10380a) != null) {
            hashSet.remove(this);
        }
        this.f10383d = null;
        this.f10384e = 0;
        this.f = -1;
    }

    public final void i() {
        t.i iVar = this.f10385g;
        if (iVar == null) {
            this.f10385g = new t.i(SolverVariable$Type.f1143a);
        } else {
            iVar.c();
        }
    }

    public final String toString() {
        return this.f10381b.Y + ":" + this.f10382c.toString();
    }
}
