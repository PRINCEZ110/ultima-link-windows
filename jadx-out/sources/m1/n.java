package m1;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.o0;

/* JADX INFO: loaded from: classes.dex */
public abstract class n implements Cloneable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f8995u = {2, 1, 3, 4};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final y4.f f8996v = new y4.f(18);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ThreadLocal f8997w = new ThreadLocal();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f9007k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f9008l;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public o3.e f9014s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8998a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f8999b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9000c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f9001d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f9002e = new ArrayList();
    public final ArrayList f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.emoji2.text.u f9003g = new androidx.emoji2.text.u(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.emoji2.text.u f9004h = new androidx.emoji2.text.u(4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f9005i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f9006j = f8995u;
    public final ArrayList m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9009n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9010o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9011p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f9012q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f9013r = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public y4.f f9015t = f8996v;

    public static void c(androidx.emoji2.text.u uVar, View view, u uVar2) {
        p.b bVar = (p.b) uVar.f1625a;
        p.b bVar2 = (p.b) uVar.f1628d;
        SparseArray sparseArray = (SparseArray) uVar.f1626b;
        p.e eVar = (p.e) uVar.f1627c;
        bVar.put(view, uVar2);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = a1.f9068a;
        String strK = o0.k(view);
        if (strK != null) {
            if (bVar2.containsKey(strK)) {
                bVar2.put(strK, null);
            } else {
                bVar2.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (eVar.f9762a) {
                    eVar.b();
                }
                if (p.d.b(eVar.f9763b, eVar.f9765d, itemIdAtPosition) < 0) {
                    i0.r(view, true);
                    eVar.e(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) eVar.c(itemIdAtPosition, null);
                if (view2 != null) {
                    i0.r(view2, false);
                    eVar.e(itemIdAtPosition, null);
                }
            }
        }
    }

    public static p.b o() {
        ThreadLocal threadLocal = f8997w;
        p.b bVar = (p.b) threadLocal.get();
        if (bVar != null) {
            return bVar;
        }
        p.b bVar2 = new p.b();
        threadLocal.set(bVar2);
        return bVar2;
    }

    public static boolean t(u uVar, u uVar2, String str) {
        Object obj = uVar.f9029a.get(str);
        Object obj2 = uVar2.f9029a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(o3.e eVar) {
        this.f9014s = eVar;
    }

    public void B(TimeInterpolator timeInterpolator) {
        this.f9001d = timeInterpolator;
    }

    public void C(y4.f fVar) {
        if (fVar == null) {
            this.f9015t = f8996v;
        } else {
            this.f9015t = fVar;
        }
    }

    public void E(long j2) {
        this.f8999b = j2;
    }

    public final void F() {
        if (this.f9009n == 0) {
            ArrayList arrayList = this.f9012q;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f9012q.clone();
                int size = arrayList2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((m) arrayList2.get(i3)).a();
                }
            }
            this.f9011p = false;
        }
        this.f9009n++;
    }

    public String G(String str) {
        StringBuilder sbQ = a3.n.q(str);
        sbQ.append(getClass().getSimpleName());
        sbQ.append("@");
        sbQ.append(Integer.toHexString(hashCode()));
        sbQ.append(": ");
        String string = sbQ.toString();
        if (this.f9000c != -1) {
            string = string + "dur(" + this.f9000c + ") ";
        }
        if (this.f8999b != -1) {
            string = string + "dly(" + this.f8999b + ") ";
        }
        if (this.f9001d != null) {
            string = string + "interp(" + this.f9001d + ") ";
        }
        ArrayList arrayList = this.f9002e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        if (size <= 0 && arrayList2.size() <= 0) {
            return string;
        }
        String strY = a3.n.y(string, "tgts(");
        if (arrayList.size() > 0) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (i3 > 0) {
                    strY = a3.n.y(strY, ", ");
                }
                StringBuilder sbQ2 = a3.n.q(strY);
                sbQ2.append(arrayList.get(i3));
                strY = sbQ2.toString();
            }
        }
        if (arrayList2.size() > 0) {
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                if (i6 > 0) {
                    strY = a3.n.y(strY, ", ");
                }
                StringBuilder sbQ3 = a3.n.q(strY);
                sbQ3.append(arrayList2.get(i6));
                strY = sbQ3.toString();
            }
        }
        return a3.n.y(strY, ")");
    }

    public void a(m mVar) {
        if (this.f9012q == null) {
            this.f9012q = new ArrayList();
        }
        this.f9012q.add(mVar);
    }

    public void b(View view) {
        this.f.add(view);
    }

    public abstract void d(u uVar);

    public final void e(View view, boolean z4) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            u uVar = new u(view);
            if (z4) {
                g(uVar);
            } else {
                d(uVar);
            }
            uVar.f9031c.add(this);
            f(uVar);
            if (z4) {
                c(this.f9003g, view, uVar);
            } else {
                c(this.f9004h, view, uVar);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                e(viewGroup.getChildAt(i3), z4);
            }
        }
    }

    public abstract void g(u uVar);

    public final void h(ViewGroup viewGroup, boolean z4) {
        i(z4);
        ArrayList arrayList = this.f9002e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z4);
            return;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i3)).intValue());
            if (viewFindViewById != null) {
                u uVar = new u(viewFindViewById);
                if (z4) {
                    g(uVar);
                } else {
                    d(uVar);
                }
                uVar.f9031c.add(this);
                f(uVar);
                if (z4) {
                    c(this.f9003g, viewFindViewById, uVar);
                } else {
                    c(this.f9004h, viewFindViewById, uVar);
                }
            }
        }
        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
            View view = (View) arrayList2.get(i6);
            u uVar2 = new u(view);
            if (z4) {
                g(uVar2);
            } else {
                d(uVar2);
            }
            uVar2.f9031c.add(this);
            f(uVar2);
            if (z4) {
                c(this.f9003g, view, uVar2);
            } else {
                c(this.f9004h, view, uVar2);
            }
        }
    }

    public final void i(boolean z4) {
        if (z4) {
            ((p.b) this.f9003g.f1625a).clear();
            ((SparseArray) this.f9003g.f1626b).clear();
            ((p.e) this.f9003g.f1627c).a();
        } else {
            ((p.b) this.f9004h.f1625a).clear();
            ((SparseArray) this.f9004h.f1626b).clear();
            ((p.e) this.f9004h.f1627c).a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public n clone() {
        try {
            n nVar = (n) super.clone();
            nVar.f9013r = new ArrayList();
            nVar.f9003g = new androidx.emoji2.text.u(4);
            nVar.f9004h = new androidx.emoji2.text.u(4);
            nVar.f9007k = null;
            nVar.f9008l = null;
            return nVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, u uVar, u uVar2) {
        return null;
    }

    public void l(ViewGroup viewGroup, androidx.emoji2.text.u uVar, androidx.emoji2.text.u uVar2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animatorK;
        int i3;
        int i6;
        View view;
        u uVar3;
        Animator animator;
        p.b bVarO = o();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            u uVar4 = (u) arrayList.get(i7);
            u uVar5 = (u) arrayList2.get(i7);
            u uVar6 = null;
            if (uVar4 != null && !uVar4.f9031c.contains(this)) {
                uVar4 = null;
            }
            if (uVar5 != null && !uVar5.f9031c.contains(this)) {
                uVar5 = null;
            }
            if (!(uVar4 == null && uVar5 == null) && ((uVar4 == null || uVar5 == null || r(uVar4, uVar5)) && (animatorK = k(viewGroup, uVar4, uVar5)) != null)) {
                String str = this.f8998a;
                if (uVar5 != null) {
                    view = uVar5.f9030b;
                    String[] strArrP = p();
                    if (strArrP == null || strArrP.length <= 0) {
                        i3 = size;
                        i6 = i7;
                        uVar3 = null;
                    } else {
                        uVar3 = new u(view);
                        u uVar7 = (u) ((p.b) uVar2.f1625a).getOrDefault(view, null);
                        i3 = size;
                        if (uVar7 != null) {
                            int i8 = 0;
                            while (i8 < strArrP.length) {
                                String str2 = strArrP[i8];
                                uVar3.f9029a.put(str2, uVar7.f9029a.get(str2));
                                i8++;
                                i7 = i7;
                                uVar7 = uVar7;
                            }
                        }
                        i6 = i7;
                        int i9 = bVarO.f9790c;
                        int i10 = 0;
                        while (true) {
                            if (i10 < i9) {
                                l lVar = (l) bVarO.getOrDefault((Animator) bVarO.h(i10), null);
                                if (lVar.f8992c != null && lVar.f8990a == view && lVar.f8991b.equals(str) && lVar.f8992c.equals(uVar3)) {
                                    animator = null;
                                    break;
                                }
                                i10++;
                            }
                        }
                        animatorK = animator;
                        uVar6 = uVar3;
                    }
                    animator = animatorK;
                    animatorK = animator;
                    uVar6 = uVar3;
                } else {
                    i3 = size;
                    i6 = i7;
                    view = uVar4.f9030b;
                }
                if (animatorK != null) {
                    x xVar = v.f9032a;
                    c0 c0Var = new c0(viewGroup);
                    l lVar2 = new l();
                    lVar2.f8990a = view;
                    lVar2.f8991b = str;
                    lVar2.f8992c = uVar6;
                    lVar2.f8993d = c0Var;
                    lVar2.f8994e = this;
                    bVarO.put(animatorK, lVar2);
                    this.f9013r.add(animatorK);
                }
            } else {
                i3 = size;
                i6 = i7;
            }
            i7 = i6 + 1;
            size = i3;
        }
        if (sparseIntArray.size() != 0) {
            for (int i11 = 0; i11 < sparseIntArray.size(); i11++) {
                Animator animator2 = (Animator) this.f9013r.get(sparseIntArray.keyAt(i11));
                animator2.setStartDelay(animator2.getStartDelay() + (((long) sparseIntArray.valueAt(i11)) - Long.MAX_VALUE));
            }
        }
    }

    public final void m() {
        int i3 = this.f9009n - 1;
        this.f9009n = i3;
        if (i3 == 0) {
            ArrayList arrayList = this.f9012q;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f9012q.clone();
                int size = arrayList2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((m) arrayList2.get(i6)).e(this);
                }
            }
            for (int i7 = 0; i7 < ((p.e) this.f9003g.f1627c).g(); i7++) {
                View view = (View) ((p.e) this.f9003g.f1627c).h(i7);
                if (view != null) {
                    WeakHashMap weakHashMap = a1.f9068a;
                    i0.r(view, false);
                }
            }
            for (int i8 = 0; i8 < ((p.e) this.f9004h.f1627c).g(); i8++) {
                View view2 = (View) ((p.e) this.f9004h.f1627c).h(i8);
                if (view2 != null) {
                    WeakHashMap weakHashMap2 = a1.f9068a;
                    i0.r(view2, false);
                }
            }
            this.f9011p = true;
        }
    }

    public final u n(View view, boolean z4) {
        s sVar = this.f9005i;
        if (sVar != null) {
            return sVar.n(view, z4);
        }
        ArrayList arrayList = z4 ? this.f9007k : this.f9008l;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            }
            u uVar = (u) arrayList.get(i3);
            if (uVar == null) {
                return null;
            }
            if (uVar.f9030b == view) {
                break;
            }
            i3++;
        }
        if (i3 >= 0) {
            return (u) (z4 ? this.f9008l : this.f9007k).get(i3);
        }
        return null;
    }

    public String[] p() {
        return null;
    }

    public final u q(View view, boolean z4) {
        s sVar = this.f9005i;
        if (sVar != null) {
            return sVar.q(view, z4);
        }
        return (u) ((p.b) (z4 ? this.f9003g : this.f9004h).f1625a).getOrDefault(view, null);
    }

    public boolean r(u uVar, u uVar2) {
        if (uVar != null && uVar2 != null) {
            String[] strArrP = p();
            if (strArrP != null) {
                for (String str : strArrP) {
                    if (t(uVar, uVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = uVar.f9029a.keySet().iterator();
                while (it.hasNext()) {
                    if (t(uVar, uVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean s(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f9002e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final String toString() {
        return G("");
    }

    public void u(View view) {
        if (this.f9011p) {
            return;
        }
        p.b bVarO = o();
        int i3 = bVarO.f9790c;
        x xVar = v.f9032a;
        WindowId windowId = view.getWindowId();
        for (int i6 = i3 - 1; i6 >= 0; i6--) {
            l lVar = (l) bVarO.j(i6);
            if (lVar.f8990a != null && lVar.f8993d.f8968a.equals(windowId)) {
                ((Animator) bVarO.h(i6)).pause();
            }
        }
        ArrayList arrayList = this.f9012q;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f9012q.clone();
            int size = arrayList2.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((m) arrayList2.get(i7)).b();
            }
        }
        this.f9010o = true;
    }

    public void v(m mVar) {
        ArrayList arrayList = this.f9012q;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(mVar);
        if (this.f9012q.size() == 0) {
            this.f9012q = null;
        }
    }

    public void w(View view) {
        this.f.remove(view);
    }

    public void x(View view) {
        if (this.f9010o) {
            if (!this.f9011p) {
                p.b bVarO = o();
                int i3 = bVarO.f9790c;
                x xVar = v.f9032a;
                WindowId windowId = view.getWindowId();
                for (int i6 = i3 - 1; i6 >= 0; i6--) {
                    l lVar = (l) bVarO.j(i6);
                    if (lVar.f8990a != null && lVar.f8993d.f8968a.equals(windowId)) {
                        ((Animator) bVarO.h(i6)).resume();
                    }
                }
                ArrayList arrayList = this.f9012q;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f9012q.clone();
                    int size = arrayList2.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        ((m) arrayList2.get(i7)).c();
                    }
                }
            }
            this.f9010o = false;
        }
    }

    public void y() {
        F();
        p.b bVarO = o();
        ArrayList arrayList = this.f9013r;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            Animator animator = (Animator) obj;
            if (bVarO.containsKey(animator)) {
                F();
                if (animator != null) {
                    animator.addListener(new f5.c(this, bVarO));
                    long j2 = this.f9000c;
                    if (j2 >= 0) {
                        animator.setDuration(j2);
                    }
                    long j5 = this.f8999b;
                    if (j5 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j5);
                    }
                    TimeInterpolator timeInterpolator = this.f9001d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new androidx.appcompat.widget.c(6, this));
                    animator.start();
                }
            }
        }
        this.f9013r.clear();
        m();
    }

    public void z(long j2) {
        this.f9000c = j2;
    }

    public void D() {
    }

    public void f(u uVar) {
    }
}
