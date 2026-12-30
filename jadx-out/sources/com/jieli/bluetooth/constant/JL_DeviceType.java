package com.jieli.bluetooth.constant;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class JL_DeviceType {
    public static final int JL_DEVICE_TYPE_CHARGING_BIN = 1;
    public static final int JL_DEVICE_TYPE_DONGLE = 6;
    public static final int JL_DEVICE_TYPE_SOUNDBOX = 0;
    public static final int JL_DEVICE_TYPE_SOUND_CARD = 4;
    public static final int JL_DEVICE_TYPE_TWS_HEADSET_V1 = 2;
    public static final int JL_DEVICE_TYPE_TWS_HEADSET_V2 = 3;
    public static final int JL_DEVICE_TYPE_WATCH = 5;

    public static String printDeviceType(int i3) {
        switch (i3) {
            case 0:
                return "SOUND_BOX(0)";
            case 1:
                return "CHANGING_BIN(1)";
            case 2:
                return "TWS_HEADSET(2)";
            case 3:
                return "HEADSET(3)";
            case 4:
                return "SOUND_CARD(4)";
            case 5:
                return "WATCH(5)";
            case 6:
                return "DONGLE(6)";
            default:
                return n.f(i3, "UNKNOWN_DEVICE_TYPE(", ")");
        }
    }
}
