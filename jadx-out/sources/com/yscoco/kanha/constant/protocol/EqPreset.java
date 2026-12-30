package com.yscoco.kanha.constant.protocol;

/* JADX INFO: loaded from: classes.dex */
public enum EqPreset {
    NATURE(0),
    ROCK_ROLL(1),
    POP_MUSIC(2),
    CLASSIC_MUSIC(3),
    JAZZ(4),
    COUNTRY_MUSIC(5),
    Signature_Sound(6),
    Balance_Sound(7),
    CUSTOM1(8),
    CUSTOM2(9);

    private static final EqPreset[] VALUES = values();
    private final int value;

    EqPreset(int i3) {
        this.value = i3;
    }

    public int getValue() {
        return this.value;
    }

    public static EqPreset valueOf(int i3) {
        for (EqPreset eqPreset : VALUES) {
            if (eqPreset.value == i3) {
                return eqPreset;
            }
        }
        return NATURE;
    }
}
