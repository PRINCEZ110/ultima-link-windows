package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.command.NotifyAppInfoCmd;
import com.jieli.bluetooth.bean.parameter.NotifyAppInfoParam;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class NotifyAppInfoCmdHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null || basePacket.getOpCode() != 208) {
            return null;
        }
        byte[] paramData = basePacket.getParamData();
        int iByteToInt = 0;
        if (basePacket.getType() == 1) {
            if (paramData != null && paramData.length > 0) {
                iByteToInt = CHexConver.byteToInt(paramData[0]);
            }
            return new NotifyAppInfoCmd(new NotifyAppInfoParam(iByteToInt)).setOpCodeSn(basePacket.getOpCodeSn());
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        CommonResponse commonResponse = new CommonResponse();
        commonResponse.setRawData(paramData);
        if (command != null) {
            NotifyAppInfoCmd notifyAppInfoCmd = (NotifyAppInfoCmd) command;
            notifyAppInfoCmd.setStatus(basePacket.getStatus());
            notifyAppInfoCmd.setResponse(commonResponse);
            return notifyAppInfoCmd;
        }
        NotifyAppInfoCmd notifyAppInfoCmd2 = new NotifyAppInfoCmd(new NotifyAppInfoParam(0));
        notifyAppInfoCmd2.setOpCodeSn(basePacket.getOpCodeSn());
        notifyAppInfoCmd2.setStatus(basePacket.getStatus());
        notifyAppInfoCmd2.setResponse(commonResponse);
        return notifyAppInfoCmd2;
    }
}
