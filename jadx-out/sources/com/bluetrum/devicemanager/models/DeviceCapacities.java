package com.bluetrum.devicemanager.models;

/* JADX INFO: loaded from: classes.dex */
public class DeviceCapacities {
    public static final int DEVICE_CAPACITY_SUPPORT_ANC = 8;
    public static final int DEVICE_CAPACITY_SUPPORT_MULTIPOINT = 4;
    public static final int DEVICE_CAPACITY_SUPPORT_SOUND_EFFECT_3D = 2;
    public static final int DEVICE_CAPACITY_SUPPORT_TWS = 1;

    public static boolean supportAnc(int i3) {
        return (i3 & 8) != 0;
    }

    public static boolean supportMultipoint(int i3) {
        return (i3 & 4) != 0;
    }

    public static boolean supportSoundEffect3d(int i3) {
        return (i3 & 2) != 0;
    }

    public static boolean supportTws(int i3) {
        return (i3 & 1) != 0;
    }
}
