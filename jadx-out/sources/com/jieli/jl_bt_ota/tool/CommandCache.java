package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.settings.v0.DeviceState;
import com.jieli.jl_bt_ota.model.base.BasePacket;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.util.CommonUtil;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class CommandCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, CommandBase> f6202a = new HashMap<>();

    public static String getCacheCommandKey(BluetoothDevice bluetoothDevice, int i3, int i6) {
        return getCacheCommandKey(bluetoothDevice == null ? DeviceState.INVALID_ADDRESS : bluetoothDevice.getAddress(), i3, i6);
    }

    public CommandBase getCommand(BluetoothDevice bluetoothDevice, int i3, int i6) {
        return this.f6202a.get(getCacheCommandKey(bluetoothDevice, i3, i6));
    }

    public void putCommandBase(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (commandBase != null) {
            if (commandBase.getType() == 2 || commandBase.getType() == 3) {
                this.f6202a.put(getCacheCommandKey(bluetoothDevice, commandBase.getId(), commandBase.getOpCodeSn()), commandBase);
            }
        }
    }

    public void release() {
        this.f6202a.clear();
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket != null) {
            removeCommandBase(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        }
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, int i3, int i6) {
        this.f6202a.remove(getCacheCommandKey(bluetoothDevice, i3, i6));
    }

    public static String getCacheCommandKey(String str, int i3, int i6) {
        return CommonUtil.formatString("%s-%s-%s", str, Integer.valueOf(i3), Integer.valueOf(i6));
    }
}
