package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtSppListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.ITwsEventListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5226c;

    public /* synthetic */ a(BluetoothDevice bluetoothDevice, int i3, int i6) {
        this.f5224a = i6;
        this.f5225b = bluetoothDevice;
        this.f5226c = i3;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5224a) {
            case 0:
                ((OnBrEdrListener) obj).onHfpStatus(this.f5225b, this.f5226c);
                break;
            case 1:
                ((OnBrEdrListener) obj).onBrEdrConnection(this.f5225b, this.f5226c);
                break;
            case 2:
                ((OnBrEdrListener) obj).onA2dpStatus(this.f5225b, this.f5226c);
                break;
            case 3:
                ((OnBtBleListener) obj).onBleBond(this.f5225b, this.f5226c);
                break;
            case 4:
                ((OnBtBleListener) obj).onBleConnection(this.f5225b, this.f5226c);
                break;
            case 5:
                ((OnBtDevicePairListener) obj).onBtDeviceBond(this.f5225b, this.f5226c);
                break;
            case 6:
                ((OnBtSppListener) obj).onSppConnection(this.f5225b, this.f5226c);
                break;
            case 7:
                ((OnRcspCallback) obj).onRcspInit(this.f5225b, this.f5226c);
                break;
            case 8:
                ((OnRcspCallback) obj).onConnectStateChange(this.f5225b, this.f5226c);
                break;
            case 9:
                ((IBluetoothCallback) obj).onBondStatus(this.f5225b, this.f5226c);
                break;
            case 10:
                ((IBluetoothCallback) obj).onBtDeviceConnectStatus(this.f5225b, this.f5226c);
                break;
            case 11:
                ((IBluetoothCallback) obj).onConnection(this.f5225b, this.f5226c);
                break;
            case 12:
                ((IBluetoothCallback) obj).onA2dpStatus(this.f5225b, this.f5226c);
                break;
            case 13:
                ((IBluetoothCallback) obj).onBleConnection(this.f5225b, this.f5226c);
                break;
            case 14:
                ((IBluetoothCallback) obj).onSppStatus(this.f5225b, this.f5226c);
                break;
            case 15:
                ((IBluetoothCallback) obj).onHfpStatus(this.f5225b, this.f5226c);
                break;
            case 16:
                ((IBluetoothCallback) obj).onBrEdrConnection(this.f5225b, this.f5226c);
                break;
            case 17:
                ((IBluetoothEventListener) obj).onSppStatus(this.f5225b, this.f5226c);
                break;
            case 18:
                ((IBluetoothEventListener) obj).onConnection(this.f5225b, this.f5226c);
                break;
            case 19:
                ((IBluetoothEventListener) obj).onA2dpStatus(this.f5225b, this.f5226c);
                break;
            case 20:
                ((IBluetoothEventListener) obj).onBondStatus(this.f5225b, this.f5226c);
                break;
            case 21:
                ((IBluetoothEventListener) obj).onHfpStatus(this.f5225b, this.f5226c);
                break;
            case 22:
                ((IRcspEventListener) obj).onDeviceModeChange(this.f5225b, this.f5226c);
                break;
            case 23:
                ((IRcspEventListener) obj).onPeripheralsModeChange(this.f5225b, this.f5226c);
                break;
            case 24:
                ((IRcspEventListener) obj).onPhoneCallStatusChange(this.f5225b, this.f5226c);
                break;
            default:
                ((ITwsEventListener) obj).onDeviceRequestOp(this.f5225b, this.f5226c);
                break;
        }
    }
}
