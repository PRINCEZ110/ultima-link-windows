package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements BTRcspEventCallbackManager.EventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5744b;

    public /* synthetic */ d(int i3, Object obj) {
        this.f5743a = i3;
        this.f5744b = obj;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
    public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
        switch (this.f5743a) {
            case 0:
                bTRcspEventCallback.onDiscovery((BluetoothDevice) this.f5744b);
                break;
            case 1:
                bTRcspEventCallback.onDeviceVadEnd((BluetoothDevice) this.f5744b);
                break;
            case 2:
                bTRcspEventCallback.onMandatoryUpgrade((BluetoothDevice) this.f5744b);
                break;
            case 3:
                bTRcspEventCallback.onSwitchConnectedDevice((BluetoothDevice) this.f5744b);
                break;
            default:
                bTRcspEventCallback.onError((BaseError) this.f5744b);
                break;
        }
    }
}
