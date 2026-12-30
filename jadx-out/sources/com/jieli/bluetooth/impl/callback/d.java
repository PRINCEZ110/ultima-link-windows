package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtSppListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5234b;

    public /* synthetic */ d(BluetoothDevice bluetoothDevice, int i3) {
        this.f5233a = i3;
        this.f5234b = bluetoothDevice;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5233a) {
            case 0:
                ((OnBtBleListener) obj).onSwitchBleDevice(this.f5234b);
                break;
            case 1:
                ((OnBtSppListener) obj).onSwitchSppDevice(this.f5234b);
                break;
            case 2:
                ((OnRcspCallback) obj).onSwitchConnectedDevice(this.f5234b);
                break;
            case 3:
                ((IBluetoothCallback) obj).onDeviceVadEnd(this.f5234b);
                break;
            case 4:
                ((IBluetoothCallback) obj).onDiscovery(this.f5234b);
                break;
            case 5:
                ((IBluetoothCallback) obj).onSwitchConnectedDevice(this.f5234b);
                break;
            case 6:
                ((IBluetoothEventListener) obj).onDeviceVadEnd(this.f5234b);
                break;
            case 7:
                ((IBluetoothEventListener) obj).onSwitchConnectedDevice(this.f5234b);
                break;
            default:
                ((IBluetoothEventListener) obj).onDiscovery(this.f5234b);
                break;
        }
    }
}
