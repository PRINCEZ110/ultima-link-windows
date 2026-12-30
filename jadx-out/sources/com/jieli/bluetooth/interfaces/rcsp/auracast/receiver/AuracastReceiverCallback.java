package com.jieli.bluetooth.interfaces.rcsp.auracast.receiver;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;
import com.jieli.bluetooth.bean.auracast.AuracastRecord;

/* JADX INFO: loaded from: classes.dex */
public abstract class AuracastReceiverCallback implements OnAuracastReceiverCallback {
    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastReceiverCallback
    public void onBroadcastFound(AuracastBroadcast auracastBroadcast) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastReceiverCallback
    public void onBroadcastState(BluetoothDevice bluetoothDevice, AuracastBroadcast auracastBroadcast) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastRecordListener
    public void onRecordChange(int i3, AuracastRecord auracastRecord) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastReceiverCallback
    public void onSearchStarted(int i3) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastReceiverCallback
    public void onSearchStopped(int i3) {
    }
}
