package com.yscoco.kanha.data;

import com.yscoco.kanha.constant.protocol.DeviceSide;

/* JADX INFO: loaded from: classes.dex */
public class KeySettingItem {
    private DeviceSide deviceSide;
    private UiInfo uiInfo;
    private UiInfoBT uiInfoBT;

    public DeviceSide getDeviceSide() {
        return this.deviceSide;
    }

    public UiInfo getUiInfo() {
        return this.uiInfo;
    }

    public UiInfoBT getUiInfoBT() {
        return this.uiInfoBT;
    }

    public void setDeviceSide(DeviceSide deviceSide) {
        this.deviceSide = deviceSide;
    }

    public void setUiInfo(UiInfo uiInfo) {
        this.uiInfo = uiInfo;
    }

    public void setUiInfoBT(UiInfoBT uiInfoBT) {
        this.uiInfoBT = uiInfoBT;
    }
}
