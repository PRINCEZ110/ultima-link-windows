package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f2201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f2202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f2203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2204e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i1 f2205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2206h;

    public j1(RecyclerView recyclerView) {
        this.f2206h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f2200a = arrayList;
        this.f2201b = null;
        this.f2202c = new ArrayList();
        this.f2203d = Collections.unmodifiableList(arrayList);
        this.f2204e = 2;
        this.f = 2;
    }

    public final void a(s1 s1Var, boolean z4) {
        RecyclerView.j(s1Var);
        View view = s1Var.itemView;
        RecyclerView recyclerView = this.f2206h;
        u1 u1Var = recyclerView.f2024n0;
        if (u1Var != null) {
            t1 t1Var = u1Var.f2298e;
            n0.a1.p(view, t1Var != null ? (n0.c) ((WeakHashMap) t1Var.f).remove(view) : null);
        }
        if (z4) {
            t0 t0Var = recyclerView.f2020l;
            if (t0Var != null) {
                t0Var.onViewRecycled(s1Var);
            }
            if (recyclerView.f2012g0 != null) {
                recyclerView.f.k(s1Var);
            }
        }
        s1Var.mOwnerRecyclerView = null;
        i1 i1VarC = c();
        i1VarC.getClass();
        int itemViewType = s1Var.getItemViewType();
        ArrayList arrayList = i1VarC.a(itemViewType).f2175a;
        if (((h1) i1VarC.f2181a.get(itemViewType)).f2176b <= arrayList.size()) {
            return;
        }
        s1Var.resetInternal();
        arrayList.add(s1Var);
    }

    public final int b(int i3) {
        RecyclerView recyclerView = this.f2206h;
        if (i3 >= 0 && i3 < recyclerView.f2012g0.b()) {
            return !recyclerView.f2012g0.f2265g ? i3 : recyclerView.f2006d.g(i3, 0);
        }
        StringBuilder sbP = a3.n.p(i3, "invalid position ", ". State item count is ");
        sbP.append(recyclerView.f2012g0.b());
        sbP.append(recyclerView.z());
        throw new IndexOutOfBoundsException(sbP.toString());
    }

    public final i1 c() {
        if (this.f2205g == null) {
            i1 i1Var = new i1();
            i1Var.f2181a = new SparseArray();
            i1Var.f2182b = 0;
            this.f2205g = i1Var;
        }
        return this.f2205g;
    }

    public final void d() {
        ArrayList arrayList = this.f2202c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.f1997w0;
        a0 a0Var = this.f2206h.f2010f0;
        int[] iArr2 = a0Var.f2075c;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        a0Var.f2076d = 0;
    }

    public final void e(int i3) {
        ArrayList arrayList = this.f2202c;
        a((s1) arrayList.get(i3), true);
        arrayList.remove(i3);
    }

    public final void f(View view) {
        s1 s1VarJ = RecyclerView.J(view);
        boolean zIsTmpDetached = s1VarJ.isTmpDetached();
        RecyclerView recyclerView = this.f2206h;
        if (zIsTmpDetached) {
            recyclerView.removeDetachedView(view, false);
        }
        if (s1VarJ.isScrap()) {
            s1VarJ.unScrap();
        } else if (s1VarJ.wasReturnedFromScrap()) {
            s1VarJ.clearReturnedFromScrapFlag();
        }
        g(s1VarJ);
        if (recyclerView.K == null || s1VarJ.isRecyclable()) {
            return;
        }
        recyclerView.K.d(s1VarJ);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x0091 A[LOOP:2: B:42:0x0086->B:46:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x0094 A[EDGE_INSN: B:73:0x0094->B:47:0x0094 BREAK  A[LOOP:1: B:38:0x0073->B:45:0x008e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0094 A[EDGE_INSN: B:74:0x0094->B:47:0x0094 BREAK  A[LOOP:1: B:38:0x0073->B:45:0x008e, LOOP_LABEL: LOOP:1: B:38:0x0073->B:45:0x008e], SYNTHETIC] */
    public final void g(s1 s1Var) {
        boolean z4;
        int i3;
        int i6;
        int i7;
        int i8;
        RecyclerView recyclerView = this.f2206h;
        a0 a0Var = recyclerView.f2010f0;
        boolean z6 = false;
        boolean z7 = true;
        if (s1Var.isScrap() || s1Var.itemView.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(s1Var.isScrap());
            sb.append(" isAttached:");
            sb.append(s1Var.itemView.getParent() != null);
            sb.append(recyclerView.z());
            throw new IllegalArgumentException(sb.toString());
        }
        if (s1Var.isTmpDetached()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + s1Var + recyclerView.z());
        }
        if (s1Var.shouldIgnore()) {
            throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + recyclerView.z());
        }
        boolean zDoesTransientStatePreventRecycling = s1Var.doesTransientStatePreventRecycling();
        t0 t0Var = recyclerView.f2020l;
        if ((t0Var != null && zDoesTransientStatePreventRecycling && t0Var.onFailedToRecycleView(s1Var)) || s1Var.isRecyclable()) {
            if (this.f <= 0 || s1Var.hasAnyOfTheFlags(526)) {
                z4 = false;
            } else {
                ArrayList arrayList = this.f2202c;
                int size = arrayList.size();
                if (size >= this.f && size > 0) {
                    e(0);
                    size--;
                }
                int[] iArr = RecyclerView.f1997w0;
                if (size > 0) {
                    int i9 = s1Var.mPosition;
                    if (a0Var.f2075c != null) {
                        int i10 = a0Var.f2076d * 2;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= i10) {
                                i3 = size - 1;
                                loop1: while (i3 >= 0) {
                                    i6 = ((s1) arrayList.get(i3)).mPosition;
                                    if (a0Var.f2075c != null) {
                                        break;
                                    }
                                    i7 = a0Var.f2076d * 2;
                                    i8 = 0;
                                    while (true) {
                                        if (i8 < i7) {
                                            break loop1;
                                        } else if (a0Var.f2075c[i8] == i6) {
                                            break;
                                        } else {
                                            i8 += 2;
                                        }
                                    }
                                    i3--;
                                }
                                size = i3 + 1;
                            } else if (a0Var.f2075c[i11] != i9) {
                                i11 += 2;
                            }
                        }
                    } else {
                        i3 = size - 1;
                        loop1: while (i3 >= 0) {
                            i6 = ((s1) arrayList.get(i3)).mPosition;
                            if (a0Var.f2075c != null) {
                                break;
                                break;
                            }
                            i7 = a0Var.f2076d * 2;
                            i8 = 0;
                            while (true) {
                                if (i8 < i7) {
                                    break loop1;
                                    break loop1;
                                } else if (a0Var.f2075c[i8] == i6) {
                                    break;
                                } else {
                                    i8 += 2;
                                }
                            }
                            i3--;
                        }
                        size = i3 + 1;
                    }
                }
                arrayList.add(size, s1Var);
                z4 = true;
            }
            if (z4) {
                z7 = false;
            } else {
                a(s1Var, true);
            }
            z6 = z4;
        } else {
            z7 = false;
        }
        recyclerView.f.k(s1Var);
        if (z6 || z7 || !zDoesTransientStatePreventRecycling) {
            return;
        }
        s1Var.mOwnerRecyclerView = null;
    }

    public final void h(View view) {
        z0 z0Var;
        s1 s1VarJ = RecyclerView.J(view);
        boolean zHasAnyOfTheFlags = s1VarJ.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.f2206h;
        if (!zHasAnyOfTheFlags && s1VarJ.isUpdated() && (z0Var = recyclerView.K) != null) {
            p pVar = (p) z0Var;
            if (s1VarJ.getUnmodifiedPayloads().isEmpty() && pVar.f2245g && !s1VarJ.isInvalid()) {
                if (this.f2201b == null) {
                    this.f2201b = new ArrayList();
                }
                s1VarJ.setScrapContainer(this, true);
                this.f2201b.add(s1VarJ);
                return;
            }
        }
        if (!s1VarJ.isInvalid() || s1VarJ.isRemoved() || recyclerView.f2020l.hasStableIds()) {
            s1VarJ.setScrapContainer(this, false);
            this.f2200a.add(s1VarJ);
        } else {
            throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + recyclerView.z());
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:102:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:117:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:119:0x0205  */
    /* JADX WARN: Code duplicated, block: B:120:0x020e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0214  */
    /* JADX WARN: Code duplicated, block: B:124:0x021c  */
    /* JADX WARN: Code duplicated, block: B:127:0x023a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0245  */
    /* JADX WARN: Code duplicated, block: B:132:0x024d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0257  */
    /* JADX WARN: Code duplicated, block: B:136:0x0265  */
    /* JADX WARN: Code duplicated, block: B:138:0x0273  */
    /* JADX WARN: Code duplicated, block: B:151:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:155:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:166:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:167:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:169:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:171:0x030c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0314  */
    /* JADX WARN: Code duplicated, block: B:175:0x031c  */
    /* JADX WARN: Code duplicated, block: B:178:0x032f A[LOOP:3: B:174:0x031a->B:178:0x032f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:179:0x0332 A[EDGE_INSN: B:179:0x0332->B:180:0x0333 BREAK  A[LOOP:3: B:174:0x031a->B:178:0x032f]] */
    /* JADX WARN: Code duplicated, block: B:181:0x0335  */
    /* JADX WARN: Code duplicated, block: B:184:0x033d  */
    /* JADX WARN: Code duplicated, block: B:186:0x0345  */
    /* JADX WARN: Code duplicated, block: B:192:0x0359  */
    /* JADX WARN: Code duplicated, block: B:194:0x035d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:197:0x036e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0387  */
    /* JADX WARN: Code duplicated, block: B:205:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:213:0x03da  */
    /* JADX WARN: Code duplicated, block: B:219:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:221:0x0403  */
    /* JADX WARN: Code duplicated, block: B:227:0x0415  */
    /* JADX WARN: Code duplicated, block: B:229:0x0429  */
    /* JADX WARN: Code duplicated, block: B:231:0x0435  */
    /* JADX WARN: Code duplicated, block: B:236:0x0455  */
    /* JADX WARN: Code duplicated, block: B:239:0x0462  */
    /* JADX WARN: Code duplicated, block: B:242:0x046b  */
    /* JADX WARN: Code duplicated, block: B:244:0x046e  */
    /* JADX WARN: Code duplicated, block: B:246:0x0478  */
    /* JADX WARN: Code duplicated, block: B:247:0x047e  */
    /* JADX WARN: Code duplicated, block: B:251:0x0485  */
    /* JADX WARN: Code duplicated, block: B:253:0x0489  */
    /* JADX WARN: Code duplicated, block: B:256:0x0490  */
    /* JADX WARN: Code duplicated, block: B:258:0x0494  */
    /* JADX WARN: Code duplicated, block: B:259:0x0499  */
    /* JADX WARN: Code duplicated, block: B:261:0x04a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:264:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:267:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:271:0x04be  */
    /* JADX WARN: Code duplicated, block: B:272:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:274:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:275:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:278:0x04e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:280:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:291:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x02c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x0328 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x0332 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x02ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0080 A[EDGE_INSN: B:35:0x0080->B:36:0x0081 BREAK  A[LOOP:0: B:14:0x0024->B:20:0x003e]] */
    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:70:0x010b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x012a  */
    /* JADX WARN: Code duplicated, block: B:80:0x013a A[EDGE_INSN: B:80:0x013a->B:98:0x01b4 BREAK  A[LOOP:1: B:43:0x0092->B:55:0x00be]] */
    /* JADX WARN: Code duplicated, block: B:81:0x0149  */
    /* JADX WARN: Code duplicated, block: B:83:0x0164  */
    /* JADX WARN: Code duplicated, block: B:85:0x0178  */
    /* JADX WARN: Code duplicated, block: B:87:0x018c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0193  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b6  */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x0149, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x0164, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x0178, please report this as an issue */
    public final s1 i(int i3, long j2) {
        s1 s1Var;
        boolean z4;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z6;
        long j5;
        long j6;
        int itemViewType;
        long nanoTime;
        long j7;
        AccessibilityManager accessibilityManager;
        boolean z7;
        boolean z8;
        Object[] objArr;
        View view;
        u1 u1Var;
        t1 t1Var;
        View.AccessibilityDelegate accessibilityDelegateD;
        long j8;
        ViewGroup.LayoutParams layoutParams;
        e1 e1Var;
        int iG;
        int itemViewType2;
        s1 s1VarCreateViewHolder;
        RecyclerView recyclerViewE;
        long nanoTime2;
        long j9;
        long j10;
        boolean z9;
        h1 h1Var;
        s1 s1Var2;
        ArrayList arrayList3;
        int size;
        long itemId;
        int size2;
        int size3;
        s1 s1Var3;
        s1 s1Var4;
        int size4;
        int i6;
        ArrayList arrayList4;
        int size5;
        int i7;
        View view2;
        int size6;
        int i8;
        s1 s1Var5;
        s1 s1VarJ;
        androidx.appcompat.app.u0 u0Var;
        i iVar;
        int iIndexOfChild;
        i iVar2;
        int iIndexOfChild2;
        int iB;
        s1 s1VarJ2;
        int i9;
        boolean z10;
        s1 s1Var6;
        int size7;
        int iG2;
        RecyclerView recyclerView = this.f2206h;
        p1 p1Var = recyclerView.f2012g0;
        if (i3 < 0 || i3 >= p1Var.b()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i3 + "(" + i3 + "). Item count:" + p1Var.b() + recyclerView.z());
        }
        n0.c cVar = null;
        if (p1Var.f2265g) {
            ArrayList arrayList5 = this.f2201b;
            if (arrayList5 != null && (size7 = arrayList5.size()) != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= size7) {
                        if (recyclerView.f2020l.hasStableIds() && (iG2 = recyclerView.f2006d.g(i3, 0)) > 0 && iG2 < recyclerView.f2020l.getItemCount()) {
                            long itemId2 = recyclerView.f2020l.getItemId(iG2);
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size7) {
                                    s1Var = null;
                                    break;
                                }
                                s1 s1Var7 = (s1) this.f2201b.get(i11);
                                if (!s1Var7.wasReturnedFromScrap() && s1Var7.getItemId() == itemId2) {
                                    s1Var7.addFlags(32);
                                    s1Var = s1Var7;
                                    break;
                                }
                                i11++;
                            }
                        } else {
                            s1Var = null;
                            break;
                        }
                    } else {
                        s1Var = (s1) this.f2201b.get(i10);
                        if (!s1Var.wasReturnedFromScrap() && s1Var.getLayoutPosition() == i3) {
                            s1Var.addFlags(32);
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                s1Var = null;
                break;
            }
            if (s1Var != null) {
                z4 = true;
            }
            arrayList = this.f2200a;
            arrayList2 = this.f2202c;
            if (s1Var == null) {
                size4 = arrayList.size();
                i6 = 0;
                while (true) {
                    if (i6 < size4) {
                        arrayList4 = (ArrayList) recyclerView.f2008e.f424d;
                        size5 = arrayList4.size();
                        i7 = 0;
                        while (true) {
                            if (i7 < size5) {
                                z6 = true;
                                view2 = null;
                                break;
                            }
                            view2 = (View) arrayList4.get(i7);
                            s1VarJ2 = RecyclerView.J(view2);
                            z6 = true;
                            if (s1VarJ2.getLayoutPosition() != i3 && !s1VarJ2.isInvalid() && !s1VarJ2.isRemoved()) {
                                break;
                            }
                            i7++;
                        }
                        if (view2 != null) {
                            size6 = arrayList2.size();
                            i8 = 0;
                            while (true) {
                                if (i8 < size6) {
                                    s1Var = null;
                                    break;
                                }
                                s1Var5 = (s1) arrayList2.get(i8);
                                if (s1Var5.isInvalid() && s1Var5.getLayoutPosition() == i3 && !s1Var5.isAttachedToTransitionOverlay()) {
                                    arrayList2.remove(i8);
                                    s1Var = s1Var5;
                                    break;
                                }
                                i8++;
                            }
                        } else {
                            s1VarJ = RecyclerView.J(view2);
                            u0Var = recyclerView.f2008e;
                            iVar = (i) u0Var.f423c;
                            iIndexOfChild = ((s0) u0Var.f422b).f2287a.indexOfChild(view2);
                            if (iIndexOfChild >= 0) {
                                throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                            }
                            if (iVar.d(iIndexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                            }
                            iVar.a(iIndexOfChild);
                            u0Var.N(view2);
                            androidx.appcompat.app.u0 u0Var2 = recyclerView.f2008e;
                            iVar2 = (i) u0Var2.f423c;
                            iIndexOfChild2 = ((s0) u0Var2.f422b).f2287a.indexOfChild(view2);
                            if (iIndexOfChild2 == -1 && !iVar2.d(iIndexOfChild2)) {
                                iB = iIndexOfChild2 - iVar2.b(iIndexOfChild2);
                            } else {
                                iB = -1;
                            }
                            if (iB != -1) {
                                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + s1VarJ + recyclerView.z());
                            }
                            recyclerView.f2008e.q(iB);
                            h(view2);
                            s1VarJ.addFlags(8224);
                            s1Var = s1VarJ;
                            break;
                        }
                    } else {
                        s1Var6 = (s1) arrayList.get(i6);
                        if (s1Var6.wasReturnedFromScrap() && s1Var6.getLayoutPosition() == i3 && !s1Var6.isInvalid() && (p1Var.f2265g || !s1Var6.isRemoved())) {
                            s1Var6.addFlags(32);
                            s1Var = s1Var6;
                            z6 = true;
                            break;
                        }
                        i6++;
                    }
                }
                if (s1Var != null) {
                    if (!s1Var.isRemoved()) {
                        z10 = p1Var.f2265g;
                    } else {
                        i9 = s1Var.mPosition;
                        if (i9 >= 0 || i9 >= recyclerView.f2020l.getItemCount()) {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + s1Var + recyclerView.z());
                        }
                        z10 = ((p1Var.f2265g || recyclerView.f2020l.getItemViewType(s1Var.mPosition) == s1Var.getItemViewType()) && (!recyclerView.f2020l.hasStableIds() || s1Var.getItemId() == recyclerView.f2020l.getItemId(s1Var.mPosition))) ? z6 : false;
                    }
                    if (z10) {
                        z4 = z6;
                    } else {
                        s1Var.addFlags(4);
                        if (s1Var.isScrap()) {
                            recyclerView.removeDetachedView(s1Var.itemView, false);
                            s1Var.unScrap();
                        } else if (s1Var.wasReturnedFromScrap()) {
                            s1Var.clearReturnedFromScrapFlag();
                        }
                        g(s1Var);
                        s1Var = null;
                    }
                }
            } else {
                z6 = true;
            }
            if (s1Var == null) {
                iG = recyclerView.f2006d.g(i3, 0);
                if (iG >= 0) {
                    j5 = 3;
                    if (iG < recyclerView.f2020l.getItemCount()) {
                        itemViewType2 = recyclerView.f2020l.getItemViewType(iG);
                        if (recyclerView.f2020l.hasStableIds()) {
                            itemId = recyclerView.f2020l.getItemId(iG);
                            size2 = arrayList.size() - 1;
                            while (true) {
                                if (size2 >= 0) {
                                    j6 = 4;
                                    size3 = arrayList2.size() - 1;
                                    while (true) {
                                        if (size3 >= 0) {
                                            s1Var3 = (s1) arrayList2.get(size3);
                                            if (s1Var3.getItemId() == itemId || s1Var3.isAttachedToTransitionOverlay()) {
                                                size3--;
                                            } else {
                                                if (itemViewType2 == s1Var3.getItemViewType()) {
                                                    arrayList2.remove(size3);
                                                    s1Var = s1Var3;
                                                    break;
                                                }
                                                e(size3);
                                            }
                                        }
                                        s1Var = null;
                                        break;
                                    }
                                }
                                s1Var4 = (s1) arrayList.get(size2);
                                if (s1Var4.getItemId() != itemId && !s1Var4.wasReturnedFromScrap()) {
                                    j6 = 4;
                                    if (itemViewType2 == s1Var4.getItemViewType()) {
                                        s1Var4.addFlags(32);
                                        if (s1Var4.isRemoved() && !p1Var.f2265g) {
                                            s1Var4.setFlags(2, 14);
                                        }
                                        s1Var = s1Var4;
                                        break;
                                    }
                                    arrayList.remove(size2);
                                    recyclerView.removeDetachedView(s1Var4.itemView, false);
                                    s1 s1VarJ3 = RecyclerView.J(s1Var4.itemView);
                                    s1VarJ3.mScrapContainer = null;
                                    s1VarJ3.mInChangeScrap = false;
                                    s1VarJ3.clearReturnedFromScrapFlag();
                                    g(s1VarJ3);
                                }
                                size2--;
                            }
                            if (s1Var != null) {
                                s1Var.mPosition = iG;
                                z4 = z6;
                            }
                        } else {
                            j6 = 4;
                        }
                        if (s1Var == null) {
                            h1Var = (h1) c().f2181a.get(itemViewType2);
                            if (h1Var != null) {
                                s1Var2 = null;
                                break;
                            }
                            arrayList3 = h1Var.f2175a;
                            if (arrayList3.isEmpty()) {
                                size = arrayList3.size() - 1;
                                while (true) {
                                    if (size >= 0) {
                                        s1Var2 = null;
                                        break;
                                    }
                                    if (!((s1) arrayList3.get(size)).isAttachedToTransitionOverlay()) {
                                        s1Var2 = (s1) arrayList3.remove(size);
                                        break;
                                    }
                                    size--;
                                }
                            } else {
                                s1Var2 = null;
                                break;
                            }
                            if (s1Var2 != null) {
                                s1Var2.resetInternal();
                                int[] iArr = RecyclerView.f1997w0;
                            }
                            s1Var = s1Var2;
                        }
                        if (s1Var == null) {
                            long nanoTime3 = recyclerView.getNanoTime();
                            if (j2 != Long.MAX_VALUE) {
                                j10 = this.f2205g.a(itemViewType2).f2177c;
                                if (j10 != 0 || j10 + nanoTime3 < j2) {
                                    z9 = z6;
                                } else {
                                    z9 = false;
                                }
                                if (!z9) {
                                    return null;
                                }
                            }
                            s1VarCreateViewHolder = recyclerView.f2020l.createViewHolder(recyclerView, itemViewType2);
                            int[] iArr2 = RecyclerView.f1997w0;
                            recyclerViewE = RecyclerView.E(s1VarCreateViewHolder.itemView);
                            if (recyclerViewE != null) {
                                s1VarCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewE);
                            }
                            nanoTime2 = recyclerView.getNanoTime() - nanoTime3;
                            h1 h1VarA = this.f2205g.a(itemViewType2);
                            j9 = h1VarA.f2177c;
                            if (j9 != 0) {
                                nanoTime2 = (nanoTime2 / j6) + ((j9 / j6) * 3);
                            }
                            h1VarA.f2177c = nanoTime2;
                            s1Var = s1VarCreateViewHolder;
                        }
                    }
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i3 + "(offset:" + iG + ").state:" + p1Var.b() + recyclerView.z());
            }
            j5 = 3;
            j6 = 4;
            if (z4 && !p1Var.f2265g && s1Var.hasAnyOfTheFlags(8192)) {
                s1Var.setFlags(0, 8192);
                if (p1Var.f2268j) {
                    z0.b(s1Var);
                    z0 z0Var = recyclerView.K;
                    s1Var.getUnmodifiedPayloads();
                    z0Var.getClass();
                    y0 y0Var = new y0();
                    y0Var.a(s1Var);
                    recyclerView.W(s1Var, y0Var);
                }
            }
            if (p1Var.f2265g || !s1Var.isBound()) {
                if (s1Var.isBound() || s1Var.needsUpdate() || s1Var.isInvalid()) {
                    int iG3 = recyclerView.f2006d.g(i3, 0);
                    s1Var.mOwnerRecyclerView = recyclerView;
                    itemViewType = s1Var.getItemViewType();
                    long nanoTime4 = recyclerView.getNanoTime();
                    if (j2 != Long.MAX_VALUE) {
                        j8 = this.f2205g.a(itemViewType).f2178d;
                        if (j8 != 0 || j8 + nanoTime4 < j2) {
                        }
                    }
                    recyclerView.f2020l.bindViewHolder(s1Var, iG3);
                    nanoTime = recyclerView.getNanoTime() - nanoTime4;
                    h1 h1VarA2 = this.f2205g.a(s1Var.getItemViewType());
                    j7 = h1VarA2.f2178d;
                    if (j7 != 0) {
                        nanoTime = (nanoTime / j6) + ((j7 / j6) * j5);
                    }
                    h1VarA2.f2178d = nanoTime;
                    accessibilityManager = recyclerView.f2043z;
                    if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                        z7 = z6;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        view = s1Var.itemView;
                        WeakHashMap weakHashMap = n0.a1.f9068a;
                        if (n0.i0.c(view) == 0) {
                            z8 = z6;
                            n0.i0.s(view, z8 ? 1 : 0);
                        } else {
                            z8 = z6;
                        }
                        u1Var = recyclerView.f2024n0;
                        if (u1Var != null) {
                            t1Var = u1Var.f2298e;
                            if (t1Var != null) {
                                accessibilityDelegateD = n0.a1.d(view);
                                if (accessibilityDelegateD != null) {
                                    if (accessibilityDelegateD instanceof n0.a) {
                                        cVar = ((n0.a) accessibilityDelegateD).f9067a;
                                    } else {
                                        cVar = new n0.c(accessibilityDelegateD);
                                    }
                                }
                                if (cVar != null && cVar != t1Var) {
                                    ((WeakHashMap) t1Var.f).put(view, cVar);
                                }
                            }
                            n0.a1.p(view, t1Var);
                        }
                    } else {
                        z8 = z6;
                    }
                    if (p1Var.f2265g) {
                        s1Var.mPreLayoutPosition = i3;
                    }
                    objArr = z8 ? 1 : 0;
                }
                layoutParams = s1Var.itemView.getLayoutParams();
                if (layoutParams == null) {
                    e1Var = (e1) recyclerView.generateDefaultLayoutParams();
                    s1Var.itemView.setLayoutParams(e1Var);
                } else if (recyclerView.checkLayoutParams(layoutParams)) {
                    e1Var = (e1) layoutParams;
                } else {
                    e1Var = (e1) recyclerView.generateLayoutParams(layoutParams);
                    s1Var.itemView.setLayoutParams(e1Var);
                }
                e1Var.f2138a = s1Var;
                if (z4 || objArr == null) {
                    z8 = false;
                }
                e1Var.f2141d = z8;
                return s1Var;
            }
            s1Var.mPreLayoutPosition = i3;
            objArr = null;
            z8 = z6;
            layoutParams = s1Var.itemView.getLayoutParams();
            if (layoutParams == null) {
                e1Var = (e1) recyclerView.generateDefaultLayoutParams();
                s1Var.itemView.setLayoutParams(e1Var);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                e1Var = (e1) recyclerView.generateLayoutParams(layoutParams);
                s1Var.itemView.setLayoutParams(e1Var);
            } else {
                e1Var = (e1) layoutParams;
            }
            e1Var.f2138a = s1Var;
            if (z4) {
                z8 = false;
            } else {
                z8 = false;
            }
            e1Var.f2141d = z8;
            return s1Var;
        }
        s1Var = null;
        z4 = false;
        arrayList = this.f2200a;
        arrayList2 = this.f2202c;
        if (s1Var == null) {
            size4 = arrayList.size();
            i6 = 0;
            while (true) {
                if (i6 < size4) {
                    arrayList4 = (ArrayList) recyclerView.f2008e.f424d;
                    size5 = arrayList4.size();
                    i7 = 0;
                    while (true) {
                        if (i7 < size5) {
                            z6 = true;
                            view2 = null;
                            break;
                        }
                        view2 = (View) arrayList4.get(i7);
                        s1VarJ2 = RecyclerView.J(view2);
                        z6 = true;
                        if (s1VarJ2.getLayoutPosition() != i3) {
                        }
                        i7++;
                    }
                    if (view2 != null) {
                        size6 = arrayList2.size();
                        i8 = 0;
                        while (true) {
                            if (i8 < size6) {
                                s1Var = null;
                                break;
                            }
                            s1Var5 = (s1) arrayList2.get(i8);
                            if (s1Var5.isInvalid()) {
                            }
                            i8++;
                        }
                    } else {
                        s1VarJ = RecyclerView.J(view2);
                        u0Var = recyclerView.f2008e;
                        iVar = (i) u0Var.f423c;
                        iIndexOfChild = ((s0) u0Var.f422b).f2287a.indexOfChild(view2);
                        if (iIndexOfChild >= 0) {
                            throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                        }
                        if (iVar.d(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                        }
                        iVar.a(iIndexOfChild);
                        u0Var.N(view2);
                        androidx.appcompat.app.u0 u0Var3 = recyclerView.f2008e;
                        iVar2 = (i) u0Var3.f423c;
                        iIndexOfChild2 = ((s0) u0Var3.f422b).f2287a.indexOfChild(view2);
                        if (iIndexOfChild2 == -1) {
                            iB = -1;
                        } else {
                            iB = iIndexOfChild2 - iVar2.b(iIndexOfChild2);
                        }
                        if (iB != -1) {
                            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + s1VarJ + recyclerView.z());
                        }
                        recyclerView.f2008e.q(iB);
                        h(view2);
                        s1VarJ.addFlags(8224);
                        s1Var = s1VarJ;
                        break;
                    }
                } else {
                    s1Var6 = (s1) arrayList.get(i6);
                    if (s1Var6.wasReturnedFromScrap()) {
                    }
                    i6++;
                }
            }
            if (s1Var != null) {
                if (!s1Var.isRemoved()) {
                    i9 = s1Var.mPosition;
                    if (i9 >= 0) {
                    }
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + s1Var + recyclerView.z());
                }
                z10 = p1Var.f2265g;
                if (z10) {
                    s1Var.addFlags(4);
                    if (s1Var.isScrap()) {
                        recyclerView.removeDetachedView(s1Var.itemView, false);
                        s1Var.unScrap();
                    } else if (s1Var.wasReturnedFromScrap()) {
                        s1Var.clearReturnedFromScrapFlag();
                    }
                    g(s1Var);
                    s1Var = null;
                } else {
                    z4 = z6;
                }
            }
        } else {
            z6 = true;
        }
        if (s1Var == null) {
            iG = recyclerView.f2006d.g(i3, 0);
            if (iG >= 0) {
                j5 = 3;
                if (iG < recyclerView.f2020l.getItemCount()) {
                    itemViewType2 = recyclerView.f2020l.getItemViewType(iG);
                    if (recyclerView.f2020l.hasStableIds()) {
                        itemId = recyclerView.f2020l.getItemId(iG);
                        size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 >= 0) {
                                j6 = 4;
                                size3 = arrayList2.size() - 1;
                                while (true) {
                                    if (size3 >= 0) {
                                        s1Var3 = (s1) arrayList2.get(size3);
                                        if (s1Var3.getItemId() == itemId) {
                                        }
                                        size3--;
                                    }
                                    s1Var = null;
                                    break;
                                }
                            }
                            s1Var4 = (s1) arrayList.get(size2);
                            if (s1Var4.getItemId() != itemId) {
                            }
                            size2--;
                        }
                        if (s1Var != null) {
                            s1Var.mPosition = iG;
                            z4 = z6;
                        }
                    } else {
                        j6 = 4;
                    }
                    if (s1Var == null) {
                        h1Var = (h1) c().f2181a.get(itemViewType2);
                        if (h1Var != null) {
                            s1Var2 = null;
                            break;
                        }
                        arrayList3 = h1Var.f2175a;
                        if (arrayList3.isEmpty()) {
                            s1Var2 = null;
                            break;
                        }
                        size = arrayList3.size() - 1;
                        while (true) {
                            if (size >= 0) {
                                s1Var2 = null;
                                break;
                            }
                            if (!((s1) arrayList3.get(size)).isAttachedToTransitionOverlay()) {
                                s1Var2 = (s1) arrayList3.remove(size);
                                break;
                            }
                            size--;
                        }
                        if (s1Var2 != null) {
                            s1Var2.resetInternal();
                            int[] iArr3 = RecyclerView.f1997w0;
                        }
                        s1Var = s1Var2;
                    }
                    if (s1Var == null) {
                        long nanoTime5 = recyclerView.getNanoTime();
                        if (j2 != Long.MAX_VALUE) {
                            j10 = this.f2205g.a(itemViewType2).f2177c;
                            if (j10 != 0) {
                                z9 = z6;
                            } else {
                                z9 = z6;
                            }
                            if (!z9) {
                                return null;
                            }
                        }
                        s1VarCreateViewHolder = recyclerView.f2020l.createViewHolder(recyclerView, itemViewType2);
                        int[] iArr4 = RecyclerView.f1997w0;
                        recyclerViewE = RecyclerView.E(s1VarCreateViewHolder.itemView);
                        if (recyclerViewE != null) {
                            s1VarCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewE);
                        }
                        nanoTime2 = recyclerView.getNanoTime() - nanoTime5;
                        h1 h1VarA3 = this.f2205g.a(itemViewType2);
                        j9 = h1VarA3.f2177c;
                        if (j9 != 0) {
                            nanoTime2 = (nanoTime2 / j6) + ((j9 / j6) * 3);
                        }
                        h1VarA3.f2177c = nanoTime2;
                        s1Var = s1VarCreateViewHolder;
                    }
                }
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i3 + "(offset:" + iG + ").state:" + p1Var.b() + recyclerView.z());
        }
        j5 = 3;
        j6 = 4;
        if (z4) {
            s1Var.setFlags(0, 8192);
            if (p1Var.f2268j) {
                z0.b(s1Var);
                z0 z0Var2 = recyclerView.K;
                s1Var.getUnmodifiedPayloads();
                z0Var2.getClass();
                y0 y0Var2 = new y0();
                y0Var2.a(s1Var);
                recyclerView.W(s1Var, y0Var2);
            }
        }
        if (p1Var.f2265g) {
            if (s1Var.isBound()) {
                int iG4 = recyclerView.f2006d.g(i3, 0);
                s1Var.mOwnerRecyclerView = recyclerView;
                itemViewType = s1Var.getItemViewType();
                long nanoTime6 = recyclerView.getNanoTime();
                if (j2 != Long.MAX_VALUE) {
                    j8 = this.f2205g.a(itemViewType).f2178d;
                    if (j8 != 0) {
                    }
                }
                recyclerView.f2020l.bindViewHolder(s1Var, iG4);
                nanoTime = recyclerView.getNanoTime() - nanoTime6;
                h1 h1VarA4 = this.f2205g.a(s1Var.getItemViewType());
                j7 = h1VarA4.f2178d;
                if (j7 != 0) {
                    nanoTime = (nanoTime / j6) + ((j7 / j6) * j5);
                }
                h1VarA4.f2178d = nanoTime;
                accessibilityManager = recyclerView.f2043z;
                if (accessibilityManager == null) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (z7) {
                    view = s1Var.itemView;
                    WeakHashMap weakHashMap2 = n0.a1.f9068a;
                    if (n0.i0.c(view) == 0) {
                        z8 = z6;
                        n0.i0.s(view, z8 ? 1 : 0);
                    } else {
                        z8 = z6;
                    }
                    u1Var = recyclerView.f2024n0;
                    if (u1Var != null) {
                        t1Var = u1Var.f2298e;
                        if (t1Var != null) {
                            accessibilityDelegateD = n0.a1.d(view);
                            if (accessibilityDelegateD != null) {
                                if (accessibilityDelegateD instanceof n0.a) {
                                    cVar = ((n0.a) accessibilityDelegateD).f9067a;
                                } else {
                                    cVar = new n0.c(accessibilityDelegateD);
                                }
                            }
                            if (cVar != null) {
                                ((WeakHashMap) t1Var.f).put(view, cVar);
                            }
                        }
                        n0.a1.p(view, t1Var);
                    }
                } else {
                    z8 = z6;
                }
                if (p1Var.f2265g) {
                    s1Var.mPreLayoutPosition = i3;
                }
                objArr = z8 ? 1 : 0;
            } else {
                int iG5 = recyclerView.f2006d.g(i3, 0);
                s1Var.mOwnerRecyclerView = recyclerView;
                itemViewType = s1Var.getItemViewType();
                long nanoTime7 = recyclerView.getNanoTime();
                if (j2 != Long.MAX_VALUE) {
                    j8 = this.f2205g.a(itemViewType).f2178d;
                    if (j8 != 0) {
                    }
                }
                recyclerView.f2020l.bindViewHolder(s1Var, iG5);
                nanoTime = recyclerView.getNanoTime() - nanoTime7;
                h1 h1VarA5 = this.f2205g.a(s1Var.getItemViewType());
                j7 = h1VarA5.f2178d;
                if (j7 != 0) {
                    nanoTime = (nanoTime / j6) + ((j7 / j6) * j5);
                }
                h1VarA5.f2178d = nanoTime;
                accessibilityManager = recyclerView.f2043z;
                if (accessibilityManager == null) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (z7) {
                    view = s1Var.itemView;
                    WeakHashMap weakHashMap3 = n0.a1.f9068a;
                    if (n0.i0.c(view) == 0) {
                        z8 = z6;
                        n0.i0.s(view, z8 ? 1 : 0);
                    } else {
                        z8 = z6;
                    }
                    u1Var = recyclerView.f2024n0;
                    if (u1Var != null) {
                        t1Var = u1Var.f2298e;
                        if (t1Var != null) {
                            accessibilityDelegateD = n0.a1.d(view);
                            if (accessibilityDelegateD != null) {
                                if (accessibilityDelegateD instanceof n0.a) {
                                    cVar = ((n0.a) accessibilityDelegateD).f9067a;
                                } else {
                                    cVar = new n0.c(accessibilityDelegateD);
                                }
                            }
                            if (cVar != null) {
                                ((WeakHashMap) t1Var.f).put(view, cVar);
                            }
                        }
                        n0.a1.p(view, t1Var);
                    }
                } else {
                    z8 = z6;
                }
                if (p1Var.f2265g) {
                    s1Var.mPreLayoutPosition = i3;
                }
                objArr = z8 ? 1 : 0;
            }
        } else if (s1Var.isBound()) {
            int iG6 = recyclerView.f2006d.g(i3, 0);
            s1Var.mOwnerRecyclerView = recyclerView;
            itemViewType = s1Var.getItemViewType();
            long nanoTime8 = recyclerView.getNanoTime();
            if (j2 != Long.MAX_VALUE) {
                j8 = this.f2205g.a(itemViewType).f2178d;
                if (j8 != 0) {
                }
            }
            recyclerView.f2020l.bindViewHolder(s1Var, iG6);
            nanoTime = recyclerView.getNanoTime() - nanoTime8;
            h1 h1VarA6 = this.f2205g.a(s1Var.getItemViewType());
            j7 = h1VarA6.f2178d;
            if (j7 != 0) {
                nanoTime = (nanoTime / j6) + ((j7 / j6) * j5);
            }
            h1VarA6.f2178d = nanoTime;
            accessibilityManager = recyclerView.f2043z;
            if (accessibilityManager == null) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z7) {
                view = s1Var.itemView;
                WeakHashMap weakHashMap4 = n0.a1.f9068a;
                if (n0.i0.c(view) == 0) {
                    z8 = z6;
                    n0.i0.s(view, z8 ? 1 : 0);
                } else {
                    z8 = z6;
                }
                u1Var = recyclerView.f2024n0;
                if (u1Var != null) {
                    t1Var = u1Var.f2298e;
                    if (t1Var != null) {
                        accessibilityDelegateD = n0.a1.d(view);
                        if (accessibilityDelegateD != null) {
                            if (accessibilityDelegateD instanceof n0.a) {
                                cVar = ((n0.a) accessibilityDelegateD).f9067a;
                            } else {
                                cVar = new n0.c(accessibilityDelegateD);
                            }
                        }
                        if (cVar != null) {
                            ((WeakHashMap) t1Var.f).put(view, cVar);
                        }
                    }
                    n0.a1.p(view, t1Var);
                }
            } else {
                z8 = z6;
            }
            if (p1Var.f2265g) {
                s1Var.mPreLayoutPosition = i3;
            }
            objArr = z8 ? 1 : 0;
        } else {
            int iG7 = recyclerView.f2006d.g(i3, 0);
            s1Var.mOwnerRecyclerView = recyclerView;
            itemViewType = s1Var.getItemViewType();
            long nanoTime9 = recyclerView.getNanoTime();
            if (j2 != Long.MAX_VALUE) {
                j8 = this.f2205g.a(itemViewType).f2178d;
                if (j8 != 0) {
                }
            }
            recyclerView.f2020l.bindViewHolder(s1Var, iG7);
            nanoTime = recyclerView.getNanoTime() - nanoTime9;
            h1 h1VarA7 = this.f2205g.a(s1Var.getItemViewType());
            j7 = h1VarA7.f2178d;
            if (j7 != 0) {
                nanoTime = (nanoTime / j6) + ((j7 / j6) * j5);
            }
            h1VarA7.f2178d = nanoTime;
            accessibilityManager = recyclerView.f2043z;
            if (accessibilityManager == null) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z7) {
                view = s1Var.itemView;
                WeakHashMap weakHashMap5 = n0.a1.f9068a;
                if (n0.i0.c(view) == 0) {
                    z8 = z6;
                    n0.i0.s(view, z8 ? 1 : 0);
                } else {
                    z8 = z6;
                }
                u1Var = recyclerView.f2024n0;
                if (u1Var != null) {
                    t1Var = u1Var.f2298e;
                    if (t1Var != null) {
                        accessibilityDelegateD = n0.a1.d(view);
                        if (accessibilityDelegateD != null) {
                            if (accessibilityDelegateD instanceof n0.a) {
                                cVar = ((n0.a) accessibilityDelegateD).f9067a;
                            } else {
                                cVar = new n0.c(accessibilityDelegateD);
                            }
                        }
                        if (cVar != null) {
                            ((WeakHashMap) t1Var.f).put(view, cVar);
                        }
                    }
                    n0.a1.p(view, t1Var);
                }
            } else {
                z8 = z6;
            }
            if (p1Var.f2265g) {
                s1Var.mPreLayoutPosition = i3;
            }
            objArr = z8 ? 1 : 0;
        }
        layoutParams = s1Var.itemView.getLayoutParams();
        if (layoutParams == null) {
            e1Var = (e1) recyclerView.generateDefaultLayoutParams();
            s1Var.itemView.setLayoutParams(e1Var);
        } else if (recyclerView.checkLayoutParams(layoutParams)) {
            e1Var = (e1) recyclerView.generateLayoutParams(layoutParams);
            s1Var.itemView.setLayoutParams(e1Var);
        } else {
            e1Var = (e1) layoutParams;
        }
        e1Var.f2138a = s1Var;
        if (z4) {
            z8 = false;
        } else {
            z8 = false;
        }
        e1Var.f2141d = z8;
        return s1Var;
    }

    public final void j(s1 s1Var) {
        if (s1Var.mInChangeScrap) {
            this.f2201b.remove(s1Var);
        } else {
            this.f2200a.remove(s1Var);
        }
        s1Var.mScrapContainer = null;
        s1Var.mInChangeScrap = false;
        s1Var.clearReturnedFromScrapFlag();
    }

    public final void k() {
        d1 d1Var = this.f2206h.m;
        this.f = this.f2204e + (d1Var != null ? d1Var.f2121j : 0);
        ArrayList arrayList = this.f2202c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f; size--) {
            e(size);
        }
    }
}
