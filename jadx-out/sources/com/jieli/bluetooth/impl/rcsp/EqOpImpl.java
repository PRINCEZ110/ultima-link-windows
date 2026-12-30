package com.jieli.bluetooth.impl.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.AttrBean;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.GetSysInfoCmd;
import com.jieli.bluetooth.bean.device.eq.DynamicLimiterParam;
import com.jieli.bluetooth.bean.device.eq.EqInfo;
import com.jieli.bluetooth.bean.device.eq.ReverberationParam;
import com.jieli.bluetooth.bean.device.hearing.HearingAssistInfo;
import com.jieli.bluetooth.bean.device.hearing.HearingFrequenciesInfo;
import com.jieli.bluetooth.bean.device.hearing.HearingFrequencyInfo;
import com.jieli.bluetooth.bean.response.SysInfoResponse;
import com.jieli.bluetooth.interfaces.rcsp.IEqOp;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.CommonResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommandBuilder;
import com.jieli.bluetooth.utils.JL_Log;

/* JADX INFO: loaded from: classes.dex */
class EqOpImpl extends MusicControlImpl implements IEqOp {
    public EqOpImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public void configEqInfo(BluetoothDevice bluetoothDevice, EqInfo eqInfo, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (eqInfo != null) {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetEqValueCmd(eqInfo.isDynamic(), (byte) eqInfo.getMode(), eqInfo.getValue()), new BooleanRcspActionCallback("configEqInfo", onRcspActionCallback));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public void getEqInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetEqPresetAndEqValueCmd(), new BooleanRcspActionCallback("getEqInfo", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public void getExpandDataInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetFixedLenDataCmd(), new BooleanRcspActionCallback("getExpandDataInfo", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public void getHearingAssistInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<HearingAssistInfo> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetHearingAssistInfo(), new CustomRcspActionCallback("getHearingAssistInfo", onRcspActionCallback, new CommonResponseParser<HearingAssistInfo>() { // from class: com.jieli.bluetooth.impl.rcsp.EqOpImpl.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public HearingAssistInfo obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                SysInfoResponse sysInfoResponse = (SysInfoResponse) ((GetSysInfoCmd) commandBase).getResponse();
                if (sysInfoResponse.getFunction() != -1 || sysInfoResponse.getAttrs() == null) {
                    return null;
                }
                for (AttrBean attrBean : sysInfoResponse.getAttrs()) {
                    byte[] attrData = attrBean.getAttrData();
                    if (attrData != 0 && attrData.length != 0 && attrBean.getType() == 20 && attrData.length > 3) {
                        int i3 = 0;
                        char c2 = attrData[0];
                        int iBytesToInt = CHexConver.bytesToInt(attrData[1], attrData[2]);
                        if (c2 == 'P' && iBytesToInt == attrData.length - 3) {
                            HearingAssistInfo hearingAssistInfo = new HearingAssistInfo();
                            hearingAssistInfo.setVersion(attrData[3]);
                            int i6 = attrData[4];
                            hearingAssistInfo.setChannels(i6);
                            int i7 = i6 * 2;
                            int length = attrData.length - 5;
                            if (i7 <= length) {
                                byte[] bArr = new byte[length];
                                System.arraycopy(attrData, 5, bArr, 0, length);
                                int[] iArr = new int[i6];
                                int i8 = 0;
                                while (i3 < i7) {
                                    iArr[i8] = CHexConver.bytesToInt(bArr[i3], bArr[i3 + 1]);
                                    i3 += 2;
                                    i8++;
                                }
                                hearingAssistInfo.setFrequencies(iArr);
                                return hearingAssistInfo;
                            }
                            JL_Log.d(EqOpImpl.this.tag, "getHearingAssistInfo", "Not enough data : " + i7 + ", " + length);
                        }
                    }
                }
                return null;
            }
        }));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public void setDynamicLimiterParameter(BluetoothDevice bluetoothDevice, DynamicLimiterParam dynamicLimiterParam, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (dynamicLimiterParam != null) {
            setExpandDataInfo(bluetoothDevice, 2, dynamicLimiterParam.toData(), onRcspActionCallback);
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097, "DynamicLimiterParam is null."));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public void setExpandDataInfo(BluetoothDevice bluetoothDevice, int i3, byte[] bArr, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetFixedLenDataCmd(i3, bArr), new BooleanRcspActionCallback("setExpandDataInfo", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public void setHearingAssistFrequencies(BluetoothDevice bluetoothDevice, HearingFrequenciesInfo hearingFrequenciesInfo, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (hearingFrequenciesInfo != null) {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetHearingAssistFrequencies(hearingFrequenciesInfo), new BooleanRcspActionCallback("setHearingAssistFrequencies", onRcspActionCallback));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public void setHearingAssistFrequency(BluetoothDevice bluetoothDevice, HearingFrequencyInfo hearingFrequencyInfo, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (hearingFrequencyInfo != null) {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetHearingAssistFrequency(hearingFrequencyInfo), new BooleanRcspActionCallback("setHearingAssistFrequency", onRcspActionCallback));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public void setReverberationParameter(BluetoothDevice bluetoothDevice, ReverberationParam reverberationParam, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (reverberationParam != null) {
            setExpandDataInfo(bluetoothDevice, 1, reverberationParam.toData(), onRcspActionCallback);
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public void stopHearingAssistFitting(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetHearingAssistFrequency(new HearingFrequencyInfo().setChannel(0).setFrequency(0).setLeftChannelSwitch(false).setRightChannelSwitch(false)), new BooleanRcspActionCallback("stopHearingAssistFitting", onRcspActionCallback));
    }
}
