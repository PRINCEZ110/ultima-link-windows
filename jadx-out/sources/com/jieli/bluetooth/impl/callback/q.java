package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BleScanMessage f5285c;

    public /* synthetic */ q(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage, int i3) {
        this.f5283a = i3;
        this.f5284b = bluetoothDevice;
        this.f5285c = bleScanMessage;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5283a) {
            case 0:
                ((OnBtDiscoveryListener) obj).onDiscoveryDevice(this.f5284b, this.f5285c);
                break;
            case 1:
                ((OnBtDiscoveryListener) obj).onShowProductDialog(this.f5284b, this.f5285c);
                break;
            case 2:
                ((IBluetoothCallback) obj).onDiscovery(this.f5284b, this.f5285c);
                break;
            case 3:
                ((IBluetoothCallback) obj).onShowDialog(this.f5284b, this.f5285c);
                break;
            case 4:
                ((IBluetoothEventListener) obj).onShowDialog(this.f5284b, this.f5285c);
                break;
            default:
                ((IBluetoothEventListener) obj).onDiscovery(this.f5284b, this.f5285c);
                break;
        }
    }
}
