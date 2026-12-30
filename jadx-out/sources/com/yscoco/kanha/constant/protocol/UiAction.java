package com.yscoco.kanha.constant.protocol;

/* JADX INFO: loaded from: classes.dex */
public enum UiAction {
    NONE(0),
    CLICK(1),
    DOUBLE_CLICK(2),
    TRIPLE_HIT(4),
    LONG_PRESS(3);

    private static final UiAction[] VALUES = values();
    private final int value;

    UiAction(int i3) {
        this.value = i3;
    }

    public int getValue() {
        return this.value;
    }

    public static UiAction valueOf(int i3) {
        for (UiAction uiAction : VALUES) {
            if (uiAction.value == i3) {
                return uiAction;
            }
        }
        return NONE;
    }
}
