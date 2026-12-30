package com.jieli.bluetooth.impl.rcsp.file.small_file;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements SmallFileOpImpl.IGetResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SmallFileOpImpl f5548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5549c;

    public /* synthetic */ b(SmallFileOpImpl smallFileOpImpl, BluetoothDevice bluetoothDevice, int i3) {
        this.f5547a = i3;
        this.f5548b = smallFileOpImpl;
        this.f5549c = bluetoothDevice;
    }

    @Override // com.jieli.bluetooth.impl.rcsp.file.small_file.SmallFileOpImpl.IGetResult
    public final Object getResult() {
        switch (this.f5547a) {
            case 0:
                return this.f5548b.a(this.f5549c);
            default:
                return this.f5548b.b(this.f5549c);
        }
    }
}
