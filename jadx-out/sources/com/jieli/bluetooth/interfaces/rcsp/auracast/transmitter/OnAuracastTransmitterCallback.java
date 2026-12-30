package com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.auracast.transmitter.TransmitterSettings;

/* JADX INFO: loaded from: classes.dex */
public interface OnAuracastTransmitterCallback {
    void onLoginChange(BluetoothDevice bluetoothDevice, boolean z4);

    void onTransmitterSettings(BluetoothDevice bluetoothDevice, int[] iArr, TransmitterSettings transmitterSettings);
}
