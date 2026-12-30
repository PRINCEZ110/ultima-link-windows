package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.interfaces.IBluetoothCallback;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.model.base.CommandBase;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f6272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6273c;

    public /* synthetic */ a(BluetoothDevice bluetoothDevice, Object obj, int i3) {
        this.f6271a = i3;
        this.f6272b = bluetoothDevice;
        this.f6273c = obj;
    }

    @Override // com.jieli.jl_bt_ota.tool.ICallbackHandler
    public final void onHandle(Object obj) {
        switch (this.f6271a) {
            case 0:
                ((IBluetoothCallback) obj).onDiscovery(this.f6272b, (BleScanMessage) this.f6273c);
                break;
            default:
                ((IBluetoothCallback) obj).onReceiveCommand(this.f6272b, (CommandBase) this.f6273c);
                break;
        }
    }
}
