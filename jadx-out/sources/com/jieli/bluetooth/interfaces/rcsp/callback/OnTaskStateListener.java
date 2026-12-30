package com.jieli.bluetooth.interfaces.rcsp.callback;

/* JADX INFO: loaded from: classes.dex */
public interface OnTaskStateListener {
    void onCancel(int i3);

    void onError(int i3, String str);

    void onProgress(int i3);

    void onStart();

    void onStop();
}
