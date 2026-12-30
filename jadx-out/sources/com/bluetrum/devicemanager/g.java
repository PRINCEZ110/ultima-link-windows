package com.bluetrum.devicemanager;

import android.os.Handler;
import android.os.Message;
import com.jieli.bluetooth.impl.rcsp.BaseFunction;
import com.jieli.bluetooth.impl.rcsp.task.ReadFileTask;
import com.jieli.bluetooth.impl.rcsp.task.TaskBase;
import com.jieli.bluetooth.tool.DeviceReConnectManager;
import com.jieli.bluetooth.tool.DeviceReconnectManagerModify;
import com.jieli.bluetooth.tool.ble.SendBleDataThread;
import com.jieli.jl_bt_ota.impl.BluetoothDiscovery;
import com.yscoco.kanha.sdk.abmate.ABEarbuds;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3229b;

    public /* synthetic */ g(int i3, Object obj) {
        this.f3228a = i3;
        this.f3229b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f3228a) {
            case 0:
                return ((DeviceCommManager) this.f3229b).handleResponseMessage(message);
            case 1:
                return ((BaseFunction) this.f3229b).handleUIMessage(message);
            case 2:
                return ((ReadFileTask) this.f3229b).a(message);
            case 3:
                return ((TaskBase) this.f3229b).handleTaskMessage(message);
            case 4:
                return ((DeviceReConnectManager) this.f3229b).a(message);
            case 5:
                return ((DeviceReconnectManagerModify) this.f3229b).a(message);
            case 6:
                return ((BluetoothDiscovery) this.f3229b).a(message);
            case 7:
                return ((ABEarbuds) this.f3229b).lambda$new$1(message);
            default:
                return ((SendBleDataThread) this.f3229b).a(message);
        }
    }
}
