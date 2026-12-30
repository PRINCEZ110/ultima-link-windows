package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UUID f5266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UUID f5267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f5268e;

    public /* synthetic */ l(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i3) {
        this.f5264a = i3;
        this.f5265b = bluetoothDevice;
        this.f5266c = uuid;
        this.f5267d = uuid2;
        this.f5268e = bArr;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5264a) {
            case 0:
                ((OnBtBleListener) obj).onBleDataNotify(this.f5265b, this.f5266c, this.f5267d, this.f5268e);
                break;
            default:
                ((IBluetoothCallback) obj).onBleDataNotification(this.f5265b, this.f5266c, this.f5267d, this.f5268e);
                break;
        }
    }
}
