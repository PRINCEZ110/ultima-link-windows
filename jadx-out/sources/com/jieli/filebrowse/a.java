package com.jieli.filebrowse;

import com.jieli.bluetooth.interfaces.bluetooth.OnWriteDataCallback;
import com.jieli.bluetooth.tool.ble.SendBleDataThread;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f6073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6075d;

    public /* synthetic */ a(int i3, Object obj, Object obj2, boolean z4) {
        this.f6072a = i3;
        this.f6074c = obj;
        this.f6075d = obj2;
        this.f6073b = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6072a) {
            case 0:
                ((FileBrowseManager) this.f6074c).a((List) this.f6075d, this.f6073b);
                break;
            default:
                OnWriteDataCallback onWriteDataCallback = (OnWriteDataCallback) this.f6074c;
                SendBleDataThread.BleSendTask bleSendTask = (SendBleDataThread.BleSendTask) this.f6075d;
                onWriteDataCallback.onBleResult(bleSendTask.getDevice(), bleSendTask.getServiceUUID(), bleSendTask.getCharacteristicUUID(), this.f6073b, bleSendTask.getData());
                break;
        }
    }
}
