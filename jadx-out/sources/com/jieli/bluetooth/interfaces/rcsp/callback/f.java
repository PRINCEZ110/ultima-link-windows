package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.device.eq.EqInfo;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements BTRcspEventCallbackManager.EventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EqInfo f5750c;

    public /* synthetic */ f(BluetoothDevice bluetoothDevice, EqInfo eqInfo, int i3) {
        this.f5748a = i3;
        this.f5749b = bluetoothDevice;
        this.f5750c = eqInfo;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
    public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
        switch (this.f5748a) {
            case 0:
                bTRcspEventCallback.onEqChange(this.f5749b, this.f5750c);
                break;
            default:
                bTRcspEventCallback.onSoundCardEqChange(this.f5749b, this.f5750c);
                break;
        }
    }
}
