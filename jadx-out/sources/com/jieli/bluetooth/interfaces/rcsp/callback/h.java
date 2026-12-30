package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.CommandBase;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements BTRcspEventCallbackManager.EventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CommandBase f5756c;

    public /* synthetic */ h(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3) {
        this.f5754a = i3;
        this.f5755b = bluetoothDevice;
        this.f5756c = commandBase;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
    public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
        switch (this.f5754a) {
            case 0:
                bTRcspEventCallback.onDeviceCommand(this.f5755b, this.f5756c);
                break;
            default:
                bTRcspEventCallback.onDeviceResponse(this.f5755b, this.f5756c);
                break;
        }
    }
}
