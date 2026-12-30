package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener;

/* JADX INFO: loaded from: classes.dex */
public class OnBtDevicePairListenerHelper extends BaseCbManager<OnBtDevicePairListener> implements OnBtDevicePairListener {
    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean addListener(OnBtDevicePairListener onBtDevicePairListener) {
        return super.addListener(onBtDevicePairListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
    public void onAdapterStatus(boolean z4, boolean z6) {
        callbackEvent(new o(z4, z6, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
    public void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new a(bluetoothDevice, i3, 5));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
    public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
        callbackEvent(new c(bluetoothDevice, parcelUuidArr, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
    public void onPairError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        callbackEvent(new p(bluetoothDevice, baseError, 0));
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean removeListener(OnBtDevicePairListener onBtDevicePairListener) {
        return super.removeListener(onBtDevicePairListener);
    }
}
