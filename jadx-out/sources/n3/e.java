package n3;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class e implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f9251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f9252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f9253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f9254d;

    public e(a aVar, Activity activity, Bundle bundle, Bundle bundle2) {
        this.f9254d = aVar;
        this.f9251a = activity;
        this.f9252b = bundle;
        this.f9253c = bundle2;
    }

    @Override // n3.j
    public final int a() {
        return 0;
    }

    @Override // n3.j
    public final void b() {
        this.f9254d.f9246a.b(this.f9251a, this.f9252b, this.f9253c);
    }
}
