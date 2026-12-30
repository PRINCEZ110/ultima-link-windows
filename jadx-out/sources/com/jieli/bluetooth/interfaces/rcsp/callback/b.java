package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements BTRcspEventCallbackManager.EventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5739c;

    public /* synthetic */ b(BluetoothDevice bluetoothDevice, int i3, int i6) {
        this.f5737a = i6;
        this.f5738b = bluetoothDevice;
        this.f5739c = i3;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
    public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
        switch (this.f5737a) {
            case 0:
                bTRcspEventCallback.onPeripheralsModeChange(this.f5738b, this.f5739c);
                break;
            case 1:
                bTRcspEventCallback.onBondStatus(this.f5738b, this.f5739c);
                break;
            case 2:
                bTRcspEventCallback.onA2dpStatus(this.f5738b, this.f5739c);
                break;
            case 3:
                bTRcspEventCallback.onDeviceModeChange(this.f5738b, this.f5739c);
                break;
            case 4:
                bTRcspEventCallback.onPhoneCallStatusChange(this.f5738b, this.f5739c);
                break;
            case 5:
                bTRcspEventCallback.onSppStatus(this.f5738b, this.f5739c);
                break;
            case 6:
                bTRcspEventCallback.onDeviceRequestOp(this.f5738b, this.f5739c);
                break;
            case 7:
                bTRcspEventCallback.onHfpStatus(this.f5738b, this.f5739c);
                break;
            default:
                bTRcspEventCallback.onConnection(this.f5738b, this.f5739c);
                break;
        }
    }
}
