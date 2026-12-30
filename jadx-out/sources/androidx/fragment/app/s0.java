package androidx.fragment.app;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle$State;
import com.yscoco.kanha.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class s0 {
    public boolean A;
    public boolean B;
    public ArrayList C;
    public ArrayList D;
    public ArrayList E;
    public u0 F;
    public final e G;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1822b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f1824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f1825e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.activity.m f1826g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a0 f1830k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList f1831l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public f0 f1832n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d0 f1833o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Fragment f1834p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Fragment f1835q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final m0 f1836r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final l0 f1837s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public androidx.activity.result.c f1838t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public androidx.activity.result.c f1839u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.activity.result.c f1840v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayDeque f1841w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1842x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1843y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1844z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1821a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y0 f1823c = new y0();
    public final h0 f = new h0(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k0 f1827h = new k0(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f1828i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f1829j = Collections.synchronizedMap(new HashMap());

    public s0() {
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        this.f1830k = new a0(this);
        this.f1831l = new CopyOnWriteArrayList();
        this.m = -1;
        this.f1836r = new m0(this);
        this.f1837s = new l0();
        this.f1841w = new ArrayDeque();
        this.G = new e(5, this);
    }

    public static boolean B(int i3) {
        return Log.isLoggable("FragmentManager", i3);
    }

    public static boolean C(Fragment fragment) {
        if (fragment.mHasMenu && fragment.mMenuVisible) {
            return true;
        }
        y0 y0Var = fragment.mChildFragmentManager.f1823c;
        y0Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (x0 x0Var : ((HashMap) y0Var.f1881b).values()) {
            if (x0Var != null) {
                arrayList.add(x0Var.f1876c);
            } else {
                arrayList.add(null);
            }
        }
        int size = arrayList.size();
        boolean zC = false;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            Fragment fragment2 = (Fragment) obj;
            if (fragment2 != null) {
                zC = C(fragment2);
            }
            if (zC) {
                return true;
            }
        }
        return false;
    }

    public static boolean D(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        s0 s0Var = fragment.mFragmentManager;
        return fragment.equals(s0Var.f1835q) && D(s0Var.f1834p);
    }

    public static void U(Fragment fragment) {
        if (B(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    public final void A(Fragment fragment) {
        if (B(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        T(fragment);
    }

    public final boolean E() {
        return this.f1843y || this.f1844z;
    }

    public final void F(int i3, boolean z4) {
        f0 f0Var;
        if (this.f1832n == null && i3 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z4 || i3 != this.m) {
            this.m = i3;
            y0 y0Var = this.f1823c;
            HashMap map = (HashMap) y0Var.f1881b;
            ArrayList arrayList = (ArrayList) y0Var.f1880a;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                x0 x0Var = (x0) map.get(((Fragment) obj).mWho);
                if (x0Var != null) {
                    x0Var.j();
                }
            }
            for (x0 x0Var2 : map.values()) {
                if (x0Var2 != null) {
                    x0Var2.j();
                    Fragment fragment = x0Var2.f1876c;
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        y0Var.g(x0Var2);
                    }
                }
            }
            ArrayList arrayListD = y0Var.d();
            int size2 = arrayListD.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = arrayListD.get(i7);
                i7++;
                x0 x0Var3 = (x0) obj2;
                Fragment fragment2 = x0Var3.f1876c;
                if (fragment2.mDeferStart) {
                    if (this.f1822b) {
                        this.B = true;
                    } else {
                        fragment2.mDeferStart = false;
                        x0Var3.j();
                    }
                }
            }
            if (this.f1842x && (f0Var = this.f1832n) != null && this.m == 7) {
                ((z) f0Var).f1883e.supportInvalidateOptionsMenu();
                this.f1842x = false;
            }
        }
    }

    public final void G() {
        if (this.f1832n == null) {
            return;
        }
        this.f1843y = false;
        this.f1844z = false;
        this.F.f = false;
        for (Fragment fragment : this.f1823c.e()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public final boolean H() {
        s(false);
        r(true);
        Fragment fragment = this.f1835q;
        if (fragment != null && fragment.getChildFragmentManager().H()) {
            return true;
        }
        boolean zI = I(this.C, this.D, -1, 0);
        if (zI) {
            this.f1822b = true;
            try {
                L(this.C, this.D);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        W();
        boolean z4 = this.B;
        y0 y0Var = this.f1823c;
        if (z4) {
            this.B = false;
            ArrayList arrayListD = y0Var.d();
            int size = arrayListD.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayListD.get(i3);
                i3++;
                x0 x0Var = (x0) obj;
                Fragment fragment2 = x0Var.f1876c;
                if (fragment2.mDeferStart) {
                    if (this.f1822b) {
                        this.B = true;
                    } else {
                        fragment2.mDeferStart = false;
                        x0Var.j();
                    }
                }
            }
        }
        ((HashMap) y0Var.f1881b).values().removeAll(Collections.singleton(null));
        return zI;
    }

    public final boolean I(ArrayList arrayList, ArrayList arrayList2, int i3, int i6) {
        int size;
        a aVar;
        ArrayList arrayList3 = this.f1824d;
        if (arrayList3 == null) {
            return false;
        }
        if (i3 < 0 && (i6 & 1) == 0) {
            int size2 = arrayList3.size() - 1;
            if (size2 < 0) {
                return false;
            }
            arrayList.add(this.f1824d.remove(size2));
            arrayList2.add(Boolean.TRUE);
            return true;
        }
        if (i3 >= 0) {
            size = arrayList3.size() - 1;
            while (size >= 0) {
                a aVar2 = (a) this.f1824d.get(size);
                if (i3 >= 0 && i3 == aVar2.f1691r) {
                    break;
                }
                size--;
            }
            if (size < 0) {
                return false;
            }
            if ((i6 & 1) != 0) {
                do {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    aVar = (a) this.f1824d.get(size);
                    if (i3 < 0) {
                        break;
                    }
                } while (i3 == aVar.f1691r);
            }
        } else {
            size = -1;
        }
        if (size == this.f1824d.size() - 1) {
            return false;
        }
        for (int size3 = this.f1824d.size() - 1; size3 > size; size3--) {
            arrayList.add(this.f1824d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void J(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager == this) {
            bundle.putString(str, fragment.mWho);
        } else {
            V(new IllegalStateException(a3.n.g("Fragment ", fragment, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    public final void K(Fragment fragment) {
        if (B(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        y0 y0Var = this.f1823c;
        synchronized (((ArrayList) y0Var.f1880a)) {
            ((ArrayList) y0Var.f1880a).remove(fragment);
        }
        fragment.mAdded = false;
        if (C(fragment)) {
            this.f1842x = true;
        }
        fragment.mRemoving = true;
        T(fragment);
    }

    public final void L(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i3 = 0;
        int i6 = 0;
        while (i3 < size) {
            if (!((a) arrayList.get(i3)).f1719o) {
                if (i6 != i3) {
                    u(arrayList, arrayList2, i6, i3);
                }
                i6 = i3 + 1;
                if (((Boolean) arrayList2.get(i3)).booleanValue()) {
                    while (i6 < size && ((Boolean) arrayList2.get(i6)).booleanValue() && !((a) arrayList.get(i6)).f1719o) {
                        i6++;
                    }
                }
                u(arrayList, arrayList2, i3, i6);
                i3 = i6 - 1;
            }
            i3++;
        }
        if (i6 != size) {
            u(arrayList, arrayList2, i6, size);
        }
    }

    public final void M(Parcelable parcelable) {
        a0 a0Var;
        int i3;
        int i6;
        x0 x0Var;
        if (parcelable == null) {
            return;
        }
        FragmentManagerState fragmentManagerState = (FragmentManagerState) parcelable;
        if (fragmentManagerState.f1658a == null) {
            return;
        }
        y0 y0Var = this.f1823c;
        ((HashMap) y0Var.f1881b).clear();
        ArrayList arrayList = fragmentManagerState.f1658a;
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            a0Var = this.f1830k;
            i3 = 2;
            if (i7 >= size) {
                break;
            }
            Object obj = arrayList.get(i7);
            i7++;
            FragmentState fragmentState = (FragmentState) obj;
            if (fragmentState != null) {
                Fragment fragment = (Fragment) this.F.f1867a.get(fragmentState.f1666b);
                if (fragment != null) {
                    if (B(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                    }
                    x0Var = new x0(a0Var, y0Var, fragment, fragmentState);
                } else {
                    x0Var = new x0(this.f1830k, this.f1823c, this.f1832n.f1741b.getClassLoader(), y(), fragmentState);
                }
                Fragment fragment2 = x0Var.f1876c;
                fragment2.mFragmentManager = this;
                if (B(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragment2.mWho + "): " + fragment2);
                }
                x0Var.k(this.f1832n.f1741b.getClassLoader());
                y0Var.f(x0Var);
                x0Var.f1878e = this.m;
            }
        }
        u0 u0Var = this.F;
        u0Var.getClass();
        ArrayList arrayList2 = new ArrayList(u0Var.f1867a.values());
        int size2 = arrayList2.size();
        int i8 = 0;
        while (i8 < size2) {
            Object obj2 = arrayList2.get(i8);
            i8++;
            Fragment fragment3 = (Fragment) obj2;
            if (((HashMap) y0Var.f1881b).get(fragment3.mWho) == null) {
                if (B(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + fragmentManagerState.f1658a);
                }
                this.F.c(fragment3);
                fragment3.mFragmentManager = this;
                x0 x0Var2 = new x0(a0Var, y0Var, fragment3);
                x0Var2.f1878e = 1;
                x0Var2.j();
                fragment3.mRemoving = true;
                x0Var2.j();
            }
        }
        ArrayList arrayList3 = fragmentManagerState.f1659b;
        ((ArrayList) y0Var.f1880a).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i9 = 0;
            while (i9 < size3) {
                Object obj3 = arrayList3.get(i9);
                i9++;
                String str = (String) obj3;
                Fragment fragmentB = y0Var.b(str);
                if (fragmentB == null) {
                    throw new IllegalStateException(a3.n.i("No instantiated fragment for (", str, ")"));
                }
                if (B(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentB);
                }
                y0Var.a(fragmentB);
            }
        }
        Fragment fragment4 = null;
        if (fragmentManagerState.f1660c != null) {
            this.f1824d = new ArrayList(fragmentManagerState.f1660c.length);
            int i10 = 0;
            while (true) {
                BackStackState[] backStackStateArr = fragmentManagerState.f1660c;
                if (i10 >= backStackStateArr.length) {
                    break;
                }
                BackStackState backStackState = backStackStateArr[i10];
                int[] iArr = backStackState.f1638a;
                a aVar = new a(this);
                int i11 = 0;
                int i12 = 0;
                while (i11 < iArr.length) {
                    a1 a1Var = new a1();
                    int i13 = i11 + 1;
                    int i14 = i3;
                    a1Var.f1694a = iArr[i11];
                    if (B(i14)) {
                        Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i12 + " base fragment #" + iArr[i13]);
                    }
                    String str2 = (String) backStackState.f1639b.get(i12);
                    if (str2 != null) {
                        a1Var.f1695b = y0Var.b(str2);
                    } else {
                        a1Var.f1695b = fragment4;
                    }
                    a1Var.f1699g = Lifecycle$State.values()[backStackState.f1640c[i12]];
                    a1Var.f1700h = Lifecycle$State.values()[backStackState.f1641d[i12]];
                    int i15 = iArr[i13];
                    a1Var.f1696c = i15;
                    int i16 = iArr[i11 + 2];
                    a1Var.f1697d = i16;
                    int i17 = i11 + 4;
                    int i18 = iArr[i11 + 3];
                    a1Var.f1698e = i18;
                    i11 += 5;
                    int i19 = iArr[i17];
                    a1Var.f = i19;
                    aVar.f1708b = i15;
                    aVar.f1709c = i16;
                    aVar.f1710d = i18;
                    aVar.f1711e = i19;
                    aVar.b(a1Var);
                    i12++;
                    i3 = i14;
                    fragment4 = null;
                }
                int i20 = i3;
                aVar.f = backStackState.f1642e;
                aVar.f1713h = backStackState.f;
                aVar.f1691r = backStackState.f1643g;
                aVar.f1712g = true;
                aVar.f1714i = backStackState.f1644h;
                aVar.f1715j = backStackState.f1645i;
                aVar.f1716k = backStackState.f1646j;
                aVar.f1717l = backStackState.f1647k;
                aVar.m = backStackState.f1648l;
                aVar.f1718n = backStackState.m;
                aVar.f1719o = backStackState.f1649n;
                aVar.d(1);
                if (B(i20)) {
                    StringBuilder sbP = a3.n.p(i10, "restoreAllState: back stack #", " (index ");
                    sbP.append(aVar.f1691r);
                    sbP.append("): ");
                    sbP.append(aVar);
                    Log.v("FragmentManager", sbP.toString());
                    PrintWriter printWriter = new PrintWriter(new l1());
                    aVar.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.f1824d.add(aVar);
                i10++;
                i3 = i20;
                fragment4 = null;
            }
            i6 = 0;
        } else {
            i6 = 0;
            this.f1824d = null;
        }
        this.f1828i.set(fragmentManagerState.f1661d);
        String str3 = fragmentManagerState.f1662e;
        if (str3 != null) {
            Fragment fragmentB2 = y0Var.b(str3);
            this.f1835q = fragmentB2;
            m(fragmentB2);
        }
        ArrayList arrayList4 = fragmentManagerState.f;
        if (arrayList4 != null) {
            for (int i21 = i6; i21 < arrayList4.size(); i21++) {
                Bundle bundle = (Bundle) fragmentManagerState.f1663g.get(i21);
                bundle.setClassLoader(this.f1832n.f1741b.getClassLoader());
                this.f1829j.put(arrayList4.get(i21), bundle);
            }
        }
        this.f1841w = new ArrayDeque(fragmentManagerState.f1664h);
    }

    public final Parcelable N() {
        int i3;
        ArrayList arrayList;
        BackStackState[] backStackStateArr;
        int size;
        Iterator it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            k kVar = (k) it.next();
            if (kVar.f1778e) {
                kVar.f1778e = false;
                kVar.d();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((k) it2.next()).g();
        }
        s(true);
        this.f1843y = true;
        this.F.f = true;
        y0 y0Var = this.f1823c;
        y0Var.getClass();
        HashMap map = (HashMap) y0Var.f1881b;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (x0 x0Var : map.values()) {
            if (x0Var != null) {
                Fragment fragment = x0Var.f1876c;
                FragmentState fragmentState = new FragmentState(fragment);
                if (fragment.mState <= -1 || fragmentState.m != null) {
                    fragmentState.m = fragment.mSavedFragmentState;
                } else {
                    Bundle bundleM = x0Var.m();
                    fragmentState.m = bundleM;
                    if (fragment.mTargetWho != null) {
                        if (bundleM == null) {
                            fragmentState.m = new Bundle();
                        }
                        fragmentState.m.putString("android:target_state", fragment.mTargetWho);
                        int i6 = fragment.mTargetRequestCode;
                        if (i6 != 0) {
                            fragmentState.m.putInt("android:target_req_state", i6);
                        }
                    }
                }
                arrayList2.add(fragmentState);
                if (B(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + fragmentState.m);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            if (B(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        y0 y0Var2 = this.f1823c;
        synchronized (((ArrayList) y0Var2.f1880a)) {
            try {
                if (((ArrayList) y0Var2.f1880a).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) y0Var2.f1880a).size());
                    ArrayList arrayList3 = (ArrayList) y0Var2.f1880a;
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj = arrayList3.get(i7);
                        i7++;
                        Fragment fragment2 = (Fragment) obj;
                        arrayList.add(fragment2.mWho);
                        if (B(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment2.mWho + "): " + fragment2);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList4 = this.f1824d;
        if (arrayList4 == null || (size = arrayList4.size()) <= 0) {
            backStackStateArr = null;
        } else {
            backStackStateArr = new BackStackState[size];
            for (i3 = 0; i3 < size; i3++) {
                backStackStateArr[i3] = new BackStackState((a) this.f1824d.get(i3));
                if (B(2)) {
                    StringBuilder sbP = a3.n.p(i3, "saveAllState: adding back stack #", ": ");
                    sbP.append(this.f1824d.get(i3));
                    Log.v("FragmentManager", sbP.toString());
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f1662e = null;
        ArrayList arrayList5 = new ArrayList();
        fragmentManagerState.f = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        fragmentManagerState.f1663g = arrayList6;
        fragmentManagerState.f1658a = arrayList2;
        fragmentManagerState.f1659b = arrayList;
        fragmentManagerState.f1660c = backStackStateArr;
        fragmentManagerState.f1661d = this.f1828i.get();
        Fragment fragment3 = this.f1835q;
        if (fragment3 != null) {
            fragmentManagerState.f1662e = fragment3.mWho;
        }
        arrayList5.addAll(this.f1829j.keySet());
        arrayList6.addAll(this.f1829j.values());
        fragmentManagerState.f1664h = new ArrayList(this.f1841w);
        return fragmentManagerState;
    }

    public final Fragment.SavedState O(Fragment fragment) {
        Bundle bundleM;
        x0 x0Var = (x0) ((HashMap) this.f1823c.f1881b).get(fragment.mWho);
        if (x0Var != null) {
            Fragment fragment2 = x0Var.f1876c;
            if (fragment2.equals(fragment)) {
                if (fragment2.mState <= -1 || (bundleM = x0Var.m()) == null) {
                    return null;
                }
                return new Fragment.SavedState(bundleM);
            }
        }
        V(new IllegalStateException(a3.n.g("Fragment ", fragment, " is not currently in the FragmentManager")));
        throw null;
    }

    public final void P() {
        synchronized (this.f1821a) {
            try {
                if (this.f1821a.size() == 1) {
                    this.f1832n.f1742c.removeCallbacks(this.G);
                    this.f1832n.f1742c.post(this.G);
                    W();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Q(Fragment fragment, boolean z4) {
        ViewGroup viewGroupX = x(fragment);
        if (viewGroupX == null || !(viewGroupX instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupX).setDrawDisappearingViewsLast(!z4);
    }

    public final void R(Fragment fragment, Lifecycle$State lifecycle$State) {
        if (fragment.equals(this.f1823c.b(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = lifecycle$State;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final void S(Fragment fragment) {
        if (fragment != null) {
            if (!fragment.equals(this.f1823c.b(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
            }
        }
        Fragment fragment2 = this.f1835q;
        this.f1835q = fragment;
        m(fragment2);
        m(this.f1835q);
    }

    public final void T(Fragment fragment) {
        ViewGroup viewGroupX = x(fragment);
        if (viewGroupX != null) {
            if (fragment.getPopExitAnim() + fragment.getPopEnterAnim() + fragment.getExitAnim() + fragment.getEnterAnim() > 0) {
                if (viewGroupX.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupX.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                ((Fragment) viewGroupX.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
            }
        }
    }

    public final void V(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new l1());
        f0 f0Var = this.f1832n;
        if (f0Var == null) {
            try {
                p("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e7) {
                Log.e("FragmentManager", "Failed dumping state", e7);
                throw illegalStateException;
            }
        }
        try {
            ((z) f0Var).f1883e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e8) {
            Log.e("FragmentManager", "Failed dumping state", e8);
            throw illegalStateException;
        }
    }

    public final void W() {
        synchronized (this.f1821a) {
            try {
                if (!this.f1821a.isEmpty()) {
                    k0 k0Var = this.f1827h;
                    k0Var.f1779a = true;
                    androidx.activity.i iVar = k0Var.f1781c;
                    if (iVar != null) {
                        iVar.accept(Boolean.TRUE);
                    }
                    return;
                }
                k0 k0Var2 = this.f1827h;
                ArrayList arrayList = this.f1824d;
                boolean z4 = (arrayList != null ? arrayList.size() : 0) > 0 && D(this.f1834p);
                k0Var2.f1779a = z4;
                androidx.activity.i iVar2 = k0Var2.f1781c;
                if (iVar2 != null) {
                    iVar2.accept(Boolean.valueOf(z4));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final x0 a(Fragment fragment) {
        if (B(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        x0 x0VarF = f(fragment);
        fragment.mFragmentManager = this;
        y0 y0Var = this.f1823c;
        y0Var.f(x0VarF);
        if (!fragment.mDetached) {
            y0Var.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (C(fragment)) {
                this.f1842x = true;
            }
        }
        return x0VarF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(f0 f0Var, d0 d0Var, Fragment fragment) {
        if (this.f1832n != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f1832n = f0Var;
        this.f1833o = d0Var;
        this.f1834p = fragment;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f1831l;
        if (fragment != null) {
            copyOnWriteArrayList.add(new n0(fragment));
        } else if (f0Var instanceof v0) {
            copyOnWriteArrayList.add((v0) f0Var);
        }
        if (this.f1834p != null) {
            W();
        }
        if (f0Var instanceof androidx.activity.n) {
            androidx.activity.n nVar = (androidx.activity.n) f0Var;
            androidx.activity.m onBackPressedDispatcher = nVar.getOnBackPressedDispatcher();
            this.f1826g = onBackPressedDispatcher;
            androidx.lifecycle.r rVar = nVar;
            if (fragment != null) {
                rVar = fragment;
            }
            onBackPressedDispatcher.a(rVar, this.f1827h);
        }
        if (fragment != null) {
            u0 u0Var = fragment.mFragmentManager.F;
            HashMap map = u0Var.f1868b;
            u0 u0Var2 = (u0) map.get(fragment.mWho);
            if (u0Var2 == null) {
                u0Var2 = new u0(u0Var.f1870d);
                map.put(fragment.mWho, u0Var2);
            }
            this.F = u0Var2;
        } else if (f0Var instanceof androidx.lifecycle.s0) {
            this.F = (u0) new androidx.appcompat.app.u0(((androidx.lifecycle.s0) f0Var).getViewModelStore(), u0.f1866g).s(u0.class);
        } else {
            this.F = new u0(false);
        }
        this.F.f = E();
        this.f1823c.f1882c = this.F;
        Object obj = this.f1832n;
        if (obj instanceof androidx.activity.result.g) {
            androidx.activity.result.f activityResultRegistry = ((androidx.activity.result.g) obj).getActivityResultRegistry();
            String strH = a3.n.h("FragmentManager:", fragment != null ? a3.n.m(new StringBuilder(), fragment.mWho, ":") : "");
            this.f1838t = activityResultRegistry.d(a3.n.y(strH, "StartActivityForResult"), new o0(2), new j0(this, 2));
            this.f1839u = activityResultRegistry.d(a3.n.y(strH, "StartIntentSenderForResult"), new o0(0), new j0(this, 0));
            this.f1840v = activityResultRegistry.d(a3.n.y(strH, "RequestPermissions"), new o0(1), new j0(this, 1));
        }
    }

    public final void c(Fragment fragment) {
        if (B(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f1823c.a(fragment);
            if (B(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (C(fragment)) {
                this.f1842x = true;
            }
        }
    }

    public final void d() {
        this.f1822b = false;
        this.D.clear();
        this.C.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        ArrayList arrayListD = this.f1823c.d();
        int size = arrayListD.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayListD.get(i3);
            i3++;
            ViewGroup viewGroup = ((x0) obj).f1876c.mContainer;
            if (viewGroup != null) {
                hashSet.add(k.h(viewGroup, z()));
            }
        }
        return hashSet;
    }

    public final x0 f(Fragment fragment) {
        String str = fragment.mWho;
        y0 y0Var = this.f1823c;
        x0 x0Var = (x0) ((HashMap) y0Var.f1881b).get(str);
        if (x0Var != null) {
            return x0Var;
        }
        x0 x0Var2 = new x0(this.f1830k, y0Var, fragment);
        x0Var2.k(this.f1832n.f1741b.getClassLoader());
        x0Var2.f1878e = this.m;
        return x0Var2;
    }

    public final void g(Fragment fragment) {
        if (B(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (B(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            y0 y0Var = this.f1823c;
            synchronized (((ArrayList) y0Var.f1880a)) {
                ((ArrayList) y0Var.f1880a).remove(fragment);
            }
            fragment.mAdded = false;
            if (C(fragment)) {
                this.f1842x = true;
            }
            T(fragment);
        }
    }

    public final boolean h(MenuItem menuItem) {
        if (this.m < 1) {
            return false;
        }
        for (Fragment fragment : this.f1823c.e()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean i(Menu menu, MenuInflater menuInflater) {
        if (this.m < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z4 = false;
        for (Fragment fragment : this.f1823c.e()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z4 = true;
            }
        }
        if (this.f1825e != null) {
            for (int i3 = 0; i3 < this.f1825e.size(); i3++) {
                Fragment fragment2 = (Fragment) this.f1825e.get(i3);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f1825e = arrayList;
        return z4;
    }

    public final void j() {
        this.A = true;
        s(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((k) it.next()).g();
        }
        o(-1);
        this.f1832n = null;
        this.f1833o = null;
        this.f1834p = null;
        if (this.f1826g != null) {
            Iterator it2 = this.f1827h.f1780b.iterator();
            while (it2.hasNext()) {
                ((androidx.activity.a) it2.next()).cancel();
            }
            this.f1826g = null;
        }
        androidx.activity.result.c cVar = this.f1838t;
        if (cVar != null) {
            cVar.b();
            this.f1839u.b();
            this.f1840v.b();
        }
    }

    public final boolean k(MenuItem menuItem) {
        if (this.m < 1) {
            return false;
        }
        for (Fragment fragment : this.f1823c.e()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void l(Menu menu) {
        if (this.m < 1) {
            return;
        }
        for (Fragment fragment : this.f1823c.e()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void m(Fragment fragment) {
        if (fragment != null) {
            if (fragment.equals(this.f1823c.b(fragment.mWho))) {
                fragment.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final boolean n(Menu menu) {
        boolean z4 = false;
        if (this.m < 1) {
            return false;
        }
        for (Fragment fragment : this.f1823c.e()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performPrepareOptionsMenu(menu)) {
                z4 = true;
            }
        }
        return z4;
    }

    public final void o(int i3) {
        try {
            this.f1822b = true;
            for (x0 x0Var : ((HashMap) this.f1823c.f1881b).values()) {
                if (x0Var != null) {
                    x0Var.f1878e = i3;
                }
            }
            F(i3, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((k) it.next()).g();
            }
            this.f1822b = false;
            s(true);
        } catch (Throwable th) {
            this.f1822b = false;
            throw th;
        }
    }

    public final void p(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strY = a3.n.y(str, "    ");
        y0 y0Var = this.f1823c;
        ArrayList arrayList = (ArrayList) y0Var.f1880a;
        String strY2 = a3.n.y(str, "    ");
        HashMap map = (HashMap) y0Var.f1881b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (x0 x0Var : map.values()) {
                printWriter.print(str);
                if (x0Var != null) {
                    Fragment fragment = x0Var.f1876c;
                    printWriter.println(fragment);
                    fragment.dump(strY2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i3 = 0; i3 < size3; i3++) {
                Fragment fragment2 = (Fragment) arrayList.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList arrayList2 = this.f1825e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i6 = 0; i6 < size2; i6++) {
                Fragment fragment3 = (Fragment) this.f1825e.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        ArrayList arrayList3 = this.f1824d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i7 = 0; i7 < size; i7++) {
                a aVar = (a) this.f1824d.get(i7);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.f(strY, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f1828i.get());
        synchronized (this.f1821a) {
            try {
                int size4 = this.f1821a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i8 = 0; i8 < size4; i8++) {
                        Object obj = (p0) this.f1821a.get(i8);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i8);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f1832n);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f1833o);
        if (this.f1834p != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1834p);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.m);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f1843y);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1844z);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.A);
        if (this.f1842x) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f1842x);
        }
    }

    public final void q(p0 p0Var, boolean z4) {
        if (!z4) {
            if (this.f1832n == null) {
                if (!this.A) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (E()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f1821a) {
            try {
                if (this.f1832n == null) {
                    if (!z4) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f1821a.add(p0Var);
                    P();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(boolean z4) {
        if (this.f1822b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f1832n == null) {
            if (!this.A) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f1832n.f1742c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z4 && E()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.C == null) {
            this.C = new ArrayList();
            this.D = new ArrayList();
        }
        this.f1822b = false;
    }

    public final boolean s(boolean z4) {
        boolean zA;
        r(z4);
        boolean z6 = false;
        while (true) {
            ArrayList arrayList = this.C;
            ArrayList arrayList2 = this.D;
            synchronized (this.f1821a) {
                try {
                    if (this.f1821a.isEmpty()) {
                        zA = false;
                    } else {
                        int size = this.f1821a.size();
                        zA = false;
                        for (int i3 = 0; i3 < size; i3++) {
                            zA |= ((p0) this.f1821a.get(i3)).a(arrayList, arrayList2);
                        }
                        this.f1821a.clear();
                        this.f1832n.f1742c.removeCallbacks(this.G);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!zA) {
                break;
            }
            z6 = true;
            this.f1822b = true;
            try {
                L(this.C, this.D);
                d();
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
        W();
        if (this.B) {
            this.B = false;
            ArrayList arrayListD = this.f1823c.d();
            int size2 = arrayListD.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj = arrayListD.get(i6);
                i6++;
                x0 x0Var = (x0) obj;
                Fragment fragment = x0Var.f1876c;
                if (fragment.mDeferStart) {
                    if (this.f1822b) {
                        this.B = true;
                    } else {
                        fragment.mDeferStart = false;
                        x0Var.j();
                    }
                }
            }
        }
        ((HashMap) this.f1823c.f1881b).values().removeAll(Collections.singleton(null));
        return z6;
    }

    public final void t(a aVar, boolean z4) {
        if (z4 && (this.f1832n == null || this.A)) {
            return;
        }
        r(z4);
        aVar.a(this.C, this.D);
        this.f1822b = true;
        try {
            L(this.C, this.D);
            d();
            W();
            boolean z6 = this.B;
            y0 y0Var = this.f1823c;
            if (z6) {
                this.B = false;
                ArrayList arrayListD = y0Var.d();
                int size = arrayListD.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayListD.get(i3);
                    i3++;
                    x0 x0Var = (x0) obj;
                    Fragment fragment = x0Var.f1876c;
                    if (fragment.mDeferStart) {
                        if (this.f1822b) {
                            this.B = true;
                        } else {
                            fragment.mDeferStart = false;
                            x0Var.j();
                        }
                    }
                }
            }
            ((HashMap) y0Var.f1881b).values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            d();
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f1834p;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f1834p)));
            sb.append("}");
        } else {
            f0 f0Var = this.f1832n;
            if (f0Var != null) {
                sb.append(f0Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f1832n)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0156  */
    public final void u(ArrayList arrayList, ArrayList arrayList2, int i3, int i6) {
        ViewGroup viewGroup;
        boolean z4;
        int i7;
        boolean z6;
        int i8;
        int i9;
        boolean z7 = ((a) arrayList.get(i3)).f1719o;
        ArrayList arrayList3 = this.E;
        if (arrayList3 == null) {
            this.E = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.E;
        y0 y0Var = this.f1823c;
        arrayList4.addAll(y0Var.e());
        Fragment fragment = this.f1835q;
        int i10 = i3;
        boolean z8 = false;
        while (true) {
            int i11 = 1;
            if (i10 >= i6) {
                boolean z9 = z7;
                this.E.clear();
                if (!z9 && this.m >= 1) {
                    for (int i12 = i3; i12 < i6; i12++) {
                        ArrayList arrayList5 = ((a) arrayList.get(i12)).f1707a;
                        int size = arrayList5.size();
                        int i13 = 0;
                        while (i13 < size) {
                            Object obj = arrayList5.get(i13);
                            i13++;
                            Fragment fragment2 = ((a1) obj).f1695b;
                            if (fragment2 != null && fragment2.mFragmentManager != null) {
                                y0Var.f(f(fragment2));
                            }
                        }
                    }
                }
                for (int i14 = i3; i14 < i6; i14++) {
                    a aVar = (a) arrayList.get(i14);
                    if (((Boolean) arrayList2.get(i14)).booleanValue()) {
                        aVar.d(-1);
                        s0 s0Var = aVar.f1689p;
                        ArrayList arrayList6 = aVar.f1707a;
                        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
                            a1 a1Var = (a1) arrayList6.get(size2);
                            Fragment fragment3 = a1Var.f1695b;
                            if (fragment3 != null) {
                                fragment3.setPopDirection(true);
                                int i15 = aVar.f;
                                int i16 = 8194;
                                if (i15 != 4097) {
                                    i16 = i15 != 4099 ? i15 != 8194 ? 0 : 4097 : 4099;
                                }
                                fragment3.setNextTransition(i16);
                                fragment3.setSharedElementNames(aVar.f1718n, aVar.m);
                            }
                            switch (a1Var.f1694a) {
                                case 1:
                                    fragment3.setAnimations(a1Var.f1696c, a1Var.f1697d, a1Var.f1698e, a1Var.f);
                                    s0Var.Q(fragment3, true);
                                    s0Var.K(fragment3);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + a1Var.f1694a);
                                case 3:
                                    fragment3.setAnimations(a1Var.f1696c, a1Var.f1697d, a1Var.f1698e, a1Var.f);
                                    s0Var.a(fragment3);
                                    break;
                                case 4:
                                    fragment3.setAnimations(a1Var.f1696c, a1Var.f1697d, a1Var.f1698e, a1Var.f);
                                    s0Var.getClass();
                                    U(fragment3);
                                    break;
                                case 5:
                                    fragment3.setAnimations(a1Var.f1696c, a1Var.f1697d, a1Var.f1698e, a1Var.f);
                                    s0Var.Q(fragment3, true);
                                    s0Var.A(fragment3);
                                    break;
                                case 6:
                                    fragment3.setAnimations(a1Var.f1696c, a1Var.f1697d, a1Var.f1698e, a1Var.f);
                                    s0Var.c(fragment3);
                                    break;
                                case 7:
                                    fragment3.setAnimations(a1Var.f1696c, a1Var.f1697d, a1Var.f1698e, a1Var.f);
                                    s0Var.Q(fragment3, true);
                                    s0Var.g(fragment3);
                                    break;
                                case 8:
                                    s0Var.S(null);
                                    break;
                                case 9:
                                    s0Var.S(fragment3);
                                    break;
                                case 10:
                                    s0Var.R(fragment3, a1Var.f1699g);
                                    break;
                            }
                        }
                    } else {
                        aVar.d(1);
                        s0 s0Var2 = aVar.f1689p;
                        ArrayList arrayList7 = aVar.f1707a;
                        int size3 = arrayList7.size();
                        for (int i17 = 0; i17 < size3; i17++) {
                            a1 a1Var2 = (a1) arrayList7.get(i17);
                            Fragment fragment4 = a1Var2.f1695b;
                            if (fragment4 != null) {
                                fragment4.setPopDirection(false);
                                fragment4.setNextTransition(aVar.f);
                                fragment4.setSharedElementNames(aVar.m, aVar.f1718n);
                            }
                            switch (a1Var2.f1694a) {
                                case 1:
                                    fragment4.setAnimations(a1Var2.f1696c, a1Var2.f1697d, a1Var2.f1698e, a1Var2.f);
                                    s0Var2.Q(fragment4, false);
                                    s0Var2.a(fragment4);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + a1Var2.f1694a);
                                case 3:
                                    fragment4.setAnimations(a1Var2.f1696c, a1Var2.f1697d, a1Var2.f1698e, a1Var2.f);
                                    s0Var2.K(fragment4);
                                    break;
                                case 4:
                                    fragment4.setAnimations(a1Var2.f1696c, a1Var2.f1697d, a1Var2.f1698e, a1Var2.f);
                                    s0Var2.A(fragment4);
                                    break;
                                case 5:
                                    fragment4.setAnimations(a1Var2.f1696c, a1Var2.f1697d, a1Var2.f1698e, a1Var2.f);
                                    s0Var2.Q(fragment4, false);
                                    U(fragment4);
                                    break;
                                case 6:
                                    fragment4.setAnimations(a1Var2.f1696c, a1Var2.f1697d, a1Var2.f1698e, a1Var2.f);
                                    s0Var2.g(fragment4);
                                    break;
                                case 7:
                                    fragment4.setAnimations(a1Var2.f1696c, a1Var2.f1697d, a1Var2.f1698e, a1Var2.f);
                                    s0Var2.Q(fragment4, false);
                                    s0Var2.c(fragment4);
                                    break;
                                case 8:
                                    s0Var2.S(fragment4);
                                    break;
                                case 9:
                                    s0Var2.S(null);
                                    break;
                                case 10:
                                    s0Var2.R(fragment4, a1Var2.f1700h);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i6 - 1)).booleanValue();
                for (int i18 = i3; i18 < i6; i18++) {
                    a aVar2 = (a) arrayList.get(i18);
                    if (zBooleanValue) {
                        for (int size4 = aVar2.f1707a.size() - 1; size4 >= 0; size4--) {
                            Fragment fragment5 = ((a1) aVar2.f1707a.get(size4)).f1695b;
                            if (fragment5 != null) {
                                f(fragment5).j();
                            }
                        }
                    } else {
                        ArrayList arrayList8 = aVar2.f1707a;
                        int size5 = arrayList8.size();
                        int i19 = 0;
                        while (i19 < size5) {
                            Object obj2 = arrayList8.get(i19);
                            i19++;
                            Fragment fragment6 = ((a1) obj2).f1695b;
                            if (fragment6 != null) {
                                f(fragment6).j();
                            }
                        }
                    }
                }
                F(this.m, true);
                HashSet<k> hashSet = new HashSet();
                for (int i20 = i3; i20 < i6; i20++) {
                    ArrayList arrayList9 = ((a) arrayList.get(i20)).f1707a;
                    int size6 = arrayList9.size();
                    int i21 = 0;
                    while (i21 < size6) {
                        Object obj3 = arrayList9.get(i21);
                        i21++;
                        Fragment fragment7 = ((a1) obj3).f1695b;
                        if (fragment7 != null && (viewGroup = fragment7.mContainer) != null) {
                            hashSet.add(k.h(viewGroup, z()));
                        }
                    }
                }
                for (k kVar : hashSet) {
                    kVar.f1777d = zBooleanValue;
                    kVar.j();
                    kVar.d();
                }
                for (int i22 = i3; i22 < i6; i22++) {
                    a aVar3 = (a) arrayList.get(i22);
                    if (((Boolean) arrayList2.get(i22)).booleanValue() && aVar3.f1691r >= 0) {
                        aVar3.f1691r = -1;
                    }
                    aVar3.getClass();
                }
                return;
            }
            a aVar4 = (a) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                z4 = z7;
                i7 = i10;
                int i23 = 1;
                ArrayList arrayList10 = this.E;
                ArrayList arrayList11 = aVar4.f1707a;
                int size7 = arrayList11.size() - 1;
                while (size7 >= 0) {
                    a1 a1Var3 = (a1) arrayList11.get(size7);
                    int i24 = a1Var3.f1694a;
                    if (i24 != i23) {
                        if (i24 != 3) {
                            switch (i24) {
                                case 6:
                                    arrayList10.add(a1Var3.f1695b);
                                    break;
                                case 8:
                                    fragment = null;
                                    break;
                                case 9:
                                    fragment = a1Var3.f1695b;
                                    break;
                                case 10:
                                    a1Var3.f1700h = a1Var3.f1699g;
                                    break;
                            }
                        } else {
                            arrayList10.add(a1Var3.f1695b);
                        }
                        size7--;
                        i23 = 1;
                    }
                    arrayList10.remove(a1Var3.f1695b);
                    size7--;
                    i23 = 1;
                }
            } else {
                ArrayList arrayList12 = this.E;
                ArrayList arrayList13 = aVar4.f1707a;
                int i25 = 0;
                while (i25 < arrayList13.size()) {
                    a1 a1Var4 = (a1) arrayList13.get(i25);
                    int i26 = a1Var4.f1694a;
                    if (i26 != i11) {
                        int i27 = i11;
                        z6 = z7;
                        if (i26 != 2) {
                            if (i26 == 3 || i26 == 6) {
                                arrayList12.remove(a1Var4.f1695b);
                                Fragment fragment8 = a1Var4.f1695b;
                                if (fragment8 == fragment) {
                                    arrayList13.add(i25, new a1(fragment8, 9));
                                    i25++;
                                    i9 = i10;
                                    i8 = i27;
                                    fragment = null;
                                }
                            } else if (i26 == 7) {
                                i8 = i27;
                            } else if (i26 == 8) {
                                arrayList13.add(i25, new a1(fragment, 9));
                                i25++;
                                fragment = a1Var4.f1695b;
                            }
                            i9 = i10;
                            i8 = i27;
                        } else {
                            Fragment fragment9 = a1Var4.f1695b;
                            int i28 = fragment9.mContainerId;
                            int size8 = arrayList12.size() - 1;
                            int i29 = 0;
                            while (size8 >= 0) {
                                int i30 = size8;
                                Fragment fragment10 = (Fragment) arrayList12.get(size8);
                                int i31 = i10;
                                if (fragment10.mContainerId == i28) {
                                    if (fragment10 == fragment9) {
                                        i29 = i27;
                                    } else {
                                        if (fragment10 == fragment) {
                                            arrayList13.add(i25, new a1(fragment10, 9));
                                            i25++;
                                            fragment = null;
                                        }
                                        a1 a1Var5 = new a1(fragment10, 3);
                                        a1Var5.f1696c = a1Var4.f1696c;
                                        a1Var5.f1698e = a1Var4.f1698e;
                                        a1Var5.f1697d = a1Var4.f1697d;
                                        a1Var5.f = a1Var4.f;
                                        arrayList13.add(i25, a1Var5);
                                        arrayList12.remove(fragment10);
                                        i25++;
                                        fragment = fragment;
                                    }
                                }
                                size8 = i30 - 1;
                                i10 = i31;
                            }
                            i9 = i10;
                            if (i29 != 0) {
                                arrayList13.remove(i25);
                                i25--;
                                i8 = i27;
                            } else {
                                i8 = i27;
                                a1Var4.f1694a = i8;
                                arrayList12.add(fragment9);
                            }
                        }
                        i25 += i8;
                        i11 = i8;
                        z7 = z6;
                        i10 = i9;
                    } else {
                        z6 = z7;
                        i8 = i11;
                    }
                    i9 = i10;
                    arrayList12.add(a1Var4.f1695b);
                    i25 += i8;
                    i11 = i8;
                    z7 = z6;
                    i10 = i9;
                }
                z4 = z7;
                i7 = i10;
            }
            z8 = z8 || aVar4.f1712g;
            i10 = i7 + 1;
            z7 = z4;
        }
    }

    public final Fragment v(int i3) {
        y0 y0Var = this.f1823c;
        ArrayList arrayList = (ArrayList) y0Var.f1880a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && fragment.mFragmentId == i3) {
                return fragment;
            }
        }
        for (x0 x0Var : ((HashMap) y0Var.f1881b).values()) {
            if (x0Var != null) {
                Fragment fragment2 = x0Var.f1876c;
                if (fragment2.mFragmentId == i3) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final Fragment w(String str) {
        y0 y0Var = this.f1823c;
        ArrayList arrayList = (ArrayList) y0Var.f1880a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && str.equals(fragment.mTag)) {
                return fragment;
            }
        }
        for (x0 x0Var : ((HashMap) y0Var.f1881b).values()) {
            if (x0Var != null) {
                Fragment fragment2 = x0Var.f1876c;
                if (str.equals(fragment2.mTag)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final ViewGroup x(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId <= 0 || !this.f1833o.c()) {
            return null;
        }
        View viewB = this.f1833o.b(fragment.mContainerId);
        if (viewB instanceof ViewGroup) {
            return (ViewGroup) viewB;
        }
        return null;
    }

    public final m0 y() {
        Fragment fragment = this.f1834p;
        return fragment != null ? fragment.mFragmentManager.y() : this.f1836r;
    }

    public final l0 z() {
        Fragment fragment = this.f1834p;
        return fragment != null ? fragment.mFragmentManager.z() : this.f1837s;
    }
}
