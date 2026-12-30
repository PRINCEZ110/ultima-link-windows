package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.custom.CustomCmd;
import com.jieli.bluetooth.bean.parameter.CustomParam;
import com.jieli.bluetooth.bean.response.CustomResponse;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class CustomCmdHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null || basePacket.getOpCode() != 255) {
            return null;
        }
        byte[] paramData = basePacket.getParamData();
        int i3 = basePacket.getHasResponse() == 1 ? 2 : 1;
        if (basePacket.getType() == 1) {
            byte[] bArr = new byte[0];
            if (paramData == null || paramData.length <= 0) {
                paramData = bArr;
            }
            CustomParam customParam = new CustomParam(paramData);
            customParam.setXmOpCode(basePacket.getXmOpCode());
            CustomCmd customCmd = new CustomCmd(i3, customParam);
            customCmd.setOpCodeSn(basePacket.getOpCodeSn());
            return customCmd;
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        CustomResponse customResponse = new CustomResponse();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(basePacket.getXmOpCode());
        if (paramData != null) {
            try {
                byteArrayOutputStream.write(paramData);
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        customResponse.setRawData(byteArrayOutputStream.toByteArray());
        customResponse.setData(paramData);
        customResponse.setXmOpCode(basePacket.getXmOpCode());
        if (command != null) {
            CustomCmd customCmd2 = (CustomCmd) command;
            customCmd2.setStatus(basePacket.getStatus());
            customCmd2.setResponse(customResponse);
            return customCmd2;
        }
        CustomCmd customCmd3 = new CustomCmd(i3, new CustomParam(new byte[0]));
        customCmd3.setOpCodeSn(basePacket.getOpCodeSn());
        customCmd3.setStatus(basePacket.getStatus());
        customCmd3.setResponse(customResponse);
        return customCmd3;
    }
}
