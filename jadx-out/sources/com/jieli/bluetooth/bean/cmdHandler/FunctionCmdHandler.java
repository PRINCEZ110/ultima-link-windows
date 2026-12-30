package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.command.FunctionCmd;
import com.jieli.bluetooth.bean.parameter.FunctionParam;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;

/* JADX INFO: loaded from: classes.dex */
public class FunctionCmdHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        byte b3;
        if (basePacket == null || basePacket.getOpCode() != 14) {
            return null;
        }
        byte[] paramData = basePacket.getParamData();
        byte b5 = -1;
        if (basePacket.getType() == 1) {
            byte[] bArr = new byte[0];
            if (paramData == null || paramData.length <= 1) {
                b3 = -1;
            } else {
                b5 = paramData[0];
                b3 = paramData[1];
                if (paramData.length > 2) {
                    int length = paramData.length - 2;
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(paramData, 2, bArr2, 0, length);
                    bArr = bArr2;
                }
            }
            return new FunctionCmd(new FunctionParam(b5, b3).setExtend(bArr)).setOpCodeSn(basePacket.getOpCodeSn());
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        CommonResponse commonResponse = new CommonResponse();
        commonResponse.setRawData(paramData);
        if (command != null) {
            FunctionCmd functionCmd = (FunctionCmd) command;
            functionCmd.setStatus(basePacket.getStatus());
            functionCmd.setResponse(commonResponse);
            return functionCmd;
        }
        FunctionCmd functionCmd2 = new FunctionCmd(new FunctionParam(-1, -1));
        functionCmd2.setOpCodeSn(basePacket.getOpCodeSn());
        functionCmd2.setStatus(basePacket.getStatus());
        functionCmd2.setResponse(commonResponse);
        return functionCmd2;
    }
}
