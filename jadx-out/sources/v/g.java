package v;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.analyzer.f f10623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f10624b;

    public static long a(androidx.constraintlayout.solver.widgets.analyzer.a aVar, long j2) {
        androidx.constraintlayout.solver.widgets.analyzer.f fVar = aVar.f1175d;
        ArrayList arrayList = aVar.f1181k;
        if (fVar instanceof androidx.constraintlayout.solver.widgets.analyzer.c) {
            return j2;
        }
        int size = arrayList.size();
        long jMin = j2;
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = (d) arrayList.get(i3);
            if (dVar instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = (androidx.constraintlayout.solver.widgets.analyzer.a) dVar;
                if (aVar2.f1175d != fVar) {
                    jMin = Math.min(jMin, a(aVar2, ((long) aVar2.f) + j2));
                }
            }
        }
        androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = fVar.f1193i;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar4 = fVar.f1192h;
        if (aVar != aVar3) {
            return jMin;
        }
        long j5 = j2 - fVar.j();
        return Math.min(Math.min(jMin, a(aVar4, j5)), j5 - ((long) aVar4.f));
    }

    public static long b(androidx.constraintlayout.solver.widgets.analyzer.a aVar, long j2) {
        androidx.constraintlayout.solver.widgets.analyzer.f fVar = aVar.f1175d;
        ArrayList arrayList = aVar.f1181k;
        if (fVar instanceof androidx.constraintlayout.solver.widgets.analyzer.c) {
            return j2;
        }
        int size = arrayList.size();
        long jMax = j2;
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = (d) arrayList.get(i3);
            if (dVar instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = (androidx.constraintlayout.solver.widgets.analyzer.a) dVar;
                if (aVar2.f1175d != fVar) {
                    jMax = Math.max(jMax, b(aVar2, ((long) aVar2.f) + j2));
                }
            }
        }
        androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = fVar.f1192h;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar4 = fVar.f1193i;
        if (aVar != aVar3) {
            return jMax;
        }
        long j5 = fVar.j() + j2;
        return Math.max(Math.max(jMax, b(aVar4, j5)), j5 - ((long) aVar4.f));
    }
}
