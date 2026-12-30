package com.yscoco.kanha.sdk.abmate.auth;

/* JADX INFO: loaded from: classes.dex */
public final class NullAuthenticator implements Authenticator {
    @Override // com.yscoco.kanha.sdk.abmate.auth.Authenticator
    public byte[] getAuthData() {
        return null;
    }

    @Override // com.yscoco.kanha.sdk.abmate.auth.Authenticator
    public boolean handleAuthData(byte[] bArr) {
        return false;
    }

    @Override // com.yscoco.kanha.sdk.abmate.auth.Authenticator
    public boolean isAuthPassed() {
        return true;
    }

    @Override // com.yscoco.kanha.sdk.abmate.auth.Authenticator
    public void reset() {
    }
}
