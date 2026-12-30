package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.command.tws.GetADVInfoCmd;
import com.jieli.bluetooth.bean.command.tws.NotifyAdvInfoCmd;
import com.jieli.bluetooth.bean.command.tws.RequestAdvOpCmd;
import com.jieli.bluetooth.bean.command.tws.SetADVInfoCmd;
import com.jieli.bluetooth.bean.command.tws.SetDeviceNotifyAdvInfoCmd;
import com.jieli.bluetooth.bean.parameter.GetADVInfoParam;
import com.jieli.bluetooth.bean.parameter.NotifyAdvInfoParam;
import com.jieli.bluetooth.bean.parameter.RequestAdvOpParam;
import com.jieli.bluetooth.bean.parameter.SetADVInfoParam;
import com.jieli.bluetooth.bean.parameter.SetDeviceNotifyAdvInfoParam;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;
import com.jieli.bluetooth.bean.response.SetADVResponse;
import com.jieli.bluetooth.bean.response.SetDeviceNotifyAdvInfoResponse;
import com.jieli.bluetooth.constant.Command;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;
import com.jieli.bluetooth.tool.ParseHelper;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class TwsCmdHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null) {
            return null;
        }
        int opCode = basePacket.getOpCode();
        if (opCode == 192 || opCode == 193 || opCode == 194 || opCode == 195 || opCode == 196) {
            byte[] paramData = basePacket.getParamData();
            int iBytesToInt = 0;
            if (basePacket.getType() == 1) {
                switch (opCode) {
                    case Command.CMD_ADV_SETTINGS /* 192 */:
                        return new SetADVInfoCmd(new SetADVInfoParam(paramData)).setOpCodeSn(basePacket.getOpCodeSn());
                    case Command.CMD_ADV_GET_INFO /* 193 */:
                        if (paramData != null && paramData.length >= 4) {
                            byte[] bArr = new byte[4];
                            System.arraycopy(paramData, 0, bArr, 0, 4);
                            iBytesToInt = CHexConver.bytesToInt(bArr);
                        }
                        return new GetADVInfoCmd(new GetADVInfoParam(iBytesToInt)).setOpCodeSn(basePacket.getOpCodeSn());
                    case 194:
                        NotifyAdvInfoParam notifyAdvInfoParam = new NotifyAdvInfoParam();
                        notifyAdvInfoParam.parseData(paramData);
                        return new NotifyAdvInfoCmd(notifyAdvInfoParam).setOpCodeSn(basePacket.getOpCodeSn());
                    case 195:
                        if (paramData != null && paramData.length > 0) {
                            iBytesToInt = CHexConver.byteToInt(paramData[0]);
                        }
                        return new SetDeviceNotifyAdvInfoCmd(new SetDeviceNotifyAdvInfoParam(iBytesToInt)).setOpCodeSn(basePacket.getOpCodeSn());
                    case 196:
                        if (paramData != null && paramData.length > 0) {
                            iBytesToInt = CHexConver.byteToInt(paramData[0]);
                        }
                        return new RequestAdvOpCmd(new RequestAdvOpParam(iBytesToInt)).setOpCodeSn(basePacket.getOpCodeSn());
                }
            }
            CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, opCode, basePacket.getOpCodeSn());
            int iByteToInt = -1;
            switch (opCode) {
                case Command.CMD_ADV_SETTINGS /* 192 */:
                    if (paramData != null && paramData.length > 0) {
                        iByteToInt = CHexConver.byteToInt(paramData[0]);
                    }
                    SetADVResponse setADVResponse = new SetADVResponse(iByteToInt);
                    setADVResponse.setRawData(paramData);
                    if (command != null) {
                        SetADVInfoCmd setADVInfoCmd = (SetADVInfoCmd) command;
                        setADVInfoCmd.setStatus(basePacket.getStatus());
                        setADVInfoCmd.setResponse(setADVResponse);
                        return setADVInfoCmd;
                    }
                    SetADVInfoCmd setADVInfoCmd2 = new SetADVInfoCmd(new SetADVInfoParam(new byte[0]));
                    setADVInfoCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                    setADVInfoCmd2.setStatus(basePacket.getStatus());
                    setADVInfoCmd2.setResponse(setADVResponse);
                    return setADVInfoCmd2;
                case Command.CMD_ADV_GET_INFO /* 193 */:
                    ADVInfoResponse aDVInfoResponse = new ADVInfoResponse();
                    aDVInfoResponse.setRawData(paramData);
                    ParseHelper.parseADVInfo(bluetoothDevice, aDVInfoResponse, basePacket);
                    if (command != null) {
                        GetADVInfoCmd getADVInfoCmd = (GetADVInfoCmd) command;
                        getADVInfoCmd.setStatus(basePacket.getStatus());
                        getADVInfoCmd.setResponse(aDVInfoResponse);
                        return getADVInfoCmd;
                    }
                    GetADVInfoCmd getADVInfoCmd2 = new GetADVInfoCmd(new GetADVInfoParam(0));
                    getADVInfoCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                    getADVInfoCmd2.setStatus(basePacket.getStatus());
                    getADVInfoCmd2.setResponse(aDVInfoResponse);
                    return getADVInfoCmd2;
                case 195:
                    if (paramData != null && paramData.length > 0) {
                        iByteToInt = CHexConver.byteToInt(paramData[0]);
                    }
                    SetDeviceNotifyAdvInfoResponse setDeviceNotifyAdvInfoResponse = new SetDeviceNotifyAdvInfoResponse(iByteToInt);
                    setDeviceNotifyAdvInfoResponse.setRawData(paramData);
                    if (command != null) {
                        SetDeviceNotifyAdvInfoCmd setDeviceNotifyAdvInfoCmd = (SetDeviceNotifyAdvInfoCmd) command;
                        setDeviceNotifyAdvInfoCmd.setStatus(basePacket.getStatus());
                        setDeviceNotifyAdvInfoCmd.setResponse(setDeviceNotifyAdvInfoResponse);
                        return setDeviceNotifyAdvInfoCmd;
                    }
                    SetDeviceNotifyAdvInfoCmd setDeviceNotifyAdvInfoCmd2 = new SetDeviceNotifyAdvInfoCmd(new SetDeviceNotifyAdvInfoParam(0));
                    setDeviceNotifyAdvInfoCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                    setDeviceNotifyAdvInfoCmd2.setStatus(basePacket.getStatus());
                    setDeviceNotifyAdvInfoCmd2.setResponse(setDeviceNotifyAdvInfoResponse);
                    return setDeviceNotifyAdvInfoCmd2;
                case 196:
                    CommonResponse commonResponse = new CommonResponse();
                    commonResponse.setRawData(paramData);
                    if (command != null) {
                        RequestAdvOpCmd requestAdvOpCmd = (RequestAdvOpCmd) command;
                        requestAdvOpCmd.setStatus(basePacket.getStatus());
                        requestAdvOpCmd.setResponse(commonResponse);
                        return requestAdvOpCmd;
                    }
                    RequestAdvOpCmd requestAdvOpCmd2 = new RequestAdvOpCmd(new RequestAdvOpParam(0));
                    requestAdvOpCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                    requestAdvOpCmd2.setStatus(basePacket.getStatus());
                    requestAdvOpCmd2.setResponse(commonResponse);
                    return requestAdvOpCmd2;
            }
        }
        return null;
    }
}
