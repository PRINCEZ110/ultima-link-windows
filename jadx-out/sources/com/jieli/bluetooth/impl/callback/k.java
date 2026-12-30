package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothGatt;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothGatt f5260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5263e;
    public final /* synthetic */ int f;

    public /* synthetic */ k(BluetoothGatt bluetoothGatt, int i3, int i6, int i7, int i8, int i9) {
        this.f5259a = i9;
        this.f5260b = bluetoothGatt;
        this.f5261c = i3;
        this.f5262d = i6;
        this.f5263e = i7;
        this.f = i8;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5259a) {
            case 0:
                ((OnBtBleListener) obj).onConnectionUpdatedCallback(this.f5260b, this.f5261c, this.f5262d, this.f5263e, this.f);
                break;
            default:
                ((IBluetoothCallback) obj).onConnectionUpdated(this.f5260b, this.f5261c, this.f5262d, this.f5263e, this.f);
                break;
        }
    }
}
