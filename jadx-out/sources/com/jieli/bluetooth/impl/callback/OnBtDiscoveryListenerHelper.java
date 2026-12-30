package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener;

/* JADX INFO: loaded from: classes.dex */
public class OnBtDiscoveryListenerHelper extends BaseCbManager<OnBtDiscoveryListener> implements OnBtDiscoveryListener {
    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean addListener(OnBtDiscoveryListener onBtDiscoveryListener) {
        return super.addListener(onBtDiscoveryListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener
    public void onDiscoveryDevice(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        callbackEvent(new q(bluetoothDevice, bleScanMessage, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener
    public void onDiscoveryError(BaseError baseError) {
        callbackEvent(new r(baseError, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener
    public void onDiscoveryStatusChange(boolean z4, boolean z6) {
        callbackEvent(new o(z4, z6, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener
    public void onShowProductDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        callbackEvent(new q(bluetoothDevice, bleScanMessage, 1));
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean removeListener(OnBtDiscoveryListener onBtDiscoveryListener) {
        return super.removeListener(onBtDiscoveryListener);
    }
}
