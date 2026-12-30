package com.yscoco.kanha.constant.protocol;

/* JADX INFO: loaded from: classes.dex */
public enum DeviceFindState {
    RINGING(1),
    NORMAL(0);

    private static final DeviceFindState[] VALUES = values();
    private final int value;

    DeviceFindState(int i3) {
        this.value = i3;
    }

    public int getValue() {
        return this.value;
    }

    public static DeviceFindState valueOf(int i3) {
        for (DeviceFindState deviceFindState : VALUES) {
            if (deviceFindState.value == i3) {
                return deviceFindState;
            }
        }
        return null;
    }
}
