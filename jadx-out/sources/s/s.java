package s;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u.e f10049a = new u.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u.e f10050b = new u.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.constraintlayout.widget.m f10051c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.constraintlayout.widget.m f10052d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10053e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f10054g;

    public s(MotionLayout motionLayout) {
        this.f10054g = motionLayout;
    }

    public static void b(u.e eVar, u.e eVar2) {
        u.d iVar;
        ArrayList arrayList = eVar.f10416g0;
        HashMap map = new HashMap();
        map.put(eVar, eVar2);
        eVar2.f10416g0.clear();
        eVar2.f(eVar, map);
        int size = arrayList.size();
        int i3 = 0;
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            u.d dVar = (u.d) obj;
            if (dVar instanceof u.a) {
                iVar = new u.a();
            } else if (dVar instanceof u.h) {
                iVar = new u.h();
            } else if (dVar instanceof u.g) {
                iVar = new u.g();
            } else {
                iVar = dVar instanceof u.i ? new u.i() : new u.d();
            }
            eVar2.f10416g0.add(iVar);
            u.d dVar2 = iVar.K;
            if (dVar2 != null) {
                ((u.e) dVar2).f10416g0.remove(iVar);
                iVar.K = null;
            }
            iVar.K = eVar2;
            map.put(dVar, iVar);
        }
        int size2 = arrayList.size();
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            u.d dVar3 = (u.d) obj2;
            ((u.d) map.get(dVar3)).f(dVar3, map);
        }
    }

    public static u.d c(u.e eVar, View view) {
        if (eVar.W == view) {
            return eVar;
        }
        ArrayList arrayList = eVar.f10416g0;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            u.d dVar = (u.d) arrayList.get(i3);
            if (dVar.W == view) {
                return dVar;
            }
        }
        return null;
    }

    public final void a() {
        int i3;
        HashMap map;
        MotionLayout motionLayout = this.f10054g;
        int childCount = motionLayout.getChildCount();
        HashMap map2 = motionLayout.f1080j;
        map2.clear();
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = motionLayout.getChildAt(i7);
            map2.put(childAt, new n(childAt));
        }
        while (i6 < childCount) {
            View childAt2 = motionLayout.getChildAt(i6);
            n nVar = (n) map2.get(childAt2);
            if (nVar == null) {
                i3 = childCount;
                map = map2;
            } else {
                if (this.f10051c != null) {
                    u.d dVarC = c(this.f10049a, childAt2);
                    if (dVarC != null) {
                        androidx.constraintlayout.widget.m mVar = this.f10051c;
                        v vVar = nVar.f10012d;
                        vVar.f10060c = 0.0f;
                        vVar.f10061d = 0.0f;
                        nVar.d(vVar);
                        float fN = dVarC.n();
                        float fO = dVarC.o();
                        i3 = childCount;
                        float fM = dVarC.m();
                        map = map2;
                        float fJ = dVarC.j();
                        vVar.f10062e = fN;
                        vVar.f = fO;
                        vVar.f10063g = fM;
                        vVar.f10064h = fJ;
                        androidx.constraintlayout.widget.h hVarI = mVar.i(nVar.f10010b);
                        vVar.a(hVarI);
                        nVar.f10017j = hVarI.f1313c.f;
                        nVar.f.c(dVarC, mVar, nVar.f10010b);
                    } else {
                        i3 = childCount;
                        map = map2;
                        if (motionLayout.f1090t != 0) {
                            Log.e("MotionLayout", no.nordicsemi.android.support.v18.scanner.b.E() + "no widget for  " + no.nordicsemi.android.support.v18.scanner.b.G(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                } else {
                    i3 = childCount;
                    map = map2;
                }
                if (this.f10052d != null) {
                    u.d dVarC2 = c(this.f10050b, childAt2);
                    if (dVarC2 != null) {
                        androidx.constraintlayout.widget.m mVar2 = this.f10052d;
                        v vVar2 = nVar.f10013e;
                        vVar2.f10060c = 1.0f;
                        vVar2.f10061d = 1.0f;
                        nVar.d(vVar2);
                        float fN2 = dVarC2.n();
                        float fO2 = dVarC2.o();
                        float fM2 = dVarC2.m();
                        float fJ2 = dVarC2.j();
                        vVar2.f10062e = fN2;
                        vVar2.f = fO2;
                        vVar2.f10063g = fM2;
                        vVar2.f10064h = fJ2;
                        vVar2.a(mVar2.i(nVar.f10010b));
                        nVar.f10014g.c(dVarC2, mVar2, nVar.f10010b);
                    } else if (motionLayout.f1090t != 0) {
                        Log.e("MotionLayout", no.nordicsemi.android.support.v18.scanner.b.E() + "no widget for  " + no.nordicsemi.android.support.v18.scanner.b.G(childAt2) + " (" + childAt2.getClass().getName() + ")");
                    }
                }
            }
            i6++;
            childCount = i3;
            map2 = map;
        }
    }

    public final void d(androidx.constraintlayout.widget.m mVar, androidx.constraintlayout.widget.m mVar2) {
        this.f10051c = mVar;
        this.f10052d = mVar2;
        this.f10049a = new u.e();
        this.f10050b = new u.e();
        u.e eVar = this.f10049a;
        MotionLayout motionLayout = this.f10054g;
        androidx.constraintlayout.widget.d dVar = ((ConstraintLayout) motionLayout).mLayoutWidget.f10418j0;
        eVar.f10418j0 = dVar;
        eVar.i0.f = dVar;
        u.e eVar2 = this.f10050b;
        androidx.constraintlayout.widget.d dVar2 = ((ConstraintLayout) motionLayout).mLayoutWidget.f10418j0;
        eVar2.f10418j0 = dVar2;
        eVar2.i0.f = dVar2;
        this.f10049a.f10416g0.clear();
        this.f10050b.f10416g0.clear();
        b(((ConstraintLayout) motionLayout).mLayoutWidget, this.f10049a);
        b(((ConstraintLayout) motionLayout).mLayoutWidget, this.f10050b);
        if (motionLayout.f1084n > 0.5d) {
            if (mVar != null) {
                f(this.f10049a, mVar);
            }
            f(this.f10050b, mVar2);
        } else {
            f(this.f10050b, mVar2);
            if (mVar != null) {
                f(this.f10049a, mVar);
            }
        }
        this.f10049a.f10419k0 = motionLayout.isRtl();
        this.f10049a.G();
        this.f10050b.f10419k0 = motionLayout.isRtl();
        this.f10050b.G();
        ViewGroup.LayoutParams layoutParams = motionLayout.getLayoutParams();
        if (layoutParams != null) {
            int i3 = layoutParams.width;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1157b;
            if (i3 == -2) {
                this.f10049a.x(constraintWidget$DimensionBehaviour);
                this.f10050b.x(constraintWidget$DimensionBehaviour);
            }
            if (layoutParams.height == -2) {
                this.f10049a.y(constraintWidget$DimensionBehaviour);
                this.f10050b.y(constraintWidget$DimensionBehaviour);
            }
        }
    }

    public final void e() {
        MotionLayout motionLayout = this.f10054g;
        int i3 = motionLayout.f1075g;
        int i6 = motionLayout.f1077h;
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i6);
        motionLayout.U = mode;
        motionLayout.V = mode2;
        int optimizationLevel = motionLayout.getOptimizationLevel();
        if (motionLayout.f1072e == motionLayout.getStartState()) {
            motionLayout.resolveSystem(this.f10050b, optimizationLevel, i3, i6);
            if (this.f10051c != null) {
                motionLayout.resolveSystem(this.f10049a, optimizationLevel, i3, i6);
            }
        } else {
            if (this.f10051c != null) {
                motionLayout.resolveSystem(this.f10049a, optimizationLevel, i3, i6);
            }
            motionLayout.resolveSystem(this.f10050b, optimizationLevel, i3, i6);
        }
        int i7 = 0;
        if (!(motionLayout.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
            motionLayout.U = mode;
            motionLayout.V = mode2;
            if (motionLayout.f1072e == motionLayout.getStartState()) {
                motionLayout.resolveSystem(this.f10050b, optimizationLevel, i3, i6);
                if (this.f10051c != null) {
                    motionLayout.resolveSystem(this.f10049a, optimizationLevel, i3, i6);
                }
            } else {
                if (this.f10051c != null) {
                    motionLayout.resolveSystem(this.f10049a, optimizationLevel, i3, i6);
                }
                motionLayout.resolveSystem(this.f10050b, optimizationLevel, i3, i6);
            }
            motionLayout.Q = this.f10049a.m();
            motionLayout.R = this.f10049a.j();
            motionLayout.S = this.f10050b.m();
            int iJ = this.f10050b.j();
            motionLayout.T = iJ;
            motionLayout.P = (motionLayout.Q == motionLayout.S && motionLayout.R == iJ) ? false : true;
        }
        int i8 = motionLayout.Q;
        int i9 = motionLayout.R;
        int i10 = motionLayout.U;
        if (i10 == Integer.MIN_VALUE || i10 == 0) {
            i8 = (int) ((motionLayout.f1065a0 * (motionLayout.S - i8)) + i8);
        }
        int i11 = motionLayout.V;
        if (i11 == Integer.MIN_VALUE || i11 == 0) {
            i9 = (int) ((motionLayout.f1065a0 * (motionLayout.T - i9)) + i9);
        }
        u.e eVar = this.f10049a;
        motionLayout.resolveMeasuredDimension(i3, i6, i8, i9, eVar.t0 || this.f10050b.t0, eVar.f10428u0 || this.f10050b.f10428u0);
        HashMap map = motionLayout.f1080j;
        int childCount = motionLayout.getChildCount();
        motionLayout.f1074f0.a();
        motionLayout.f1088r = true;
        motionLayout.getWidth();
        motionLayout.getHeight();
        y yVar = motionLayout.f1064a.f1109c;
        int i12 = yVar != null ? yVar.f10086p : -1;
        if (i12 != -1) {
            for (int i13 = 0; i13 < childCount; i13++) {
                n nVar = (n) map.get(motionLayout.getChildAt(i13));
                if (nVar != null) {
                    nVar.f10031y = i12;
                }
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            n nVar2 = (n) map.get(motionLayout.getChildAt(i14));
            if (nVar2 != null) {
                motionLayout.f1064a.e(nVar2);
                nVar2.e(motionLayout.getNanoTime());
            }
        }
        y yVar2 = motionLayout.f1064a.f1109c;
        float f = yVar2 != null ? yVar2.f10080i : 0.0f;
        if (f != 0.0f) {
            boolean z4 = ((double) f) < 0.0d;
            float fAbs = Math.abs(f);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i15 = 0; i15 < childCount; i15++) {
                n nVar3 = (n) map.get(motionLayout.getChildAt(i15));
                if (!Float.isNaN(nVar3.f10017j)) {
                    for (int i16 = 0; i16 < childCount; i16++) {
                        n nVar4 = (n) map.get(motionLayout.getChildAt(i16));
                        if (!Float.isNaN(nVar4.f10017j)) {
                            fMin = Math.min(fMin, nVar4.f10017j);
                            fMax = Math.max(fMax, nVar4.f10017j);
                        }
                    }
                    while (i7 < childCount) {
                        n nVar5 = (n) map.get(motionLayout.getChildAt(i7));
                        if (!Float.isNaN(nVar5.f10017j)) {
                            nVar5.f10019l = 1.0f / (1.0f - fAbs);
                            if (z4) {
                                nVar5.f10018k = fAbs - (((fMax - nVar5.f10017j) / (fMax - fMin)) * fAbs);
                            } else {
                                nVar5.f10018k = fAbs - (((nVar5.f10017j - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i7++;
                    }
                    return;
                }
                v vVar = nVar3.f10013e;
                float f3 = vVar.f10062e;
                float f7 = vVar.f;
                float f8 = z4 ? f7 - f3 : f7 + f3;
                fMin2 = Math.min(fMin2, f8);
                fMax2 = Math.max(fMax2, f8);
            }
            while (i7 < childCount) {
                n nVar6 = (n) map.get(motionLayout.getChildAt(i7));
                v vVar2 = nVar6.f10013e;
                float f9 = vVar2.f10062e;
                float f10 = vVar2.f;
                float f11 = z4 ? f10 - f9 : f10 + f9;
                nVar6.f10019l = 1.0f / (1.0f - fAbs);
                nVar6.f10018k = fAbs - (((f11 - fMin2) * fAbs) / (fMax2 - fMin2));
                i7++;
            }
        }
    }

    public final void f(u.e eVar, androidx.constraintlayout.widget.m mVar) {
        SparseArray<u.d> sparseArray = new SparseArray<>();
        androidx.constraintlayout.widget.n nVar = new androidx.constraintlayout.widget.n();
        sparseArray.clear();
        sparseArray.put(0, eVar);
        MotionLayout motionLayout = this.f10054g;
        sparseArray.put(motionLayout.getId(), eVar);
        ArrayList arrayList = eVar.f10416g0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            u.d dVar = (u.d) obj;
            sparseArray.put(dVar.W.getId(), dVar);
        }
        ArrayList arrayList2 = eVar.f10416g0;
        int size2 = arrayList2.size();
        int i6 = 0;
        while (i6 < size2) {
            int i7 = i6 + 1;
            u.d dVar2 = (u.d) arrayList2.get(i6);
            View view = dVar2.W;
            int id = view.getId();
            HashMap map = mVar.f1378c;
            if (map.containsKey(Integer.valueOf(id))) {
                ((androidx.constraintlayout.widget.h) map.get(Integer.valueOf(id))).a(nVar);
            }
            dVar2.z(mVar.i(view.getId()).f1314d.f1321c);
            dVar2.w(mVar.i(view.getId()).f1314d.f1323d);
            if (view instanceof ConstraintHelper) {
                ConstraintHelper constraintHelper = (ConstraintHelper) view;
                int id2 = constraintHelper.getId();
                HashMap map2 = mVar.f1378c;
                if (map2.containsKey(Integer.valueOf(id2))) {
                    androidx.constraintlayout.widget.h hVar = (androidx.constraintlayout.widget.h) map2.get(Integer.valueOf(id2));
                    if (dVar2 instanceof u.i) {
                        constraintHelper.h(hVar, (u.i) dVar2, nVar, sparseArray);
                    }
                }
                if (view instanceof Barrier) {
                    ((Barrier) view).l();
                }
            }
            nVar.resolveLayoutDirection(motionLayout.getLayoutDirection());
            int i8 = MotionLayout.f1063k0;
            motionLayout.applyConstraintsFromLayoutParams(false, view, dVar2, nVar, sparseArray);
            if (mVar.i(view.getId()).f1312b.f1359c == 1) {
                dVar2.X = view.getVisibility();
            } else {
                dVar2.X = mVar.i(view.getId()).f1312b.f1358b;
            }
            i6 = i7;
        }
        ArrayList arrayList3 = eVar.f10416g0;
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj2 = arrayList3.get(i9);
            i9++;
            u.d dVar3 = (u.d) obj2;
            if (dVar3 instanceof u.g) {
                ConstraintHelper constraintHelper2 = (ConstraintHelper) dVar3.W;
                u.i iVar = (u.i) dVar3;
                constraintHelper2.getClass();
                iVar.f10466h0 = 0;
                Arrays.fill(iVar.f10465g0, (Object) null);
                for (int i10 = 0; i10 < constraintHelper2.f1238b; i10++) {
                    iVar.C(sparseArray.get(constraintHelper2.f1237a[i10]));
                }
                u.g gVar = (u.g) iVar;
                for (int i11 = 0; i11 < gVar.f10466h0; i11++) {
                    u.d dVar4 = gVar.f10465g0[i11];
                }
            }
        }
    }
}
