package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements BTRcspEventCallbackManager.EventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5747c;

    public /* synthetic */ e(BluetoothDevice bluetoothDevice, int i3, boolean z4) {
        this.f5745a = i3;
        this.f5746b = bluetoothDevice;
        this.f5747c = z4;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
    public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
        switch (this.f5745a) {
            case 0:
                bTRcspEventCallback.onAuxStatusChange(this.f5746b, this.f5747c);
                break;
            default:
                bTRcspEventCallback.onTwsStatusChange(this.f5746b, this.f5747c);
                break;
        }
    }
}
