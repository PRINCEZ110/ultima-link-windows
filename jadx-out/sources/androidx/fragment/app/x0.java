package androidx.fragment.app;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle$State;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f1874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y0 f1875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fragment f1876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1877d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1878e = -1;

    public x0(a0 a0Var, y0 y0Var, Fragment fragment) {
        this.f1874a = a0Var;
        this.f1875b = y0Var;
        this.f1876c = fragment;
    }

    public final void a() {
        View view;
        View view2;
        ArrayList arrayList = (ArrayList) this.f1875b.f1880a;
        Fragment fragment = this.f1876c;
        ViewGroup viewGroup = fragment.mContainer;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = arrayList.indexOf(fragment);
            for (int i3 = iIndexOf - 1; i3 >= 0; i3--) {
                Fragment fragment2 = (Fragment) arrayList.get(i3);
                if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                Fragment fragment3 = (Fragment) arrayList.get(iIndexOf);
                if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        fragment.mContainer.addView(fragment.mView, iIndexOfChild);
    }

    public final void b() {
        boolean zB = s0.B(3);
        Fragment fragment = this.f1876c;
        if (zB) {
            Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
        }
        Fragment fragment2 = fragment.mTarget;
        x0 x0Var = null;
        y0 y0Var = this.f1875b;
        if (fragment2 != null) {
            x0 x0Var2 = (x0) ((HashMap) y0Var.f1881b).get(fragment2.mWho);
            if (x0Var2 == null) {
                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
            }
            fragment.mTargetWho = fragment.mTarget.mWho;
            fragment.mTarget = null;
            x0Var = x0Var2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (x0Var = (x0) ((HashMap) y0Var.f1881b).get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(fragment);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(a3.n.m(sb, fragment.mTargetWho, " that does not belong to this FragmentManager!"));
            }
        }
        if (x0Var != null) {
            x0Var.j();
        }
        s0 s0Var = fragment.mFragmentManager;
        fragment.mHost = s0Var.f1832n;
        fragment.mParentFragment = s0Var.f1834p;
        a0 a0Var = this.f1874a;
        a0Var.g(false);
        fragment.performAttach();
        a0Var.b(false);
    }

    public final int c() {
        Fragment fragment = this.f1876c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f1878e;
        int iOrdinal = fragment.mMaxState.ordinal();
        int i3 = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (fragment.mFromLayout) {
            if (fragment.mInLayout) {
                iMin = Math.max(this.f1878e, 2);
                View view = fragment.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f1878e < 4 ? Math.min(iMin, fragment.mState) : Math.min(iMin, 1);
            }
        }
        if (!fragment.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = fragment.mContainer;
        SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact = null;
        n1 n1Var = null;
        if (viewGroup != null) {
            k kVarI = k.i(viewGroup, fragment.getParentFragmentManager());
            n1 n1VarF = kVarI.f(fragment);
            SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact2 = n1VarF != null ? n1VarF.f1801b : null;
            ArrayList arrayList = kVarI.f1776c;
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                n1 n1Var2 = (n1) obj;
                if (n1Var2.f1802c.equals(fragment) && !n1Var2.f) {
                    n1Var = n1Var2;
                    break;
                }
            }
            specialEffectsController$Operation$LifecycleImpact = (n1Var == null || !(specialEffectsController$Operation$LifecycleImpact2 == null || specialEffectsController$Operation$LifecycleImpact2 == SpecialEffectsController$Operation$LifecycleImpact.f1680a)) ? specialEffectsController$Operation$LifecycleImpact2 : n1Var.f1801b;
        }
        if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.f1681b) {
            iMin = Math.min(iMin, 6);
        } else if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.f1682c) {
            iMin = Math.max(iMin, 3);
        } else if (fragment.mRemoving) {
            iMin = fragment.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (fragment.mDeferStart && fragment.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (s0.B(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + fragment);
        }
        return iMin;
    }

    public final void d() {
        boolean zB = s0.B(3);
        Fragment fragment = this.f1876c;
        if (zB) {
            Log.d("FragmentManager", "moveto CREATED: " + fragment);
        }
        if (fragment.mIsCreated) {
            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
            fragment.mState = 1;
        } else {
            a0 a0Var = this.f1874a;
            a0Var.h(false);
            fragment.performCreate(fragment.mSavedFragmentState);
            a0Var.c(false);
        }
    }

    public final void e() {
        String resourceName;
        Fragment fragment = this.f1876c;
        if (fragment.mFromLayout) {
            return;
        }
        if (s0.B(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
        }
        LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            int i3 = fragment.mContainerId;
            if (i3 == 0) {
                viewGroup = null;
            } else {
                if (i3 == -1) {
                    throw new IllegalArgumentException(a3.n.g("Cannot create fragment ", fragment, " for a container view with no id"));
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.f1833o.b(i3);
                if (viewGroup == null && !fragment.mRestored) {
                    try {
                        resourceName = fragment.getResources().getResourceName(fragment.mContainerId);
                    } catch (Resources.NotFoundException unused) {
                        resourceName = "unknown";
                    }
                    throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + resourceName + ") for fragment " + fragment);
                }
            }
        }
        fragment.mContainer = viewGroup;
        fragment.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, fragment.mSavedFragmentState);
        View view = fragment.mView;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
            if (viewGroup != null) {
                a();
            }
            if (fragment.mHidden) {
                fragment.mView.setVisibility(8);
            }
            View view2 = fragment.mView;
            WeakHashMap weakHashMap = n0.a1.f9068a;
            if (n0.l0.b(view2)) {
                n0.m0.c(fragment.mView);
            } else {
                View view3 = fragment.mView;
                view3.addOnAttachStateChangeListener(new w0(view3));
            }
            fragment.performViewCreated();
            this.f1874a.m(fragment, fragment.mView, false);
            int visibility = fragment.mView.getVisibility();
            fragment.setPostOnViewCreatedAlpha(fragment.mView.getAlpha());
            if (fragment.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment.mView.findFocus();
                if (viewFindFocus != null) {
                    fragment.setFocusedView(viewFindFocus);
                    if (s0.B(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment);
                    }
                }
                fragment.mView.setAlpha(0.0f);
            }
        }
        fragment.mState = 2;
    }

    public final void f() {
        Fragment fragmentB;
        boolean zB = s0.B(3);
        Fragment fragment = this.f1876c;
        if (zB) {
            Log.d("FragmentManager", "movefrom CREATED: " + fragment);
        }
        int i3 = 0;
        boolean zIsChangingConfigurations = true;
        boolean z4 = fragment.mRemoving && !fragment.isInBackStack();
        y0 y0Var = this.f1875b;
        if (!z4) {
            u0 u0Var = (u0) y0Var.f1882c;
            if (!((u0Var.f1867a.containsKey(fragment.mWho) && u0Var.f1870d) ? u0Var.f1871e : true)) {
                String str = fragment.mTargetWho;
                if (str != null && (fragmentB = y0Var.b(str)) != null && fragmentB.mRetainInstance) {
                    fragment.mTarget = fragmentB;
                }
                fragment.mState = 0;
                return;
            }
        }
        f0 f0Var = fragment.mHost;
        if (f0Var instanceof androidx.lifecycle.s0) {
            zIsChangingConfigurations = ((u0) y0Var.f1882c).f1871e;
        } else {
            FragmentActivity fragmentActivity = f0Var.f1741b;
            if (fragmentActivity != null) {
                zIsChangingConfigurations = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if (z4 || zIsChangingConfigurations) {
            u0 u0Var2 = (u0) y0Var.f1882c;
            HashMap map = u0Var2.f1869c;
            HashMap map2 = u0Var2.f1868b;
            if (s0.B(3)) {
                Log.d("FragmentManager", "Clearing non-config state for " + fragment);
            }
            u0 u0Var3 = (u0) map2.get(fragment.mWho);
            if (u0Var3 != null) {
                u0Var3.onCleared();
                map2.remove(fragment.mWho);
            }
            androidx.lifecycle.r0 r0Var = (androidx.lifecycle.r0) map.get(fragment.mWho);
            if (r0Var != null) {
                r0Var.a();
                map.remove(fragment.mWho);
            }
        }
        fragment.performDestroy();
        this.f1874a.d(false);
        ArrayList arrayListD = y0Var.d();
        int size = arrayListD.size();
        while (i3 < size) {
            Object obj = arrayListD.get(i3);
            i3++;
            x0 x0Var = (x0) obj;
            if (x0Var != null) {
                Fragment fragment2 = x0Var.f1876c;
                if (fragment.mWho.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
        }
        String str2 = fragment.mTargetWho;
        if (str2 != null) {
            fragment.mTarget = y0Var.b(str2);
        }
        y0Var.g(this);
    }

    public final void g() {
        View view;
        boolean zB = s0.B(3);
        Fragment fragment = this.f1876c;
        if (zB) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + fragment);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        fragment.performDestroyView();
        this.f1874a.n(false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.k(null);
        fragment.mInLayout = false;
    }

    public final void h() {
        boolean zB = s0.B(3);
        Fragment fragment = this.f1876c;
        if (zB) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + fragment);
        }
        fragment.performDetach();
        this.f1874a.e(false);
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (!fragment.mRemoving || fragment.isInBackStack()) {
            u0 u0Var = (u0) this.f1875b.f1882c;
            if (!((u0Var.f1867a.containsKey(fragment.mWho) && u0Var.f1870d) ? u0Var.f1871e : true)) {
                return;
            }
        }
        if (s0.B(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + fragment);
        }
        fragment.initState();
    }

    public final void i() {
        Fragment fragment = this.f1876c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (s0.B(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
            }
            fragment.performCreateView(fragment.performGetLayoutInflater(fragment.mSavedFragmentState), null, fragment.mSavedFragmentState);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                fragment.performViewCreated();
                this.f1874a.m(fragment, fragment.mView, false);
                fragment.mState = 2;
            }
        }
    }

    public final void j() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z4 = this.f1877d;
        Fragment fragment = this.f1876c;
        if (z4) {
            if (s0.B(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + fragment);
                return;
            }
            return;
        }
        try {
            this.f1877d = true;
            while (true) {
                int iC = c();
                int i3 = fragment.mState;
                if (iC == i3) {
                    if (fragment.mHiddenChanged) {
                        if (fragment.mView != null && (viewGroup = fragment.mContainer) != null) {
                            k kVarI = k.i(viewGroup, fragment.getParentFragmentManager());
                            boolean z6 = fragment.mHidden;
                            SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact = SpecialEffectsController$Operation$LifecycleImpact.f1680a;
                            if (z6) {
                                if (s0.B(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragment);
                                }
                                kVarI.b(SpecialEffectsController$Operation$State.f1686c, specialEffectsController$Operation$LifecycleImpact, this);
                            } else {
                                if (s0.B(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragment);
                                }
                                kVarI.b(SpecialEffectsController$Operation$State.f1685b, specialEffectsController$Operation$LifecycleImpact, this);
                            }
                        }
                        s0 s0Var = fragment.mFragmentManager;
                        if (s0Var != null && fragment.mAdded && s0.C(fragment)) {
                            s0Var.f1842x = true;
                        }
                        fragment.mHiddenChanged = false;
                        fragment.onHiddenChanged(fragment.mHidden);
                    }
                    return;
                }
                if (iC <= i3) {
                    switch (i3 - 1) {
                        case -1:
                            h();
                            break;
                        case 0:
                            f();
                            break;
                        case 1:
                            g();
                            fragment.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (s0.B(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                            }
                            if (fragment.mView != null && fragment.mSavedViewState == null) {
                                n();
                            }
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                k kVarI2 = k.i(viewGroup3, fragment.getParentFragmentManager());
                                if (s0.B(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragment);
                                }
                                kVarI2.b(SpecialEffectsController$Operation$State.f1684a, SpecialEffectsController$Operation$LifecycleImpact.f1682c, this);
                            }
                            fragment.mState = 3;
                            break;
                        case 4:
                            Fragment fragment2 = this.f1876c;
                            if (s0.B(3)) {
                                Log.d("FragmentManager", "movefrom STARTED: " + fragment2);
                            }
                            fragment2.performStop();
                            this.f1874a.l(false);
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            Fragment fragment3 = this.f1876c;
                            if (s0.B(3)) {
                                Log.d("FragmentManager", "movefrom RESUMED: " + fragment3);
                            }
                            fragment3.performPause();
                            this.f1874a.f(false);
                            break;
                    }
                } else {
                    switch (i3 + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            d();
                            break;
                        case 2:
                            i();
                            e();
                            break;
                        case 3:
                            Fragment fragment4 = this.f1876c;
                            if (s0.B(3)) {
                                Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + fragment4);
                            }
                            fragment4.performActivityCreated(fragment4.mSavedFragmentState);
                            this.f1874a.a(false);
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup2 = fragment.mContainer) != null) {
                                k kVarI3 = k.i(viewGroup2, fragment.getParentFragmentManager());
                                SpecialEffectsController$Operation$State specialEffectsController$Operation$StateB = SpecialEffectsController$Operation$State.b(fragment.mView.getVisibility());
                                if (s0.B(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragment);
                                }
                                kVarI3.b(specialEffectsController$Operation$StateB, SpecialEffectsController$Operation$LifecycleImpact.f1681b, this);
                            }
                            fragment.mState = 4;
                            break;
                        case 5:
                            Fragment fragment5 = this.f1876c;
                            if (s0.B(3)) {
                                Log.d("FragmentManager", "moveto STARTED: " + fragment5);
                            }
                            fragment5.performStart();
                            this.f1874a.k(false);
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            l();
                            break;
                    }
                }
            }
        } finally {
            this.f1877d = false;
        }
    }

    public final void k(ClassLoader classLoader) {
        Fragment fragment = this.f1876c;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("android:view_registry_state");
        fragment.mTargetWho = fragment.mSavedFragmentState.getString("android:target_state");
        if (fragment.mTargetWho != null) {
            fragment.mTargetRequestCode = fragment.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Boolean bool = fragment.mSavedUserVisibleHint;
        if (bool != null) {
            fragment.mUserVisibleHint = bool.booleanValue();
            fragment.mSavedUserVisibleHint = null;
        } else {
            fragment.mUserVisibleHint = fragment.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        if (fragment.mUserVisibleHint) {
            return;
        }
        fragment.mDeferStart = true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    public final void l() {
        boolean zRequestFocus;
        String str;
        boolean zB = s0.B(3);
        Fragment fragment = this.f1876c;
        if (zB) {
            Log.d("FragmentManager", "moveto RESUMED: " + fragment);
        }
        View focusedView = fragment.getFocusedView();
        if (focusedView != null) {
            if (focusedView == fragment.mView) {
                zRequestFocus = focusedView.requestFocus();
                if (s0.B(2)) {
                    StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                    sb.append(focusedView);
                    sb.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb.append(str);
                    sb.append(" on Fragment ");
                    sb.append(fragment);
                    sb.append(" resulting in focused view ");
                    sb.append(fragment.mView.findFocus());
                    Log.v("FragmentManager", sb.toString());
                }
            } else {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == fragment.mView) {
                            break;
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
                zRequestFocus = focusedView.requestFocus();
                if (s0.B(2)) {
                    StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                    sb2.append(focusedView);
                    sb2.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb2.append(str);
                    sb2.append(" on Fragment ");
                    sb2.append(fragment);
                    sb2.append(" resulting in focused view ");
                    sb2.append(fragment.mView.findFocus());
                    Log.v("FragmentManager", sb2.toString());
                }
            }
        }
        fragment.setFocusedView(null);
        fragment.performResume();
        this.f1874a.i(false);
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    public final Bundle m() {
        Bundle bundle = new Bundle();
        Fragment fragment = this.f1876c;
        fragment.performSaveInstanceState(bundle);
        this.f1874a.j(false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (fragment.mView != null) {
            n();
        }
        if (fragment.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", fragment.mSavedViewState);
        }
        if (fragment.mSavedViewRegistryState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", fragment.mSavedViewRegistryState);
        }
        if (!fragment.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", fragment.mUserVisibleHint);
        }
        return bundle;
    }

    public final void n() {
        Fragment fragment = this.f1876c;
        if (fragment.mView == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        fragment.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            fragment.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        fragment.mViewLifecycleOwner.f1787e.c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        fragment.mSavedViewRegistryState = bundle;
    }

    public x0(a0 a0Var, y0 y0Var, ClassLoader classLoader, m0 m0Var, FragmentState fragmentState) {
        this.f1874a = a0Var;
        this.f1875b = y0Var;
        Fragment fragmentInstantiate = Fragment.instantiate(m0Var.f1793a.f1832n.f1741b, fragmentState.f1665a, null);
        this.f1876c = fragmentInstantiate;
        Bundle bundle = fragmentState.f1673j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentInstantiate.setArguments(bundle);
        fragmentInstantiate.mWho = fragmentState.f1666b;
        fragmentInstantiate.mFromLayout = fragmentState.f1667c;
        fragmentInstantiate.mRestored = true;
        fragmentInstantiate.mFragmentId = fragmentState.f1668d;
        fragmentInstantiate.mContainerId = fragmentState.f1669e;
        fragmentInstantiate.mTag = fragmentState.f;
        fragmentInstantiate.mRetainInstance = fragmentState.f1670g;
        fragmentInstantiate.mRemoving = fragmentState.f1671h;
        fragmentInstantiate.mDetached = fragmentState.f1672i;
        fragmentInstantiate.mHidden = fragmentState.f1674k;
        fragmentInstantiate.mMaxState = Lifecycle$State.values()[fragmentState.f1675l];
        Bundle bundle2 = fragmentState.m;
        if (bundle2 != null) {
            fragmentInstantiate.mSavedFragmentState = bundle2;
        } else {
            fragmentInstantiate.mSavedFragmentState = new Bundle();
        }
        if (s0.B(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentInstantiate);
        }
    }

    public x0(a0 a0Var, y0 y0Var, Fragment fragment, FragmentState fragmentState) {
        this.f1874a = a0Var;
        this.f1875b = y0Var;
        this.f1876c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = fragmentState.m;
        if (bundle != null) {
            fragment.mSavedFragmentState = bundle;
        } else {
            fragment.mSavedFragmentState = new Bundle();
        }
    }
}
