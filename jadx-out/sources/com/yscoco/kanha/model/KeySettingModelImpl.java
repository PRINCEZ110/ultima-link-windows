package com.yscoco.kanha.model;

import android.bluetooth.BluetoothDevice;
import androidx.lifecycle.z;
import com.bluetrum.devicemanager.DeviceCommManager;
import com.bluetrum.devicemanager.cmd.Request;
import com.bluetrum.devicemanager.cmd.request.DeviceInfoRequest;
import com.bluetrum.devicemanager.cmd.request.KeyCaseRequest;
import com.bluetrum.devicemanager.cmd.request.KeyRequest;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.custom.CustomCmd;
import com.jieli.bluetooth.bean.parameter.CustomParam;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;
import com.jieli.bluetooth.impl.rcsp.RCSPController;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.utils.CommandBuilder;
import com.yscoco.kanha.constant.DeviceChip;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.constant.protocol.DeviceSide;
import com.yscoco.kanha.constant.protocol.UiAction;
import com.yscoco.kanha.constant.protocol.UiActionBT;
import com.yscoco.kanha.constant.protocol.UiFunction;
import com.yscoco.kanha.constant.protocol.UiFunctionBT;
import com.yscoco.kanha.data.UiInfo;
import com.yscoco.kanha.data.UiInfoBT;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.sdk.SDKUtils;
import com.yscoco.lib.util.LogUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class KeySettingModelImpl implements KeySettingModel {
    private final String TAG = "KeySettingModelImpl";
    private final RCSPController controller = RCSPController.getInstance();
    z observer = new z() { // from class: com.yscoco.kanha.model.KeySettingModelImpl.1
        @Override // androidx.lifecycle.z
        public void onChanged(Map<Integer, Integer> map) {
            LogUtil.info("KeySettingModelImpl", "deviceKeySettings: " + map);
            if (map == null) {
                return;
            }
            UiInfoBT uiInfoBT = new UiInfoBT();
            UiActionBT[] uiActionBTArrValues = UiActionBT.values();
            ArrayList arrayList = new ArrayList(uiActionBTArrValues.length);
            for (UiActionBT uiActionBT : uiActionBTArrValues) {
                Objects.requireNonNull(uiActionBT);
                arrayList.add(uiActionBT);
            }
            uiInfoBT.setUiActionList(Collections.unmodifiableList(arrayList));
            UiFunctionBT[] uiFunctionBTArrValues = UiFunctionBT.values();
            ArrayList arrayList2 = new ArrayList(uiFunctionBTArrValues.length);
            for (UiFunctionBT uiFunctionBT : uiFunctionBTArrValues) {
                Objects.requireNonNull(uiFunctionBT);
                arrayList2.add(uiFunctionBT);
            }
            uiInfoBT.setUiFunctionList(Collections.unmodifiableList(arrayList2));
            uiInfoBT.setLeftOneClickFunction(UiFunctionBT.valueOf(map.get(1).intValue()));
            uiInfoBT.setLeftTwoClickFunction(UiFunctionBT.valueOf(map.get(3).intValue()));
            uiInfoBT.setLeftThreeClickFunction(UiFunctionBT.valueOf(map.get(5).intValue()));
            uiInfoBT.setLeftLongClickFunction(UiFunctionBT.valueOf(map.get(7).intValue()));
            uiInfoBT.setRightOneClickFunction(UiFunctionBT.valueOf(map.get(2).intValue()));
            uiInfoBT.setRightTwoClickFunction(UiFunctionBT.valueOf(map.get(4).intValue()));
            uiInfoBT.setRightThreeClickFunction(UiFunctionBT.valueOf(map.get(6).intValue()));
            uiInfoBT.setRightLongClickFunction(UiFunctionBT.valueOf(map.get(8).intValue()));
            if (KeySettingModelImpl.this.uiInfoBTListener != null) {
                KeySettingModelImpl.this.uiInfoBTListener.onResult(uiInfoBT);
            }
        }
    };
    z observerCase = new z() { // from class: com.yscoco.kanha.model.KeySettingModelImpl.2
        @Override // androidx.lifecycle.z
        public void onChanged(Map<Integer, Object> map) {
            LogUtil.info("KeySettingModelImpl", "deviceCaseKeySettings: " + map);
            if (map == null) {
                return;
            }
            UiInfoBT uiInfoBT = new UiInfoBT();
            UiActionBT[] uiActionBTArrValues = UiActionBT.values();
            ArrayList arrayList = new ArrayList(uiActionBTArrValues.length);
            for (UiActionBT uiActionBT : uiActionBTArrValues) {
                Objects.requireNonNull(uiActionBT);
                arrayList.add(uiActionBT);
            }
            uiInfoBT.setUiActionList(Collections.unmodifiableList(arrayList));
            UiFunctionBT[] uiFunctionBTArrValues = UiFunctionBT.values();
            ArrayList arrayList2 = new ArrayList(uiFunctionBTArrValues.length);
            for (UiFunctionBT uiFunctionBT : uiFunctionBTArrValues) {
                Objects.requireNonNull(uiFunctionBT);
                arrayList2.add(uiFunctionBT);
            }
            uiInfoBT.setUiFunctionList(Collections.unmodifiableList(arrayList2));
            for (Map.Entry<Integer, Object> entry : map.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                Object value = entry.getValue();
                if (value instanceof Map) {
                    Integer num = (Integer) ((Map) value).get(0);
                    if (num != null) {
                        UiFunctionBT uiFunctionBTValueOf = UiFunctionBT.valueOf(num.intValue());
                        if (iIntValue == 1) {
                            uiInfoBT.setCaseOneClickFunction(uiFunctionBTValueOf);
                        } else if (iIntValue == 2) {
                            uiInfoBT.setCaseTwoClickFunction(uiFunctionBTValueOf);
                        } else if (iIntValue == 3) {
                            uiInfoBT.setCaseThreeClickFunction(uiFunctionBTValueOf);
                        } else if (iIntValue == 4) {
                            uiInfoBT.setCaseLongClickFunction(uiFunctionBTValueOf);
                        }
                    }
                } else if (value instanceof Integer) {
                    UiFunctionBT uiFunctionBTValueOf2 = UiFunctionBT.valueOf(((Integer) value).intValue());
                    if (iIntValue == 1) {
                        uiInfoBT.setCaseOneClickFunction(uiFunctionBTValueOf2);
                    } else if (iIntValue == 2) {
                        uiInfoBT.setCaseTwoClickFunction(uiFunctionBTValueOf2);
                    } else if (iIntValue == 3) {
                        uiInfoBT.setCaseThreeClickFunction(uiFunctionBTValueOf2);
                    } else if (iIntValue == 4) {
                        uiInfoBT.setCaseLongClickFunction(uiFunctionBTValueOf2);
                    }
                }
            }
            if (uiInfoBT.getCaseOneClickFunction() == null) {
                uiInfoBT.setCaseOneClickFunction(UiFunctionBT.NONE);
            }
            if (uiInfoBT.getCaseTwoClickFunction() == null) {
                uiInfoBT.setCaseTwoClickFunction(UiFunctionBT.NONE);
            }
            if (uiInfoBT.getCaseThreeClickFunction() == null) {
                uiInfoBT.setCaseThreeClickFunction(UiFunctionBT.NONE);
            }
            if (uiInfoBT.getCaseLongClickFunction() == null) {
                uiInfoBT.setCaseLongClickFunction(UiFunctionBT.NONE);
            }
            if (KeySettingModelImpl.this.uiInfoCaseBTListener != null) {
                KeySettingModelImpl.this.uiInfoCaseBTListener.onResult(uiInfoBT);
            }
        }
    };
    private KeySettingModel.IDataListener<UiInfoBT> uiInfoBTListener;
    private KeySettingModel.IDataListener<UiInfoBT> uiInfoCaseBTListener;
    private KeySettingModel.IDataListener<UiInfo> uiInfoListener;

    /* JADX INFO: renamed from: com.yscoco.kanha.model.KeySettingModelImpl$8, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$com$yscoco$kanha$constant$protocol$DeviceSide;
        static final /* synthetic */ int[] $SwitchMap$com$yscoco$kanha$constant$protocol$UiAction;

        static {
            int[] iArr = new int[DeviceSide.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$DeviceSide = iArr;
            try {
                iArr[DeviceSide.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$DeviceSide[DeviceSide.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[UiAction.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$UiAction = iArr2;
            try {
                iArr2[UiAction.CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiAction[UiAction.DOUBLE_CLICK.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiAction[UiAction.TRIPLE_HIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiAction[UiAction.LONG_PRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealUIInfo(ADVInfoResponse aDVInfoResponse) {
        List<ADVInfoResponse.KeySettings> keySettingsList;
        if (aDVInfoResponse == null || (keySettingsList = aDVInfoResponse.getKeySettingsList()) == null || keySettingsList.isEmpty()) {
            return;
        }
        LogUtil.info("KeySettingModelImpl", keySettingsList.toString());
        UiInfo uiInfo = new UiInfo();
        Product currentProduct = DeviceManager.getInstance().getCurrentProduct();
        if (currentProduct == null) {
            return;
        }
        uiInfo.setUiActionList(currentProduct.getUiActions());
        uiInfo.setUiFunctionList(currentProduct.getUiFunction());
        for (ADVInfoResponse.KeySettings keySettings : keySettingsList) {
            DeviceSide deviceSideValueOf = DeviceSide.valueOf(keySettings.getKeyNum());
            UiAction uiActionValueOf = UiAction.valueOf(keySettings.getAction());
            UiFunction uiFunctionValueOf = UiFunction.valueOf(keySettings.getFunction());
            LogUtil.info("KeySettingModelImpl", "deviceKeySettings2: " + keySettings.getAction() + " " + keySettings.getFunction());
            int i3 = AnonymousClass8.$SwitchMap$com$yscoco$kanha$constant$protocol$DeviceSide[deviceSideValueOf.ordinal()];
            if (i3 == 1) {
                int i6 = AnonymousClass8.$SwitchMap$com$yscoco$kanha$constant$protocol$UiAction[uiActionValueOf.ordinal()];
                if (i6 == 1) {
                    uiInfo.setLeftOneClickFunction(uiFunctionValueOf);
                } else if (i6 == 2) {
                    uiInfo.setLeftTwoClickFunction(uiFunctionValueOf);
                } else if (i6 == 3) {
                    uiInfo.setLeftThreeClickFunction(uiFunctionValueOf);
                } else if (i6 == 4) {
                    uiInfo.setLeftLongClickFunction(uiFunctionValueOf);
                }
            } else if (i3 == 2) {
                int i7 = AnonymousClass8.$SwitchMap$com$yscoco$kanha$constant$protocol$UiAction[uiActionValueOf.ordinal()];
                if (i7 == 1) {
                    uiInfo.setRightOneClickFunction(uiFunctionValueOf);
                } else if (i7 == 2) {
                    uiInfo.setRightTwoClickFunction(uiFunctionValueOf);
                } else if (i7 == 3) {
                    uiInfo.setRightThreeClickFunction(uiFunctionValueOf);
                } else if (i7 == 4) {
                    uiInfo.setRightLongClickFunction(uiFunctionValueOf);
                }
            }
        }
        KeySettingModel.IDataListener<UiInfo> iDataListener = this.uiInfoListener;
        if (iDataListener != null) {
            iDataListener.onResult(uiInfo);
        }
    }

    @Override // com.yscoco.kanha.model.KeySettingModel
    public void getUiInfo() {
        DeviceChip deviceChip = Product.getProductById(DeviceManager.getInstance().getCurrentDeviceInfo().getProductId()).getDeviceChip();
        if (deviceChip == DeviceChip.JL) {
            RCSPController rCSPController = this.controller;
            rCSPController.getDeviceSettingsInfo(rCSPController.getUsingDevice(), 4, new OnRcspActionCallback<ADVInfoResponse>() { // from class: com.yscoco.kanha.model.KeySettingModelImpl.3
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, ADVInfoResponse aDVInfoResponse) {
                    KeySettingModelImpl.this.dealUIInfo(aDVInfoResponse);
                }
            });
        } else if (deviceChip == DeviceChip.BT) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new DeviceInfoRequest((byte) 5));
            SDKUtils.getInstance().getDeviceCommManager().getDeviceKeySettings().f(this.observer);
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new DeviceInfoRequest((byte) 48));
            SDKUtils.getInstance().getDeviceCommManager().getDeviceCaseKeySettings().f(this.observerCase);
        }
    }

    @Override // com.yscoco.kanha.model.KeySettingModel
    public void onClean() {
        SDKUtils.getInstance().getDeviceCommManager().getDeviceKeySettings().j(this.observer);
        SDKUtils.getInstance().getDeviceCommManager().getDeviceCaseKeySettings().j(this.observerCase);
    }

    @Override // com.yscoco.kanha.model.KeySettingModel
    public void reset() {
        CommandBase commandBaseBuildCustomCmd = CommandBuilder.buildCustomCmd(new byte[]{17});
        RCSPController rCSPController = this.controller;
        rCSPController.sendRcspCommand(rCSPController.getUsingDevice(), commandBaseBuildCustomCmd, new RcspCommandCallback() { // from class: com.yscoco.kanha.model.KeySettingModelImpl.6
            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                CustomCmd customCmd = (CustomCmd) commandBase;
                customCmd.setParam(new CustomParam(new byte[0]));
                customCmd.setStatus(0);
                KeySettingModelImpl.this.controller.sendRcspResponse(bluetoothDevice, customCmd);
                LogUtil.info("KeySettingModelImpl", "setUI = " + customCmd);
                KeySettingModelImpl.this.getUiInfo();
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
            }
        });
    }

    @Override // com.yscoco.kanha.model.KeySettingModel
    public void restBt() {
    }

    @Override // com.yscoco.kanha.model.KeySettingModel
    public void setUIbt(DeviceSide deviceSide, UiActionBT uiActionBT, UiFunctionBT uiFunctionBT) {
        LogUtil.info("KeySettingModelImpl", deviceSide + "setUIbt: " + uiActionBT.getValue() + " " + uiFunctionBT.getValue());
        if (deviceSide != DeviceSide.CASE) {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new KeyRequest((byte) uiActionBT.getValue(), (byte) uiFunctionBT.getValue()), new DeviceCommManager.RequestCallback() { // from class: com.yscoco.kanha.model.KeySettingModelImpl.4
                @Override // com.bluetrum.devicemanager.DeviceCommManager.RequestCallback
                public void onComplete(Request request, Object obj) {
                    KeySettingModelImpl.this.getUiInfo();
                }

                @Override // com.bluetrum.devicemanager.DeviceCommManager.RequestCallback
                public void onTimeout(Request request) {
                }
            });
        } else {
            SDKUtils.getInstance().getDeviceCommManager().sendRequest(new KeyCaseRequest((byte) uiActionBT.getValue(), (byte) 2, (byte) uiFunctionBT.getValue(), (byte) 0), new DeviceCommManager.RequestCallback() { // from class: com.yscoco.kanha.model.KeySettingModelImpl.5
                @Override // com.bluetrum.devicemanager.DeviceCommManager.RequestCallback
                public void onComplete(Request request, Object obj) {
                    KeySettingModelImpl.this.getUiInfo();
                }

                @Override // com.bluetrum.devicemanager.DeviceCommManager.RequestCallback
                public void onTimeout(Request request) {
                }
            });
        }
    }

    @Override // com.yscoco.kanha.model.KeySettingModel
    public void setUi(DeviceSide deviceSide, UiAction uiAction, UiFunction uiFunction) {
        ArrayList arrayList = new ArrayList();
        ADVInfoResponse.KeySettings keySettings = new ADVInfoResponse.KeySettings();
        keySettings.setKeyNum(deviceSide.getValue());
        keySettings.setAction(uiAction.getValue());
        keySettings.setFunction(uiFunction.getValue());
        arrayList.add(keySettings);
        setUi(arrayList);
    }

    @Override // com.yscoco.kanha.model.KeySettingModel
    public void setUiInfoBTListener(KeySettingModel.IDataListener<UiInfoBT> iDataListener) {
        this.uiInfoBTListener = iDataListener;
    }

    @Override // com.yscoco.kanha.model.KeySettingModel
    public void setUiInfoCaseBTListener(KeySettingModel.IDataListener<UiInfoBT> iDataListener) {
        this.uiInfoCaseBTListener = iDataListener;
    }

    @Override // com.yscoco.kanha.model.KeySettingModel
    public void setUiInfoListener(KeySettingModel.IDataListener<UiInfo> iDataListener) {
        this.uiInfoListener = iDataListener;
    }

    private void setUi(List<ADVInfoResponse.KeySettings> list) {
        LogUtil.info("KeySettingModelImpl", "setUI = " + list);
        if (Product.getProductById(DeviceManager.getInstance().getCurrentDeviceInfo().getProductId()).getDeviceChip() == DeviceChip.JL) {
            RCSPController.getInstance().configKeySettings(this.controller.getUsingDevice(), list, new OnRcspActionCallback<Integer>() { // from class: com.yscoco.kanha.model.KeySettingModelImpl.7
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    LogUtil.info("KeySettingModelImpl", "setUI onError " + baseError);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, Integer num) {
                    LogUtil.info("KeySettingModelImpl", "setUI onSuccess " + num);
                    KeySettingModelImpl.this.getUiInfo();
                }
            });
        }
    }
}
