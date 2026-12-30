package com.yscoco.kanha.data;

import com.yscoco.kanha.constant.protocol.DeviceSide;
import com.yscoco.kanha.constant.protocol.UiAction;
import com.yscoco.kanha.constant.protocol.UiFunction;

/* JADX INFO: loaded from: classes.dex */
public class KeySettingsData {
    private final DeviceSide deviceSide;
    private final UiAction uiAction;
    private final UiFunction uiFunction;

    public KeySettingsData(DeviceSide deviceSide, UiAction uiAction, UiFunction uiFunction) {
        this.deviceSide = deviceSide;
        this.uiAction = uiAction;
        this.uiFunction = uiFunction;
    }

    public DeviceSide getDeviceSide() {
        return this.deviceSide;
    }

    public UiAction getUiAction() {
        return this.uiAction;
    }

    public UiFunction getUiFunction() {
        return this.uiFunction;
    }
}
