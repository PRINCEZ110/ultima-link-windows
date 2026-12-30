package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements BTRcspEventCallbackManager.EventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f5778c;

    public /* synthetic */ o(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        this.f5776a = i3;
        this.f5777b = bluetoothDevice;
        this.f5778c = bArr;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
    public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
        switch (this.f5776a) {
            case 0:
                bTRcspEventCallback.onDeviceData(this.f5777b, this.f5778c);
                break;
            default:
                bTRcspEventCallback.onDeviceVoiceData(this.f5777b, this.f5778c);
                break;
        }
    }
}
