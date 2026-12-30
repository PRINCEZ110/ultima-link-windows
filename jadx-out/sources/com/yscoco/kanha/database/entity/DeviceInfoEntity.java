package com.yscoco.kanha.database.entity;

import com.yscoco.kanha.data.DeviceInfo;

/* JADX INFO: loaded from: classes.dex */
public class DeviceInfoEntity {
    private String bleMac;
    private String deviceName;
    private long lastRecordTime;
    private String latitude;
    private String location;
    private String longitude;
    private String mac;
    private int productId;

    public DeviceInfoEntity() {
    }

    public String getBleMac() {
        return this.bleMac;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public long getLastRecordTime() {
        return this.lastRecordTime;
    }

    public String getLatitude() {
        return this.latitude;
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

    public void setBleMac(String str) {
        this.bleMac = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setLastRecordTime(long j2) {
        this.lastRecordTime = j2;
    }

    public void setLatitude(String str) {
        this.latitude = str;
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

    public DeviceInfoEntity(DeviceInfo deviceInfo) {
        setMac(deviceInfo.getMac());
        setBleMac(deviceInfo.getBleMac());
        setProductId(deviceInfo.getProductId());
        setDeviceName(deviceInfo.getDeviceName());
        setLocation(deviceInfo.getLocation());
        setLongitude(deviceInfo.getLongitude());
        setLatitude(deviceInfo.getLatitude());
        setLastRecordTime(deviceInfo.getLastRecordTime());
    }
}
