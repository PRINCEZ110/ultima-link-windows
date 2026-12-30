package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.command.PhoneCallRequestCmd;
import com.jieli.bluetooth.bean.parameter.PhoneCallRequestParam;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class PhoneCallRequestCmdHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null || basePacket.getOpCode() != 10) {
            return null;
        }
        byte[] paramData = basePacket.getParamData();
        String str = "";
        int iByteToInt = 0;
        if (basePacket.getType() == 1) {
            if (paramData != null && paramData.length > 0) {
                iByteToInt = CHexConver.byteToInt(paramData[0]);
                if (paramData.length > 1) {
                    str = new String(paramData, 1, paramData.length - 1);
                }
            }
            return new PhoneCallRequestCmd(new PhoneCallRequestParam(str).setType(iByteToInt)).setOpCodeSn(basePacket.getOpCodeSn());
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        CommonResponse commonResponse = new CommonResponse();
        commonResponse.setRawData(paramData);
        if (command != null) {
            PhoneCallRequestCmd phoneCallRequestCmd = (PhoneCallRequestCmd) command;
            phoneCallRequestCmd.setStatus(basePacket.getStatus());
            phoneCallRequestCmd.setResponse(commonResponse);
            return phoneCallRequestCmd;
        }
        PhoneCallRequestCmd phoneCallRequestCmd2 = new PhoneCallRequestCmd(new PhoneCallRequestParam("").setType(0));
        phoneCallRequestCmd2.setOpCodeSn(basePacket.getOpCodeSn());
        phoneCallRequestCmd2.setStatus(basePacket.getStatus());
        phoneCallRequestCmd2.setResponse(commonResponse);
        return phoneCallRequestCmd2;
    }
}
