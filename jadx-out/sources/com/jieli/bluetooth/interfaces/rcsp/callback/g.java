package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements BTRcspEventCallbackManager.EventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f5753c;

    public /* synthetic */ g(BluetoothDevice bluetoothDevice, int i3, List list) {
        this.f5751a = i3;
        this.f5752b = bluetoothDevice;
        this.f5753c = list;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
    public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
        switch (this.f5751a) {
            case 0:
                bTRcspEventCallback.onFmChannelsChange(this.f5752b, this.f5753c);
                break;
            case 1:
                bTRcspEventCallback.onVoiceModeList(this.f5752b, this.f5753c);
                break;
            default:
                bTRcspEventCallback.onAlarmDefaultBellListChange(this.f5752b, this.f5753c);
                break;
        }
    }
}
