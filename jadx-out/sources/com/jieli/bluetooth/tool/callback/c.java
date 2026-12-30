package com.jieli.bluetooth.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f5929c;

    public /* synthetic */ c(BluetoothDevice bluetoothDevice, int i3, List list) {
        this.f5927a = i3;
        this.f5928b = bluetoothDevice;
        this.f5929c = list;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5927a) {
            case 0:
                ((IRcspEventListener) obj).onFmChannelsChange(this.f5928b, this.f5929c);
                break;
            case 1:
                ((IRcspEventListener) obj).onAlarmDefaultBellListChange(this.f5928b, this.f5929c);
                break;
            default:
                ((IRcspEventListener) obj).onVoiceModeList(this.f5928b, this.f5929c);
                break;
        }
    }
}
