package com.jieli.bluetooth.bean.ble;

import a3.n;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.utils.BluetoothUtil;

/* JADX INFO: loaded from: classes.dex */
public class BleDevice {
    private BluetoothGatt bluetoothGatt;
    private long connectTime;
    private final BluetoothDevice device;
    private boolean isUsing;
    private final BleConnectParam param;
    private int reconnectCount;
    private int bleMtu = 20;
    private int connection = 0;

    public BleDevice(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        this.device = bluetoothDevice;
        this.param = bleConnectParam;
        bleConnectParam.resetRetryCount();
    }

    public boolean equals(Object obj) {
        if (obj instanceof BleDevice) {
            return this.device.equals(((BleDevice) obj).device);
        }
        return false;
    }

    public int getBleMtu() {
        return this.bleMtu;
    }

    public BluetoothGatt getBluetoothGatt() {
        return this.bluetoothGatt;
    }

    public long getConnectTime() {
        return this.connectTime;
    }

    public int getConnection() {
        return this.connection;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public BleConnectParam getParam() {
        return this.param;
    }

    public int getReconnectCount() {
        return this.reconnectCount;
    }

    public int hashCode() {
        return this.device.hashCode();
    }

    public boolean isConnectGattOverBrEdr() {
        return this.param.getTransport() == 1;
    }

    public boolean isConnected() {
        return this.connection == 1;
    }

    public boolean isOverReconnectLimit() {
        int i3 = this.reconnectCount + 1;
        this.reconnectCount = i3;
        return i3 >= BluetoothConstant.RETRY_TIMES;
    }

    public boolean isUsing() {
        return this.isUsing;
    }

    @SuppressLint({"Range"})
    public BleDevice setBleMtu(int i3) {
        if (i3 >= 128) {
            i3 -= 6;
        }
        this.bleMtu = i3;
        return this;
    }

    public BleDevice setBluetoothGatt(BluetoothGatt bluetoothGatt) {
        this.bluetoothGatt = bluetoothGatt;
        return this;
    }

    public BleDevice setConnectTime(long j2) {
        this.connectTime = j2;
        return this;
    }

    public BleDevice setConnection(int i3) {
        this.connection = i3;
        if (i3 != 1) {
            setUsing(false);
            return this;
        }
        this.reconnectCount = 0;
        this.param.resetRetryCount();
        return this;
    }

    public BleDevice setReconnectCount(int i3) {
        this.reconnectCount = i3;
        return this;
    }

    public BleDevice setUsing(boolean z4) {
        this.isUsing = z4;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BleDevice{device=");
        sb.append(this.device);
        sb.append(", \nparam=");
        sb.append(this.param);
        sb.append(", \nbluetoothGatt=");
        sb.append(this.bluetoothGatt);
        sb.append(", bleMtu=");
        sb.append(this.bleMtu);
        sb.append(", connection=");
        sb.append(BluetoothUtil.printBtConnection(this.connection));
        sb.append(", isUsing=");
        return n.n(sb, this.isUsing, '}');
    }
}
