package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.constant.GattError;
import com.jieli.jl_bt_ota.interfaces.rcsp.ICmdSnGenerator;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class SnGenerator implements ICmdSnGenerator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Integer> f6270b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6269a = (new Random().nextInt(255) + 1) % GattError.GATT_CONN_CANCEL;

    public synchronized int autoIncSN(BluetoothDevice bluetoothDevice) {
        int cmdSequence = getCmdSequence(bluetoothDevice);
        int i3 = 0;
        if (bluetoothDevice == null) {
            int i6 = cmdSequence + 1;
            this.f6269a = i6 < 256 ? i6 : 0;
            return cmdSequence;
        }
        int i7 = cmdSequence + 1;
        if (i7 < 256) {
            i3 = i7;
        }
        this.f6270b.put(bluetoothDevice.getAddress(), Integer.valueOf(i3));
        return cmdSequence;
    }

    public void destroy() {
        this.f6270b.clear();
    }

    public int getCmdSequence(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return this.f6269a;
        }
        Integer num = this.f6270b.get(bluetoothDevice.getAddress());
        return num == null ? this.f6269a : num.intValue();
    }

    @Override // com.jieli.jl_bt_ota.interfaces.rcsp.ICmdSnGenerator
    public int getRcspCmdSeq(BluetoothDevice bluetoothDevice) {
        return autoIncSN(bluetoothDevice);
    }

    public void removeCmdSequence(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || this.f6270b.isEmpty()) {
            return;
        }
        this.f6270b.remove(bluetoothDevice.getAddress());
    }
}
