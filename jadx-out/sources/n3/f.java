package n3;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class f implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f9255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f9256b;

    public f(a aVar, Bundle bundle) {
        this.f9256b = aVar;
        this.f9255a = bundle;
    }

    @Override // n3.j
    public final int a() {
        return 1;
    }

    @Override // n3.j
    public final void b() {
        this.f9256b.f9246a.h(this.f9255a);
    }
}
