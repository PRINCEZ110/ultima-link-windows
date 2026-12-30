package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CommandBase f5293c;

    public /* synthetic */ t(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3) {
        this.f5291a = i3;
        this.f5292b = bluetoothDevice;
        this.f5293c = commandBase;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5291a) {
            case 0:
                ((OnRcspCallback) obj).onRcspCommand(this.f5292b, this.f5293c);
                break;
            case 1:
                ((OnRcspCallback) obj).onRcspCommand(this.f5292b, this.f5293c);
                break;
            case 2:
                ((OnRcspCallback) obj).onRcspDataCmd(this.f5292b, this.f5293c);
                break;
            case 3:
                ((IBluetoothCallback) obj).onDeviceResponse(this.f5292b, this.f5293c);
                break;
            case 4:
                ((IBluetoothCallback) obj).onDeviceCommand(this.f5292b, this.f5293c);
                break;
            case 5:
                ((IBluetoothEventListener) obj).onDeviceCommand(this.f5292b, this.f5293c);
                break;
            default:
                ((IBluetoothEventListener) obj).onDeviceResponse(this.f5292b, this.f5293c);
                break;
        }
    }
}
