package com.jieli.bluetooth.interfaces.rcsp.setting;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.command.setting.PublicSettingsCmd;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;

/* JADX INFO: loaded from: classes.dex */
public interface ISettingFunction {
    void addOnSettingFunctionListener(OnSettingFunctionListener onSettingFunctionListener);

    void removeOnSettingFunctionListener(OnSettingFunctionListener onSettingFunctionListener);

    void settingFunction(BluetoothDevice bluetoothDevice, PublicSettingsCmd.Param param, OnRcspActionCallback<PublicSettingsCmd.Response> onRcspActionCallback);
}
