package com.jieli.bluetooth.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.device.alarm.AlarmBean;
import com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlarmBean f5932c;

    public /* synthetic */ d(BluetoothDevice bluetoothDevice, AlarmBean alarmBean, int i3) {
        this.f5930a = i3;
        this.f5931b = bluetoothDevice;
        this.f5932c = alarmBean;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5930a) {
            case 0:
                ((IRcspEventListener) obj).onAlarmNotify(this.f5931b, this.f5932c);
                break;
            default:
                ((IRcspEventListener) obj).onAlarmStop(this.f5931b, this.f5932c);
                break;
        }
    }
}
