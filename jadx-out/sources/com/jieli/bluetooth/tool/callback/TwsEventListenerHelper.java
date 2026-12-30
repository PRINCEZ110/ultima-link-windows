package com.jieli.bluetooth.tool.callback;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import com.jieli.bluetooth.bean.device.DevBroadcastMsg;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;
import com.jieli.bluetooth.impl.callback.n;
import com.jieli.bluetooth.interfaces.rcsp.callback.ITwsEventListener;

/* JADX INFO: loaded from: classes.dex */
public class TwsEventListenerHelper extends CbBasicHelper<ITwsEventListener> implements ITwsEventListener {
    public TwsEventListenerHelper() {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.ITwsEventListener
    public void onDeviceBroadcast(BluetoothDevice bluetoothDevice, DevBroadcastMsg devBroadcastMsg) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(24, bluetoothDevice, devBroadcastMsg));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.ITwsEventListener
    public void onDeviceRequestOp(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 25));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.ITwsEventListener
    public void onDeviceSettingsInfo(BluetoothDevice bluetoothDevice, int i3, ADVInfoResponse aDVInfoResponse) {
        postCbEvent(new n(bluetoothDevice, i3, aDVInfoResponse, 3));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.ITwsEventListener
    public void onTwsStatusChange(BluetoothDevice bluetoothDevice, boolean z4) {
        postCbEvent(new g(bluetoothDevice, 1, z4));
    }

    public TwsEventListenerHelper(Handler handler) {
        super(handler);
    }
}
