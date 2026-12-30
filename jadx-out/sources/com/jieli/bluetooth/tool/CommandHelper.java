package com.jieli.bluetooth.tool;

import a3.n;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class CommandHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile CommandHelper f5781b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, CommandBase> f5782a = new HashMap<>();

    @SuppressLint({"UseSparseArrays"})
    public CommandHelper() {
    }

    public static String getCacheCommandKey(BluetoothDevice bluetoothDevice, int i3, int i6) {
        String str;
        if (bluetoothDevice != null) {
            str = bluetoothDevice.getAddress() + "-";
        } else {
            str = "";
        }
        StringBuilder sbQ = n.q(str);
        sbQ.append(String.valueOf(i3));
        String string = sbQ.toString();
        if (i6 < 0) {
            return string;
        }
        return string + "-" + i6;
    }

    public static CommandHelper getInstance() {
        if (f5781b == null) {
            synchronized (CommandHelper.class) {
                try {
                    if (f5781b == null) {
                        f5781b = new CommandHelper();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5781b;
    }

    public CommandBase getCommand(BluetoothDevice bluetoothDevice, int i3, int i6) {
        return this.f5782a.get(getCacheCommandKey(bluetoothDevice, i3, i6));
    }

    public void putCommandBase(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (commandBase != null) {
            if (commandBase.getType() == 2 || commandBase.getType() == 3) {
                this.f5782a.put(getCacheCommandKey(bluetoothDevice, commandBase.getId(), commandBase.getOpCodeSn()), commandBase);
            }
        }
    }

    public void release() {
        this.f5782a.clear();
        f5781b = null;
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket != null) {
            removeCommandBase(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        }
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, int i3, int i6) {
        this.f5782a.remove(getCacheCommandKey(bluetoothDevice, i3, i6));
    }
}
