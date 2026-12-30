package com.yscoco.kanha.data;

import androidx.exifinterface.media.ExifInterface;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DeviceListItem {
    private String deviceName;
    private boolean isConnected;
    private String mac;
    private int productId;
    private int productImageResId;

    public DeviceListItem() {
    }

    public static List<DeviceListItem> getTestData() {
        ArrayList arrayList = new ArrayList();
        DeviceListItem deviceListItem = new DeviceListItem(1, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, R.drawable.image_product_ccd_pro);
        deviceListItem.setMac("11:22:33:44:55:66");
        deviceListItem.setConnected(true);
        arrayList.add(deviceListItem);
        arrayList.add(new DeviceListItem(2, "B", R.drawable.image_product_ccd_pro));
        arrayList.add(new DeviceListItem(3, "C", R.drawable.image_product_ccd_pro));
        return arrayList;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getMac() {
        return this.mac;
    }

    public int getProductId() {
        return this.productId;
    }

    public int getProductImageResId() {
        return this.productImageResId;
    }

    public boolean isConnected() {
        return this.isConnected;
    }

    public void setConnected(boolean z4) {
        this.isConnected = z4;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setProductId(int i3) {
        this.productId = i3;
    }

    public void setProductImageResId(int i3) {
        this.productImageResId = i3;
    }

    public DeviceListItem(int i3, String str, int i6) {
        this.productId = i3;
        this.deviceName = str;
        this.productImageResId = i6;
    }

    public DeviceListItem(DeviceInfo deviceInfo) {
        setMac(deviceInfo.getMac());
        setDeviceName(deviceInfo.getDeviceName());
        setConnected(deviceInfo.isConnected());
        setProductId(deviceInfo.getProductId());
        setProductImageResId(deviceInfo.getImageResId());
    }
}
