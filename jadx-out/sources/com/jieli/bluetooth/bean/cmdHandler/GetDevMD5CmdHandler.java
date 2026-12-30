package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.GetDevMD5Cmd;
import com.jieli.bluetooth.bean.response.GetDevMD5Response;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;

/* JADX INFO: loaded from: classes.dex */
public class GetDevMD5CmdHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        String str;
        if (basePacket == null || basePacket.getOpCode() != 212) {
            return null;
        }
        byte[] paramData = basePacket.getParamData();
        if (basePacket.getType() == 1) {
            return new GetDevMD5Cmd().setOpCodeSn(basePacket.getOpCodeSn());
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        if (paramData == null || paramData.length < 32) {
            str = "";
        } else {
            try {
                str = new String(paramData, 0, 32);
            } catch (Exception e7) {
                e7.printStackTrace();
                str = "";
            }
        }
        GetDevMD5Response getDevMD5Response = new GetDevMD5Response(str);
        getDevMD5Response.setRawData(paramData);
        if (command != null) {
            GetDevMD5Cmd getDevMD5Cmd = (GetDevMD5Cmd) command;
            getDevMD5Cmd.setResponse(getDevMD5Response);
            getDevMD5Cmd.setStatus(basePacket.getStatus());
            return getDevMD5Cmd;
        }
        GetDevMD5Cmd getDevMD5Cmd2 = new GetDevMD5Cmd();
        getDevMD5Cmd2.setOpCodeSn(basePacket.getOpCodeSn());
        getDevMD5Cmd2.setResponse(getDevMD5Response);
        getDevMD5Cmd2.setStatus(basePacket.getStatus());
        return getDevMD5Cmd2;
    }
}
