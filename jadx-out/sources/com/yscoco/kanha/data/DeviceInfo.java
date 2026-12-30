package com.yscoco.kanha.data;

import com.bluetrum.devicemanager.models.ABDevice;
import com.yscoco.kanha.database.entity.DeviceInfoEntity;

/* JADX INFO: loaded from: classes.dex */
public class DeviceInfo {
    public ABDevice abDevice;
    private String bleMac;
    private int brandId;
    private String deviceName;
    private int iconResId;
    private int imageResId;
    private boolean isConnected;
    private long lastRecordTime;
    private String latitude;
    private String license;
    private String location;
    private String longitude;
    private String mac;
    private int productId;
    private String productName;
    private int side;

    public DeviceInfo() {
    }

    public ABDevice getAbDevice() {
        return this.abDevice;
    }

    public String getBleMac() {
        return this.bleMac;
    }

    public int getBrandId() {
        return this.brandId;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public int getIconResId() {
        return this.iconResId;
    }

    public int getImageResId() {
        return this.imageResId;
    }

    public long getLastRecordTime() {
        return this.lastRecordTime;
    }

    public String getLatitude() {
        return this.latitude;
    }

    public String getLicense() {
        return this.license;
    }

    public String getLocation() {
        return this.location;
    }

    public String getLongitude() {
        return this.longitude;
    }

    public String getMac() {
        return this.mac;
    }

    public int getProductId() {
        return this.productId;
    }

    public String getProductName() {
        return this.productName;
    }

    public int getSide() {
        return this.side;
    }

    public boolean isConnected() {
        return this.isConnected;
    }

    public void setAbDevice(ABDevice aBDevice) {
        this.abDevice = aBDevice;
    }

    public void setBleMac(String str) {
        this.bleMac = str;
    }

    public void setBrandId(int i3) {
        this.brandId = i3;
    }

    public void setConnected(boolean z4) {
        this.isConnected = z4;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setIconResId(int i3) {
        this.iconResId = i3;
    }

    public void setImageResId(int i3) {
        this.imageResId = i3;
    }

    public void setLastRecordTime(long j2) {
        this.lastRecordTime = j2;
    }

    public void setLatitude(String str) {
        this.latitude = str;
    }

    public void setLicense(String str) {
        this.license = str;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setLongitude(String str) {
        this.longitude = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setProductId(int i3) {
        this.productId = i3;
    }

    public void setProductName(String str) {
        this.productName = str;
    }

    public void setSide(int i3) {
        this.side = i3;
    }

    public DeviceInfo(DeviceInfoEntity deviceInfoEntity) {
        setMac(deviceInfoEntity.getMac());
        setBleMac(deviceInfoEntity.getBleMac());
        setProductId(deviceInfoEntity.getProductId());
        setDeviceName(deviceInfoEntity.getDeviceName());
        setLatitude(deviceInfoEntity.getLatitude());
        setLongitude(deviceInfoEntity.getLongitude());
        setLocation(deviceInfoEntity.getLocation());
        setLastRecordTime(deviceInfoEntity.getLastRecordTime());
    }
}
