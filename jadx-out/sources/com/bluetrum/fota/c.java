package com.bluetrum.fota;

import com.jieli.bluetooth.impl.RcspAuth;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f3237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3238c;

    public /* synthetic */ c(Object obj, int i3, boolean z4) {
        this.f3236a = i3;
        this.f3238c = obj;
        this.f3237b = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3236a) {
            case 0:
                ((OtaManager) this.f3238c).lambda$notifyAllowUpdate$0(this.f3237b);
                break;
            case 1:
                ((RcspAuth) this.f3238c).lambda$onInitResult$0(this.f3237b);
                break;
            default:
                ((com.jieli.jl_bt_ota.impl.RcspAuth) this.f3238c).lambda$onInitResult$1(this.f3237b);
                break;
        }
    }
}
