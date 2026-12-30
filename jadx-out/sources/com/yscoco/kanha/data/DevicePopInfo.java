package com.yscoco.kanha.data;

import com.yscoco.kanha.constant.Product;

/* JADX INFO: loaded from: classes.dex */
public class DevicePopInfo {
    private BatteryInfo batteryInfo;
    private DeviceInfo deviceInfo;
    private Product product;

    public DevicePopInfo() {
    }

    public BatteryInfo getBatteryInfo() {
        return this.batteryInfo;
    }

    public DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public Product getProduct() {
        return this.product;
    }

    public void setBatteryInfo(BatteryInfo batteryInfo) {
        this.batteryInfo = batteryInfo;
    }

    public void setDeviceInfo(DeviceInfo deviceInfo) {
        this.deviceInfo = deviceInfo;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public DevicePopInfo(Product product, DeviceInfo deviceInfo) {
        this.product = product;
        this.deviceInfo = deviceInfo;
    }
}
