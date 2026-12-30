package com.jieli.bluetooth.impl.rcsp.auracast;

import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.AuracastReceiverCallback;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5402b;

    public /* synthetic */ d(int i3, int i6) {
        this.f5401a = i6;
        this.f5402b = i3;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5401a) {
            case 0:
                ((AuracastReceiverCallback) obj).onSearchStopped(this.f5402b);
                break;
            default:
                ((AuracastReceiverCallback) obj).onSearchStarted(this.f5402b);
                break;
        }
    }
}
