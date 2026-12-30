package com.jieli.jl_bt_ota.tool;

import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6301a;

    @Override // com.jieli.jl_bt_ota.tool.ICallbackHandler
    public final void onHandle(Object obj) {
        IUpgradeCallback iUpgradeCallback = (IUpgradeCallback) obj;
        switch (this.f6301a) {
            case 0:
                iUpgradeCallback.onCancelOTA();
                break;
            case 1:
                iUpgradeCallback.onStartOTA();
                break;
            default:
                iUpgradeCallback.onStopOTA();
                break;
        }
    }
}
