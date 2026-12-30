package com.jieli.bluetooth.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.ITwsEventListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5940c;

    public /* synthetic */ g(BluetoothDevice bluetoothDevice, int i3, boolean z4) {
        this.f5938a = i3;
        this.f5939b = bluetoothDevice;
        this.f5940c = z4;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5938a) {
            case 0:
                ((IRcspEventListener) obj).onAuxStatusChange(this.f5939b, this.f5940c);
                break;
            default:
                ((ITwsEventListener) obj).onTwsStatusChange(this.f5939b, this.f5940c);
                break;
        }
    }
}
