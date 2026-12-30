package com.jieli.bluetooth.impl.rcsp.task;

import android.bluetooth.le.ScanResult;
import android.content.Context;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.interfaces.IActionCallback;
import com.yscoco.lib.util.ToastUtil;
import no.nordicsemi.android.support.v18.scanner.e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5636d;

    public /* synthetic */ d(Object obj, int i3, Object obj2, int i6) {
        this.f5633a = i6;
        this.f5635c = obj;
        this.f5634b = i3;
        this.f5636d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5633a) {
            case 0:
                ((TaskBase) this.f5635c).a(this.f5634b, (String) this.f5636d);
                break;
            case 1:
                BluetoothOTAManager.a((IActionCallback) this.f5635c, (byte[]) this.f5636d, this.f5634b);
                break;
            case 2:
                ToastUtil.lambda$showToast$0((Context) this.f5635c, (String) this.f5636d, this.f5634b);
                break;
            case 3:
                d1.a aVar = (d1.a) this.f5635c;
                aVar.f8291b.q(this.f5634b, this.f5636d);
                break;
            default:
                no.nordicsemi.android.support.v18.scanner.c cVar = (no.nordicsemi.android.support.v18.scanner.c) this.f5635c;
                cVar.f9322b.a(this.f5634b, ((e) no.nordicsemi.android.support.v18.scanner.b.H()).x0((ScanResult) this.f5636d));
                break;
        }
    }

    public /* synthetic */ d(Object obj, Object obj2, int i3, int i6) {
        this.f5633a = i6;
        this.f5635c = obj;
        this.f5636d = obj2;
        this.f5634b = i3;
    }
}
