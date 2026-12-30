package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2274b;

    public /* synthetic */ q0(RecyclerView recyclerView, int i3) {
        this.f2273a = i3;
        this.f2274b = recyclerView;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z4;
        int i3 = this.f2273a;
        RecyclerView recyclerView = this.f2274b;
        switch (i3) {
            case 0:
                if (recyclerView.f2033s && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.f2029q) {
                        recyclerView.requestLayout();
                    } else if (!recyclerView.f2038v) {
                        recyclerView.m();
                    } else {
                        recyclerView.f2036u = true;
                    }
                    break;
                }
                break;
            default:
                z0 z0Var = recyclerView.K;
                if (z0Var != null) {
                    p pVar = (p) z0Var;
                    long j2 = pVar.f2346d;
                    ArrayList arrayList = pVar.f2246h;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = pVar.f2248j;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = pVar.f2249k;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = pVar.f2247i;
                    boolean zIsEmpty4 = arrayList4.isEmpty();
                    if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
                        z4 = false;
                    } else {
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            int i7 = i6 + 1;
                            s1 s1Var = (s1) obj;
                            View view = s1Var.itemView;
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                            pVar.f2254q.add(s1Var);
                            viewPropertyAnimatorAnimate.setDuration(j2).alpha(0.0f).setListener(new k(pVar, s1Var, viewPropertyAnimatorAnimate, view)).start();
                            i6 = i7;
                            arrayList = arrayList;
                            zIsEmpty = zIsEmpty;
                        }
                        boolean z6 = zIsEmpty;
                        arrayList.clear();
                        if (!zIsEmpty2) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList2);
                            pVar.m.add(arrayList5);
                            arrayList2.clear();
                            j jVar = new j(0, pVar, arrayList5);
                            if (z6) {
                                jVar.run();
                            } else {
                                View view2 = ((o) arrayList5.get(0)).f2237a.itemView;
                                WeakHashMap weakHashMap = n0.a1.f9068a;
                                n0.i0.n(view2, jVar, j2);
                            }
                        }
                        if (!zIsEmpty3) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayList3);
                            pVar.f2251n.add(arrayList6);
                            arrayList3.clear();
                            j jVar2 = new j(1, pVar, arrayList6);
                            if (z6) {
                                jVar2.run();
                            } else {
                                View view3 = ((n) arrayList6.get(0)).f2225a.itemView;
                                WeakHashMap weakHashMap2 = n0.a1.f9068a;
                                n0.i0.n(view3, jVar2, j2);
                            }
                        }
                        if (zIsEmpty4) {
                            z4 = false;
                        } else {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList4);
                            pVar.f2250l.add(arrayList7);
                            arrayList4.clear();
                            j jVar3 = new j(2, pVar, arrayList7);
                            if (z6 && zIsEmpty2 && zIsEmpty3) {
                                jVar3.run();
                                z4 = false;
                            } else {
                                if (z6) {
                                    j2 = 0;
                                }
                                long jMax = Math.max(!zIsEmpty2 ? pVar.f2347e : 0L, zIsEmpty3 ? 0L : pVar.f) + j2;
                                z4 = false;
                                View view4 = ((s1) arrayList7.get(0)).itemView;
                                WeakHashMap weakHashMap3 = n0.a1.f9068a;
                                n0.i0.n(view4, jVar3, jMax);
                            }
                        }
                    }
                } else {
                    z4 = false;
                }
                recyclerView.f2022m0 = z4;
                break;
        }
    }
}
