package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.bu;

/* JADX INFO: loaded from: classes.dex */
public enum Gender implements bu {
    MALE(0),
    FEMALE(1),
    UNKNOWN(2);

    private final int value;

    Gender(int i3) {
        this.value = i3;
    }

    public static Gender findByValue(int i3) {
        if (i3 == 0) {
            return MALE;
        }
        if (i3 == 1) {
            return FEMALE;
        }
        if (i3 != 2) {
            return null;
        }
        return UNKNOWN;
    }

    @Override // com.umeng.analytics.pro.bu
    public int getValue() {
        return this.value;
    }
}
