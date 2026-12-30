package com.yscoco.kanha.manager;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import com.jieli.bluetooth.impl.rcsp.RCSPController;
import com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl;
import com.jieli.bluetooth.tool.DeviceAddrManager;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.jl_bt_ota.impl.BluetoothBase;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;
import com.jieli.jl_bt_ota.model.BluetoothOTAConfigure;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.yscoco.lib.util.ContextUtil;
import com.yscoco.lib.util.LogUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class OtaManager extends BluetoothOTAManager {
    private final BluetoothCallbackImpl mBluetoothCallback;
    private final RCSPController mRCSPController;
    private BluetoothDevice mTargetDevice;

    public OtaManager(Context context) {
        super(context);
        RCSPController rCSPController = RCSPController.getInstance();
        this.mRCSPController = rCSPController;
        BluetoothCallbackImpl bluetoothCallbackImpl = new BluetoothCallbackImpl() { // from class: com.yscoco.kanha.manager.OtaManager.1
            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
            public void onBleConnection(BluetoothDevice bluetoothDevice, int i3) {
                super.onBleConnection(bluetoothDevice, i3);
                LogUtil.info(((BluetoothBase) OtaManager.this).TAG, "device = " + bluetoothDevice.getAddress() + " status = " + i3);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
            public void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i3, int i6) {
                OtaManager otaManager = OtaManager.this;
                otaManager.onMtuChanged(otaManager.mRCSPController.getBtOperation().getDeviceGatt(bluetoothDevice), i3 + 3, i6);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
            public void onBleDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
                LogUtil.debug(((BluetoothBase) OtaManager.this).TAG, "onBleDataNotification ::: device : " + BluetoothUtil.printBtDeviceInfo(bluetoothDevice) + ", data : " + CHexConver.byte2HexStr(bArr));
                if (DeviceAddrManager.getInstance().isMatchDevice(OtaManager.this.mTargetDevice, bluetoothDevice)) {
                    OtaManager.this.onReceiveDeviceData(bluetoothDevice, bArr);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
                LogUtil.info(((BluetoothBase) OtaManager.this).TAG, "onConnection ::: device : " + BluetoothUtil.printBtDeviceInfo(bluetoothDevice) + ", status : " + i3);
                if (i3 == 1) {
                    if (OtaManager.this.mTargetDevice == null || DeviceAddrManager.getInstance().isMatchDevice(OtaManager.this.mTargetDevice, bluetoothDevice) || OtaManager.this.isOTA()) {
                        OtaManager.this.setTargetDevice(bluetoothDevice);
                    }
                    if (OtaManager.this.mRCSPController.getBtOperation().isConnectedBLEDevice(bluetoothDevice)) {
                        int bleMtu = OtaManager.this.mRCSPController.getBtOperation().getBleMtu(bluetoothDevice);
                        if (OtaManager.this.mRCSPController.getBtOperation().getDeviceGatt(bluetoothDevice) != null) {
                            OtaManager otaManager = OtaManager.this;
                            otaManager.onMtuChanged(otaManager.mRCSPController.getBtOperation().getDeviceGatt(bluetoothDevice), bleMtu + 3, 0);
                        }
                    }
                }
                if (BluetoothUtil.deviceEquals(bluetoothDevice, OtaManager.this.mTargetDevice)) {
                    OtaManager.this.onBtDeviceConnection(bluetoothDevice, i3);
                }
                if ((i3 == 2 || i3 == 0) && BluetoothUtil.deviceEquals(bluetoothDevice, OtaManager.this.mTargetDevice)) {
                    OtaManager.this.setTargetDevice(null);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
            public void onSppDataNotification(BluetoothDevice bluetoothDevice, byte[] bArr) {
                if (DeviceAddrManager.getInstance().isMatchDevice(OtaManager.this.mTargetDevice, bluetoothDevice)) {
                    OtaManager.this.onReceiveDeviceData(bluetoothDevice, bArr);
                }
            }
        };
        this.mBluetoothCallback = bluetoothCallbackImpl;
        rCSPController.getBtOperation().registerBluetoothCallback(bluetoothCallbackImpl);
        configureOTA();
        if (rCSPController.isDeviceConnected()) {
            BluetoothDevice usingDevice = rCSPController.getUsingDevice();
            setTargetDevice(usingDevice);
            onBtDeviceConnection(usingDevice, 1);
            if (rCSPController.getBtOperation().isConnectedBLEDevice(usingDevice)) {
                onMtuChanged(rCSPController.getBtOperation().getDeviceGatt(usingDevice), rCSPController.getBtOperation().getBleMtu(usingDevice), 0);
            }
        }
    }

    private void configureOTA() {
        BluetoothOTAConfigure bluetoothOTAConfigureCreateDefault = BluetoothOTAConfigure.createDefault();
        bluetoothOTAConfigureCreateDefault.setPriority(1).setMtu(20).setUseReconnect(true).setUseAuthDevice(false);
        bluetoothOTAConfigureCreateDefault.setFirmwareFilePath(getUpgradeFile().getPath());
        configure(bluetoothOTAConfigureCreateDefault);
    }

    private File getUpgradeFile() {
        File file = new File(ContextUtil.getAppContext().getFilesDir(), "update.ufw");
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = ContextUtil.getAppContext().openFileOutput(file.getName(), 0);
            InputStream inputStreamOpen = ContextUtil.getAppContext().getAssets().open("update.ufw", 3);
            byte[] bArr = new byte[1024];
            while (true) {
                int i3 = inputStreamOpen.read(bArr);
                if (i3 == -1) {
                    inputStreamOpen.close();
                    fileOutputStreamOpenFileOutput.close();
                    return file;
                }
                fileOutputStreamOpenFileOutput.write(bArr, 0, i3);
            }
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetDevice(BluetoothDevice bluetoothDevice) {
        this.mTargetDevice = bluetoothDevice;
        if (bluetoothDevice == null || !BluetoothUtil.deviceEquals(bluetoothDevice, this.mRCSPController.getUsingDevice())) {
            return;
        }
        this.mRCSPController.switchUsingDevice(bluetoothDevice);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public void connectBluetoothDevice(BluetoothDevice bluetoothDevice) {
        this.mRCSPController.connectDevice(bluetoothDevice);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public void disconnectBluetoothDevice(BluetoothDevice bluetoothDevice) {
        this.mRCSPController.disconnectDevice(bluetoothDevice);
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothOTAManager, com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public void errorEventCallback(BaseError baseError) {
        LogUtil.error(this.TAG, baseError.getMessage());
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public BluetoothGatt getConnectedBluetoothGatt() {
        return this.mRCSPController.getBtOperation().getConnectedBluetoothGatt();
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public BluetoothDevice getConnectedDevice() {
        return this.mTargetDevice;
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothOTAManager, com.jieli.jl_bt_ota.impl.BluetoothBreProfiles, com.jieli.jl_bt_ota.impl.BluetoothDiscovery, com.jieli.jl_bt_ota.impl.BluetoothBase, com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void release() {
        super.release();
        this.mRCSPController.getBtOperation().unregisterBluetoothCallback(this.mBluetoothCallback);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        return this.mRCSPController.sendDataToDevice(bluetoothDevice, bArr);
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothOTAManager, com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void startOTA(IUpgradeCallback iUpgradeCallback) {
        setTargetDevice(this.mRCSPController.getUsingDevice());
        super.startOTA(iUpgradeCallback);
    }
}
