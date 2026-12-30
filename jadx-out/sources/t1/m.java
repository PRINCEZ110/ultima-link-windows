package t1;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class m implements n, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f10274a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f10275b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f10276c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f10277d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y1.g f10278e;

    public m(y1.g gVar) {
        this.f10278e = gVar;
    }

    public final void b(Path.Op op) {
        Path path = this.f10275b;
        path.reset();
        Path path2 = this.f10274a;
        path2.reset();
        ArrayList arrayList = this.f10277d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            n nVar = (n) arrayList.get(size);
            if (nVar instanceof e) {
                e eVar = (e) nVar;
                ArrayList arrayList2 = (ArrayList) eVar.d();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path pathF = ((n) arrayList2.get(size2)).f();
                    Matrix matrixE = eVar.f10220c;
                    u1.q qVar = eVar.f10227k;
                    if (qVar != null) {
                        matrixE = qVar.e();
                    } else {
                        matrixE.reset();
                    }
                    pathF.transform(matrixE);
                    path.addPath(pathF);
                }
            } else {
                path.addPath(nVar.f());
            }
        }
        int i3 = 0;
        n nVar2 = (n) arrayList.get(0);
        if (nVar2 instanceof e) {
            e eVar2 = (e) nVar2;
            List listD = eVar2.d();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listD;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                Path pathF2 = ((n) arrayList3.get(i3)).f();
                Matrix matrixE2 = eVar2.f10220c;
                u1.q qVar2 = eVar2.f10227k;
                if (qVar2 != null) {
                    matrixE2 = qVar2.e();
                } else {
                    matrixE2.reset();
                }
                pathF2.transform(matrixE2);
                path2.addPath(pathF2);
                i3++;
            }
        } else {
            path2.set(nVar2.f());
        }
        this.f10276c.op(path2, path, op);
    }

    @Override // t1.d
    public final void c(List list, List list2) {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f10277d;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((n) arrayList.get(i3)).c(list, list2);
            i3++;
        }
    }

    @Override // t1.k
    public final void d(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            d dVar = (d) listIterator.previous();
            if (dVar instanceof n) {
                this.f10277d.add((n) dVar);
                listIterator.remove();
            }
        }
    }

    @Override // t1.n
    public final Path f() {
        Path path = this.f10276c;
        path.reset();
        y1.g gVar = this.f10278e;
        if (!gVar.f10852b) {
            int iOrdinal = gVar.f10851a.ordinal();
            if (iOrdinal == 0) {
                int i3 = 0;
                while (true) {
                    ArrayList arrayList = this.f10277d;
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((n) arrayList.get(i3)).f());
                    i3++;
                }
            } else {
                if (iOrdinal == 1) {
                    b(Path.Op.UNION);
                    return path;
                }
                if (iOrdinal == 2) {
                    b(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (iOrdinal == 3) {
                    b(Path.Op.INTERSECT);
                    return path;
                }
                if (iOrdinal == 4) {
                    b(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }
}
