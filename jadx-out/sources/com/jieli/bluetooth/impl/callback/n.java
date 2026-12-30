package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattDescriptor;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.ITwsEventListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5276d;

    public /* synthetic */ n(BluetoothDevice bluetoothDevice, int i3, Object obj, int i6) {
        this.f5273a = i6;
        this.f5275c = bluetoothDevice;
        this.f5274b = i3;
        this.f5276d = obj;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5273a) {
            case 0:
                ((OnBtBleListener) obj).onDescriptorWrite((BluetoothGatt) this.f5275c, (BluetoothGattDescriptor) this.f5276d, this.f5274b);
                break;
            case 1:
                ((IBluetoothCallback) obj).onBleServiceDiscovery((BluetoothDevice) this.f5275c, this.f5274b, (List) this.f5276d);
                break;
            case 2:
                ((IRcspEventListener) obj).onExpandFunction((BluetoothDevice) this.f5275c, this.f5274b, (byte[]) this.f5276d);
                break;
            default:
                ((ITwsEventListener) obj).onDeviceSettingsInfo((BluetoothDevice) this.f5275c, this.f5274b, (ADVInfoResponse) this.f5276d);
                break;
        }
    }

    public /* synthetic */ n(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
        this.f5273a = 0;
        this.f5275c = bluetoothGatt;
        this.f5276d = bluetoothGattDescriptor;
        this.f5274b = i3;
    }
}
