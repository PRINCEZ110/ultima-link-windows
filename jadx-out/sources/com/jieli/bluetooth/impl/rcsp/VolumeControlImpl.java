package com.jieli.bluetooth.impl.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.interfaces.rcsp.IVolumeOp;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.CommonResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.utils.CommandBuilder;

/* JADX INFO: loaded from: classes.dex */
class VolumeControlImpl extends BasicOpImpl implements IVolumeOp {
    public VolumeControlImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
    }

    public void adjustVolume(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetVolumeCmd(i3), new CustomRcspActionCallback("adjustVolume", onRcspActionCallback, new CommonResponseParser<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.VolumeControlImpl.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public Boolean obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                DeviceInfo deviceInfo = VolumeControlImpl.this.getDeviceInfo(bluetoothDevice2);
                if (deviceInfo != null && deviceInfo.getSdkType() <= 1) {
                    VolumeControlImpl.this.getCurrentVolume(bluetoothDevice2, null);
                }
                return Boolean.TRUE;
            }
        }));
    }

    public void getCurrentVolume(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetVolumeCmd(), new BooleanRcspActionCallback("getCurrentVolume", onRcspActionCallback));
    }

    public void getHighAndBassValue(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetHighAndBassCmd(), new BooleanRcspActionCallback("getHighAndBassValue", onRcspActionCallback));
    }

    public int getMaxVolume(BluetoothDevice bluetoothDevice) {
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            return 0;
        }
        return deviceInfo.getMaxVol();
    }

    public void setHighAndBassValue(BluetoothDevice bluetoothDevice, int i3, int i6, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetHighAndBassCmd(i3, i6), new BooleanRcspActionCallback("setHighAndBassValue", onRcspActionCallback));
    }
}
