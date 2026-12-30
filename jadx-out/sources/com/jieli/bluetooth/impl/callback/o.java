package com.jieli.bluetooth.impl.callback;

import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f5278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5279c;

    public /* synthetic */ o(boolean z4, boolean z6, int i3) {
        this.f5277a = i3;
        this.f5278b = z4;
        this.f5279c = z6;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5277a) {
            case 0:
                ((OnBtDevicePairListener) obj).onAdapterStatus(this.f5278b, this.f5279c);
                break;
            case 1:
                ((OnBtDiscoveryListener) obj).onDiscoveryStatusChange(this.f5278b, this.f5279c);
                break;
            case 2:
                ((IBluetoothCallback) obj).onDiscoveryStatus(this.f5278b, this.f5279c);
                break;
            case 3:
                ((IBluetoothCallback) obj).onAdapterStatus(this.f5278b, this.f5279c);
                break;
            case 4:
                ((IBluetoothEventListener) obj).onDiscoveryStatus(this.f5278b, this.f5279c);
                break;
            default:
                ((IBluetoothEventListener) obj).onAdapterStatus(this.f5278b, this.f5279c);
                break;
        }
    }
}
