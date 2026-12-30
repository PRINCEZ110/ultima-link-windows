package com.jieli.jl_bt_ota.impl;

import android.bluetooth.BluetoothDevice;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6188a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f6189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6191d;

    public /* synthetic */ e(BluetoothOTAManager bluetoothOTAManager, File file, BluetoothDevice bluetoothDevice) {
        this.f6190c = bluetoothOTAManager;
        this.f6191d = file;
        this.f6189b = bluetoothDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6188a) {
            case 0:
                ((RcspAuth) this.f6190c).lambda$startAuth$0(this.f6189b, (RcspAuth.AuthTask) this.f6191d);
                break;
            default:
                ((BluetoothOTAManager) this.f6190c).a((File) this.f6191d, this.f6189b);
                break;
        }
    }

    public /* synthetic */ e(RcspAuth rcspAuth, BluetoothDevice bluetoothDevice, RcspAuth.AuthTask authTask) {
        this.f6190c = rcspAuth;
        this.f6189b = bluetoothDevice;
        this.f6191d = authTask;
    }
}
