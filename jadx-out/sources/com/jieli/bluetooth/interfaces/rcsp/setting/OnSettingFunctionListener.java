package com.jieli.bluetooth.interfaces.rcsp.setting;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.settings.SettingData;
import com.jieli.bluetooth.bean.settings.v0.SettingFunction;

/* JADX INFO: loaded from: classes.dex */
public interface OnSettingFunctionListener {
    void onSettingData(BluetoothDevice bluetoothDevice, SettingData settingData);

    void onSettingFunction(BluetoothDevice bluetoothDevice, SettingFunction settingFunction);
}
