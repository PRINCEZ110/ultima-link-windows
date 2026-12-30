package com.jieli.bluetooth.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.device.eq.EqInfo;
import com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EqInfo f5943c;

    public /* synthetic */ h(BluetoothDevice bluetoothDevice, EqInfo eqInfo, int i3) {
        this.f5941a = i3;
        this.f5942b = bluetoothDevice;
        this.f5943c = eqInfo;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5941a) {
            case 0:
                ((IRcspEventListener) obj).onSoundCardEqChange(this.f5942b, this.f5943c);
                break;
            default:
                ((IRcspEventListener) obj).onEqChange(this.f5942b, this.f5943c);
                break;
        }
    }
}
