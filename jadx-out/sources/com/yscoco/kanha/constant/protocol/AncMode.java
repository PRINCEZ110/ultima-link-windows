package com.yscoco.kanha.constant.protocol;

/* JADX INFO: loaded from: classes.dex */
public enum AncMode {
    OFF(0),
    ANC(1),
    PASS(2);

    private final int value;

    AncMode(int i3) {
        this.value = i3;
    }

    public int getValue() {
        return this.value;
    }

    public static AncMode valueOf(int i3) {
        for (AncMode ancMode : values()) {
            if (ancMode.value == i3) {
                return ancMode;
            }
        }
        return OFF;
    }
}
