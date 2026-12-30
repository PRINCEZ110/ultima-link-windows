package com.yscoco.kanha.constant.protocol;

/* JADX INFO: loaded from: classes.dex */
public enum UiActionBT {
    NONE(0),
    LEFT_CLICK(1),
    RIGHT_CLICK(2),
    LEFT_DOUBLE_CLICK(3),
    RIGHT_DOUBLE_CLICK(4),
    LEFT_TRIPLE_HIT(5),
    RIGHT_TRIPLE_HIT(6),
    LEFT_LONG_PRESS(7),
    RIGHT_LONG_PRESS(8),
    LEFT_FOUR_HIT(9),
    RIGHT_FOUR_HIT(10),
    CASE_CLICK(1),
    CASE_DOUBLE_CLICK(2),
    CASE_TRIPLE_HIT(3),
    CASE_LONG_PRESS(4);

    private static final UiActionBT[] VALUES = values();
    private final int value;

    UiActionBT(int i3) {
        this.value = i3;
    }

    public int getValue() {
        return this.value;
    }

    public static UiActionBT valueOf(int i3) {
        for (UiActionBT uiActionBT : VALUES) {
            if (uiActionBT.value == i3) {
                return uiActionBT;
            }
        }
        return NONE;
    }
}
