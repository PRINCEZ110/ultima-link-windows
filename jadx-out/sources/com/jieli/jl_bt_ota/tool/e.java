package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.interfaces.IBluetoothCallback;
import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;
import com.jieli.jl_bt_ota.model.base.BaseError;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6284b;

    public /* synthetic */ e(int i3, Object obj) {
        this.f6283a = i3;
        this.f6284b = obj;
    }

    @Override // com.jieli.jl_bt_ota.tool.ICallbackHandler
    public final void onHandle(Object obj) {
        switch (this.f6283a) {
            case 0:
                ((IBluetoothCallback) obj).onError((BaseError) this.f6284b);
                break;
            case 1:
                ((IUpgradeCallback) obj).onError((BaseError) this.f6284b);
                break;
            default:
                ((IBluetoothCallback) obj).onMandatoryUpgrade((BluetoothDevice) this.f6284b);
                break;
        }
    }
}
