package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ParcelUuid[] f5232c;

    public /* synthetic */ c(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr, int i3) {
        this.f5230a = i3;
        this.f5231b = bluetoothDevice;
        this.f5232c = parcelUuidArr;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5230a) {
            case 0:
                ((OnBrEdrListener) obj).onDeviceUuids(this.f5231b, this.f5232c);
                break;
            case 1:
                ((OnBtDevicePairListener) obj).onDeviceUuids(this.f5231b, this.f5232c);
                break;
            default:
                ((IBluetoothCallback) obj).onDeviceUuidsDiscovery(this.f5231b, this.f5232c);
                break;
        }
    }
}
