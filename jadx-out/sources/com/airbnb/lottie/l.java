package com.airbnb.lottie;

import java.io.ByteArrayInputStream;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3003b;

    public /* synthetic */ l(int i3, Object obj) {
        this.f3002a = i3;
        this.f3003b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f3002a) {
            case 0:
                return o.c((ByteArrayInputStream) this.f3003b, null);
            default:
                return new a0((j) this.f3003b);
        }
    }
}
