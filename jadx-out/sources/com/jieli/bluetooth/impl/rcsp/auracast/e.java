package com.jieli.bluetooth.impl.rcsp.auracast;

import com.jieli.bluetooth.bean.auracast.AuracastRecord;
import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.AuracastReceiverCallback;
import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastRecordListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AuracastRecord f5405c;

    public /* synthetic */ e(int i3, AuracastRecord auracastRecord, int i6) {
        this.f5403a = i6;
        this.f5404b = i3;
        this.f5405c = auracastRecord;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5403a) {
            case 0:
                ((AuracastReceiverCallback) obj).onRecordChange(this.f5404b, this.f5405c);
                break;
            default:
                ((OnAuracastRecordListener) obj).onRecordChange(this.f5404b, this.f5405c);
                break;
        }
    }
}
