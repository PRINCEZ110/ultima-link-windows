package com.yscoco.kanha.model;

import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;

/* JADX INFO: loaded from: classes.dex */
public interface OtaModel {

    public interface IDataCallBack<T> {
        void onFail();

        void onResult(T t6);
    }

    void cancelOta();

    void getUpgradableVersionName(IDataCallBack<String> iDataCallBack);

    String getVersionName();

    void onClean();

    void startOta(IUpgradeCallback iUpgradeCallback);
}
