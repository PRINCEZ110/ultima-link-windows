package n3;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f9257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LayoutInflater f9258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f9259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f9260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f9261e;

    public g(a aVar, FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f9261e = aVar;
        this.f9257a = frameLayout;
        this.f9258b = layoutInflater;
        this.f9259c = viewGroup;
        this.f9260d = bundle;
    }

    @Override // n3.j
    public final int a() {
        return 2;
    }

    @Override // n3.j
    public final void b() {
        FrameLayout frameLayout = this.f9257a;
        frameLayout.removeAllViews();
        frameLayout.addView(this.f9261e.f9246a.c(this.f9258b, this.f9259c, this.f9260d));
    }
}
