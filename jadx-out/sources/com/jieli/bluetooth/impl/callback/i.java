package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UUID f5251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UUID f5252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f5253e;
    public final /* synthetic */ int f;

    public /* synthetic */ i(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i3, int i6) {
        this.f5249a = i6;
        this.f5250b = bluetoothDevice;
        this.f5251c = uuid;
        this.f5252d = uuid2;
        this.f5253e = bArr;
        this.f = i3;
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5249a) {
            case 0:
                ((OnBtBleListener) obj).onBleWriteStatus(this.f5250b, this.f5251c, this.f5252d, this.f5253e, this.f);
                break;
            default:
                ((IBluetoothCallback) obj).onBleWriteStatus(this.f5250b, this.f5251c, this.f5252d, this.f5253e, this.f);
                break;
        }
    }
}
