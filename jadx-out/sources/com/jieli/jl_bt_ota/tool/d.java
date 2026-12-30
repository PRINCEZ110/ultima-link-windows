package com.jieli.jl_bt_ota.tool;

import com.jieli.jl_bt_ota.interfaces.IBluetoothCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f6281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f6282c;

    public /* synthetic */ d(boolean z4, boolean z6, int i3) {
        this.f6280a = i3;
        this.f6281b = z4;
        this.f6282c = z6;
    }

    @Override // com.jieli.jl_bt_ota.tool.ICallbackHandler
    public final void onHandle(Object obj) {
        switch (this.f6280a) {
            case 0:
                ((IBluetoothCallback) obj).onAdapterStatus(this.f6281b, this.f6282c);
                break;
            default:
                ((IBluetoothCallback) obj).onDiscoveryStatus(this.f6281b, this.f6282c);
                break;
        }
    }
}
