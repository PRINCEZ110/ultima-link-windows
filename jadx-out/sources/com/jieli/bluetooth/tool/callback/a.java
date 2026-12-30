package com.jieli.bluetooth.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f5923c;

    public /* synthetic */ a(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        this.f5921a = i3;
        this.f5922b = bluetoothDevice;
        this.f5923c = bArr;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5921a) {
            case 0:
                ((IBluetoothCallback) obj).onSppDataNotification(this.f5922b, this.f5923c);
                break;
            case 1:
                ((IBluetoothCallback) obj).onDeviceData(this.f5922b, this.f5923c);
                break;
            case 2:
                ((IBluetoothCallback) obj).onDeviceVoiceData(this.f5922b, this.f5923c);
                break;
            case 3:
                ((IBluetoothEventListener) obj).onDeviceVoiceData(this.f5922b, this.f5923c);
                break;
            default:
                ((IBluetoothEventListener) obj).onDeviceData(this.f5922b, this.f5923c);
                break;
        }
    }
}
