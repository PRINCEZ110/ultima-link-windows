package com.jieli.bluetooth.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.VoiceData;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ VoiceData f5926c;

    public /* synthetic */ b(BluetoothDevice bluetoothDevice, VoiceData voiceData, int i3) {
        this.f5924a = i3;
        this.f5925b = bluetoothDevice;
        this.f5926c = voiceData;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5924a) {
            case 0:
                ((IBluetoothCallback) obj).onDeviceVoiceData(this.f5925b, this.f5926c);
                break;
            default:
                ((IBluetoothEventListener) obj).onDeviceVoiceData(this.f5925b, this.f5926c);
                break;
        }
    }
}
