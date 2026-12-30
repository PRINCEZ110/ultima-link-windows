package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.interfaces.IBluetoothCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f6275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6276c;

    public /* synthetic */ b(BluetoothDevice bluetoothDevice, int i3, int i6) {
        this.f6274a = i6;
        this.f6275b = bluetoothDevice;
        this.f6276c = i3;
    }

    @Override // com.jieli.jl_bt_ota.tool.ICallbackHandler
    public final void onHandle(Object obj) {
        switch (this.f6274a) {
            case 0:
                ((IBluetoothCallback) obj).onA2dpStatus(this.f6275b, this.f6276c);
                break;
            case 1:
                ((IBluetoothCallback) obj).onConnection(this.f6275b, this.f6276c);
                break;
            case 2:
                ((IBluetoothCallback) obj).onBtDeviceConnection(this.f6275b, this.f6276c);
                break;
            default:
                ((IBluetoothCallback) obj).onHfpStatus(this.f6275b, this.f6276c);
                break;
        }
    }
}
