package com.yscoco.kanha.constant.protocol;

/* JADX INFO: loaded from: classes.dex */
public enum DeviceSide {
    LEFT(1),
    RIGHT(2),
    CASE(3),
    ALL(0);

    private static final DeviceSide[] VALUES = values();
    private final int value;

    DeviceSide(int i3) {
        this.value = i3;
    }

    public int getValue() {
        return this.value;
    }

    public static DeviceSide valueOf(int i3) {
        for (DeviceSide deviceSide : VALUES) {
            if (deviceSide.value == i3) {
                return deviceSide;
            }
        }
        return ALL;
    }
}
