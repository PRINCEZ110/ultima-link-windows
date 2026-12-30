package androidx.fragment.app;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class z extends f0 implements androidx.lifecycle.s0, androidx.activity.n, androidx.activity.result.g, v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f1883e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f1883e = fragmentActivity;
    }

    @Override // androidx.fragment.app.v0
    public final void a(Fragment fragment) {
        this.f1883e.onAttachFragment(fragment);
    }

    @Override // androidx.fragment.app.d0
    public final View b(int i3) {
        return this.f1883e.findViewById(i3);
    }

    @Override // androidx.fragment.app.d0
    public final boolean c() {
        Window window = this.f1883e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // androidx.activity.result.g
    public final androidx.activity.result.f getActivityResultRegistry() {
        return this.f1883e.getActivityResultRegistry();
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.m getLifecycle() {
        return this.f1883e.mFragmentLifecycleRegistry;
    }

    @Override // androidx.activity.n
    public final androidx.activity.m getOnBackPressedDispatcher() {
        return this.f1883e.getOnBackPressedDispatcher();
    }

    @Override // androidx.lifecycle.s0
    public final androidx.lifecycle.r0 getViewModelStore() {
        return this.f1883e.getViewModelStore();
    }
}
