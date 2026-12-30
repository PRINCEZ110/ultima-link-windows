package com.jieli.bluetooth.impl.rcsp.translation;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.translation.AudioData;
import com.jieli.bluetooth.bean.translation.TranslationMode;
import com.jieli.bluetooth.interfaces.rcsp.translation.TranslationCallback;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5724c;

    public /* synthetic */ f(BluetoothDevice bluetoothDevice, Object obj, int i3) {
        this.f5722a = i3;
        this.f5723b = bluetoothDevice;
        this.f5724c = obj;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5722a) {
            case 0:
                ((TranslationCallback) obj).onReceiveAudioData(this.f5723b, (AudioData) this.f5724c);
                break;
            default:
                ((TranslationCallback) obj).onModeChange(this.f5723b, (TranslationMode) this.f5724c);
                break;
        }
    }
}
