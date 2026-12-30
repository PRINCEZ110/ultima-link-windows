package com.yscoco.kanha.constant;

/* JADX INFO: loaded from: classes.dex */
public enum DevicePopState {
    OFF(0),
    ON(1),
    ONE_HOUR_OFF(2),
    ONE_DAY_OFF(3);

    private final int value;

    DevicePopState(int i3) {
        this.value = i3;
    }

    public int getValue() {
        return this.value;
    }

    public static DevicePopState valueOf(int i3) {
        for (DevicePopState devicePopState : values()) {
            if (devicePopState.value == i3) {
                return devicePopState;
            }
        }
        return ON;
    }
}
