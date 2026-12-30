package com.jieli.bluetooth.interfaces.rcsp.charging_case;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.charging_case.ChargingCaseInfo;
import com.jieli.bluetooth.bean.command.health.message.Weather;
import com.jieli.bluetooth.bean.message.MessageInfo;
import com.jieli.bluetooth.bean.settings.v0.BoundDeviceState;
import com.jieli.bluetooth.bean.settings.v0.ResourceInfo;
import com.jieli.bluetooth.bean.settings.v0.SDKMessage;
import com.jieli.bluetooth.bean.settings.v0.ScreenInfo;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.filebrowse.bean.RegFile;
import com.jieli.filebrowse.bean.SDCardBean;
import com.jieli.filebrowse.interfaces.DeleteCallback;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IChargingCaseOp {
    void addOnChargingCaseListener(OnChargingCaseListener onChargingCaseListener);

    void browseScreenSavers(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<List<RegFile>> onRcspActionCallback);

    void browseWallPapers(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<List<RegFile>> onRcspActionCallback);

    void deleteResources(BluetoothDevice bluetoothDevice, List<ResourceInfo> list, DeleteCallback deleteCallback);

    void getBoundDeviceState(BluetoothDevice bluetoothDevice, OnRcspActionCallback<BoundDeviceState> onRcspActionCallback);

    void getBrightness(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Integer> onRcspActionCallback);

    ChargingCaseInfo getChargingCaseInfo(BluetoothDevice bluetoothDevice);

    void getCurrentBootAnim(BluetoothDevice bluetoothDevice, OnRcspActionCallback<ResourceInfo> onRcspActionCallback);

    void getCurrentScreenSaver(BluetoothDevice bluetoothDevice, OnRcspActionCallback<ResourceInfo> onRcspActionCallback);

    void getCurrentWallPaper(BluetoothDevice bluetoothDevice, OnRcspActionCallback<ResourceInfo> onRcspActionCallback);

    void getFlashlightState(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback);

    List<SDCardBean> getOnlineStorages(BluetoothDevice bluetoothDevice);

    boolean isInit(BluetoothDevice bluetoothDevice);

    void pushMessageInfo(BluetoothDevice bluetoothDevice, MessageInfo messageInfo, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void readSDKMessage(BluetoothDevice bluetoothDevice, OnRcspActionCallback<SDKMessage> onRcspActionCallback);

    void readScreenInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<ScreenInfo> onRcspActionCallback);

    void removeMessageInfo(BluetoothDevice bluetoothDevice, MessageInfo messageInfo, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void removeOnChargingCaseListener(OnChargingCaseListener onChargingCaseListener);

    void setBrightness(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void setCurrentBootAnim(BluetoothDevice bluetoothDevice, int i3, String str, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void setCurrentScreenSaver(BluetoothDevice bluetoothDevice, int i3, String str, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void setCurrentWallPaper(BluetoothDevice bluetoothDevice, int i3, String str, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void setFlashlightState(BluetoothDevice bluetoothDevice, boolean z4, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void syncWeatherInfo(BluetoothDevice bluetoothDevice, Weather weather, OnRcspActionCallback<Boolean> onRcspActionCallback);
}
