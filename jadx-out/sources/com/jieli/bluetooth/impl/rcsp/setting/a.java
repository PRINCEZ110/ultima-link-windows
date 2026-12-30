package com.jieli.bluetooth.impl.rcsp.setting;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.settings.SettingData;
import com.jieli.bluetooth.bean.settings.v0.SettingFunction;
import com.jieli.bluetooth.interfaces.rcsp.setting.OnSettingFunctionListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SettingData f5573c;

    public /* synthetic */ a(BluetoothDevice bluetoothDevice, SettingData settingData, int i3) {
        this.f5571a = i3;
        this.f5572b = bluetoothDevice;
        this.f5573c = settingData;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f5571a) {
            case 0:
                ((OnSettingFunctionListener) obj).onSettingData(this.f5572b, this.f5573c);
                break;
            default:
                ((OnSettingFunctionListener) obj).onSettingFunction(this.f5572b, (SettingFunction) this.f5573c);
                break;
        }
    }
}
