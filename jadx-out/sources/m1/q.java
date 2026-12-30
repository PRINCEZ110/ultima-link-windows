package m1;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f9018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewGroup f9019b;

    /* JADX WARN: Code duplicated, block: B:101:0x0224  */
    /* JADX WARN: Code duplicated, block: B:105:0x0242  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:134:0x01ee A[EDGE_INSN: B:134:0x01ee->B:89:0x01ee BREAK  A[LOOP:1: B:18:0x0085->B:88:0x01e4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x004d  */
    /* JADX WARN: Code duplicated, block: B:166:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0054 A[LOOP:0: B:15:0x0052->B:16:0x0054, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x008a  */
    /* JADX WARN: Code duplicated, block: B:22:0x008e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0091  */
    /* JADX WARN: Code duplicated, block: B:26:0x0094  */
    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:46:0x0103  */
    /* JADX WARN: Code duplicated, block: B:48:0x0114  */
    /* JADX WARN: Code duplicated, block: B:61:0x0158  */
    /* JADX WARN: Code duplicated, block: B:63:0x0167  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:94:0x0203  */
    /* JADX WARN: Code duplicated, block: B:99:0x0216  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        int i3;
        androidx.emoji2.text.u uVar;
        androidx.emoji2.text.u uVar2;
        p.b bVar;
        p.b bVar2;
        int i6;
        int[] iArr;
        boolean z4;
        int i7;
        int i8;
        p.b bVarO;
        int i9;
        Animator animator;
        l lVar;
        View view;
        u uVar3;
        u uVar4;
        int i10;
        boolean z6;
        int i11;
        View view2;
        u uVar5;
        p.b bVar3;
        int i12;
        int i13;
        View view3;
        View view4;
        SparseArray sparseArray;
        int size;
        int i14;
        View view5;
        View view6;
        p.e eVar;
        int iG;
        int i15;
        View view7;
        boolean z7;
        int size2;
        int i16;
        n nVar = this.f9018a;
        ViewGroup viewGroup = this.f9019b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        boolean z8 = true;
        if (!r.f9022c.remove(viewGroup)) {
            return true;
        }
        p.b bVarB = r.b();
        Long l6 = null;
        ArrayList arrayList2 = (ArrayList) bVarB.getOrDefault(viewGroup, null);
        if (arrayList2 != null) {
            arrayList = arrayList2.size() > 0 ? new ArrayList(arrayList2) : null;
            arrayList2.add(nVar);
            nVar.a(new p(this, bVarB));
            i3 = 0;
            nVar.h(viewGroup, false);
            if (arrayList != null) {
                size2 = arrayList.size();
                i16 = 0;
                while (i16 < size2) {
                    Object obj = arrayList.get(i16);
                    i16++;
                    ((n) obj).x(viewGroup);
                }
            }
            nVar.f9007k = new ArrayList();
            nVar.f9008l = new ArrayList();
            uVar = nVar.f9003g;
            uVar2 = nVar.f9004h;
            bVar = new p.b((p.b) uVar.f1625a);
            bVar2 = new p.b((p.b) uVar2.f1625a);
            i6 = 0;
            while (true) {
                iArr = nVar.f9006j;
                if (i6 < iArr.length) {
                    break;
                }
                i10 = iArr[i6];
                if (i10 != z8) {
                    z6 = z8;
                    for (i11 = bVar.f9790c - 1; i11 >= 0; i11--) {
                        view2 = (View) bVar.h(i11);
                        if (view2 == null && nVar.s(view2) && (uVar5 = (u) bVar2.remove(view2)) != null && nVar.s(uVar5.f9030b)) {
                            nVar.f9007k.add((u) bVar.i(i11));
                            nVar.f9008l.add(uVar5);
                        }
                    }
                } else if (i10 != 2) {
                    z6 = z8;
                    bVar3 = (p.b) uVar.f1628d;
                    p.b bVar4 = (p.b) uVar2.f1628d;
                    i12 = bVar3.f9790c;
                    for (i13 = 0; i13 < i12; i13++) {
                        view3 = (View) bVar3.j(i13);
                        if (view3 == null && nVar.s(view3) && (view4 = (View) bVar4.getOrDefault(bVar3.h(i13), null)) != null && nVar.s(view4)) {
                            u uVar6 = (u) bVar.getOrDefault(view3, null);
                            u uVar7 = (u) bVar2.getOrDefault(view4, null);
                            if (uVar6 != null && uVar7 != null) {
                                nVar.f9007k.add(uVar6);
                                nVar.f9008l.add(uVar7);
                                bVar.remove(view3);
                                bVar2.remove(view4);
                            }
                        }
                    }
                } else if (i10 != 3) {
                    if (i10 == 4) {
                        eVar = (p.e) uVar.f1627c;
                        p.e eVar2 = (p.e) uVar2.f1627c;
                        iG = eVar.g();
                        i15 = i3;
                        while (i15 < iG) {
                            view7 = (View) eVar.h(i15);
                            if (view7 == null && nVar.s(view7)) {
                                z7 = z8;
                                p.b bVar5 = bVar;
                                View view8 = (View) eVar2.c(eVar.d(i15), l6);
                                if (view8 == null || !nVar.s(view8)) {
                                    bVar = bVar5;
                                } else {
                                    bVar = bVar5;
                                    u uVar8 = (u) bVar.getOrDefault(view7, l6);
                                    u uVar9 = (u) bVar2.getOrDefault(view8, l6);
                                    if (uVar8 != null && uVar9 != null) {
                                        nVar.f9007k.add(uVar8);
                                        nVar.f9008l.add(uVar9);
                                        bVar.remove(view7);
                                        bVar2.remove(view8);
                                    }
                                }
                            } else {
                                z7 = z8;
                            }
                            i15++;
                            z8 = z7;
                            l6 = null;
                        }
                    }
                    z6 = z8;
                } else {
                    z6 = z8;
                    sparseArray = (SparseArray) uVar.f1626b;
                    SparseArray sparseArray2 = (SparseArray) uVar2.f1626b;
                    size = sparseArray.size();
                    for (i14 = 0; i14 < size; i14++) {
                        view5 = (View) sparseArray.valueAt(i14);
                        if (view5 == null && nVar.s(view5) && (view6 = (View) sparseArray2.get(sparseArray.keyAt(i14))) != null && nVar.s(view6)) {
                            u uVar10 = (u) bVar.getOrDefault(view5, null);
                            u uVar11 = (u) bVar2.getOrDefault(view6, null);
                            if (uVar10 != null && uVar11 != null) {
                                nVar.f9007k.add(uVar10);
                                nVar.f9008l.add(uVar11);
                                bVar.remove(view5);
                                bVar2.remove(view6);
                            }
                        }
                    }
                }
                i6++;
                z8 = z6;
                i3 = 0;
                l6 = null;
            }
            z4 = z8;
            for (i7 = 0; i7 < bVar.f9790c; i7++) {
                uVar4 = (u) bVar.j(i7);
                if (nVar.s(uVar4.f9030b)) {
                    nVar.f9007k.add(uVar4);
                    nVar.f9008l.add(null);
                }
            }
            for (i8 = 0; i8 < bVar2.f9790c; i8++) {
                uVar3 = (u) bVar2.j(i8);
                if (nVar.s(uVar3.f9030b)) {
                    nVar.f9008l.add(uVar3);
                    nVar.f9007k.add(null);
                }
            }
            bVarO = n.o();
            int i17 = bVarO.f9790c;
            x xVar = v.f9032a;
            WindowId windowId = viewGroup.getWindowId();
            i9 = i17 - 1;
            while (i9 >= 0) {
                animator = (Animator) bVarO.h(i9);
                if (animator == null && (lVar = (l) bVarO.getOrDefault(animator, null)) != null && (view = lVar.f8990a) != null && lVar.f8993d.f8968a.equals(windowId)) {
                    u uVar12 = lVar.f8992c;
                    boolean z9 = z4;
                    u uVarQ = nVar.q(view, z9);
                    u uVarN = nVar.n(view, z9);
                    if (uVarQ == null && uVarN == null) {
                        uVarN = (u) ((p.b) nVar.f9004h.f1625a).getOrDefault(view, null);
                    }
                    if ((uVarQ != null || uVarN != null) && lVar.f8994e.r(uVar12, uVarN)) {
                        if (animator.isRunning() || animator.isStarted()) {
                            animator.cancel();
                        } else {
                            bVarO.remove(animator);
                        }
                    }
                }
                i9--;
                z4 = true;
            }
            nVar.l(viewGroup, nVar.f9003g, nVar.f9004h, nVar.f9007k, nVar.f9008l);
            nVar.y();
            return true;
        }
        arrayList2 = new ArrayList();
        bVarB.put(viewGroup, arrayList2);
        arrayList2.add(nVar);
        nVar.a(new p(this, bVarB));
        i3 = 0;
        nVar.h(viewGroup, false);
        if (arrayList != null) {
            size2 = arrayList.size();
            i16 = 0;
            while (i16 < size2) {
                Object obj2 = arrayList.get(i16);
                i16++;
                ((n) obj2).x(viewGroup);
            }
        }
        nVar.f9007k = new ArrayList();
        nVar.f9008l = new ArrayList();
        uVar = nVar.f9003g;
        uVar2 = nVar.f9004h;
        bVar = new p.b((p.b) uVar.f1625a);
        bVar2 = new p.b((p.b) uVar2.f1625a);
        i6 = 0;
        while (true) {
            iArr = nVar.f9006j;
            if (i6 < iArr.length) {
                break;
                break;
            }
            i10 = iArr[i6];
            if (i10 != z8) {
                z6 = z8;
                while (i11 >= 0) {
                    view2 = (View) bVar.h(i11);
                    if (view2 == null) {
                    }
                }
            } else if (i10 != 2) {
                z6 = z8;
                bVar3 = (p.b) uVar.f1628d;
                p.b bVar6 = (p.b) uVar2.f1628d;
                i12 = bVar3.f9790c;
                while (i13 < i12) {
                    view3 = (View) bVar3.j(i13);
                    if (view3 == null) {
                    }
                }
            } else if (i10 != 3) {
                if (i10 == 4) {
                    eVar = (p.e) uVar.f1627c;
                    p.e eVar3 = (p.e) uVar2.f1627c;
                    iG = eVar.g();
                    i15 = i3;
                    while (i15 < iG) {
                        view7 = (View) eVar.h(i15);
                        if (view7 == null) {
                            z7 = z8;
                        } else {
                            z7 = z8;
                        }
                        i15++;
                        z8 = z7;
                        l6 = null;
                    }
                }
                z6 = z8;
            } else {
                z6 = z8;
                sparseArray = (SparseArray) uVar.f1626b;
                SparseArray sparseArray3 = (SparseArray) uVar2.f1626b;
                size = sparseArray.size();
                while (i14 < size) {
                    view5 = (View) sparseArray.valueAt(i14);
                    if (view5 == null) {
                    }
                }
            }
            i6++;
            z8 = z6;
            i3 = 0;
            l6 = null;
        }
        z4 = z8;
        while (i7 < bVar.f9790c) {
            uVar4 = (u) bVar.j(i7);
            if (nVar.s(uVar4.f9030b)) {
                nVar.f9007k.add(uVar4);
                nVar.f9008l.add(null);
            }
        }
        while (i8 < bVar2.f9790c) {
            uVar3 = (u) bVar2.j(i8);
            if (nVar.s(uVar3.f9030b)) {
                nVar.f9008l.add(uVar3);
                nVar.f9007k.add(null);
            }
        }
        bVarO = n.o();
        int i18 = bVarO.f9790c;
        x xVar2 = v.f9032a;
        WindowId windowId2 = viewGroup.getWindowId();
        i9 = i18 - 1;
        while (i9 >= 0) {
            animator = (Animator) bVarO.h(i9);
            if (animator == null) {
            }
            i9--;
            z4 = true;
        }
        nVar.l(viewGroup, nVar.f9003g, nVar.f9004h, nVar.f9007k, nVar.f9008l);
        nVar.y();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.f9019b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        r.f9022c.remove(viewGroup);
        ArrayList arrayList = (ArrayList) r.b().getOrDefault(viewGroup, null);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((n) obj).x(viewGroup);
            }
        }
        this.f9018a.i(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
