package com.yscoco.kanha.model;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import androidx.lifecycle.z;
import com.blankj.utilcode.util.e;
import com.bluetrum.devicemanager.DeviceCommManager;
import com.bluetrum.devicemanager.cmd.Request;
import com.bluetrum.devicemanager.cmd.request.AncModeRequest;
import com.bluetrum.devicemanager.cmd.request.BluetoothNameRequest;
import com.bluetrum.devicemanager.cmd.request.DeviceInfoRequest;
import com.bluetrum.devicemanager.cmd.request.LdacSwitchRequest;
import com.bluetrum.devicemanager.cmd.request.OneDragTwoRequest;
import com.bluetrum.devicemanager.cmd.request.SpaceSwitchRequest;
import com.bluetrum.devicemanager.cmd.request.WorkModeRequest;
import com.bluetrum.devicemanager.models.DeviceComponentPower;
import com.bluetrum.devicemanager.models.DevicePower;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.VoiceMode;
import com.jieli.bluetooth.bean.device.DevBroadcastMsg;
import com.jieli.bluetooth.bean.device.music.PlayModeInfo;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;
import com.jieli.bluetooth.impl.rcsp.RCSPController;
import com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.tool.DeviceStatusManager;
import com.yscoco.kanha.constant.DeviceChip;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.constant.protocol.AncMode;
import com.yscoco.kanha.constant.protocol.WorkMode;
import com.yscoco.kanha.data.BatteryInfo;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.manager.VolumeChangeManager;
import com.yscoco.kanha.sdk.SDKUtils;
import com.yscoco.lib.util.BluetoothUtil;
import com.yscoco.lib.util.ContextUtil;
import com.yscoco.lib.util.LogUtil;
import com.yscoco.lib.util.StringUtil;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DeviceModelImpl implements DeviceModel {
    private static final String TAG = "DeviceModelImpl\"";
    private DeviceModel.IDataCallback<AncMode> ancModeCallback;
    private DeviceModel.IDataCallback<BatteryInfo> batteryCallback;
    private final BTRcspEventCallback btRcspEventCallback;
    private DeviceModel.IDataCallback<Integer> connectSideCallback;
    private DeviceModel.IDataCallback<Boolean> connectStateCallback;
    private final RCSPController controller;
    private DeviceModel.IDataCallback<String> deviceNameCallback;
    private DeviceModel.IDataCallback<WorkMode> doubleConnectCallback;
    private DeviceManager.IDeviceEventListener iDeviceEventListener = new DeviceManager.IDeviceEventListener() { // from class: com.yscoco.kanha.model.DeviceModelImpl.1
        @Override // com.yscoco.kanha.manager.DeviceManager.IDeviceEventListener
        public void deviceChange(DeviceInfo deviceInfo) {
        }

        @Override // com.yscoco.kanha.manager.DeviceManager.IDeviceEventListener
        public void onBlueTurnConnectionChange(DeviceInfo deviceInfo, int i3) {
        }

        @Override // com.yscoco.kanha.manager.DeviceManager.IDeviceEventListener
        public void onConnectionChange(DeviceInfo deviceInfo, int i3) {
        }

        @Override // com.yscoco.kanha.manager.DeviceManager.IDeviceEventListener
        public void onCustomDataReceived(byte[] bArr) {
            Log.i(DeviceModelImpl.TAG, "onCustomDataReceived: " + bArr);
            DeviceModelImpl.this.parseCustomData(bArr);
        }
    };
    private DeviceModel.IDataCallback<WorkMode> ldacModeCallback;
    private List<VoiceMode> mVoiceModes;
    private DeviceModel.IDataCallback<Boolean> playStateCallback;
    private DeviceModel.IDataCallback<WorkMode> spaceModeCallback;
    private DeviceModel.IDataCallback<Integer> volumeCallback;
    private final VolumeChangeManager.VolumeChangeListener volumeChangeListener;
    private final VolumeChangeManager volumeChangeManager;
    private DeviceModel.IDataCallback<WorkMode> workModeCallback;

    public DeviceModelImpl() {
        RCSPController rCSPController = RCSPController.getInstance();
        this.controller = rCSPController;
        BTRcspEventCallback bTRcspEventCallback = new BTRcspEventCallback() { // from class: com.yscoco.kanha.model.DeviceModelImpl.2
            /* JADX WARN: Code duplicated, block: B:11:0x0011  */
            /* JADX WARN: Code duplicated, block: B:12:0x001c  */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
                super.onConnection(bluetoothDevice, i3);
                if (i3 == 0) {
                    DeviceModelImpl.this.notifyConnectState(false);
                    Log.i(DeviceModelImpl.TAG, "9988771 ");
                } else if (i3 == 1) {
                    DeviceModelImpl.this.notifyConnectState(true);
                    Log.i(DeviceModelImpl.TAG, "9988774 ");
                } else if (i3 == 2) {
                    DeviceModelImpl.this.notifyConnectState(false);
                    Log.i(DeviceModelImpl.TAG, "9988771 ");
                } else if (i3 == 4) {
                    DeviceModelImpl.this.notifyConnectState(true);
                    Log.i(DeviceModelImpl.TAG, "9988774 ");
                }
                LogUtil.info(DeviceModelImpl.TAG, "BTRcspEventCallback onConnection mac = " + bluetoothDevice.getAddress() + " status = " + i3);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onCurrentVoiceMode(BluetoothDevice bluetoothDevice, VoiceMode voiceMode) {
                LogUtil.info(DeviceModelImpl.TAG, "onCurrentVoiceMode " + voiceMode);
                DeviceModelImpl.this.notifyAncMode(AncMode.valueOf(voiceMode.getMode()));
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback
            public void onDeviceBroadcast(BluetoothDevice bluetoothDevice, DevBroadcastMsg devBroadcastMsg) {
                super.onDeviceBroadcast(bluetoothDevice, devBroadcastMsg);
                BatteryInfo batteryInfo = new BatteryInfo();
                batteryInfo.setLeftBattery(devBroadcastMsg.getLeftDeviceQuantity());
                batteryInfo.setRightBattery(devBroadcastMsg.getRightDeviceQuantity());
                batteryInfo.setCaseBattery(devBroadcastMsg.getChargingBinQuantity());
                DeviceModelImpl.this.notifyBatteryInfo(batteryInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onPlayModeChange(BluetoothDevice bluetoothDevice, PlayModeInfo playModeInfo) {
                super.onPlayModeChange(bluetoothDevice, playModeInfo);
                LogUtil.info(DeviceModelImpl.TAG, "onDeviceModeChange " + playModeInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onVoiceModeList(BluetoothDevice bluetoothDevice, List<VoiceMode> list) {
                super.onVoiceModeList(bluetoothDevice, list);
                e.e(DeviceModelImpl.TAG, "onVoiceModeList " + list);
                DeviceModelImpl.this.mVoiceModes = list;
            }
        };
        this.btRcspEventCallback = bTRcspEventCallback;
        a aVar = new a(this, 4);
        this.volumeChangeListener = aVar;
        VolumeChangeManager volumeChangeManager = new VolumeChangeManager(ContextUtil.getAppContext());
        this.volumeChangeManager = volumeChangeManager;
        volumeChangeManager.registerReceiver();
        volumeChangeManager.setVolumeChangeListener(aVar);
        DeviceManager.getInstance().addDeviceEventListener(this.iDeviceEventListener);
        rCSPController.addBTRcspEventCallback(bTRcspEventCallback);
        DeviceManager.getInstance().addDeviceEventListener(new DeviceManager.IDeviceEventListener() { // from class: com.yscoco.kanha.model.DeviceModelImpl.3
            @Override // com.yscoco.kanha.manager.DeviceManager.IDeviceEventListener
            public void deviceChange(DeviceInfo deviceInfo) {
            }

            @Override // com.yscoco.kanha.manager.DeviceManager.IDeviceEventListener
            public void onBlueTurnConnectionChange(DeviceInfo deviceInfo, int i3) {
                DeviceInfo currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
                if (currentDeviceInfo != null && currentDeviceInfo.getMac().equals(deviceInfo.getMac())) {
                    if (i3 == 2) {
                        DeviceModelImpl.this.notifyConnectState(true);
                    } else if (i3 == 0) {
                        DeviceModelImpl.this.notifyConnectState(false);
                        Log.i(DeviceModelImpl.TAG, "9988772");
                    }
                }
            }

            @Override // com.yscoco.kanha.manager.DeviceManager.IDeviceEventListener
            public void onConnectionChange(DeviceInfo deviceInfo, int i3) {
            }

            @Override // com.yscoco.kanha.manager.DeviceManager.IDeviceEventListener
            public void onCustomDataReceived(byte[] bArr) {
            }
        });
    }

    private boolean isBlueturn() {
        DeviceInfo currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
        return currentDeviceInfo != null && Product.getProductById(currentDeviceInfo.getProductId()).getDeviceChip() == DeviceChip.BT;
    }

    private boolean isCustom() {
        DeviceInfo currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
        return currentDeviceInfo != null && Product.getProductById(currentDeviceInfo.getProductId()).getDeviceChip() == DeviceChip.CUSTOM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i3) {
        notifyVolume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAncModeListener$1(Byte b3) {
        if (b3 != null) {
            Log.i(TAG, "getAncMode: " + b3);
            notifyAncMode(AncMode.valueOf(b3.byteValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDoubleConnectListener$4(Byte b3) {
        if (b3 != null) {
            Log.i(TAG, "getDoubleConnect: " + b3);
            notifyDoubleConnect(WorkMode.valueOf((b3.byteValue() == 1 ? WorkMode.GAME : WorkMode.NORMAL).getValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLdacModeListener$5(Byte b3) {
        if (b3 != null) {
            Log.i(TAG, "getLdacMode: " + b3);
            notifyLdacMode(WorkMode.valueOf((b3.byteValue() == 1 ? WorkMode.GAME : WorkMode.NORMAL).getValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setSpaceModeListener$3(Byte b3) {
        if (b3 != null) {
            Log.i(TAG, "getSpaceMode: " + b3);
            notifySpaceMode(WorkMode.valueOf((b3.byteValue() == 1 ? WorkMode.GAME : WorkMode.NORMAL).getValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setWorkModeListener$2(Byte b3) {
        if (b3 != null) {
            Log.i(TAG, "getAncMode: " + b3);
            notifyWorkMode(WorkMode.valueOf((b3.byteValue() == 1 ? WorkMode.GAME : WorkMode.NORMAL).getValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAncMode(AncMode ancMode) {
        DeviceModel.IDataCallback<AncMode> iDataCallback = this.ancModeCallback;
        if (iDataCallback == null) {
            return;
        }
        iDataCallback.onResult(ancMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBatteryInfo(BatteryInfo batteryInfo) {
        DeviceModel.IDataCallback<BatteryInfo> iDataCallback = this.batteryCallback;
        if (iDataCallback == null) {
            return;
        }
        iDataCallback.onResult(batteryInfo);
    }

    private void notifyConnectSide(int i3) {
        if (this.connectSideCallback == null) {
            return;
        }
        Log.i(TAG, "9988773" + i3);
        this.connectSideCallback.onResult(Integer.valueOf(i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyConnectState(boolean z4) {
        if (this.connectStateCallback == null) {
            return;
        }
        Log.i(TAG, "9988773" + z4);
        this.connectStateCallback.onResult(Boolean.valueOf(z4));
    }

    private void notifyDeviceName(String str) {
        DeviceModel.IDataCallback<String> iDataCallback = this.deviceNameCallback;
        if (iDataCallback == null) {
            return;
        }
        iDataCallback.onResult(str);
    }

    private void notifyDoubleConnect(WorkMode workMode) {
        DeviceModel.IDataCallback<WorkMode> iDataCallback = this.doubleConnectCallback;
        if (iDataCallback == null) {
            return;
        }
        iDataCallback.onResult(workMode);
    }

    private void notifyLdacMode(WorkMode workMode) {
        DeviceModel.IDataCallback<WorkMode> iDataCallback = this.ldacModeCallback;
        if (iDataCallback == null) {
            return;
        }
        iDataCallback.onResult(workMode);
    }

    private void notifyPlayState(boolean z4) {
        DeviceModel.IDataCallback<Boolean> iDataCallback = this.playStateCallback;
        if (iDataCallback == null) {
            return;
        }
        iDataCallback.onResult(Boolean.valueOf(z4));
    }

    private void notifySpaceMode(WorkMode workMode) {
        DeviceModel.IDataCallback<WorkMode> iDataCallback = this.spaceModeCallback;
        if (iDataCallback == null) {
            return;
        }
        iDataCallback.onResult(workMode);
    }

    private void notifyVolume() {
        DeviceModel.IDataCallback<Integer> iDataCallback = this.volumeCallback;
        if (iDataCallback == null) {
            return;
        }
        iDataCallback.onResult(Integer.valueOf(this.volumeChangeManager.getVolumePercent()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyWorkMode(WorkMode workMode) {
        DeviceModel.IDataCallback<WorkMode> iDataCallback = this.workModeCallback;
        if (iDataCallback == null) {
            return;
        }
        iDataCallback.onResult(workMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseCustomData(byte[] bArr) {
        if (bArr == null || bArr.length == 0 || bArr[0] != 3) {
            return;
        }
        byte b3 = bArr[1];
        if (b3 == 0) {
            notifyWorkMode(WorkMode.NORMAL);
        } else {
            if (b3 != 1) {
                return;
            }
            notifyWorkMode(WorkMode.GAME);
        }
    }

    private void setNoiseMode(int i3) {
        SDKUtils.getInstance().getDeviceCommManager().sendRequest(new AncModeRequest((byte) i3), new DeviceCommManager.RequestCallback() { // from class: com.yscoco.kanha.model.DeviceModelImpl.12
            @Override // com.bluetrum.devicemanager.DeviceCommManager.RequestCallback
            public void onComplete(Request request, Object obj) {
                e.a("123", "设置ANC完成", request.getPayload());
            }

            @Override // com.bluetrum.devicemanager.DeviceCommManager.RequestCallback
            public void onTimeout(Request request) {
            }
        });
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void getAncMode() {
        if (isBlueturn()) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new DeviceInfoRequest((byte) 12));
            return;
        }
        e.e(TAG, "getAncMode");
        RCSPController rCSPController = this.controller;
        rCSPController.getAllVoiceModes(rCSPController.getUsingDevice(), new OnRcspActionCallback<Boolean>() { // from class: com.yscoco.kanha.model.DeviceModelImpl.7
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                e.e(DeviceModelImpl.TAG, "getAllVoiceModes onError " + baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                e.e(DeviceModelImpl.TAG, "getAllVoiceModes onSuccess");
            }
        });
        RCSPController rCSPController2 = this.controller;
        rCSPController2.getCurrentVoiceMode(rCSPController2.getUsingDevice(), new OnRcspActionCallback<Boolean>() { // from class: com.yscoco.kanha.model.DeviceModelImpl.8
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                LogUtil.error(DeviceModelImpl.TAG, "getCurrentVoiceMode onError " + baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                LogUtil.info(DeviceModelImpl.TAG, "getCurrentVoiceMode onSuccess");
            }
        });
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void getBattery() {
        if (isBlueturn()) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new DeviceInfoRequest((byte) 1));
            return;
        }
        ADVInfoResponse aDVInfo = this.controller.getADVInfo(RCSPController.getInstance().getUsingDevice());
        if (aDVInfo == null) {
            return;
        }
        BatteryInfo batteryInfo = new BatteryInfo();
        batteryInfo.setLeftBattery(aDVInfo.getLeftDeviceQuantity());
        batteryInfo.setRightBattery(aDVInfo.getRightDeviceQuantity());
        batteryInfo.setCaseBattery(aDVInfo.getChargingBinQuantity());
        notifyBatteryInfo(batteryInfo);
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void getConnectStatus() {
        DeviceInfo currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
        if (currentDeviceInfo == null) {
            notifyConnectState(false);
            Log.i(TAG, "9988773");
            return;
        }
        boolean zIsConnected = isBlueturn() ? currentDeviceInfo.isConnected() : this.controller.isDeviceConnected(BluetoothUtil.getBluetoothDevice(currentDeviceInfo.getMac()));
        notifyConnectState(zIsConnected);
        LogUtil.info(TAG, "getConnectStatus " + isBlueturn() + "and" + currentDeviceInfo.isConnected());
        StringBuilder sb = new StringBuilder("99889988998");
        sb.append(zIsConnected);
        Log.i(TAG, sb.toString());
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public String getDeviceInfo() {
        com.jieli.bluetooth.bean.device.DeviceInfo deviceInfo = DeviceStatusManager.getInstance().getDeviceInfo(this.controller.getUsingDevice());
        LogUtil.info(TAG, "getVersionName = " + deviceInfo.getVersionName());
        return deviceInfo.getVersionName();
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void getDeviceName() {
        DeviceInfo currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
        if (currentDeviceInfo == null) {
            return;
        }
        notifyDeviceName(currentDeviceInfo.getDeviceName());
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void getDoubleConnect() {
        if (isBlueturn()) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new DeviceInfoRequest((byte) 25));
        }
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void getDoubleDeviceName() {
        BluetoothDevice usingDevice = this.controller.getUsingDevice();
        Log.i("999888999", this.controller.isSupportDoubleConnection(usingDevice) + "");
        this.controller.queryDoubleConnectionState(usingDevice, new OnRcspActionCallback<Boolean>() { // from class: com.yscoco.kanha.model.DeviceModelImpl.6
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                Log.i("999888999", bluetoothDevice.toString());
            }
        });
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void getLdacMode() {
        if (isBlueturn()) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new DeviceInfoRequest((byte) 50));
        }
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void getSpaceMode() {
        if (isBlueturn()) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new DeviceInfoRequest((byte) 49));
        }
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void getWorkMode() {
        if (isBlueturn()) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new DeviceInfoRequest((byte) 8));
        } else {
            RCSPController rCSPController = this.controller;
            rCSPController.getDeviceSettingsInfo(rCSPController.getUsingDevice(), 32, new OnRcspActionCallback<ADVInfoResponse>() { // from class: com.yscoco.kanha.model.DeviceModelImpl.10
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    Log.i(DeviceModelImpl.TAG, "onError: ");
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, ADVInfoResponse aDVInfoResponse) {
                    int workModel = aDVInfoResponse.getWorkModel();
                    LogUtil.info(DeviceModelImpl.TAG, "getWorkMode = " + workModel);
                    DeviceModelImpl.this.notifyWorkMode(WorkMode.valueOf(workModel));
                }
            });
        }
    }

    public boolean isMusicActive() {
        return this.volumeChangeManager.isMusicActive();
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void onClean() {
        DeviceManager.getInstance().removeDeviceEventListener(this.iDeviceEventListener);
        this.controller.removeBTRcspEventCallback(this.btRcspEventCallback);
        this.volumeChangeManager.unregisterReceiver();
        this.volumeChangeManager.setVolumeChangeListener(null);
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setAncMode(AncMode ancMode) {
        if (!isBlueturn()) {
            VoiceMode voiceMode = null;
            for (VoiceMode voiceMode2 : this.mVoiceModes) {
                if (voiceMode2.getMode() == ancMode.getValue()) {
                    voiceMode = voiceMode2;
                }
            }
            if (voiceMode == null) {
                return;
            }
            RCSPController rCSPController = this.controller;
            rCSPController.setCurrentVoiceMode(rCSPController.getUsingDevice(), voiceMode, new OnRcspActionCallback<Boolean>() { // from class: com.yscoco.kanha.model.DeviceModelImpl.9
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    LogUtil.error(DeviceModelImpl.TAG, "setCurrentVoiceMode onError " + baseError);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                    LogUtil.info(DeviceModelImpl.TAG, "setCurrentVoiceMode onSuccess");
                }
            });
        }
        if (isBlueturn()) {
            setNoiseMode(ancMode.getValue());
        }
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setAncModeListener(DeviceModel.IDataCallback<AncMode> iDataCallback) {
        this.ancModeCallback = iDataCallback;
        SDKUtils.getInstance().getDeviceCommManager().getDeviceAncMode().f(new a(this, 3));
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setBatteryListener(DeviceModel.IDataCallback<BatteryInfo> iDataCallback) {
        this.batteryCallback = iDataCallback;
        SDKUtils.getInstance().getDeviceCommManager().getDevicePower().f(new z() { // from class: com.yscoco.kanha.model.DeviceModelImpl.5
            @Override // androidx.lifecycle.z
            public void onChanged(DevicePower devicePower) {
                Log.i(DeviceModelImpl.TAG, "onChanged: " + devicePower);
                if (devicePower == null) {
                    return;
                }
                BatteryInfo batteryInfo = new BatteryInfo();
                DeviceComponentPower leftSidePower = devicePower.getLeftSidePower();
                DeviceComponentPower rightSidePower = devicePower.getRightSidePower();
                DeviceComponentPower casePower = devicePower.getCasePower();
                boolean z4 = false;
                batteryInfo.setLeftBattery(leftSidePower != null ? leftSidePower.getPowerLevel() : 0);
                batteryInfo.setRightBattery(rightSidePower != null ? rightSidePower.getPowerLevel() : 0);
                batteryInfo.setCaseBattery(casePower != null ? casePower.getPowerLevel() : 0);
                batteryInfo.setLeftCharging(leftSidePower != null && leftSidePower.isCharging());
                batteryInfo.setRightCharging(rightSidePower != null && rightSidePower.isCharging());
                if (casePower != null && casePower.isCharging()) {
                    z4 = true;
                }
                batteryInfo.setCaseCharging(z4);
                DeviceModelImpl.this.notifyBatteryInfo(batteryInfo);
            }
        });
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setConnectStatusListener(DeviceModel.IDataCallback<Boolean> iDataCallback) {
        this.connectStateCallback = iDataCallback;
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setDeviceName(final String str, final DeviceModel.IDataCallback<Boolean> iDataCallback) {
        if (iDataCallback == null) {
            return;
        }
        if (StringUtil.isNullOrEmpty(str) && str.getBytes().length <= 32) {
            iDataCallback.onResult(Boolean.FALSE);
            return;
        }
        if (isBlueturn()) {
            DeviceManager.getInstance().saveDeviceName(DeviceManager.getInstance().getCurrentMac(), str);
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new BluetoothNameRequest(str));
            iDataCallback.onResult(Boolean.TRUE);
        } else {
            if (isBlueturn() || isCustom()) {
                return;
            }
            RCSPController rCSPController = this.controller;
            rCSPController.configDeviceName(rCSPController.getUsingDevice(), str, new OnRcspActionCallback<Integer>() { // from class: com.yscoco.kanha.model.DeviceModelImpl.4
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    iDataCallback.onResult(Boolean.FALSE);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, Integer num) {
                    LogUtil.info(DeviceModelImpl.TAG, "configDeviceName onSuccess = " + num);
                    iDataCallback.onResult(Boolean.TRUE);
                    DeviceInfo currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
                    if (currentDeviceInfo != null) {
                        DeviceManager.getInstance().saveDeviceName(currentDeviceInfo.getMac(), str);
                    }
                }
            });
        }
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setDeviceNameListener(DeviceModel.IDataCallback<String> iDataCallback) {
        this.deviceNameCallback = iDataCallback;
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setDoubleConnectListener(DeviceModel.IDataCallback<WorkMode> iDataCallback) {
        this.doubleConnectCallback = iDataCallback;
        SDKUtils.getInstance().getDeviceCommManager().getDoubleConnect().f(new a(this, 0));
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setDualConnect(boolean z4) {
        if (isBlueturn()) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new OneDragTwoRequest(z4 ? (byte) 1 : (byte) 0));
        }
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setLdacMode(boolean z4) {
        if (isBlueturn()) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new LdacSwitchRequest(z4));
        }
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setLdacModeListener(DeviceModel.IDataCallback<WorkMode> iDataCallback) {
        this.ldacModeCallback = iDataCallback;
        SDKUtils.getInstance().getDeviceCommManager().getDeviceLDAC().f(new a(this, 1));
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setPlayStateListener(DeviceModel.IDataCallback<Boolean> iDataCallback) {
        this.playStateCallback = iDataCallback;
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setSpaceMode(boolean z4) {
        if (isBlueturn()) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new SpaceSwitchRequest(z4));
        }
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setSpaceModeListener(DeviceModel.IDataCallback<WorkMode> iDataCallback) {
        this.spaceModeCallback = iDataCallback;
        SDKUtils.getInstance().getDeviceCommManager().getDeviceSpace().f(new a(this, 5));
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setVolume(int i3) {
        this.volumeChangeManager.setVolumePercent(i3);
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setWorkMode(final WorkMode workMode) {
        if (!isBlueturn()) {
            RCSPController rCSPController = this.controller;
            rCSPController.modifyDeviceSettingsInfo(rCSPController.getUsingDevice(), 5, new byte[]{(byte) workMode.getValue()}, new OnRcspActionCallback<Integer>() { // from class: com.yscoco.kanha.model.DeviceModelImpl.11
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    LogUtil.info(DeviceModelImpl.TAG, "setWorkMode onError " + baseError);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, Integer num) {
                    LogUtil.info(DeviceModelImpl.TAG, "setWorkMode onSuccess");
                    DeviceModelImpl.this.notifyWorkMode(workMode);
                }
            });
        }
        if (isBlueturn()) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new WorkModeRequest((byte) (workMode == WorkMode.GAME ? 1 : 0)));
        }
    }

    @Override // com.yscoco.kanha.model.DeviceModel
    public void setWorkModeListener(DeviceModel.IDataCallback<WorkMode> iDataCallback) {
        this.workModeCallback = iDataCallback;
        SDKUtils.getInstance().getDeviceCommManager().getDeviceWorkMode().f(new a(this, 2));
    }
}
