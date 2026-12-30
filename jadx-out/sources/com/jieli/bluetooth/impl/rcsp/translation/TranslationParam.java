package com.jieli.bluetooth.impl.rcsp.translation;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.translation.TranslationMode;
import com.jieli.bluetooth.interfaces.rcsp.translation.TranslationCallback;
import com.jieli.bluetooth.utils.BluetoothUtil;

/* JADX INFO: loaded from: classes.dex */
class TranslationParam {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothDevice f5702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TranslationMode f5703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TranslationCallback f5704c;

    public TranslationParam(BluetoothDevice bluetoothDevice, TranslationMode translationMode, TranslationCallback translationCallback) {
        this.f5702a = bluetoothDevice;
        this.f5703b = translationMode;
        this.f5704c = translationCallback;
    }

    public TranslationCallback getCallback() {
        return this.f5704c;
    }

    public BluetoothDevice getDevice() {
        return this.f5702a;
    }

    public TranslationMode getMode() {
        return this.f5703b;
    }

    public boolean isSameDevice(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.deviceEquals(this.f5702a, bluetoothDevice);
    }
}
