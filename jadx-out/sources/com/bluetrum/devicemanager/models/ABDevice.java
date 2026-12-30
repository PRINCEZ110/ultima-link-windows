package com.bluetrum.devicemanager.models;

import android.bluetooth.BluetoothDevice;
import com.bluetrum.devicemanager.DeviceCommManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class ABDevice implements DeviceCommManager.DeviceCommDelegate {
    protected int featureVersion;
    private int rssi;

    public interface ConnectionStateCallback {
        void onConnected(BluetoothDevice bluetoothDevice);

        void onDisconnected();

        void onReceiveAuthResult(ABDevice aBDevice, boolean z4);
    }

    public interface DataDelegate {
        void onReceiveData(byte[] bArr);

        void onWriteData(byte[] bArr);
    }

    public ABDevice(int i3) {
        this.featureVersion = i3;
    }

    public abstract void connect();

    public abstract void createBond();

    public boolean equals(Object obj) {
        return obj instanceof ABDevice ? getBleAddress().equals(((ABDevice) obj).getBleAddress()) : super.equals(obj);
    }

    public String getAddress() {
        return getBleAddress();
    }

    public abstract String getBleAddress();

    public abstract BluetoothDevice getBleDevice();

    public abstract String getBleName();

    public BluetoothDevice getDevice() {
        return getBleDevice();
    }

    public int getFeatureVersion() {
        return this.featureVersion;
    }

    public String getName() {
        return getBleName();
    }

    public abstract int getProductId();

    public int getRssi() {
        return this.rssi;
    }

    public boolean matches(String str) {
        return getBleAddress().equals(str);
    }

    public abstract void release();

    public abstract boolean send(byte[] bArr);

    public abstract void setConnectionStateCallback(ConnectionStateCallback connectionStateCallback);

    public abstract void setDataDelegate(DataDelegate dataDelegate);

    public void setRssi(int i3) {
        this.rssi = i3;
    }

    public abstract void startAuth();

    public abstract void updateDeviceStatus(DeviceBeacon deviceBeacon);

    public boolean matches(BluetoothDevice bluetoothDevice) {
        return getBleAddress().equals(bluetoothDevice.getAddress());
    }

    public ABDevice(DeviceBeacon deviceBeacon) {
        this.featureVersion = deviceBeacon.getBeaconVersion();
    }
}
