package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.os.ParcelUuid;
import com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener;

/* JADX INFO: loaded from: classes.dex */
public class OnBrEdrListenerHelper extends BaseCbManager<OnBrEdrListener> implements OnBrEdrListener {
    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean addListener(OnBrEdrListener onBrEdrListener) {
        return super.addListener(onBrEdrListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener
    public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new a(bluetoothDevice, i3, 2));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener
    public void onBrEdrConnection(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new a(bluetoothDevice, i3, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener
    public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
        callbackEvent(new c(bluetoothDevice, parcelUuidArr, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener
    public void onEdrService(final boolean z4, final int i3, final BluetoothProfile bluetoothProfile) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth.impl.callback.b
            @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
            public final void onCallback(Object obj) {
                ((OnBrEdrListener) obj).onEdrService(z4, i3, bluetoothProfile);
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener
    public void onHfpStatus(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new a(bluetoothDevice, i3, 0));
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean removeListener(OnBrEdrListener onBrEdrListener) {
        return super.removeListener(onBrEdrListener);
    }
}
