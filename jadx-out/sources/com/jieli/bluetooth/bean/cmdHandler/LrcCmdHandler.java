package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.command.file_op.StartLrcGetCmd;
import com.jieli.bluetooth.bean.command.file_op.StopLrcGetCmd;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;

/* JADX INFO: loaded from: classes.dex */
public class LrcCmdHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null) {
            return null;
        }
        int opCode = basePacket.getOpCode();
        if (opCode == 15 || opCode == 16 || opCode == 17) {
            if (basePacket.getType() == 1) {
                switch (opCode) {
                    case 15:
                        return new StartLrcGetCmd().setOpCodeSn(basePacket.getOpCodeSn());
                    case 16:
                        return new StopLrcGetCmd().setOpCodeSn(basePacket.getOpCodeSn());
                    case 17:
                        return new CommandBase(opCode, "PushStartTtsCmd").setOpCodeSn(basePacket.getOpCodeSn());
                }
            }
            CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, opCode, basePacket.getOpCodeSn());
            CommonResponse commonResponse = new CommonResponse();
            commonResponse.setRawData(basePacket.getParamData());
            if (opCode == 15) {
                if (command != null) {
                    StartLrcGetCmd startLrcGetCmd = (StartLrcGetCmd) command;
                    startLrcGetCmd.setStatus(basePacket.getStatus());
                    startLrcGetCmd.setResponse(commonResponse);
                    return startLrcGetCmd;
                }
                StartLrcGetCmd startLrcGetCmd2 = new StartLrcGetCmd();
                startLrcGetCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                startLrcGetCmd2.setStatus(basePacket.getStatus());
                startLrcGetCmd2.setResponse(commonResponse);
                return startLrcGetCmd2;
            }
            if (opCode == 16) {
                if (command != null) {
                    StopLrcGetCmd stopLrcGetCmd = (StopLrcGetCmd) command;
                    stopLrcGetCmd.setStatus(basePacket.getStatus());
                    stopLrcGetCmd.setResponse(commonResponse);
                    return stopLrcGetCmd;
                }
                StopLrcGetCmd stopLrcGetCmd2 = new StopLrcGetCmd();
                stopLrcGetCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                stopLrcGetCmd2.setStatus(basePacket.getStatus());
                stopLrcGetCmd2.setResponse(commonResponse);
                return stopLrcGetCmd2;
            }
        }
        return null;
    }
}
