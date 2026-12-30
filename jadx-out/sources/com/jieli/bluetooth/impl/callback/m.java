package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5272d;

    public /* synthetic */ m(BluetoothDevice bluetoothDevice, int i3, int i6, int i7) {
        this.f5269a = i7;
        this.f5270b = bluetoothDevice;
        this.f5271c = i3;
        this.f5272d = i6;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5269a) {
            case 0:
                ((OnBtBleListener) obj).onBleMtuChanged(this.f5270b, this.f5271c, this.f5272d);
                break;
            case 1:
                ((IBluetoothCallback) obj).onBleDataBlockChanged(this.f5270b, this.f5271c, this.f5272d);
                break;
            default:
                ((IRcspEventListener) obj).onHighAndBassChange(this.f5270b, this.f5271c, this.f5272d);
                break;
        }
    }
}
