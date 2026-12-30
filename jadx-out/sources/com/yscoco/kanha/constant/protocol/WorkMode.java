package com.yscoco.kanha.constant.protocol;

/* JADX INFO: loaded from: classes.dex */
public enum WorkMode {
    NORMAL(1),
    GAME(2);

    private final int value;

    WorkMode(int i3) {
        this.value = i3;
    }

    public int getValue() {
        return this.value;
    }

    public static WorkMode valueOf(int i3) {
        for (WorkMode workMode : values()) {
            if (workMode.value == i3) {
                return workMode;
            }
        }
        return NORMAL;
    }
}
