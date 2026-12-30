package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements BaseCbManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothGatt f5239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BluetoothGattCharacteristic f5240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5241d;

    public /* synthetic */ f(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3, int i6) {
        this.f5238a = i6;
        this.f5239b = bluetoothGatt;
        this.f5240c = bluetoothGattCharacteristic;
        this.f5241d = i3;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5238a) {
            case 0:
                ((OnBtBleListener) obj).onCharacteristicWrite(this.f5239b, this.f5240c, this.f5241d);
                break;
            default:
                ((OnBtBleListener) obj).onCharacteristicRead(this.f5239b, this.f5240c, this.f5241d);
                break;
        }
    }
}
