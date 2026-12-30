package com.yscoco.kanha.model;

import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.impl.rcsp.RCSPController;
import com.jieli.bluetooth.tool.DeviceStatusManager;
import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;
import com.yscoco.kanha.manager.OtaManager;
import com.yscoco.lib.util.ContextUtil;
import com.yscoco.lib.util.LogUtil;

/* JADX INFO: loaded from: classes.dex */
public class OtaModelImpl implements OtaModel {
    private static final String TAG = "OtaModelImpl";
    private final RCSPController controller = RCSPController.getInstance();
    private final OtaManager otaManager = new OtaManager(ContextUtil.getAppContext());

    @Override // com.yscoco.kanha.model.OtaModel
    public void cancelOta() {
        this.otaManager.cancelOTA();
    }

    @Override // com.yscoco.kanha.model.OtaModel
    public void getUpgradableVersionName(OtaModel.IDataCallBack<String> iDataCallBack) {
        iDataCallBack.onResult("V_1.0.0.0");
    }

    @Override // com.yscoco.kanha.model.OtaModel
    public String getVersionName() {
        DeviceInfo deviceInfo = DeviceStatusManager.getInstance().getDeviceInfo(this.controller.getUsingDevice());
        LogUtil.info(TAG, "getVersionName = " + deviceInfo.getVersionName());
        return deviceInfo.getVersionName();
    }

    @Override // com.yscoco.kanha.model.OtaModel
    public void onClean() {
        this.otaManager.release();
    }

    @Override // com.yscoco.kanha.model.OtaModel
    public void startOta(IUpgradeCallback iUpgradeCallback) {
        this.otaManager.startOTA(iUpgradeCallback);
    }
}
