package com.jieli.bluetooth.impl.rcsp.auracast;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.auracast.state.DeviceStateData;
import com.jieli.bluetooth.bean.auracast.transmitter.TransmitterSettings;
import com.jieli.bluetooth.interfaces.rcsp.auracast.basic.OnAuracastDeviceListener;
import com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.OnAuracastTransmitterCallback;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int[] f5396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5397d;

    public /* synthetic */ a(BluetoothDevice bluetoothDevice, int[] iArr, Object obj, int i3) {
        this.f5394a = i3;
        this.f5395b = bluetoothDevice;
        this.f5396c = iArr;
        this.f5397d = obj;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5394a) {
            case 0:
                ((OnAuracastDeviceListener) obj).onAuracstDeviceStateChange(this.f5395b, this.f5396c, (DeviceStateData) this.f5397d);
                break;
            default:
                ((OnAuracastTransmitterCallback) obj).onTransmitterSettings(this.f5395b, this.f5396c, (TransmitterSettings) this.f5397d);
                break;
        }
    }
}
