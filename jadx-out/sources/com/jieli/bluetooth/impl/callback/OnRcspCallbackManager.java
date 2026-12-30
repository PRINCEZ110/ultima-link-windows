package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;

/* JADX INFO: loaded from: classes.dex */
public class OnRcspCallbackManager extends BaseCbManager<OnRcspCallback> {
    public OnRcspCallbackManager(Handler handler) {
        super(handler);
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean addListener(OnRcspCallback onRcspCallback) {
        return super.addListener(onRcspCallback);
    }

    public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new a(bluetoothDevice, i3, 8));
    }

    public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (commandBase == null || commandBase.getId() != 52) {
            callbackEvent(new t(bluetoothDevice, commandBase, 1));
        } else {
            callbackEvent(new t(bluetoothDevice, commandBase, 0), false);
        }
    }

    public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        callbackEvent(new t(bluetoothDevice, commandBase, 2));
    }

    public void onRcspError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        callbackEvent(new p(bluetoothDevice, baseError, 1));
    }

    public void onRcspInit(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new a(bluetoothDevice, i3, 7));
    }

    public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
        callbackEvent(new d(bluetoothDevice, 2));
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean removeListener(OnRcspCallback onRcspCallback) {
        return super.removeListener(onRcspCallback);
    }
}
