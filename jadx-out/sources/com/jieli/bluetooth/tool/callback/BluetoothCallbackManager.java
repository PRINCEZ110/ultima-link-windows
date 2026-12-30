package com.jieli.bluetooth.tool.callback;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattService;
import android.os.Handler;
import android.os.ParcelUuid;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.VoiceData;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.impl.callback.j;
import com.jieli.bluetooth.impl.callback.k;
import com.jieli.bluetooth.impl.callback.l;
import com.jieli.bluetooth.impl.callback.m;
import com.jieli.bluetooth.impl.callback.n;
import com.jieli.bluetooth.impl.callback.o;
import com.jieli.bluetooth.impl.callback.q;
import com.jieli.bluetooth.impl.callback.r;
import com.jieli.bluetooth.impl.callback.t;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothCallbackManager extends CbBasicHelper<IBluetoothCallback> implements IBluetoothCallback {
    public BluetoothCallbackManager(Handler handler) {
        super(handler);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 12));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onAdapterStatus(boolean z4, boolean z6) {
        postCbEvent(new o(z4, z6, 3));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBleConnection(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 13));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i3, int i6) {
        postCbEvent(new m(bluetoothDevice, i3, i6, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBleDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
        postCbEvent(new l(bluetoothDevice, uuid, uuid2, bArr, 1), false);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z4) {
        postCbEvent(new j(bluetoothDevice, uuid, uuid2, z4, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBleServiceDiscovery(BluetoothDevice bluetoothDevice, int i3, List<BluetoothGattService> list) {
        postCbEvent(new n(bluetoothDevice, i3, list, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBleWriteStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.i(bluetoothDevice, uuid, uuid2, bArr, i3, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onBondStatus(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 9));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBrEdrConnection(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 16));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBtDeviceConnectStatus(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 10));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 11));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i3, int i6, int i7, int i8) {
        postCbEvent(new k(bluetoothGatt, i3, i6, i7, i8, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        postCbEvent(new t(bluetoothDevice, commandBase, 4));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        postCbEvent(new a(bluetoothDevice, 1, bArr));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        postCbEvent(new t(bluetoothDevice, commandBase, 3));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onDeviceUuidsDiscovery(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.c(bluetoothDevice, parcelUuidArr, 2));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceVadEnd(BluetoothDevice bluetoothDevice) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.d(bluetoothDevice, 3));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    @Deprecated
    public void onDeviceVoiceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        postCbEvent(new a(bluetoothDevice, 2, bArr));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDiscovery(BluetoothDevice bluetoothDevice) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.d(bluetoothDevice, 4));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDiscoveryStatus(boolean z4, boolean z6) {
        postCbEvent(new o(z4, z6, 2));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onError(BaseError baseError) {
        postCbEvent(new r(baseError, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onHfpStatus(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 15));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onShowDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        postCbEvent(new q(bluetoothDevice, bleScanMessage, 3));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onSppDataNotification(BluetoothDevice bluetoothDevice, byte[] bArr) {
        postCbEvent(new a(bluetoothDevice, 0, bArr), false);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onSppStatus(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 14));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.d(bluetoothDevice, 5));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceVoiceData(BluetoothDevice bluetoothDevice, VoiceData voiceData) {
        postCbEvent(new b(bluetoothDevice, voiceData, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        postCbEvent(new q(bluetoothDevice, bleScanMessage, 2));
    }
}
