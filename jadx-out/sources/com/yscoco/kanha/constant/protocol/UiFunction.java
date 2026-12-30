package com.yscoco.kanha.constant.protocol;

/* JADX INFO: loaded from: classes.dex */
public enum UiFunction {
    NONE(0),
    PLAY_OR_PAUSE(5),
    PREVIOUS_SONG(3),
    NEXT_SONG(4),
    INCREASE_VOLUME(9),
    DECREASE_VOLUME(10);

    private static final UiFunction[] VALUES = values();
    private final int value;

    UiFunction(int i3) {
        this.value = i3;
    }

    public int getValue() {
        return this.value;
    }

    public static UiFunction valueOf(int i3) {
        for (UiFunction uiFunction : VALUES) {
            if (uiFunction.value == i3) {
                return uiFunction;
            }
        }
        return NONE;
    }
}
