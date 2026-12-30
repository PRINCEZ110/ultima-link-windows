package com.jieli.bluetooth.interfaces.rcsp.translation;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.translation.AudioData;
import com.jieli.bluetooth.bean.translation.TranslationMode;

/* JADX INFO: loaded from: classes.dex */
public interface TranslationCallback {
    void onError(BluetoothDevice bluetoothDevice, int i3, String str);

    void onModeChange(BluetoothDevice bluetoothDevice, TranslationMode translationMode);

    void onReceiveAudioData(BluetoothDevice bluetoothDevice, AudioData audioData);
}
