package com.yscoco.kanha.constant.protocol;

/* JADX INFO: loaded from: classes.dex */
public enum UiFunctionBT {
    NONE(0),
    RECALL(1),
    VOICE_ASSISTANT(2),
    PREVIOUS_SONG(3),
    NEXT_SONG(4),
    INCREASE_VOLUME(5),
    DECREASE_VOLUME(6),
    PLAY_OR_PAUSE(7),
    GAME_MODE(8),
    ANC_SETTING(9),
    SPACE_MODE(10);

    private static final UiFunctionBT[] VALUES = values();
    private final int value;

    UiFunctionBT(int i3) {
        this.value = i3;
    }

    public int getValue() {
        return this.value;
    }

    public static UiFunctionBT valueOf(int i3) {
        for (UiFunctionBT uiFunctionBT : VALUES) {
            if (uiFunctionBT.value == i3) {
                return uiFunctionBT;
            }
        }
        return NONE;
    }
}
