package com.jieli.bluetooth.tool.callback;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.VoiceData;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.impl.callback.o;
import com.jieli.bluetooth.impl.callback.q;
import com.jieli.bluetooth.impl.callback.r;
import com.jieli.bluetooth.impl.callback.t;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener;

/* JADX INFO: loaded from: classes.dex */
public class BtManagerCallbackHelper extends CbBasicHelper<IBluetoothEventListener> implements IBluetoothEventListener {
    public BtManagerCallbackHelper(Handler handler) {
        super(handler);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 19));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onAdapterStatus(boolean z4, boolean z6) {
        postCbEvent(new o(z4, z6, 5));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onBondStatus(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 20));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 18));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        postCbEvent(new t(bluetoothDevice, commandBase, 5));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        postCbEvent(new a(bluetoothDevice, 4, bArr));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        postCbEvent(new t(bluetoothDevice, commandBase, 6));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceVadEnd(BluetoothDevice bluetoothDevice) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.d(bluetoothDevice, 6));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceVoiceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        postCbEvent(new a(bluetoothDevice, 3, bArr));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDiscovery(BluetoothDevice bluetoothDevice) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.d(bluetoothDevice, 8));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDiscoveryStatus(boolean z4, boolean z6) {
        postCbEvent(new o(z4, z6, 4));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onError(BaseError baseError) {
        postCbEvent(new r(baseError, 2));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onHfpStatus(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 21));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onShowDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        postCbEvent(new q(bluetoothDevice, bleScanMessage, 4));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onSppStatus(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 17));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.d(bluetoothDevice, 7));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceVoiceData(BluetoothDevice bluetoothDevice, VoiceData voiceData) {
        postCbEvent(new b(bluetoothDevice, voiceData, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        postCbEvent(new q(bluetoothDevice, bleScanMessage, 5));
    }
}
