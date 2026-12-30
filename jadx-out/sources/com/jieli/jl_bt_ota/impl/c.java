package com.jieli.jl_bt_ota.impl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothOTAManager f6183b;

    public /* synthetic */ c(BluetoothOTAManager bluetoothOTAManager, int i3) {
        this.f6182a = i3;
        this.f6183b = bluetoothOTAManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6182a) {
            case 0:
                this.f6183b.k();
                break;
            case 1:
                this.f6183b.m();
                break;
            case 2:
                this.f6183b.l();
                break;
            default:
                this.f6183b.n();
                break;
        }
    }
}
