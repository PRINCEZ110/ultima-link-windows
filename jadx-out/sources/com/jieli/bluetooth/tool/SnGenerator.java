package com.jieli.bluetooth.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.constant.GattError;
import com.jieli.bluetooth.interfaces.bluetooth.CmdSnGenerator;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class SnGenerator implements CmdSnGenerator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, Integer> f5894b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5893a = (new Random().nextInt(255) + 1) % GattError.GATT_CONN_CANCEL;

    public synchronized int autoIncSN(BluetoothDevice bluetoothDevice) {
        int cmdSequence = getCmdSequence(bluetoothDevice);
        int i3 = 0;
        if (bluetoothDevice == null) {
            int i6 = cmdSequence + 1;
            this.f5893a = i6 < 256 ? i6 : 0;
            return cmdSequence;
        }
        int i7 = cmdSequence + 1;
        if (i7 < 256) {
            i3 = i7;
        }
        this.f5894b.put(bluetoothDevice.getAddress(), Integer.valueOf(i3));
        return cmdSequence;
    }

    public void destroy() {
        this.f5894b.clear();
    }

    public int getCmdSequence(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return this.f5893a;
        }
        Integer num = this.f5894b.get(bluetoothDevice.getAddress());
        return num == null ? this.f5893a : num.intValue();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.CmdSnGenerator
    public int getRcspCmdSeq(BluetoothDevice bluetoothDevice) {
        return autoIncSN(bluetoothDevice);
    }

    public void removeCmdSequence(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || this.f5894b.isEmpty()) {
            return;
        }
        this.f5894b.remove(bluetoothDevice.getAddress());
    }
}
