package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f2967b;

    public a0(Object obj) {
        this.f2966a = obj;
        this.f2967b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        Object obj2 = this.f2966a;
        if (obj2 != null && obj2.equals(a0Var.f2966a)) {
            return true;
        }
        Throwable th = this.f2967b;
        if (th == null || a0Var.f2967b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2966a, this.f2967b});
    }

    public a0(Throwable th) {
        this.f2967b = th;
        this.f2966a = null;
    }
}
