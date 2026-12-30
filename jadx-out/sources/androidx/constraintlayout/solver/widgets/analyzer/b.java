package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {
    public int m;

    public b(f fVar) {
        super(fVar);
        if (fVar instanceof d) {
            this.f1176e = DependencyNode$Type.f1162b;
        } else {
            this.f1176e = DependencyNode$Type.f1163c;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.a
    public final void d(int i3) {
        if (this.f1180j) {
            return;
        }
        this.f1180j = true;
        this.f1177g = i3;
        ArrayList arrayList = this.f1181k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            v.d dVar = (v.d) obj;
            dVar.a(dVar);
        }
    }
}
