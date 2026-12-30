package com.yscoco.kanha.model;

import android.util.Log;
import com.yscoco.kanha.constant.protocol.DeviceFindState;
import com.yscoco.kanha.constant.protocol.DeviceSide;
import com.yscoco.kanha.data.DeviceFindInfo;
import com.yscoco.kanha.manager.MediaPlayManager;

/* JADX INFO: loaded from: classes.dex */
public class DeviceFindModelImpl implements DeviceFindModel {
    private static final int SEARCH_TIMEOUT = 60;
    private static final String TAG = "DeviceFindModelJLImpl";
    private DeviceFindModel.IDataCallback<DeviceFindInfo> deviceFindInfoCallback;

    public DeviceFindModelImpl() {
        MediaPlayManager.getInstance().init();
    }

    @Override // com.yscoco.kanha.model.DeviceFindModel
    public void getDeviceFindInfo() {
    }

    @Override // com.yscoco.kanha.model.DeviceFindModel
    public void onClean() {
        MediaPlayManager.getInstance().stop();
    }

    @Override // com.yscoco.kanha.model.DeviceFindModel
    public void setDeviceFindInfoListener(DeviceFindModel.IDataCallback<DeviceFindInfo> iDataCallback) {
        this.deviceFindInfoCallback = iDataCallback;
    }

    @Override // com.yscoco.kanha.model.DeviceFindModel
    public void setDeviceFindRing(DeviceSide deviceSide, DeviceFindState deviceFindState, DeviceFindModel.IResultCallback iResultCallback) {
        if (deviceFindState != DeviceFindState.RINGING) {
            MediaPlayManager.getInstance().stop();
        } else {
            Log.i("123123123123", "setDeviceFindRing: ");
            MediaPlayManager.getInstance().play(true);
        }
    }
}
