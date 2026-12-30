package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements BTRcspEventCallbackManager.EventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5760d;

    public /* synthetic */ i(BluetoothDevice bluetoothDevice, int i3, Object obj, int i6) {
        this.f5757a = i6;
        this.f5758b = bluetoothDevice;
        this.f5759c = i3;
        this.f5760d = obj;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
    public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
        switch (this.f5757a) {
            case 0:
                bTRcspEventCallback.onDeviceSettingsInfo(this.f5758b, this.f5759c, (ADVInfoResponse) this.f5760d);
                break;
            default:
                bTRcspEventCallback.onExpandFunction(this.f5758b, this.f5759c, (byte[]) this.f5760d);
                break;
        }
    }
}
