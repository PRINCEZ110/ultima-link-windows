package com.yscoco.kanha.sdk.abmate.auth;

/* JADX INFO: loaded from: classes.dex */
public interface Authenticator {
    byte[] getAuthData();

    boolean handleAuthData(byte[] bArr);

    boolean isAuthPassed();

    void reset();
}
