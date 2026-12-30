package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2185c;

    public /* synthetic */ j(int i3, Object obj, Object obj2) {
        this.f2183a = i3;
        this.f2185c = obj;
        this.f2184b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        g gVar;
        switch (this.f2183a) {
            case 0:
                p pVar = (p) this.f2185c;
                ArrayList arrayList = (ArrayList) this.f2184b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    int i6 = i3 + 1;
                    o oVar = (o) arrayList.get(i3);
                    s1 s1Var = oVar.f2237a;
                    int i7 = oVar.f2238b;
                    int i8 = oVar.f2239c;
                    int i9 = oVar.f2240d;
                    int i10 = oVar.f2241e;
                    pVar.getClass();
                    View view = s1Var.itemView;
                    int i11 = i9 - i7;
                    int i12 = i10 - i8;
                    if (i11 != 0) {
                        view.animate().translationX(0.0f);
                    }
                    if (i12 != 0) {
                        view.animate().translationY(0.0f);
                    }
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                    pVar.f2253p.add(s1Var);
                    viewPropertyAnimatorAnimate.setDuration(pVar.f2347e).setListener(new l(pVar, s1Var, i11, view, i12, viewPropertyAnimatorAnimate)).start();
                    i3 = i6;
                }
                arrayList.clear();
                pVar.m.remove(arrayList);
                return;
            case 1:
                p pVar2 = (p) this.f2185c;
                ArrayList arrayList2 = (ArrayList) this.f2184b;
                int size2 = arrayList2.size();
                int i13 = 0;
                while (i13 < size2) {
                    int i14 = i13 + 1;
                    n nVar = (n) arrayList2.get(i13);
                    ArrayList arrayList3 = pVar2.f2255r;
                    long j2 = pVar2.f;
                    s1 s1Var2 = nVar.f2225a;
                    View view2 = s1Var2 == null ? null : s1Var2.itemView;
                    s1 s1Var3 = nVar.f2226b;
                    View view3 = s1Var3 != null ? s1Var3.itemView : null;
                    if (view2 != null) {
                        ViewPropertyAnimator duration = view2.animate().setDuration(j2);
                        arrayList3.add(nVar.f2225a);
                        duration.translationX(nVar.f2229e - nVar.f2227c);
                        duration.translationY(nVar.f - nVar.f2228d);
                        duration.alpha(0.0f).setListener(new m(pVar2, nVar, duration, view2, 0)).start();
                    }
                    if (view3 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                        arrayList3.add(nVar.f2226b);
                        viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j2).alpha(1.0f).setListener(new m(pVar2, nVar, viewPropertyAnimatorAnimate2, view3, 1)).start();
                    }
                    i13 = i14;
                }
                arrayList2.clear();
                pVar2.f2251n.remove(arrayList2);
                return;
            case 2:
                p pVar3 = (p) this.f2185c;
                ArrayList arrayList4 = (ArrayList) this.f2184b;
                int size3 = arrayList4.size();
                int i15 = 0;
                while (i15 < size3) {
                    Object obj = arrayList4.get(i15);
                    i15++;
                    s1 s1Var4 = (s1) obj;
                    pVar3.getClass();
                    View view4 = s1Var4.itemView;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                    pVar3.f2252o.add(s1Var4);
                    viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(pVar3.f2345c).setListener(new k(pVar3, s1Var4, view4, viewPropertyAnimatorAnimate3)).start();
                }
                arrayList4.clear();
                pVar3.f2250l.remove(arrayList4);
                return;
            default:
                androidx.fragment.app.i1 i1Var = (androidx.fragment.app.i1) this.f2185c;
                g gVar2 = (g) i1Var.f;
                if (gVar2.f2154g == i1Var.f1765b) {
                    List list = i1Var.f1767d;
                    r rVar = (r) this.f2184b;
                    Runnable runnable2 = (Runnable) i1Var.f1768e;
                    List list2 = gVar2.f;
                    gVar2.f2153e = list;
                    gVar2.f = Collections.unmodifiableList(list);
                    c cVar = gVar2.f2149a;
                    int[] iArr = rVar.f2276b;
                    boolean z4 = rVar.f2280g;
                    ArrayList arrayList5 = rVar.f2275a;
                    c cVar2 = rVar.f2278d;
                    h hVar = new h(cVar);
                    ArrayList arrayList6 = new ArrayList();
                    int i16 = rVar.f2279e;
                    int i17 = rVar.f;
                    int size4 = arrayList5.size() - 1;
                    while (size4 >= 0) {
                        v vVar = (v) arrayList5.get(size4);
                        int i18 = vVar.f2301c;
                        int[] iArr2 = iArr;
                        int i19 = vVar.f2299a + i18;
                        boolean z6 = z4;
                        int i20 = vVar.f2300b + i18;
                        ArrayList arrayList7 = arrayList5;
                        int i21 = size4;
                        if (i19 < i16) {
                            int i22 = i16 - i19;
                            if (z6) {
                                int i23 = i22 - 1;
                                while (i23 >= 0) {
                                    int i24 = i19 + i23;
                                    int i25 = iArr2[i24];
                                    int i26 = i23;
                                    int i27 = i25 & 31;
                                    if (i27 == 0) {
                                        runnable = runnable2;
                                        gVar = gVar2;
                                        int i28 = 1;
                                        hVar.a(i24, 1);
                                        int size5 = arrayList6.size();
                                        int i29 = 0;
                                        while (i29 < size5) {
                                            Object obj2 = arrayList6.get(i29);
                                            i29++;
                                            ((t) obj2).f2289b -= i28;
                                            i28 = 1;
                                        }
                                    } else if (i27 == 4 || i27 == 8) {
                                        int i30 = i25 >> 5;
                                        runnable = runnable2;
                                        gVar = gVar2;
                                        t tVarB = r.b(i30, arrayList6, false);
                                        hVar.b(i24, tVarB.f2289b - 1);
                                        if (i27 == 4) {
                                            hVar.d(tVarB.f2289b - 1, 1, cVar2.g(i24, i30));
                                        }
                                    } else {
                                        if (i27 != 16) {
                                            StringBuilder sbP = a3.n.p(i24, "unknown flag for pos ", " ");
                                            sbP.append(Long.toBinaryString(i27));
                                            throw new IllegalStateException(sbP.toString());
                                        }
                                        arrayList6.add(new t(i24, i24, true));
                                        runnable = runnable2;
                                        gVar = gVar2;
                                    }
                                    i23 = i26 - 1;
                                    runnable2 = runnable;
                                    gVar2 = gVar;
                                }
                            } else {
                                hVar.a(i19, i22);
                            }
                        }
                        Runnable runnable3 = runnable2;
                        g gVar3 = gVar2;
                        if (i20 < i17) {
                            int i31 = i17 - i20;
                            if (z6) {
                                for (int i32 = i31 - 1; i32 >= 0; i32--) {
                                    int i33 = i20 + i32;
                                    int i34 = rVar.f2277c[i33];
                                    int i35 = i34 & 31;
                                    if (i35 == 0) {
                                        boolean z7 = true;
                                        hVar.c(i19, 1);
                                        int size6 = arrayList6.size();
                                        int i36 = 0;
                                        while (i36 < size6) {
                                            Object obj3 = arrayList6.get(i36);
                                            i36++;
                                            ((t) obj3).f2289b++;
                                            z7 = true;
                                        }
                                    } else if (i35 == 4 || i35 == 8) {
                                        int i37 = i34 >> 5;
                                        hVar.b(r.b(i37, arrayList6, true).f2289b, i19);
                                        if (i35 == 4) {
                                            hVar.d(i19, 1, cVar2.g(i37, i33));
                                        }
                                    } else {
                                        if (i35 != 16) {
                                            StringBuilder sbP2 = a3.n.p(i33, "unknown flag for pos ", " ");
                                            sbP2.append(Long.toBinaryString(i35));
                                            throw new IllegalStateException(sbP2.toString());
                                        }
                                        arrayList6.add(new t(i33, i19, false));
                                    }
                                }
                            } else {
                                hVar.c(i19, i31);
                            }
                        }
                        for (int i38 = i18 - 1; i38 >= 0; i38--) {
                            int i39 = vVar.f2299a + i38;
                            if ((iArr2[i39] & 31) == 2) {
                                hVar.d(i39, 1, cVar2.g(i39, vVar.f2300b + i38));
                            }
                        }
                        int i40 = vVar.f2299a;
                        i17 = vVar.f2300b;
                        size4 = i21 - 1;
                        iArr = iArr2;
                        z4 = z6;
                        arrayList5 = arrayList7;
                        runnable2 = runnable3;
                        gVar2 = gVar3;
                        i16 = i40;
                    }
                    hVar.e();
                    gVar2.a(list2, runnable2);
                    return;
                }
                return;
        }
    }
}
