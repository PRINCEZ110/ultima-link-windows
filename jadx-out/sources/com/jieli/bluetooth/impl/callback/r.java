package com.jieli.bluetooth.impl.callback;

import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseError f5287b;

    public /* synthetic */ r(BaseError baseError, int i3) {
        this.f5286a = i3;
        this.f5287b = baseError;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5286a) {
            case 0:
                ((OnBtDiscoveryListener) obj).onDiscoveryError(this.f5287b);
                break;
            case 1:
                ((IBluetoothCallback) obj).onError(this.f5287b);
                break;
            default:
                ((IBluetoothEventListener) obj).onError(this.f5287b);
                break;
        }
    }
}
