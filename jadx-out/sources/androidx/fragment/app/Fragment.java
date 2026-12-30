package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.result.IntentSenderRequest;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import com.yscoco.kanha.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.r, androidx.lifecycle.s0, androidx.lifecycle.i, h1.f {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    u mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    private boolean mCalled;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    s0 mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    f0 mHost;
    boolean mInLayout;
    boolean mIsCreated;
    boolean mIsNewlyAdded;
    LayoutInflater mLayoutInflater;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    float mPostponedAlpha;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    View mView;
    k1 mViewLifecycleOwner;
    int mState = -1;
    String mWho = UUID.randomUUID().toString();
    String mTargetWho = null;
    private Boolean mIsPrimaryNavigationFragment = null;
    s0 mChildFragmentManager = new t0();
    boolean mMenuVisible = true;
    boolean mUserVisibleHint = true;
    Runnable mPostponedDurationRunnable = new p(this, 0);
    Lifecycle$State mMaxState = Lifecycle$State.f1893e;
    androidx.lifecycle.y mViewLifecycleOwnerLiveData = new androidx.lifecycle.y();
    private final AtomicInteger mNextLocalRequestCode = new AtomicInteger();
    private final ArrayList<s> mOnPreAttachedListeners = new ArrayList<>();
    androidx.lifecycle.t mLifecycleRegistry = new androidx.lifecycle.t(this);
    h1.e mSavedStateRegistryController = new h1.e(this);
    androidx.lifecycle.q0 mDefaultFactory = null;

    public class InstantiationException extends RuntimeException {
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    public void callStartTransitionListener(boolean z4) {
        ViewGroup viewGroup;
        s0 s0Var;
        u uVar = this.mAnimationInfo;
        if (uVar != null) {
            uVar.f1864u = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (s0Var = this.mFragmentManager) == null) {
            return;
        }
        k kVarH = k.h(viewGroup, s0Var.z());
        kVarH.j();
        if (z4) {
            this.mHost.f1742c.post(new e(4, kVarH));
        } else {
            kVarH.d();
        }
    }

    public d0 createFragmentContainer() {
        return new q(this);
    }

    public final u d() {
        if (this.mAnimationInfo == null) {
            u uVar = new u();
            uVar.f1855k = null;
            Object obj = USE_DEFAULT_TRANSITION;
            uVar.f1856l = obj;
            uVar.m = null;
            uVar.f1857n = obj;
            uVar.f1858o = null;
            uVar.f1859p = obj;
            uVar.f1862s = 1.0f;
            uVar.f1863t = null;
            this.mAnimationInfo = uVar;
        }
        return this.mAnimationInfo;
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        Fragment targetFragment = getTargetFragment();
        if (targetFragment != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(targetFragment);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            c1.a.a(this).b(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.p(a3.n.y(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final int e() {
        Lifecycle$State lifecycle$State = this.mMaxState;
        return (lifecycle$State == Lifecycle$State.f1890b || this.mParentFragment == null) ? lifecycle$State.ordinal() : Math.min(lifecycle$State.ordinal(), this.mParentFragment.e());
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final t f(d.b bVar, r rVar, androidx.activity.result.a aVar) {
        if (this.mState > 1) {
            throw new IllegalStateException(a3.n.g("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
        }
        AtomicReference atomicReference = new AtomicReference();
        s sVar = new s(this, rVar, atomicReference, bVar, aVar);
        if (this.mState >= 0) {
            atomicReference.set(rVar.a().c(generateActivityResultKey(), this, bVar, aVar));
        } else {
            this.mOnPreAttachedListeners.add(sVar);
        }
        return new t(atomicReference);
    }

    public Fragment findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.f1823c.c(str);
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    /* JADX INFO: renamed from: getActivity, reason: merged with bridge method [inline-methods] */
    public final FragmentActivity c() {
        f0 f0Var = this.mHost;
        if (f0Var == null) {
            return null;
        }
        return f0Var.f1740a;
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        u uVar = this.mAnimationInfo;
        if (uVar == null || (bool = uVar.f1861r) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        u uVar = this.mAnimationInfo;
        if (uVar == null || (bool = uVar.f1860q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return null;
        }
        return uVar.f1846a;
    }

    public Animator getAnimator() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return null;
        }
        return uVar.f1847b;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final s0 getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException(a3.n.g("Fragment ", this, " has not been attached yet."));
    }

    public Context getContext() {
        f0 f0Var = this.mHost;
        if (f0Var == null) {
            return null;
        }
        return f0Var.f1741b;
    }

    @Override // androidx.lifecycle.i
    public androidx.lifecycle.q0 getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && s0.B(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.mDefaultFactory = new androidx.lifecycle.l0(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    public int getEnterAnim() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return 0;
        }
        return uVar.f1849d;
    }

    public Object getEnterTransition() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return null;
        }
        return uVar.f1855k;
    }

    public a0.y getEnterTransitionCallback() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return null;
        }
        uVar.getClass();
        return null;
    }

    public int getExitAnim() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return 0;
        }
        return uVar.f1850e;
    }

    public Object getExitTransition() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return null;
        }
        return uVar.m;
    }

    public a0.y getExitTransitionCallback() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return null;
        }
        uVar.getClass();
        return null;
    }

    public View getFocusedView() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return null;
        }
        return uVar.f1863t;
    }

    @Deprecated
    public final s0 getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        f0 f0Var = this.mHost;
        if (f0Var == null) {
            return null;
        }
        return ((z) f0Var).f1883e;
    }

    public final int getId() {
        return this.mFragmentId;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Override // androidx.lifecycle.r
    public androidx.lifecycle.m getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public c1.a getLoaderManager() {
        return c1.a.a(this);
    }

    public int getNextTransition() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return 0;
        }
        return uVar.f1852h;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    public final s0 getParentFragmentManager() {
        s0 s0Var = this.mFragmentManager;
        if (s0Var != null) {
            return s0Var;
        }
        throw new IllegalStateException(a3.n.g("Fragment ", this, " not associated with a fragment manager."));
    }

    public boolean getPopDirection() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return false;
        }
        return uVar.f1848c;
    }

    public int getPopEnterAnim() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return 0;
        }
        return uVar.f;
    }

    public int getPopExitAnim() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return 0;
        }
        return uVar.f1851g;
    }

    public float getPostOnViewCreatedAlpha() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return 1.0f;
        }
        return uVar.f1862s;
    }

    public Object getReenterTransition() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return null;
        }
        Object obj = uVar.f1857n;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return null;
        }
        Object obj = uVar.f1856l;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // h1.f
    public final h1.d getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f8541b;
    }

    public Object getSharedElementEnterTransition() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return null;
        }
        return uVar.f1858o;
    }

    public Object getSharedElementReturnTransition() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return null;
        }
        Object obj = uVar.f1859p;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        u uVar = this.mAnimationInfo;
        return (uVar == null || (arrayList = uVar.f1853i) == null) ? new ArrayList<>() : arrayList;
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        u uVar = this.mAnimationInfo;
        return (uVar == null || (arrayList = uVar.f1854j) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i3) {
        return getResources().getString(i3);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final Fragment getTargetFragment() {
        String str;
        Fragment fragment = this.mTarget;
        if (fragment != null) {
            return fragment;
        }
        s0 s0Var = this.mFragmentManager;
        if (s0Var == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return s0Var.f1823c.b(str);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i3) {
        return getResources().getText(i3);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public androidx.lifecycle.r getViewLifecycleOwner() {
        k1 k1Var = this.mViewLifecycleOwner;
        if (k1Var != null) {
            return k1Var;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    public androidx.lifecycle.x getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.s0
    public androidx.lifecycle.r0 getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (e() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap map = this.mFragmentManager.F.f1869c;
        androidx.lifecycle.r0 r0Var = (androidx.lifecycle.r0) map.get(this.mWho);
        if (r0Var != null) {
            return r0Var;
        }
        androidx.lifecycle.r0 r0Var2 = new androidx.lifecycle.r0();
        map.put(this.mWho, r0Var2);
        return r0Var2;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        this.mLifecycleRegistry = new androidx.lifecycle.t(this);
        this.mSavedStateRegistryController = new h1.e(this);
        this.mDefaultFactory = null;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new t0();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        return this.mHidden;
    }

    public boolean isHideReplaced() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return false;
        }
        return uVar.f1865v;
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        if (this.mFragmentManager != null) {
            Fragment fragment = this.mParentFragment;
            if (!(fragment == null ? true : fragment.isMenuVisible())) {
                return false;
            }
        }
        return true;
    }

    public boolean isPostponed() {
        u uVar = this.mAnimationInfo;
        if (uVar == null) {
            return false;
        }
        return uVar.f1864u;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isRemovingParent() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment.isRemoving() || parentFragment.isRemovingParent();
        }
        return false;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        s0 s0Var = this.mFragmentManager;
        if (s0Var == null) {
            return false;
        }
        return s0Var.E();
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.G();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i3, int i6, Intent intent) {
        if (s0.B(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i3 + " resultCode: " + i6 + " data: " + intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        f0 f0Var = this.mHost;
        FragmentActivity fragmentActivity = f0Var == null ? null : f0Var.f1740a;
        if (fragmentActivity != null) {
            this.mCalled = false;
            onAttach((Activity) fragmentActivity);
        }
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState(bundle);
        s0 s0Var = this.mChildFragmentManager;
        if (s0Var.m >= 1) {
            return;
        }
        s0Var.f1843y = false;
        s0Var.f1844z = false;
        s0Var.F.f = false;
        s0Var.o(1);
    }

    public Animation onCreateAnimation(int i3, boolean z4, int i6) {
        return null;
    }

    public Animator onCreateAnimator(int i3, boolean z4, int i6) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i3 = this.mContentLayoutId;
        if (i3 != 0) {
            return layoutInflater.inflate(i3, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    public void onDestroyOptionsMenu() {
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onHiddenChanged(boolean z4) {
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        f0 f0Var = this.mHost;
        FragmentActivity fragmentActivity = f0Var == null ? null : f0Var.f1740a;
        if (fragmentActivity != null) {
            this.mCalled = false;
            onInflate((Activity) fragmentActivity, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onMultiWindowModeChanged(boolean z4) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onPictureInPictureModeChanged(boolean z4) {
    }

    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z4) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.G();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            throw new SuperNotCalledException(a3.n.g("Fragment ", this, " did not call through to super.onActivityCreated()"));
        }
        if (s0.B(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.mView != null) {
            restoreViewState(this.mSavedFragmentState);
        }
        this.mSavedFragmentState = null;
        s0 s0Var = this.mChildFragmentManager;
        s0Var.f1843y = false;
        s0Var.f1844z = false;
        s0Var.F.f = false;
        s0Var.o(4);
    }

    public void performAttach() {
        ArrayList<s> arrayList = this.mOnPreAttachedListeners;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            s sVar = arrayList.get(i3);
            i3++;
            s sVar2 = sVar;
            Fragment fragment = sVar2.f1820e;
            sVar2.f1817b.set(sVar2.f1816a.a().c(fragment.generateActivityResultKey(), fragment, sVar2.f1818c, sVar2.f1819d));
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.b(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach((Context) this.mHost.f1741b);
        if (!this.mCalled) {
            throw new SuperNotCalledException(a3.n.g("Fragment ", this, " did not call through to super.onAttach()"));
        }
        Iterator it = this.mFragmentManager.f1831l.iterator();
        while (it.hasNext()) {
            ((v0) it.next()).a(this);
        }
        s0 s0Var = this.mChildFragmentManager;
        s0Var.f1843y = false;
        s0Var.f1844z = false;
        s0Var.F.f = false;
        s0Var.o(0);
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
        for (Fragment fragment : this.mChildFragmentManager.f1823c.e()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
            }
        }
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.h(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.G();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.a(new androidx.lifecycle.p() { // from class: androidx.fragment.app.Fragment.5
            @Override // androidx.lifecycle.p
            public final void b(androidx.lifecycle.r rVar, Lifecycle$Event lifecycle$Event) {
                View view;
                if (lifecycle$Event != Lifecycle$Event.ON_STOP || (view = Fragment.this.mView) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        this.mSavedStateRegistryController.b(bundle);
        onCreate(bundle);
        this.mIsCreated = true;
        if (!this.mCalled) {
            throw new SuperNotCalledException(a3.n.g("Fragment ", this, " did not call through to super.onCreate()"));
        }
        this.mLifecycleRegistry.e(Lifecycle$Event.ON_CREATE);
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z4 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z4 = true;
        }
        return this.mChildFragmentManager.i(menu, menuInflater) | z4;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.G();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new k1(this, getViewModelStore());
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        if (viewOnCreateView == null) {
            if (this.mViewLifecycleOwner.f1786d != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
            return;
        }
        this.mViewLifecycleOwner.b();
        View view = this.mView;
        k1 k1Var = this.mViewLifecycleOwner;
        s5.d.e(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, k1Var);
        View view2 = this.mView;
        k1 k1Var2 = this.mViewLifecycleOwner;
        s5.d.e(view2, "<this>");
        view2.setTag(R.id.view_tree_view_model_store_owner, k1Var2);
        View view3 = this.mView;
        k1 k1Var3 = this.mViewLifecycleOwner;
        s5.d.e(view3, "<this>");
        view3.setTag(R.id.view_tree_saved_state_registry_owner, k1Var3);
        this.mViewLifecycleOwnerLiveData.k(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.j();
        this.mLifecycleRegistry.e(Lifecycle$Event.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new SuperNotCalledException(a3.n.g("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.o(1);
        if (this.mView != null) {
            k1 k1Var = this.mViewLifecycleOwner;
            k1Var.b();
            if (k1Var.f1786d.f1953c.compareTo(Lifecycle$State.f1891c) >= 0) {
                this.mViewLifecycleOwner.a(Lifecycle$Event.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            throw new SuperNotCalledException(a3.n.g("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        p.l lVar = c1.a.a(this).f2809b.f2807a;
        if (lVar.f9794c <= 0) {
            this.mPerformedCreateView = false;
        } else {
            lVar.f9793b[0].getClass();
            throw new ClassCastException();
        }
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw new SuperNotCalledException(a3.n.g("Fragment ", this, " did not call through to super.onDetach()"));
        }
        s0 s0Var = this.mChildFragmentManager;
        if (s0Var.A) {
            return;
        }
        s0Var.j();
        this.mChildFragmentManager = new t0();
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
        for (Fragment fragment : this.mChildFragmentManager.f1823c.e()) {
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    public void performMultiWindowModeChanged(boolean z4) {
        onMultiWindowModeChanged(z4);
        for (Fragment fragment : this.mChildFragmentManager.f1823c.e()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z4);
            }
        }
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.k(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.l(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.o(5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(Lifecycle$Event.ON_PAUSE);
        }
        this.mLifecycleRegistry.e(Lifecycle$Event.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new SuperNotCalledException(a3.n.g("Fragment ", this, " did not call through to super.onPause()"));
        }
    }

    public void performPictureInPictureModeChanged(boolean z4) {
        onPictureInPictureModeChanged(z4);
        for (Fragment fragment : this.mChildFragmentManager.f1823c.e()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z4);
            }
        }
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z4 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z4 = true;
        }
        return this.mChildFragmentManager.n(menu) | z4;
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean zD = s0.D(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zD) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zD);
            onPrimaryNavigationFragmentChanged(zD);
            s0 s0Var = this.mChildFragmentManager;
            s0Var.W();
            s0Var.m(s0Var.f1835q);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.G();
        this.mChildFragmentManager.s(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new SuperNotCalledException(a3.n.g("Fragment ", this, " did not call through to super.onResume()"));
        }
        androidx.lifecycle.t tVar = this.mLifecycleRegistry;
        Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_RESUME;
        tVar.e(lifecycle$Event);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f1786d.e(lifecycle$Event);
        }
        s0 s0Var = this.mChildFragmentManager;
        s0Var.f1843y = false;
        s0Var.f1844z = false;
        s0Var.F.f = false;
        s0Var.o(7);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.c(bundle);
        Parcelable parcelableN = this.mChildFragmentManager.N();
        if (parcelableN != null) {
            bundle.putParcelable("android:support:fragments", parcelableN);
        }
    }

    public void performStart() {
        this.mChildFragmentManager.G();
        this.mChildFragmentManager.s(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new SuperNotCalledException(a3.n.g("Fragment ", this, " did not call through to super.onStart()"));
        }
        androidx.lifecycle.t tVar = this.mLifecycleRegistry;
        Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_START;
        tVar.e(lifecycle$Event);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f1786d.e(lifecycle$Event);
        }
        s0 s0Var = this.mChildFragmentManager;
        s0Var.f1843y = false;
        s0Var.f1844z = false;
        s0Var.F.f = false;
        s0Var.o(5);
    }

    public void performStop() {
        s0 s0Var = this.mChildFragmentManager;
        s0Var.f1844z = true;
        s0Var.F.f = true;
        s0Var.o(4);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(Lifecycle$Event.ON_STOP);
        }
        this.mLifecycleRegistry.e(Lifecycle$Event.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new SuperNotCalledException(a3.n.g("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    public void performViewCreated() {
        onViewCreated(this.mView, this.mSavedFragmentState);
        this.mChildFragmentManager.o(2);
    }

    public void postponeEnterTransition() {
        d().f1864u = true;
    }

    public final <I, O> androidx.activity.result.b registerForActivityResult(d.b bVar, androidx.activity.result.a aVar) {
        return f(bVar, new r(0, this), aVar);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] strArr, int i3) throws Exception {
        if (this.mHost == null) {
            throw new IllegalStateException(a3.n.g("Fragment ", this, " not attached to Activity"));
        }
        s0 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f1840v == null) {
            parentFragmentManager.f1832n.getClass();
            return;
        }
        parentFragmentManager.f1841w.addLast(new FragmentManager$LaunchedFragmentInfo(this.mWho, i3));
        parentFragmentManager.f1840v.a(strArr);
    }

    public final FragmentActivity requireActivity() {
        FragmentActivity fragmentActivityC = c();
        if (fragmentActivityC != null) {
            return fragmentActivityC;
        }
        throw new IllegalStateException(a3.n.g("Fragment ", this, " not attached to an activity."));
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException(a3.n.g("Fragment ", this, " does not have any arguments."));
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException(a3.n.g("Fragment ", this, " not attached to a context."));
    }

    @Deprecated
    public final s0 requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException(a3.n.g("Fragment ", this, " not attached to a host."));
    }

    public final Fragment requireParentFragment() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException(a3.n.g("Fragment ", this, " is not attached to any Fragment or host"));
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(a3.n.g("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void restoreChildFragmentState(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.mChildFragmentManager.M(parcelable);
        s0 s0Var = this.mChildFragmentManager;
        s0Var.f1843y = false;
        s0Var.f1844z = false;
        s0Var.F.f = false;
        s0Var.o(1);
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        if (this.mView != null) {
            k1 k1Var = this.mViewLifecycleOwner;
            k1Var.f1787e.b(this.mSavedViewRegistryState);
            this.mSavedViewRegistryState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw new SuperNotCalledException(a3.n.g("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(Lifecycle$Event.ON_CREATE);
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z4) {
        d().f1861r = Boolean.valueOf(z4);
    }

    public void setAllowReturnTransitionOverlap(boolean z4) {
        d().f1860q = Boolean.valueOf(z4);
    }

    public void setAnimatingAway(View view) {
        d().f1846a = view;
    }

    public void setAnimations(int i3, int i6, int i7, int i8) {
        if (this.mAnimationInfo == null && i3 == 0 && i6 == 0 && i7 == 0 && i8 == 0) {
            return;
        }
        d().f1849d = i3;
        d().f1850e = i6;
        d().f = i7;
        d().f1851g = i8;
    }

    public void setAnimator(Animator animator) {
        d().f1847b = animator;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setEnterSharedElementCallback(a0.y yVar) {
        d().getClass();
    }

    public void setEnterTransition(Object obj) {
        d().f1855k = obj;
    }

    public void setExitSharedElementCallback(a0.y yVar) {
        d().getClass();
    }

    public void setExitTransition(Object obj) {
        d().m = obj;
    }

    public void setFocusedView(View view) {
        d().f1863t = view;
    }

    public void setHasOptionsMenu(boolean z4) {
        if (this.mHasMenu != z4) {
            this.mHasMenu = z4;
            if (!isAdded() || isHidden()) {
                return;
            }
            ((z) this.mHost).f1883e.supportInvalidateOptionsMenu();
        }
    }

    public void setHideReplaced(boolean z4) {
        d().f1865v = z4;
    }

    public void setInitialSavedState(SavedState savedState) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (savedState == null || (bundle = savedState.f1651a) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z4) {
        if (this.mMenuVisible != z4) {
            this.mMenuVisible = z4;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                ((z) this.mHost).f1883e.supportInvalidateOptionsMenu();
            }
        }
    }

    public void setNextTransition(int i3) {
        if (this.mAnimationInfo == null && i3 == 0) {
            return;
        }
        d();
        this.mAnimationInfo.f1852h = i3;
    }

    public void setOnStartEnterTransitionListener(v vVar) {
        d();
        this.mAnimationInfo.getClass();
        if (vVar == null || vVar == null) {
            return;
        }
        ((r0) vVar).f1815a++;
    }

    public void setPopDirection(boolean z4) {
        if (this.mAnimationInfo == null) {
            return;
        }
        d().f1848c = z4;
    }

    public void setPostOnViewCreatedAlpha(float f) {
        d().f1862s = f;
    }

    public void setReenterTransition(Object obj) {
        d().f1857n = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z4) {
        this.mRetainInstance = z4;
        s0 s0Var = this.mFragmentManager;
        if (s0Var == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z4) {
            s0Var.F.b(this);
        } else {
            s0Var.F.c(this);
        }
    }

    public void setReturnTransition(Object obj) {
        d().f1856l = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        d().f1858o = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        d();
        u uVar = this.mAnimationInfo;
        uVar.f1853i = arrayList;
        uVar.f1854j = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        d().f1859p = obj;
    }

    @Deprecated
    public void setTargetFragment(Fragment fragment, int i3) {
        s0 s0Var = this.mFragmentManager;
        s0 s0Var2 = fragment != null ? fragment.mFragmentManager : null;
        if (s0Var != null && s0Var2 != null && s0Var != s0Var2) {
            throw new IllegalArgumentException(a3.n.g("Fragment ", fragment, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (Fragment targetFragment = fragment; targetFragment != null; targetFragment = targetFragment.getTargetFragment()) {
            if (targetFragment.equals(this)) {
                throw new IllegalArgumentException("Setting " + fragment + " as the target of " + this + " would create a target cycle");
            }
        }
        if (fragment == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || fragment.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = fragment;
        } else {
            this.mTargetWho = fragment.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i3;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z4) {
        boolean z6 = false;
        if (!this.mUserVisibleHint && z4 && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            s0 s0Var = this.mFragmentManager;
            x0 x0VarF = s0Var.f(this);
            Fragment fragment = x0VarF.f1876c;
            if (fragment.mDeferStart) {
                if (s0Var.f1822b) {
                    s0Var.B = true;
                } else {
                    fragment.mDeferStart = false;
                    x0VarF.j();
                }
            }
        }
        this.mUserVisibleHint = z4;
        if (this.mState < 5 && !z4) {
            z6 = true;
        }
        this.mDeferStart = z6;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z4);
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        f0 f0Var = this.mHost;
        if (f0Var == null) {
            return false;
        }
        FragmentActivity fragmentActivity = ((z) f0Var).f1883e;
        if (no.nordicsemi.android.support.v18.scanner.b.L() || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return a0.d.c(fragmentActivity, str);
        }
        return false;
    }

    public void startActivity(@SuppressLint({"UnknownNullness"}) Intent intent) {
        startActivity(intent, null);
    }

    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i3) {
        startActivityForResult(intent, i3, null);
    }

    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i3, Intent intent, int i6, int i7, int i8, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.mHost == null) {
            throw new IllegalStateException(a3.n.g("Fragment ", this, " not attached to Activity"));
        }
        if (s0.B(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in startIntentSenderForResult() requestCode: " + i3 + " IntentSender: " + intentSender + " fillInIntent: " + intent + " options: " + bundle);
        }
        s0 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f1839u == null) {
            f0 f0Var = parentFragmentManager.f1832n;
            if (i3 == -1) {
                a0.b.c(f0Var.f1740a, intentSender, i3, intent, i6, i7, i8, bundle);
                return;
            } else {
                f0Var.getClass();
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (s0.B(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent + " for fragment " + this);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        IntentSenderRequest intentSenderRequest = new IntentSenderRequest(intentSender, intent, i6, i7);
        parentFragmentManager.f1841w.addLast(new FragmentManager$LaunchedFragmentInfo(this.mWho, i3));
        if (s0.B(2)) {
            Log.v("FragmentManager", "Fragment " + this + "is launching an IntentSender for result ");
        }
        parentFragmentManager.f1839u.a(intentSenderRequest);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !d().f1864u) {
            return;
        }
        if (this.mHost == null) {
            d().f1864u = false;
        } else if (Looper.myLooper() != this.mHost.f1742c.getLooper()) {
            this.mHost.f1742c.postAtFrontOfQueue(new p(this, 1));
        } else {
            callStartTransitionListener(true);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb.append(" tag=");
            sb.append(this.mTag);
        }
        sb.append(")");
        return sb.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new w();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bundle f1651a;

        public SavedState(Bundle bundle) {
            this.f1651a = bundle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            parcel.writeBundle(this.f1651a);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.f1651a = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) m0.b(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragment;
            }
            bundle.setClassLoader(fragment.getClass().getClassLoader());
            fragment.setArguments(bundle);
            return fragment;
        } catch (IllegalAccessException e7) {
            throw new InstantiationException(a3.n.i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e7);
        } catch (java.lang.InstantiationException e8) {
            throw new InstantiationException(a3.n.i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e8);
        } catch (NoSuchMethodException e9) {
            throw new InstantiationException(a3.n.i("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e9);
        } catch (InvocationTargetException e10) {
            throw new InstantiationException(a3.n.i("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e10);
        }
    }

    public final String getString(int i3, Object... objArr) {
        return getResources().getString(i3, objArr);
    }

    public final void postponeEnterTransition(long j2, TimeUnit timeUnit) {
        d().f1864u = true;
        s0 s0Var = this.mFragmentManager;
        Handler handler = s0Var != null ? s0Var.f1832n.f1742c : new Handler(Looper.getMainLooper());
        handler.removeCallbacks(this.mPostponedDurationRunnable);
        handler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j2));
    }

    public final <I, O> androidx.activity.result.b registerForActivityResult(d.b bVar, androidx.activity.result.f fVar, androidx.activity.result.a aVar) {
        return f(bVar, new r(3, fVar), aVar);
    }

    public void startActivity(@SuppressLint({"UnknownNullness"}) Intent intent, Bundle bundle) {
        f0 f0Var = this.mHost;
        if (f0Var == null) {
            throw new IllegalStateException(a3.n.g("Fragment ", this, " not attached to Activity"));
        }
        c0.a.b(f0Var.f1741b, intent, bundle);
    }

    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i3, Bundle bundle) {
        if (this.mHost == null) {
            throw new IllegalStateException(a3.n.g("Fragment ", this, " not attached to Activity"));
        }
        s0 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f1838t == null) {
            f0 f0Var = parentFragmentManager.f1832n;
            if (i3 == -1) {
                c0.a.b(f0Var.f1741b, intent, bundle);
                return;
            } else {
                f0Var.getClass();
                throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
            }
        }
        parentFragmentManager.f1841w.addLast(new FragmentManager$LaunchedFragmentInfo(this.mWho, i3));
        if (intent != null && bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        parentFragmentManager.f1838t.a(intent);
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        f0 f0Var = this.mHost;
        if (f0Var != null) {
            FragmentActivity fragmentActivity = ((z) f0Var).f1883e;
            LayoutInflater layoutInflaterCloneInContext = fragmentActivity.getLayoutInflater().cloneInContext(fragmentActivity);
            layoutInflaterCloneInContext.setFactory2(this.mChildFragmentManager.f);
            return layoutInflaterCloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }
}
