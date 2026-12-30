package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.Lifecycle$State;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b1 implements p0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final s0 f1689p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1690q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1691r;

    public a(s0 s0Var) {
        s0Var.y();
        f0 f0Var = s0Var.f1832n;
        if (f0Var != null) {
            f0Var.f1741b.getClassLoader();
        }
        this.f1707a = new ArrayList();
        this.f1719o = false;
        this.f1691r = -1;
        this.f1689p = s0Var;
    }

    @Override // androidx.fragment.app.p0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (s0.B(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f1712g) {
            return true;
        }
        s0 s0Var = this.f1689p;
        if (s0Var.f1824d == null) {
            s0Var.f1824d = new ArrayList();
        }
        s0Var.f1824d.add(this);
        return true;
    }

    @Override // androidx.fragment.app.b1
    public final void c(int i3, Fragment fragment, String str, int i6) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.mTag;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i3 != 0) {
            if (i3 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i7 = fragment.mFragmentId;
            if (i7 != 0 && i7 != i3) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i3);
            }
            fragment.mFragmentId = i3;
            fragment.mContainerId = i3;
        }
        b(new a1(fragment, i6));
        fragment.mFragmentManager = this.f1689p;
    }

    public final void d(int i3) {
        ArrayList arrayList = this.f1707a;
        if (this.f1712g) {
            if (s0.B(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i3);
            }
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                a1 a1Var = (a1) arrayList.get(i6);
                Fragment fragment = a1Var.f1695b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i3;
                    if (s0.B(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + a1Var.f1695b + " to " + a1Var.f1695b.mBackStackNesting);
                    }
                }
            }
        }
    }

    public final int e(boolean z4) {
        if (this.f1690q) {
            throw new IllegalStateException("commit already called");
        }
        if (s0.B(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new l1());
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.f1690q = true;
        boolean z6 = this.f1712g;
        s0 s0Var = this.f1689p;
        if (z6) {
            this.f1691r = s0Var.f1828i.getAndIncrement();
        } else {
            this.f1691r = -1;
        }
        s0Var.q(this, z4);
        return this.f1691r;
    }

    public final void f(String str, PrintWriter printWriter, boolean z4) {
        String str2;
        ArrayList arrayList = this.f1707a;
        if (z4) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f1713h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f1691r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f1690q);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.f1708b != 0 || this.f1709c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1708b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1709c));
            }
            if (this.f1710d != 0 || this.f1711e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1710d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1711e));
            }
            if (this.f1714i != 0 || this.f1715j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1714i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f1715j);
            }
            if (this.f1716k != 0 || this.f1717l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1716k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f1717l);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            a1 a1Var = (a1) arrayList.get(i3);
            switch (a1Var.f1694a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + a1Var.f1694a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i3);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(a1Var.f1695b);
            if (z4) {
                if (a1Var.f1696c != 0 || a1Var.f1697d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(a1Var.f1696c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(a1Var.f1697d));
                }
                if (a1Var.f1698e != 0 || a1Var.f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(a1Var.f1698e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(a1Var.f));
                }
            }
        }
    }

    public final a g(Fragment fragment) {
        s0 s0Var = fragment.mFragmentManager;
        if (s0Var == null || s0Var == this.f1689p) {
            b(new a1(fragment, 3));
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public final a h(Fragment fragment, Lifecycle$State lifecycle$State) {
        s0 s0Var = fragment.mFragmentManager;
        s0 s0Var2 = this.f1689p;
        if (s0Var != s0Var2) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + s0Var2);
        }
        if (lifecycle$State == Lifecycle$State.f1890b && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + lifecycle$State + " after the Fragment has been created");
        }
        if (lifecycle$State == Lifecycle$State.f1889a) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + lifecycle$State + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
        a1 a1Var = new a1();
        a1Var.f1694a = 10;
        a1Var.f1695b = fragment;
        a1Var.f1699g = fragment.mMaxState;
        a1Var.f1700h = lifecycle$State;
        b(a1Var);
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f1691r >= 0) {
            sb.append(" #");
            sb.append(this.f1691r);
        }
        if (this.f1713h != null) {
            sb.append(" ");
            sb.append(this.f1713h);
        }
        sb.append("}");
        return sb.toString();
    }
}
