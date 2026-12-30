package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtSppListener;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class OnBtSppListenerHelper extends BaseCbManager<OnBtSppListener> implements OnBtSppListener {
    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean addListener(OnBtSppListener onBtSppListener) {
        return super.addListener(onBtSppListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtSppListener
    public void onSppConnection(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new a(bluetoothDevice, i3, 6));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtSppListener
    public void onSppDataNotify(final BluetoothDevice bluetoothDevice, final UUID uuid, final byte[] bArr) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth.impl.callback.s
            @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
            public final void onCallback(Object obj) {
                ((OnBtSppListener) obj).onSppDataNotify(bluetoothDevice, uuid, bArr);
            }
        }, false);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtSppListener
    public void onSwitchSppDevice(BluetoothDevice bluetoothDevice) {
        callbackEvent(new d(bluetoothDevice, 1));
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean removeListener(OnBtSppListener onBtSppListener) {
        return super.removeListener(onBtSppListener);
    }
}
