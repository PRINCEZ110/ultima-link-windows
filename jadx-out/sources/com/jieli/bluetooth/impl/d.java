package com.jieli.bluetooth.impl;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.interfaces.bluetooth.CommandCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5294a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5298e;

    public /* synthetic */ d(BluetoothBle bluetoothBle, BluetoothDevice bluetoothDevice, BluetoothGatt bluetoothGatt, int i3) {
        this.f5296c = bluetoothBle;
        this.f5297d = bluetoothDevice;
        this.f5298e = bluetoothGatt;
        this.f5295b = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5294a) {
            case 0:
                ((JL_BluetoothManager.AnonymousClass2) this.f5296c).a((CommandBase) this.f5297d, this.f5295b, (CommandCallback) this.f5298e);
                break;
            default:
                ((BluetoothBle) this.f5296c).a((BluetoothDevice) this.f5297d, (BluetoothGatt) this.f5298e, this.f5295b);
                break;
        }
    }

    public /* synthetic */ d(JL_BluetoothManager.AnonymousClass2 anonymousClass2, CommandBase commandBase, int i3, CommandCallback commandCallback) {
        this.f5296c = anonymousClass2;
        this.f5297d = commandBase;
        this.f5295b = i3;
        this.f5298e = commandCallback;
    }
}
