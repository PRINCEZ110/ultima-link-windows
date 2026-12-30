package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.ReadErrorMsgCmd;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;

/* JADX INFO: loaded from: classes.dex */
public class ReadErrorMsgCmdHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null || basePacket.getOpCode() != 41) {
            return null;
        }
        if (basePacket.getType() == 1) {
            ReadErrorMsgCmd.ReadErrorMsgParam readErrorMsgParam = new ReadErrorMsgCmd.ReadErrorMsgParam();
            readErrorMsgParam.parseData(basePacket.getParamData());
            return new ReadErrorMsgCmd(readErrorMsgParam).setOpCodeSn(basePacket.getOpCodeSn());
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        ReadErrorMsgCmd readErrorMsgCmd = command == null ? new ReadErrorMsgCmd(new ReadErrorMsgCmd.ReadErrorMsgParam()) : (ReadErrorMsgCmd) command;
        ReadErrorMsgCmd.ReadErrorMsgResponse readErrorMsgResponse = new ReadErrorMsgCmd.ReadErrorMsgResponse();
        readErrorMsgResponse.parseData(basePacket.getParamData());
        readErrorMsgCmd.setStatus(basePacket.getStatus());
        readErrorMsgCmd.setOpCodeSn(basePacket.getOpCodeSn());
        readErrorMsgCmd.setResponse(readErrorMsgResponse);
        return readErrorMsgCmd;
    }
}
