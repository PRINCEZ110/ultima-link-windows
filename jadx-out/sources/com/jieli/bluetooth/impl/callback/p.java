package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseError f5282c;

    public /* synthetic */ p(BluetoothDevice bluetoothDevice, BaseError baseError, int i3) {
        this.f5280a = i3;
        this.f5281b = bluetoothDevice;
        this.f5282c = baseError;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5280a) {
            case 0:
                ((OnBtDevicePairListener) obj).onPairError(this.f5281b, this.f5282c);
                break;
            default:
                ((OnRcspCallback) obj).onRcspError(this.f5281b, this.f5282c);
                break;
        }
    }
}
