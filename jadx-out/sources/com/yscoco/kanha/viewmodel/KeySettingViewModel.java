package com.yscoco.kanha.viewmodel;

import androidx.lifecycle.n0;
import androidx.lifecycle.y;
import com.yscoco.kanha.constant.protocol.DeviceSide;
import com.yscoco.kanha.constant.protocol.UiAction;
import com.yscoco.kanha.constant.protocol.UiActionBT;
import com.yscoco.kanha.constant.protocol.UiFunction;
import com.yscoco.kanha.constant.protocol.UiFunctionBT;
import com.yscoco.kanha.data.UiInfo;
import com.yscoco.kanha.data.UiInfoBT;
import com.yscoco.kanha.model.KeySettingModel;
import com.yscoco.kanha.model.KeySettingModelImpl;

/* JADX INFO: loaded from: classes.dex */
public class KeySettingViewModel extends n0 {
    private final KeySettingModel model = new KeySettingModelImpl();
    private y uiInfoBTLiveData;
    private y uiInfoCaseBTLiveData;
    private y uiInfoLiveData;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getUiInfoBTLiveData$1(UiInfoBT uiInfoBT) {
        this.uiInfoBTLiveData.i(uiInfoBT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getUiInfoCaseBTLiveData$2(UiInfoBT uiInfoBT) {
        this.uiInfoCaseBTLiveData.i(uiInfoBT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getUiInfoLiveData$0(UiInfo uiInfo) {
        this.uiInfoLiveData.i(uiInfo);
    }

    public void getUIInfo() {
        this.model.getUiInfo();
    }

    public y getUiInfoBTLiveData() {
        if (this.uiInfoBTLiveData == null) {
            this.uiInfoBTLiveData = new y();
            this.model.setUiInfoBTListener(new c(this, 2));
            getUIInfo();
        }
        return this.uiInfoBTLiveData;
    }

    public y getUiInfoCaseBTLiveData() {
        if (this.uiInfoCaseBTLiveData == null) {
            this.uiInfoCaseBTLiveData = new y();
            this.model.setUiInfoCaseBTListener(new c(this, 1));
        }
        return this.uiInfoCaseBTLiveData;
    }

    public y getUiInfoLiveData() {
        if (this.uiInfoLiveData == null) {
            this.uiInfoLiveData = new y();
            this.model.setUiInfoListener(new c(this, 0));
            getUIInfo();
        }
        return this.uiInfoLiveData;
    }

    @Override // androidx.lifecycle.n0
    public void onCleared() {
        super.onCleared();
    }

    public void reset() {
        this.model.reset();
    }

    public void setUi(DeviceSide deviceSide, UiAction uiAction, UiFunction uiFunction) {
        this.model.setUi(deviceSide, uiAction, uiFunction);
    }

    public void setUiBT(DeviceSide deviceSide, UiActionBT uiActionBT, UiFunctionBT uiFunctionBT) {
        this.model.setUIbt(deviceSide, uiActionBT, uiFunctionBT);
    }
}
