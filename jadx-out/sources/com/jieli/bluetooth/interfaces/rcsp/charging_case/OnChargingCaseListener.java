package com.jieli.bluetooth.interfaces.rcsp.charging_case;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.charging_case.ChargingCaseInfo;
import com.jieli.bluetooth.bean.settings.v0.SettingFunction;

/* JADX INFO: loaded from: classes.dex */
public interface OnChargingCaseListener {
    void onChargingCaseEvent(BluetoothDevice bluetoothDevice, SettingFunction settingFunction);

    void onChargingCaseInfoChange(BluetoothDevice bluetoothDevice, int i3, ChargingCaseInfo chargingCaseInfo);

    void onInit(BluetoothDevice bluetoothDevice, int i3);
}
