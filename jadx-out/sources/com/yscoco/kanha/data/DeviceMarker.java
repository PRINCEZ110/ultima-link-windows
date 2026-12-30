package com.yscoco.kanha.data;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class DeviceMarker {
    private String deviceName;
    private int imageResId;
    private double latitude;
    private double longitude;
    private String mac;

    public String getDeviceName() {
        return this.deviceName;
    }

    public int getImageResId() {
        return this.imageResId;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public String getMac() {
        return this.mac;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setImageResId(int i3) {
        this.imageResId = i3;
    }

    public void setLatitude(double d3) {
        this.latitude = d3;
    }

    public void setLongitude(double d3) {
        this.longitude = d3;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DeviceMarker{deviceName='");
        sb.append(this.deviceName);
        sb.append("', mac='");
        sb.append(this.mac);
        sb.append("', latitude=");
        sb.append(this.latitude);
        sb.append(", longitude=");
        sb.append(this.longitude);
        sb.append(", imageResId=");
        return n.k(sb, this.imageResId, '}');
    }
}
