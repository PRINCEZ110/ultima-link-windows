package com.jieli.bluetooth.impl.rcsp.auracast;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;
import com.jieli.bluetooth.bean.auracast.AuracastRecord;
import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.AuracastReceiverCallback;
import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastReceiverCallback;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
class AuracastReceiverCallbackManager extends CbBasicHelper<AuracastReceiverCallback> implements OnAuracastReceiverCallback {
    public AuracastReceiverCallbackManager(Handler handler) {
        super(handler);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastReceiverCallback
    public void onBroadcastFound(final AuracastBroadcast auracastBroadcast) {
        postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.f
            @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
            public final void onCallback(Object obj) {
                ((AuracastReceiverCallback) obj).onBroadcastFound(auracastBroadcast);
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastReceiverCallback
    public void onBroadcastState(final BluetoothDevice bluetoothDevice, final AuracastBroadcast auracastBroadcast) {
        postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.c
            @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
            public final void onCallback(Object obj) {
                ((AuracastReceiverCallback) obj).onBroadcastState(bluetoothDevice, auracastBroadcast);
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastRecordListener
    public void onRecordChange(int i3, AuracastRecord auracastRecord) {
        postCbEvent(new e(i3, auracastRecord, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastReceiverCallback
    public void onSearchStarted(int i3) {
        postCbEvent(new d(i3, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastReceiverCallback
    public void onSearchStopped(int i3) {
        postCbEvent(new d(i3, 0));
    }
}
