package com.yscoco.kanha.ui;

import androidx.lifecycle.z;
import com.yscoco.kanha.constant.protocol.DeviceSide;
import com.yscoco.kanha.constant.protocol.UiAction;
import com.yscoco.kanha.constant.protocol.UiActionBT;
import com.yscoco.kanha.constant.protocol.UiFunction;
import com.yscoco.kanha.constant.protocol.UiFunctionBT;
import com.yscoco.kanha.data.BatteryInfo;
import com.yscoco.kanha.data.UiInfo;
import com.yscoco.kanha.data.UiInfoBT;
import com.yscoco.kanha.ui.adapter.KeySettingAdapter;
import com.yscoco.kanha.ui.adapter.KeySettingBtAdapter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements z, KeySettingAdapter.OnItemClickListener, KeySettingBtAdapter.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeySettingActivity f8229b;

    public /* synthetic */ g(KeySettingActivity keySettingActivity, int i3) {
        this.f8228a = i3;
        this.f8229b = keySettingActivity;
    }

    @Override // androidx.lifecycle.z
    public void onChanged(Object obj) {
        switch (this.f8228a) {
            case 0:
                this.f8229b.lambda$initData$0((Boolean) obj);
                break;
            case 1:
                this.f8229b.lambda$initData$1((UiInfo) obj);
                break;
            case 2:
                this.f8229b.lambda$initData$2((UiInfoBT) obj);
                break;
            default:
                this.f8229b.updateBatteryUI((BatteryInfo) obj);
                break;
        }
    }

    @Override // com.yscoco.kanha.ui.adapter.KeySettingAdapter.OnItemClickListener
    public void onClick(DeviceSide deviceSide, UiAction uiAction, UiFunction uiFunction) {
        this.f8229b.showSelectDialog(deviceSide, uiAction, uiFunction);
    }

    @Override // com.yscoco.kanha.ui.adapter.KeySettingBtAdapter.OnItemClickListener
    public void onClick(DeviceSide deviceSide, UiActionBT uiActionBT, UiFunctionBT uiFunctionBT) {
        this.f8229b.showSelectDialogbt(deviceSide, uiActionBT, uiFunctionBT);
    }
}
