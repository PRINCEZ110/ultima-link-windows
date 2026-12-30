package androidx.fragment.app;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends androidx.lifecycle.n0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l0 f1866g = new l0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1870d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1867a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f1868b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f1869c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1871e = false;
    public boolean f = false;

    public u0(boolean z4) {
        this.f1870d = z4;
    }

    public final void b(Fragment fragment) {
        if (this.f) {
            if (s0.B(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        String str = fragment.mWho;
        HashMap map = this.f1867a;
        if (map.containsKey(str)) {
            return;
        }
        map.put(fragment.mWho, fragment);
        if (s0.B(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
        }
    }

    public final void c(Fragment fragment) {
        if (this.f) {
            if (s0.B(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f1867a.remove(fragment.mWho) == null || !s0.B(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u0.class == obj.getClass()) {
            u0 u0Var = (u0) obj;
            if (this.f1867a.equals(u0Var.f1867a) && this.f1868b.equals(u0Var.f1868b) && this.f1869c.equals(u0Var.f1869c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1869c.hashCode() + ((this.f1868b.hashCode() + (this.f1867a.hashCode() * 31)) * 31);
    }

    @Override // androidx.lifecycle.n0
    public final void onCleared() {
        if (s0.B(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f1871e = true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f1867a.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f1868b.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f1869c.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
