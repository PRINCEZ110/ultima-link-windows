package com.airbnb.lottie;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends FutureTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f2968a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, Callable callable) {
        super(callable);
        this.f2968a = c0Var;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        c0 c0Var = this.f2968a;
        if (isCancelled()) {
            return;
        }
        try {
            c0Var.c((a0) get());
        } catch (InterruptedException | ExecutionException e7) {
            c0Var.c(new a0(e7));
        }
    }
}
