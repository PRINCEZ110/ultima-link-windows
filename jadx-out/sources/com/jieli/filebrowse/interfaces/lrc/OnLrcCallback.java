package com.jieli.filebrowse.interfaces.lrc;

/* JADX INFO: loaded from: classes.dex */
public interface OnLrcCallback {
    void onLrcDataReceive(byte[] bArr);

    void onLrcReadFailed(int i3);

    void onLrcReadStart();

    void onLrcReadStop();
}
