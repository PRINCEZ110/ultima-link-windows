package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements j0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1882c;

    public y0() {
        this.f1880a = new ArrayList();
        this.f1881b = new HashMap();
    }

    public void a(Fragment fragment) {
        if (((ArrayList) this.f1880a).contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (((ArrayList) this.f1880a)) {
            ((ArrayList) this.f1880a).add(fragment);
        }
        fragment.mAdded = true;
    }

    public Fragment b(String str) {
        x0 x0Var = (x0) ((HashMap) this.f1881b).get(str);
        if (x0Var != null) {
            return x0Var.f1876c;
        }
        return null;
    }

    public Fragment c(String str) {
        Fragment fragmentFindFragmentByWho;
        for (x0 x0Var : ((HashMap) this.f1881b).values()) {
            if (x0Var != null && (fragmentFindFragmentByWho = x0Var.f1876c.findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    public ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (x0 x0Var : ((HashMap) this.f1881b).values()) {
            if (x0Var != null) {
                arrayList.add(x0Var);
            }
        }
        return arrayList;
    }

    public List e() {
        ArrayList arrayList;
        if (((ArrayList) this.f1880a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f1880a)) {
            arrayList = new ArrayList((ArrayList) this.f1880a);
        }
        return arrayList;
    }

    public void f(x0 x0Var) {
        Fragment fragment = x0Var.f1876c;
        String str = fragment.mWho;
        HashMap map = (HashMap) this.f1881b;
        if (map.get(str) != null) {
            return;
        }
        map.put(fragment.mWho, x0Var);
        if (fragment.mRetainInstanceChangedWhileDetached) {
            if (fragment.mRetainInstance) {
                ((u0) this.f1882c).b(fragment);
            } else {
                ((u0) this.f1882c).c(fragment);
            }
            fragment.mRetainInstanceChangedWhileDetached = false;
        }
        if (s0.B(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }

    public void g(x0 x0Var) {
        Fragment fragment = x0Var.f1876c;
        if (fragment.mRetainInstance) {
            ((u0) this.f1882c).c(fragment);
        }
        if (((x0) ((HashMap) this.f1881b).put(fragment.mWho, null)) != null && s0.B(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragment);
        }
    }

    @Override // j0.c
    public void onCancel() {
        View view = (View) this.f1880a;
        view.clearAnimation();
        ((ViewGroup) this.f1881b).endViewTransition(view);
        ((h) this.f1882c).a();
    }

    public y0(View view, ViewGroup viewGroup, h hVar) {
        this.f1880a = view;
        this.f1881b = viewGroup;
        this.f1882c = hVar;
    }
}
