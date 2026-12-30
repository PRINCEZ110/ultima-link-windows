package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.device.alarm.AlarmBean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements BTRcspEventCallbackManager.EventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlarmBean f5742c;

    public /* synthetic */ c(BluetoothDevice bluetoothDevice, AlarmBean alarmBean, int i3) {
        this.f5740a = i3;
        this.f5741b = bluetoothDevice;
        this.f5742c = alarmBean;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
    public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
        switch (this.f5740a) {
            case 0:
                bTRcspEventCallback.onAlarmStop(this.f5741b, this.f5742c);
                break;
            default:
                bTRcspEventCallback.onAlarmNotify(this.f5741b, this.f5742c);
                break;
        }
    }
}
