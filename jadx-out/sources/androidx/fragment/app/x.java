package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle$Event;

/* JADX INFO: loaded from: classes.dex */
public final class x implements h1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f1873a;

    public x(FragmentActivity fragmentActivity) {
        this.f1873a = fragmentActivity;
    }

    @Override // h1.c
    public final Bundle saveState() {
        Bundle bundle = new Bundle();
        FragmentActivity fragmentActivity = this.f1873a;
        fragmentActivity.markFragmentsCreated();
        fragmentActivity.mFragmentLifecycleRegistry.e(Lifecycle$Event.ON_STOP);
        Parcelable parcelableN = fragmentActivity.mFragments.f1734a.f1743d.N();
        if (parcelableN != null) {
            bundle.putParcelable("android:support:fragments", parcelableN);
        }
        return bundle;
    }
}
