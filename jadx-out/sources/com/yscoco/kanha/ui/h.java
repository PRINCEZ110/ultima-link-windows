package com.yscoco.kanha.ui;

import androidx.lifecycle.z;
import com.yscoco.kanha.constant.protocol.DeviceSide;
import com.yscoco.kanha.constant.protocol.UiAction;
import com.yscoco.kanha.constant.protocol.UiActionBT;
import com.yscoco.kanha.constant.protocol.UiFunction;
import com.yscoco.kanha.constant.protocol.UiFunctionBT;
import com.yscoco.kanha.data.BatteryInfo;
import com.yscoco.kanha.data.UiInfoBT;
import com.yscoco.kanha.ui.adapter.KeySettingAdapter;
import com.yscoco.kanha.ui.adapter.KeySettingBtAdapter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements KeySettingBtAdapter.OnItemClickListener, KeySettingAdapter.OnItemClickListener, z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeySettingCaseActivity f8231b;

    public /* synthetic */ h(KeySettingCaseActivity keySettingCaseActivity, int i3) {
        this.f8230a = i3;
        this.f8231b = keySettingCaseActivity;
    }

    @Override // androidx.lifecycle.z
    public void onChanged(Object obj) {
        switch (this.f8230a) {
            case 2:
                this.f8231b.lambda$initData$0((Boolean) obj);
                break;
            case 3:
                this.f8231b.lambda$initData$1((UiInfoBT) obj);
                break;
            case 4:
                this.f8231b.lambda$initData$2((UiInfoBT) obj);
                break;
            default:
                this.f8231b.updateBatteryUI((BatteryInfo) obj);
                break;
        }
    }

    @Override // com.yscoco.kanha.ui.adapter.KeySettingAdapter.OnItemClickListener
    public void onClick(DeviceSide deviceSide, UiAction uiAction, UiFunction uiFunction) {
        this.f8231b.showSelectDialog(deviceSide, uiAction, uiFunction);
    }

    @Override // com.yscoco.kanha.ui.adapter.KeySettingBtAdapter.OnItemClickListener
    public void onClick(DeviceSide deviceSide, UiActionBT uiActionBT, UiFunctionBT uiFunctionBT) {
        this.f8231b.showSelectDialogbt(deviceSide, uiActionBT, uiFunctionBT);
    }
}
