package com.yscoco.kanha.model;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import androidx.emoji2.text.l;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.z;
import com.blankj.utilcode.util.e;
import com.bluetrum.devicemanager.cmd.request.EqRequest;
import com.bluetrum.devicemanager.models.RemoteEqSetting;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.custom.CustomCmd;
import com.jieli.bluetooth.bean.device.eq.EqPresetInfo;
import com.jieli.bluetooth.bean.parameter.CustomParam;
import com.jieli.bluetooth.impl.rcsp.RCSPController;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.utils.CommandBuilder;
import com.yscoco.kanha.constant.Constant;
import com.yscoco.kanha.constant.DeviceChip;
import com.yscoco.kanha.constant.EqConstant;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.constant.SpConstant;
import com.yscoco.kanha.constant.protocol.EqPreset;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.data.EqInfo;
import com.yscoco.kanha.database.AppDatabase;
import com.yscoco.kanha.database.entity.EqInfoEntity;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.sdk.SDKUtils;
import com.yscoco.lib.util.BluetoothUtil;
import com.yscoco.lib.util.ByteUtil;
import com.yscoco.lib.util.ContextUtil;
import com.yscoco.lib.util.LogUtil;
import com.yscoco.lib.util.SpUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes.dex */
public class EqModelImpl extends BTRcspEventCallback implements EqModel {
    private static final String TAG = "EqModelImpl";
    private static EqModelImpl sInstance;
    private byte[] bytes;
    private final RCSPController controller;
    private final List<EqModel.IDataCallback<EqInfo>> eqInfoCallbacks;
    private DeviceManager.IDeviceEventListener iDeviceEventListener;
    private EqInfo lastEqInfo;
    private EqPresetInfo mEqPresetInfo;
    private int refCount;
    private boolean remoteEqObserved;
    private z remoteEqSettingObserver;

    /* JADX INFO: renamed from: com.yscoco.kanha.model.EqModelImpl$12, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass12 {
        static final /* synthetic */ int[] $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset;

        static {
            int[] iArr = new int[EqPreset.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset = iArr;
            try {
                iArr[EqPreset.NATURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.ROCK_ROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.POP_MUSIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.CLASSIC_MUSIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.JAZZ.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.COUNTRY_MUSIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private EqModelImpl() {
        RCSPController rCSPController = RCSPController.getInstance();
        this.controller = rCSPController;
        this.eqInfoCallbacks = new CopyOnWriteArrayList();
        this.iDeviceEventListener = new DeviceManager.IDeviceEventListener() { // from class: com.yscoco.kanha.model.EqModelImpl.1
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
                EqModelImpl.this.parseCustomData(bArr);
            }
        };
        this.remoteEqSettingObserver = new com.google.android.material.search.a(3, this);
        rCSPController.addBTRcspEventCallback(this);
        DeviceManager.getInstance().addDeviceEventListener(this.iDeviceEventListener);
    }

    public static byte[] convert(List<Float> list) {
        byte[] bArr = new byte[list.size()];
        for (int i3 = 0; i3 < list.size(); i3++) {
            bArr[i3] = (byte) Math.round(list.get(i3).floatValue());
        }
        return bArr;
    }

    public static byte[] crc16(byte[] bArr, int i3) {
        if (bArr == null) {
            return new byte[0];
        }
        int i6 = 65535;
        for (int i7 = 0; i7 < bArr.length && i7 < i3; i7++) {
            int i8 = (((i6 << 8) | (i6 >> 8)) & ExifInterface.COLOR_SPACE_UNCALIBRATED) ^ (bArr[i7] & 255);
            int i9 = i8 ^ (((i8 & 255) >> 4) & ExifInterface.COLOR_SPACE_UNCALIBRATED);
            int i10 = i9 ^ ((i9 << 12) & ExifInterface.COLOR_SPACE_UNCALIBRATED);
            i6 = i10 ^ (((i10 & 255) << 5) & ExifInterface.COLOR_SPACE_UNCALIBRATED);
        }
        return ByteUtil.intToTwoBytes(i6);
    }

    private float[] getBalanceSoundGain() {
        DeviceInfo currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
        if (currentDeviceInfo == null) {
            return EqConstant.Balance_Sound;
        }
        if (currentDeviceInfo.getProductId() == Product.BOOM_211.getProductId()) {
            return EqConstant.Balance_Soundbt;
        }
        return currentDeviceInfo.getProductId() == Product.BOOM_311.getProductId() ? EqConstant.Balance_Sound_311 : EqConstant.Balance_Sound;
    }

    public static synchronized EqModelImpl getInstance() {
        EqModelImpl eqModelImpl;
        try {
            if (sInstance == null) {
                sInstance = new EqModelImpl();
            }
            eqModelImpl = sInstance;
            eqModelImpl.refCount++;
        } catch (Throwable th) {
            throw th;
        }
        return eqModelImpl;
    }

    private float[] getSignatureSoundGain() {
        DeviceInfo currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
        if (currentDeviceInfo == null) {
            return EqConstant.Signature_Sound;
        }
        if (currentDeviceInfo.getProductId() == Product.BOOM_211.getProductId()) {
            return EqConstant.Signature_SoundBT;
        }
        return currentDeviceInfo.getProductId() == Product.BOOM_311.getProductId() ? EqConstant.Signature_Sound_311 : EqConstant.Signature_Sound;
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
    public static /* synthetic */ void lambda$getEqData$1(String str, EqPreset eqPreset, EqModel.IEqInfoEntityCallback iEqInfoEntityCallback) {
        AppDatabase appDatabase = (AppDatabase) m2.a.n(ContextUtil.getAppContext(), AppDatabase.class, Constant.APP_DATABASE_NAME).a();
        EqInfoEntity eqInfo = appDatabase.eqInfoDao().getEqInfo(str, eqPreset.getValue());
        appDatabase.close();
        if (eqInfo != null) {
            iEqInfoEntityCallback.onResult(eqInfo);
        } else {
            iEqInfoEntityCallback.onFail();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(RemoteEqSetting remoteEqSetting) {
        if (remoteEqSetting == null) {
            return;
        }
        Log.i(TAG, "getEqDataFromDevice: " + ((int) remoteEqSetting.getMode()));
        if (remoteEqSetting.getMode() < 6) {
            EqInfo eqInfo = new EqInfo();
            eqInfo.setEqPreset(EqPreset.valueOf(remoteEqSetting.getMode()));
            byte[] gains = remoteEqSetting.getGains();
            float[] fArr = new float[10];
            for (int i3 = 0; i3 < 10; i3++) {
                fArr[i3] = gains[i3];
                e.e(new Object[0]);
            }
            eqInfo.setGain(fArr);
            notifyEqInfo(eqInfo);
            LogUtil.info(TAG, "wrongs7");
            return;
        }
        final EqPreset eqPresetValueOf = EqPreset.valueOf(remoteEqSetting.getMode());
        EqPreset eqPreset = EqPreset.Balance_Sound;
        if (eqPresetValueOf == eqPreset) {
            EqInfo eqInfo2 = new EqInfo();
            eqInfo2.setEqPreset(eqPreset);
            eqInfo2.setFreq(EqConstant.DEFAULT_FREQ);
            eqInfo2.setGain(EqConstant.Balance_Soundbt);
            notifyEqInfo(eqInfo2);
            return;
        }
        EqPreset eqPreset2 = EqPreset.Signature_Sound;
        if (eqPresetValueOf != eqPreset2) {
            getEqData(eqPresetValueOf, new EqModel.IEqInfoEntityCallback() { // from class: com.yscoco.kanha.model.EqModelImpl.2
                @Override // com.yscoco.kanha.model.EqModel.IEqInfoEntityCallback
                public void onFail() {
                    EqInfo eqInfo3 = new EqInfo();
                    eqInfo3.setEqPreset(eqPresetValueOf);
                    eqInfo3.setFreq(EqConstant.DEFAULT_FREQ);
                    eqInfo3.setGain(EqConstant.DEFAULT_GAIN);
                    EqModelImpl.this.notifyEqInfo(eqInfo3);
                    LogUtil.info(EqModelImpl.TAG, "wrongs9");
                }

                @Override // com.yscoco.kanha.model.EqModel.IEqInfoEntityCallback
                public void onResult(EqInfoEntity eqInfoEntity) {
                    EqInfo eqInfo3 = new EqInfo();
                    eqInfo3.setEqPreset(eqPresetValueOf);
                    int[] iArr = EqConstant.DEFAULT_FREQ;
                    eqInfo3.setFreq(iArr);
                    int length = iArr.length;
                    float[] fArr2 = new float[length];
                    for (int i6 = 0; i6 < length; i6++) {
                        fArr2[i6] = eqInfoEntity.getGain().get(i6).floatValue();
                    }
                    eqInfo3.setGain(fArr2);
                    EqModelImpl.this.notifyEqInfo(eqInfo3);
                    LogUtil.info(EqModelImpl.TAG, "wrongs11");
                }
            });
            return;
        }
        EqInfo eqInfo3 = new EqInfo();
        eqInfo3.setEqPreset(eqPreset2);
        eqInfo3.setFreq(EqConstant.DEFAULT_FREQ);
        eqInfo3.setGain(EqConstant.Signature_SoundBT);
        notifyEqInfo(eqInfo3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$saveEqData$2(String str, EqPreset eqPreset, int[] iArr, float[] fArr) {
        AppDatabase appDatabase = (AppDatabase) m2.a.n(ContextUtil.getAppContext(), AppDatabase.class, Constant.APP_DATABASE_NAME).a();
        EqInfoEntity eqInfoEntity = new EqInfoEntity();
        eqInfoEntity.setDeviceTag(str);
        eqInfoEntity.setCustomIndex(eqPreset.getValue());
        eqInfoEntity.setName(eqPreset.name());
        eqInfoEntity.setFreq((List) Arrays.stream(iArr).boxed().collect(Collectors.toList()));
        ArrayList arrayList = new ArrayList();
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
        }
        eqInfoEntity.setGain(arrayList);
        appDatabase.eqInfoDao().addEqInfo(eqInfoEntity);
        appDatabase.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyEqInfo(EqInfo eqInfo) {
        this.lastEqInfo = eqInfo;
        if (this.eqInfoCallbacks.isEmpty()) {
            return;
        }
        Iterator<EqModel.IDataCallback<EqInfo>> it = this.eqInfoCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onResult(eqInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseCustomData(byte[] bArr) {
        if (bArr == null || bArr.length == 0 || bArr[0] != 16) {
            return;
        }
        LogUtil.info(TAG, "正在处理 " + ByteUtil.bytesToHexString(bArr));
        byte b3 = bArr[1];
        if (b3 == 0) {
            EqInfo eqInfo = new EqInfo();
            EqPreset eqPreset = EqPreset.Signature_Sound;
            eqInfo.setEqPreset(eqPreset);
            eqInfo.setFreq(EqConstant.DEFAULT_FREQ);
            if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() == Product.BOOM_311.getProductId()) {
                eqInfo.setGain(EqConstant.Signature_Sound_311);
            } else {
                eqInfo.setGain(EqConstant.Signature_Sound);
            }
            saveLastCheckedEqPreset(eqPreset);
            notifyEqInfo(eqInfo);
            LogUtil.info(TAG, "正在处理signature ");
            return;
        }
        if (b3 != 1) {
            return;
        }
        EqInfo eqInfo2 = new EqInfo();
        EqPreset eqPreset2 = EqPreset.Balance_Sound;
        eqInfo2.setEqPreset(eqPreset2);
        eqInfo2.setFreq(EqConstant.DEFAULT_FREQ);
        if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() == Product.BOOM_311.getProductId()) {
            eqInfo2.setGain(EqConstant.Balance_Sound_311);
        } else {
            eqInfo2.setGain(EqConstant.Balance_Sound);
        }
        notifyEqInfo(eqInfo2);
        saveLastCheckedEqPreset(eqPreset2);
        LogUtil.info(TAG, "正在处理balance ");
    }

    private void restoreEqInfoFromCache() {
        final EqPreset checkedEqPreset = getCheckedEqPreset();
        EqPreset eqPreset = EqPreset.Balance_Sound;
        if (checkedEqPreset == eqPreset) {
            EqInfo eqInfo = new EqInfo();
            eqInfo.setEqPreset(eqPreset);
            eqInfo.setFreq(EqConstant.DEFAULT_FREQ);
            eqInfo.setGain(getBalanceSoundGain());
            notifyEqInfo(eqInfo);
            return;
        }
        EqPreset eqPreset2 = EqPreset.Signature_Sound;
        if (checkedEqPreset == eqPreset2) {
            EqInfo eqInfo2 = new EqInfo();
            eqInfo2.setEqPreset(eqPreset2);
            eqInfo2.setFreq(EqConstant.DEFAULT_FREQ);
            eqInfo2.setGain(getSignatureSoundGain());
            notifyEqInfo(eqInfo2);
            return;
        }
        if (checkedEqPreset.getValue() >= 6) {
            getEqData(checkedEqPreset, new EqModel.IEqInfoEntityCallback() { // from class: com.yscoco.kanha.model.EqModelImpl.11
                @Override // com.yscoco.kanha.model.EqModel.IEqInfoEntityCallback
                public void onFail() {
                    EqInfo eqInfo3 = new EqInfo();
                    eqInfo3.setEqPreset(checkedEqPreset);
                    eqInfo3.setFreq(EqConstant.DEFAULT_FREQ);
                    eqInfo3.setGain(EqConstant.DEFAULT_GAIN);
                    EqModelImpl.this.notifyEqInfo(eqInfo3);
                }

                @Override // com.yscoco.kanha.model.EqModel.IEqInfoEntityCallback
                public void onResult(EqInfoEntity eqInfoEntity) {
                    EqInfo eqInfo3 = new EqInfo();
                    eqInfo3.setEqPreset(checkedEqPreset);
                    int[] iArr = EqConstant.DEFAULT_FREQ;
                    eqInfo3.setFreq(iArr);
                    int length = iArr.length;
                    float[] fArr = new float[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        fArr[i3] = eqInfoEntity.getGain().get(i3).floatValue();
                    }
                    eqInfo3.setGain(fArr);
                    EqModelImpl.this.notifyEqInfo(eqInfo3);
                }
            });
            return;
        }
        EqInfo eqInfo3 = new EqInfo();
        eqInfo3.setEqPreset(checkedEqPreset);
        eqInfo3.setFreq(EqConstant.DEFAULT_FREQ);
        eqInfo3.setGain(EqConstant.DEFAULT_GAIN);
        notifyEqInfo(eqInfo3);
    }

    @Override // com.yscoco.kanha.model.EqModel
    public EqPreset getCheckedEqPreset() {
        String currentMac = DeviceManager.getInstance().getCurrentMac();
        return !BluetoothUtil.isBluetoothAddress(currentMac) ? EqPreset.NATURE : EqPreset.valueOf(SpUtil.getInstance().getInt(SpConstant.getEqCheckedSpKey(currentMac), EqPreset.NATURE.getValue()));
    }

    @Override // com.yscoco.kanha.model.EqModel
    public void getEqData(EqPreset eqPreset, EqModel.IEqInfoEntityCallback iEqInfoEntityCallback) {
        String currentMac = DeviceManager.getInstance().getCurrentMac();
        if (BluetoothUtil.isBluetoothAddress(currentMac)) {
            new Thread(new l(currentMac, eqPreset, iEqInfoEntityCallback, 7)).start();
        }
    }

    @Override // com.yscoco.kanha.model.EqModel
    public void getEqDataFromDevice() {
        if (!isBlueturn() && !isCustom()) {
            byte[] bArr = {16};
            LogUtil.info(TAG, "SEND " + ByteUtil.bytesToHexString(bArr));
            CommandBase commandBaseBuildCustomCmd = CommandBuilder.buildCustomCmd(bArr);
            RCSPController rCSPController = this.controller;
            rCSPController.sendRcspCommand(rCSPController.getUsingDevice(), commandBaseBuildCustomCmd, new RcspCommandCallback() { // from class: com.yscoco.kanha.model.EqModelImpl.8
                @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
                public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    CustomCmd customCmd = (CustomCmd) commandBase;
                    customCmd.setParam(new CustomParam(new byte[0]));
                    customCmd.setStatus(0);
                    EqModelImpl.this.controller.sendRcspResponse(bluetoothDevice, customCmd);
                    e.e("发送自定义BALANCE指令成功");
                }

                @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
                public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                }
            });
            RCSPController rCSPController2 = this.controller;
            rCSPController2.getEqInfo(rCSPController2.getUsingDevice(), new OnRcspActionCallback<Boolean>() { // from class: com.yscoco.kanha.model.EqModelImpl.9
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    LogUtil.info(EqModelImpl.TAG, "getEqDataFromDevice onError " + baseError.getMessage());
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                    LogUtil.info(EqModelImpl.TAG, "getEqDataFromDevice onSuccess");
                }
            });
        }
        if (isBlueturn()) {
            SDKUtils.getInstance().getDeviceCommManager().getDeviceEqSetting().f(this.remoteEqSettingObserver);
        }
    }

    @Override // com.yscoco.kanha.model.EqModel
    public void getEqInfo() {
        if (this.lastEqInfo == null) {
            restoreEqInfoFromCache();
        }
        getEqDataFromDevice();
    }

    public float[] getGain(byte[] bArr) {
        float[] fArr = new float[EqConstant.DEFAULT_FREQ.length];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            if (i3 >= 6 && i3 <= 15) {
                int i6 = i3 - 6;
                float f = bArr[i3];
                fArr[i6] = f;
                fArr[i6] = f - 10.0f;
            }
        }
        return fArr;
    }

    @Override // com.yscoco.kanha.model.EqModel
    public void onClean() {
        synchronized (EqModelImpl.class) {
            try {
                int i3 = this.refCount - 1;
                this.refCount = i3;
                if (i3 > 0) {
                    return;
                }
                this.controller.removeBTRcspEventCallback(this);
                DeviceManager.getInstance().removeDeviceEventListener(this.iDeviceEventListener);
                SDKUtils.getInstance().getDeviceCommManager().getDeviceEqSetting().j(this.remoteEqSettingObserver);
                this.eqInfoCallbacks.clear();
                this.remoteEqObserved = false;
                this.lastEqInfo = null;
                sInstance = null;
                this.refCount = 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onEqChange(BluetoothDevice bluetoothDevice, com.jieli.bluetooth.bean.device.eq.EqInfo eqInfo) {
        EqPreset checkedEqPreset = getCheckedEqPreset();
        EqPreset eqPreset = EqPreset.Balance_Sound;
        if (checkedEqPreset == eqPreset) {
            EqInfo eqInfo2 = new EqInfo();
            eqInfo2.setEqPreset(eqPreset);
            eqInfo2.setFreq(EqConstant.DEFAULT_FREQ);
            if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() == Product.BOOM_211.getProductId()) {
                eqInfo2.setGain(EqConstant.Balance_Soundbt);
            } else if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() == Product.BOOM_311.getProductId()) {
                eqInfo2.setGain(EqConstant.Balance_Sound_311);
            } else {
                eqInfo2.setGain(EqConstant.Balance_Sound);
            }
            notifyEqInfo(eqInfo2);
            return;
        }
        EqPreset checkedEqPreset2 = getCheckedEqPreset();
        EqPreset eqPreset2 = EqPreset.Signature_Sound;
        if (checkedEqPreset2 == eqPreset2) {
            EqInfo eqInfo3 = new EqInfo();
            eqInfo3.setEqPreset(eqPreset2);
            eqInfo3.setFreq(EqConstant.DEFAULT_FREQ);
            if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() == Product.BOOM_211.getProductId()) {
                eqInfo3.setGain(EqConstant.Signature_SoundBT);
            } else if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() == Product.BOOM_311.getProductId()) {
                eqInfo3.setGain(EqConstant.Signature_Sound_311);
            } else {
                eqInfo3.setGain(EqConstant.Signature_Sound);
            }
            notifyEqInfo(eqInfo3);
            return;
        }
        LogUtil.info(TAG, "onEqChange = " + eqInfo);
        if (eqInfo.getMode() >= 6) {
            final EqPreset checkedEqPreset3 = getCheckedEqPreset();
            getEqData(checkedEqPreset3, new EqModel.IEqInfoEntityCallback() { // from class: com.yscoco.kanha.model.EqModelImpl.10
                @Override // com.yscoco.kanha.model.EqModel.IEqInfoEntityCallback
                public void onFail() {
                    EqInfo eqInfo4 = new EqInfo();
                    eqInfo4.setEqPreset(checkedEqPreset3);
                    eqInfo4.setFreq(EqConstant.DEFAULT_FREQ);
                    eqInfo4.setGain(EqConstant.DEFAULT_GAIN);
                    EqModelImpl.this.notifyEqInfo(eqInfo4);
                    LogUtil.info(EqModelImpl.TAG, "wrongs12");
                }

                @Override // com.yscoco.kanha.model.EqModel.IEqInfoEntityCallback
                public void onResult(EqInfoEntity eqInfoEntity) {
                    EqInfo eqInfo4 = new EqInfo();
                    eqInfo4.setEqPreset(checkedEqPreset3);
                    int[] iArr = EqConstant.DEFAULT_FREQ;
                    eqInfo4.setFreq(iArr);
                    int length = iArr.length;
                    float[] fArr = new float[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        fArr[i3] = eqInfoEntity.getGain().get(i3).floatValue();
                    }
                    eqInfo4.setGain(fArr);
                    EqModelImpl.this.notifyEqInfo(eqInfo4);
                    LogUtil.info(EqModelImpl.TAG, "wrongs16");
                }
            });
            return;
        }
        EqPreset eqPresetValueOf = EqPreset.valueOf(eqInfo.getMode());
        EqInfo eqInfo4 = new EqInfo();
        eqInfo4.setEqPreset(eqPresetValueOf);
        eqInfo4.setFreq(eqInfo.getFreqs());
        int count = eqInfo.getCount();
        float[] fArr = new float[count];
        for (int i3 = 0; i3 < count; i3++) {
            fArr[i3] = eqInfo.getValue()[i3];
        }
        eqInfo4.setGain(fArr);
        notifyEqInfo(eqInfo4);
        LogUtil.info(TAG, "wrongs10");
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onEqPresetChange(BluetoothDevice bluetoothDevice, EqPresetInfo eqPresetInfo) {
        LogUtil.info(TAG, "onEqPresetChange = " + eqPresetInfo);
        this.mEqPresetInfo = eqPresetInfo;
    }

    @Override // com.yscoco.kanha.model.EqModel
    public void removeEqInfoListener(EqModel.IDataCallback<EqInfo> iDataCallback) {
        if (iDataCallback == null) {
            return;
        }
        this.eqInfoCallbacks.remove(iDataCallback);
    }

    @Override // com.yscoco.kanha.model.EqModel
    public void saveEqData(final EqPreset eqPreset, final int[] iArr, final float[] fArr) {
        final String currentMac = DeviceManager.getInstance().getCurrentMac();
        DeviceManager.getInstance().getCurrentDeviceInfo();
        if (BluetoothUtil.isBluetoothAddress(currentMac)) {
            new Thread(new Runnable() { // from class: com.yscoco.kanha.model.b
                @Override // java.lang.Runnable
                public final void run() {
                    EqModelImpl.lambda$saveEqData$2(currentMac, eqPreset, iArr, fArr);
                }
            }).start();
        }
    }

    @Override // com.yscoco.kanha.model.EqModel
    public void saveLastCheckedEqPreset(EqPreset eqPreset) {
        String currentMac = DeviceManager.getInstance().getCurrentMac();
        if (BluetoothUtil.isBluetoothAddress(currentMac)) {
            SpUtil.getInstance().putInt(SpConstant.getEqCheckedSpKey(currentMac), eqPreset.getValue());
        }
    }

    @Override // com.yscoco.kanha.model.EqModel
    public void setEqData(EqPreset eqPreset) {
        if (eqPreset == EqPreset.Balance_Sound) {
            byte[] bArr = {16, 1};
            LogUtil.info(TAG, "SEND " + ByteUtil.bytesToHexString(bArr));
            CommandBase commandBaseBuildCustomCmd = CommandBuilder.buildCustomCmd(bArr);
            RCSPController rCSPController = this.controller;
            rCSPController.sendRcspCommand(rCSPController.getUsingDevice(), commandBaseBuildCustomCmd, new RcspCommandCallback() { // from class: com.yscoco.kanha.model.EqModelImpl.3
                @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
                public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    CustomCmd customCmd = (CustomCmd) commandBase;
                    customCmd.setParam(new CustomParam(new byte[0]));
                    customCmd.setStatus(0);
                    EqModelImpl.this.controller.sendRcspResponse(bluetoothDevice, customCmd);
                    e.e("发送自定义BALANCE指令成功");
                }

                @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
                public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                }
            });
        }
        if (eqPreset == EqPreset.Signature_Sound) {
            byte[] bArr2 = {16, 0};
            LogUtil.info(TAG, "SEND " + ByteUtil.bytesToHexString(bArr2));
            final CommandBase commandBaseBuildCustomCmd2 = CommandBuilder.buildCustomCmd(bArr2);
            RCSPController rCSPController2 = this.controller;
            rCSPController2.sendRcspCommand(rCSPController2.getUsingDevice(), commandBaseBuildCustomCmd2, new RcspCommandCallback() { // from class: com.yscoco.kanha.model.EqModelImpl.4
                @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
                public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    commandBaseBuildCustomCmd2.setStatus(0);
                    EqModelImpl.this.controller.sendRcspResponse(bluetoothDevice, commandBaseBuildCustomCmd2);
                    e.e("发送自定义signature指令成功");
                }

                @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
                public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                }
            });
        }
    }

    @Override // com.yscoco.kanha.model.EqModel
    public void setEqData2(EqPreset eqPreset) {
        if (eqPreset == EqPreset.Balance_Sound) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new EqRequest((byte) 7, 1, 1, -1, -2, -7, -6, 11, 8, 6, -1));
        }
        if (eqPreset == EqPreset.Signature_Sound) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new EqRequest((byte) 6, 2, 5, 8, 0, -7, -6, 11, 8, 6, -1));
        }
    }

    @Override // com.yscoco.kanha.model.EqModel
    public void setEqDataToDevice(int[] iArr, float[] fArr, EqPreset eqPreset) {
        com.jieli.bluetooth.bean.device.eq.EqInfo eqInfo = new com.jieli.bluetooth.bean.device.eq.EqInfo();
        eqInfo.setFreqs(iArr);
        int length = fArr.length;
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            bArr[i3] = (byte) Math.round(fArr[i3]);
        }
        eqInfo.setMode(6);
        eqInfo.setValue(bArr);
        LogUtil.info(TAG, "setEqDataToDevice = " + eqInfo);
        RCSPController rCSPController = this.controller;
        rCSPController.configEqInfo(rCSPController.getUsingDevice(), eqInfo, new OnRcspActionCallback<Boolean>() { // from class: com.yscoco.kanha.model.EqModelImpl.5
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                LogUtil.info(EqModelImpl.TAG, "configEqInfo onError");
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                LogUtil.info(EqModelImpl.TAG, "configEqInfo onSuccess");
            }
        });
        if (isBlueturn()) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new EqRequest((byte) eqPreset.getValue(), bArr));
        }
    }

    @Override // com.yscoco.kanha.model.EqModel
    public void setEqInfoListener(EqModel.IDataCallback<EqInfo> iDataCallback) {
        EqInfo eqInfo;
        if (iDataCallback != null && !this.eqInfoCallbacks.contains(iDataCallback)) {
            this.eqInfoCallbacks.add(iDataCallback);
        }
        if (iDataCallback != null && (eqInfo = this.lastEqInfo) != null) {
            iDataCallback.onResult(eqInfo);
        }
        if (!isBlueturn() || this.remoteEqObserved) {
            return;
        }
        SDKUtils.getInstance().getDeviceCommManager().getDeviceEqSetting().f(this.remoteEqSettingObserver);
        this.remoteEqObserved = true;
    }

    @Override // com.yscoco.kanha.model.EqModel
    public void setEqPreset(final EqPreset eqPreset) {
        saveLastCheckedEqPreset(eqPreset);
        com.jieli.bluetooth.bean.device.eq.EqInfo eqInfo = new com.jieli.bluetooth.bean.device.eq.EqInfo();
        eqInfo.setFreqs(EqConstant.DEFAULT_FREQ);
        int value = eqPreset.getValue();
        LogUtil.info(TAG, "setEqDataToDevice = 1" + value);
        if (!isBlueturn() && !isCustom()) {
            if (value >= 6) {
                value = 0;
            }
            eqInfo.setMode(value);
            RCSPController rCSPController = this.controller;
            rCSPController.configEqInfo(rCSPController.getUsingDevice(), eqInfo, new OnRcspActionCallback<Boolean>() { // from class: com.yscoco.kanha.model.EqModelImpl.6
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    LogUtil.info(EqModelImpl.TAG, "configEqInfo onError");
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                    LogUtil.info(EqModelImpl.TAG, "configEqInfo onSuccess");
                }
            });
            return;
        }
        if (isBlueturn()) {
            byte[] bArr = new byte[10];
            switch (AnonymousClass12.$SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[eqPreset.ordinal()]) {
                case 1:
                    bArr = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
                    break;
                case 2:
                    bArr = new byte[]{-2, 0, 2, 4, -2, -2, 0, 0, 4, 4};
                    break;
                case 3:
                    bArr = new byte[]{3, 1, 0, -2, -4, -4, -2, 0, 1, 2};
                    break;
                case 4:
                    bArr = new byte[]{0, 8, 8, 4, 0, 0, 0, 0, 2, 2};
                    break;
                case 5:
                    bArr = new byte[]{0, 0, 0, 4, 4, 4, 0, 2, 3, 4};
                    break;
                case 6:
                    bArr = new byte[]{-2, 0, 0, 2, 2, 0, 0, 0, 4, 4};
                    break;
            }
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(EqRequest.PresetEqRequest((byte) eqPreset.getValue(), bArr));
            if (eqPreset.getValue() >= 6) {
                getEqData(eqPreset, new EqModel.IEqInfoEntityCallback() { // from class: com.yscoco.kanha.model.EqModelImpl.7
                    @Override // com.yscoco.kanha.model.EqModel.IEqInfoEntityCallback
                    public void onFail() {
                    }

                    @Override // com.yscoco.kanha.model.EqModel.IEqInfoEntityCallback
                    public void onResult(EqInfoEntity eqInfoEntity) {
                        SDKUtils.getInstance().getDeviceCommManager().sendRequest(new EqRequest((byte) eqPreset.getValue(), EqModelImpl.convert(eqInfoEntity.getGain())));
                    }
                });
            }
        }
    }
}
