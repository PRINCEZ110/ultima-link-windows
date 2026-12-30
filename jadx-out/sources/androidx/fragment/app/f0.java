package androidx.fragment.app;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentActivity f1740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FragmentActivity f1741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f1742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f1743d;

    public f0(FragmentActivity fragmentActivity) {
        Handler handler = new Handler();
        this.f1743d = new t0();
        this.f1740a = fragmentActivity;
        this.f1741b = fragmentActivity;
        this.f1742c = handler;
    }
}
