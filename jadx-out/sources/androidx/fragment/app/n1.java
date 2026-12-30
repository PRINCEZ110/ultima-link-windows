package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SpecialEffectsController$Operation$State f1800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SpecialEffectsController$Operation$LifecycleImpact f1801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fragment f1802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f1803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f1804e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x0 f1806h;

    public n1(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact, x0 x0Var, j0.d dVar) {
        Fragment fragment = x0Var.f1876c;
        this.f1803d = new ArrayList();
        this.f1804e = new HashSet();
        this.f = false;
        this.f1805g = false;
        this.f1800a = specialEffectsController$Operation$State;
        this.f1801b = specialEffectsController$Operation$LifecycleImpact;
        this.f1802c = fragment;
        dVar.a(new r(4, this));
        this.f1806h = x0Var;
    }

    public final void a() {
        HashSet hashSet = this.f1804e;
        if (this.f) {
            return;
        }
        this.f = true;
        if (hashSet.isEmpty()) {
            b();
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            j0.d dVar = (j0.d) obj;
            synchronized (dVar) {
                try {
                    if (!dVar.f8831a) {
                        dVar.f8831a = true;
                        dVar.f8833c = true;
                        j0.c cVar = dVar.f8832b;
                        if (cVar != null) {
                            try {
                                cVar.onCancel();
                            } catch (Throwable th) {
                                synchronized (dVar) {
                                    dVar.f8833c = false;
                                    dVar.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (dVar) {
                            dVar.f8833c = false;
                            dVar.notifyAll();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void b() {
        if (!this.f1805g) {
            if (s0.B(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f1805g = true;
            ArrayList arrayList = this.f1803d;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((Runnable) obj).run();
            }
        }
        this.f1806h.j();
    }

    public final void c(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact) {
        int iOrdinal = specialEffectsController$Operation$LifecycleImpact.ordinal();
        Fragment fragment = this.f1802c;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.f1684a;
        if (iOrdinal == 0) {
            if (this.f1800a != specialEffectsController$Operation$State2) {
                if (s0.B(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.f1800a + " -> " + specialEffectsController$Operation$State + ". ");
                }
                this.f1800a = specialEffectsController$Operation$State;
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            if (this.f1800a == specialEffectsController$Operation$State2) {
                if (s0.B(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f1801b + " to ADDING.");
                }
                this.f1800a = SpecialEffectsController$Operation$State.f1685b;
                this.f1801b = SpecialEffectsController$Operation$LifecycleImpact.f1681b;
                return;
            }
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        if (s0.B(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.f1800a + " -> REMOVED. mLifecycleImpact  = " + this.f1801b + " to REMOVING.");
        }
        this.f1800a = specialEffectsController$Operation$State2;
        this.f1801b = SpecialEffectsController$Operation$LifecycleImpact.f1682c;
    }

    public final void d() {
        if (this.f1801b == SpecialEffectsController$Operation$LifecycleImpact.f1681b) {
            x0 x0Var = this.f1806h;
            Fragment fragment = x0Var.f1876c;
            View viewFindFocus = fragment.mView.findFocus();
            if (viewFindFocus != null) {
                fragment.setFocusedView(viewFindFocus);
                if (s0.B(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment);
                }
            }
            View viewRequireView = this.f1802c.requireView();
            if (viewRequireView.getParent() == null) {
                x0Var.a();
                viewRequireView.setAlpha(0.0f);
            }
            if (viewRequireView.getAlpha() == 0.0f && viewRequireView.getVisibility() == 0) {
                viewRequireView.setVisibility(4);
            }
            viewRequireView.setAlpha(fragment.getPostOnViewCreatedAlpha());
        }
    }

    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f1800a + "} {mLifecycleImpact = " + this.f1801b + "} {mFragment = " + this.f1802c + "}";
    }
}
