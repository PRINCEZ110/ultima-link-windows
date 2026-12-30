package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UUID f5256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UUID f5257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f5258e;

    public /* synthetic */ j(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z4, int i3) {
        this.f5254a = i3;
        this.f5255b = bluetoothDevice;
        this.f5256c = uuid;
        this.f5257d = uuid2;
        this.f5258e = z4;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5254a) {
            case 0:
                ((OnBtBleListener) obj).onBleNotificationStatus(this.f5255b, this.f5256c, this.f5257d, this.f5258e);
                break;
            default:
                ((IBluetoothCallback) obj).onBleNotificationStatus(this.f5255b, this.f5256c, this.f5257d, this.f5258e);
                break;
        }
    }
}
