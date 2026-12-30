package com.google.android.gms.common.api;

/* JADX INFO: loaded from: classes.dex */
public class ApiException extends Exception {

    @Deprecated
    protected final Status mStatus;

    /* JADX WARN: Illegal instructions before constructor call */
    public ApiException(Status status) {
        int i3 = status.f3400a;
        String str = status.f3401b;
        super(i3 + ": " + (str == null ? "" : str));
        this.mStatus = status;
    }

    public final Status a() {
        return this.mStatus;
    }
}
