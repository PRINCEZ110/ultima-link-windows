package com.yscoco.kanha.viewmodel;

import androidx.lifecycle.n0;
import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;
import com.yscoco.kanha.model.OtaModel;
import com.yscoco.kanha.model.OtaModelImpl;

/* JADX INFO: loaded from: classes.dex */
public class OtaViewModel extends n0 {
    private final OtaModel model = new OtaModelImpl();

    public void cancelOta() {
        this.model.cancelOta();
    }

    public void getUpgradableVersionName(OtaModel.IDataCallBack<String> iDataCallBack) {
        this.model.getUpgradableVersionName(iDataCallBack);
    }

    public String getVersionName() {
        return this.model.getVersionName();
    }

    @Override // androidx.lifecycle.n0
    public void onCleared() {
        super.onCleared();
        this.model.onClean();
    }

    public void startOta(IUpgradeCallback iUpgradeCallback) {
        this.model.startOta(iUpgradeCallback);
    }
}
