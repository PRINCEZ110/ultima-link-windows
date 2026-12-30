package androidx.fragment.app;

import android.os.Bundle;
import androidx.activity.ComponentActivity;

/* JADX INFO: loaded from: classes.dex */
public final class y implements c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f1879a;

    public y(FragmentActivity fragmentActivity) {
        this.f1879a = fragmentActivity;
    }

    @Override // c.b
    public final void a(ComponentActivity componentActivity) {
        FragmentActivity fragmentActivity = this.f1879a;
        z zVar = fragmentActivity.mFragments.f1734a;
        zVar.f1743d.b(zVar, zVar, null);
        Bundle bundleA = fragmentActivity.getSavedStateRegistry().a("android:support:fragments");
        if (bundleA != null) {
            fragmentActivity.mFragments.f1734a.f1743d.M(bundleA.getParcelable("android:support:fragments"));
        }
    }
}
