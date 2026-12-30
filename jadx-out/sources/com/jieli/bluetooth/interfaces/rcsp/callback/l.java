package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.BleScanMessage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements BTRcspEventCallbackManager.EventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BleScanMessage f5769c;

    public /* synthetic */ l(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage, int i3) {
        this.f5767a = i3;
        this.f5768b = bluetoothDevice;
        this.f5769c = bleScanMessage;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
    public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
        switch (this.f5767a) {
            case 0:
                bTRcspEventCallback.onDiscovery(this.f5768b, this.f5769c);
                break;
            default:
                bTRcspEventCallback.onShowDialog(this.f5768b, this.f5769c);
                break;
        }
    }
}
