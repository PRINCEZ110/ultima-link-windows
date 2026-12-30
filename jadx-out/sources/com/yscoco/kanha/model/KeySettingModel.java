package com.yscoco.kanha.model;

import com.yscoco.kanha.constant.protocol.DeviceSide;
import com.yscoco.kanha.constant.protocol.UiAction;
import com.yscoco.kanha.constant.protocol.UiActionBT;
import com.yscoco.kanha.constant.protocol.UiFunction;
import com.yscoco.kanha.constant.protocol.UiFunctionBT;
import com.yscoco.kanha.data.UiInfo;
import com.yscoco.kanha.data.UiInfoBT;

/* JADX INFO: loaded from: classes.dex */
public interface KeySettingModel {

    public interface IDataListener<T> {
        void onResult(T t6);
    }

    void getUiInfo();

    void onClean();

    void reset();

    void restBt();

    void setUIbt(DeviceSide deviceSide, UiActionBT uiActionBT, UiFunctionBT uiFunctionBT);

    void setUi(DeviceSide deviceSide, UiAction uiAction, UiFunction uiFunction);

    void setUiInfoBTListener(IDataListener<UiInfoBT> iDataListener);

    void setUiInfoCaseBTListener(IDataListener<UiInfoBT> iDataListener);

    void setUiInfoListener(IDataListener<UiInfo> iDataListener);
}
