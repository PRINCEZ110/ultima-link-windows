package com.yscoco.kanha.viewmodel;

import android.util.Pair;
import androidx.lifecycle.n0;
import androidx.lifecycle.y;
import com.jieli.bluetooth.impl.rcsp.RCSPController;
import com.yscoco.kanha.constant.protocol.DeviceFindState;
import com.yscoco.kanha.constant.protocol.DeviceSide;
import com.yscoco.kanha.data.DeviceFindInfo;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.data.DeviceMarker;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.model.DeviceFindModel;
import com.yscoco.kanha.model.DeviceFindModelImpl;
import com.yscoco.lib.util.BluetoothUtil;
import com.yscoco.lib.util.DateUtil;
import com.yscoco.lib.util.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DeviceFindViewModel extends n0 {
    private static final String TAG = "DeviceFindViewModel";
    private y deviceFindInfoLiveData;
    private y directLiveData;
    private y userLocationLiveData;
    private y currentDeviceLiveData = new y();
    private final DeviceFindModel model = new DeviceFindModelImpl();

    private static DeviceMarker getDeviceMarker(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return null;
        }
        DeviceMarker deviceMarker = new DeviceMarker();
        Pair<Double, Double> positionPair = getPositionPair(deviceInfo);
        if (positionPair == null) {
            return null;
        }
        deviceMarker.setDeviceName(deviceInfo.getDeviceName());
        deviceMarker.setLatitude(((Double) positionPair.first).doubleValue());
        deviceMarker.setLongitude(((Double) positionPair.second).doubleValue());
        deviceMarker.setImageResId(deviceInfo.getImageResId());
        deviceMarker.setMac(deviceInfo.getMac());
        return deviceMarker;
    }

    private static String getLocationString(DeviceInfo deviceInfo) {
        return deviceInfo == null ? "" : deviceInfo.getLocation();
    }

    private static Pair<Double, Double> getPositionPair(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return null;
        }
        String latitude = deviceInfo.getLatitude();
        if (StringUtil.isNullOrEmpty(deviceInfo.getLongitude()) || StringUtil.isNullOrEmpty(latitude)) {
            return null;
        }
        return new Pair<>(Double.valueOf(Double.parseDouble(latitude)), Double.valueOf(Double.parseDouble(deviceInfo.getLongitude())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDeviceFindInfoLiveData$0(DeviceFindInfo deviceFindInfo) {
        this.deviceFindInfoLiveData.i(deviceFindInfo);
    }

    public List<DeviceMarker> getAllDevice() {
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceInfo> it = DeviceManager.getInstance().getDeviceInfoList().iterator();
        while (it.hasNext()) {
            DeviceMarker deviceMarker = getDeviceMarker(it.next());
            if (deviceMarker != null) {
                arrayList.add(deviceMarker);
            }
        }
        return arrayList;
    }

    public y getCurrentDeviceLiveData() {
        return this.currentDeviceLiveData;
    }

    public y getDeviceFindInfoLiveData() {
        if (this.deviceFindInfoLiveData == null) {
            this.deviceFindInfoLiveData = new y();
        }
        this.model.setDeviceFindInfoListener(new com.google.android.material.search.a(6, this));
        this.model.getDeviceFindInfo();
        return this.deviceFindInfoLiveData;
    }

    public String getDeviceLastRecordTime() {
        return getDeviceLastRecordTime((DeviceInfo) this.currentDeviceLiveData.d());
    }

    public Pair<Double, Double> getDeviceLocation() {
        return getPositionPair((DeviceInfo) this.currentDeviceLiveData.d());
    }

    public String getDeviceLocationText() {
        return getLocationString((DeviceInfo) this.currentDeviceLiveData.d());
    }

    public y getDirectLiveData() {
        if (this.directLiveData == null) {
            this.directLiveData = new y();
        }
        return this.directLiveData;
    }

    public DeviceMarker getSingleDevice() {
        return getDeviceMarker(DeviceManager.getInstance().getCurrentDeviceInfo());
    }

    public y getUserLocationLiveData() {
        if (this.userLocationLiveData == null) {
            this.userLocationLiveData = new y();
        }
        return this.userLocationLiveData;
    }

    public boolean isDeviceConnected() {
        return RCSPController.getInstance().isDeviceConnected(BluetoothUtil.getBluetoothDevice(DeviceManager.getInstance().getCurrentMac()));
    }

    @Override // androidx.lifecycle.n0
    public void onCleared() {
        super.onCleared();
        this.model.onClean();
    }

    public void setCurrentDevice(String str) {
        DeviceInfo deviceInfo = DeviceManager.getInstance().getDeviceInfo(str);
        if (deviceInfo != null) {
            this.currentDeviceLiveData.i(deviceInfo);
        }
    }

    public void setDeviceFindRing(DeviceFindState deviceFindState) {
        this.model.setDeviceFindRing(DeviceSide.ALL, deviceFindState, new DeviceFindModel.IResultCallback() { // from class: com.yscoco.kanha.viewmodel.DeviceFindViewModel.1
            @Override // com.yscoco.kanha.model.DeviceFindModel.IResultCallback
            public void onFail() {
                DeviceFindViewModel.this.model.getDeviceFindInfo();
            }

            @Override // com.yscoco.kanha.model.DeviceFindModel.IResultCallback
            public void onSuccess() {
                DeviceFindViewModel.this.model.getDeviceFindInfo();
            }
        });
    }

    private static String getDeviceLastRecordTime(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return "";
        }
        return DateUtil.convertAbsoluteTime(deviceInfo.getLastRecordTime());
    }
}
