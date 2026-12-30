package com.jieli.bluetooth.interfaces.rcsp.auracast.receiver;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;

/* JADX INFO: loaded from: classes.dex */
public interface OnAuracastReceiverCallback extends OnAuracastRecordListener {
    void onBroadcastFound(AuracastBroadcast auracastBroadcast);

    void onBroadcastState(BluetoothDevice bluetoothDevice, AuracastBroadcast auracastBroadcast);

    void onSearchStarted(int i3);

    void onSearchStopped(int i3);
}
