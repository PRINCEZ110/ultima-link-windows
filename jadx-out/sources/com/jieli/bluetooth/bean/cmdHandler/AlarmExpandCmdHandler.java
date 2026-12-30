package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.BaseResponse;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.AlarmExpandCmd;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;

/* JADX INFO: loaded from: classes.dex */
public class AlarmExpandCmdHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        int opCode;
        BaseResponse readRtcBellArgsResponse = null;
        if (basePacket == null || (opCode = basePacket.getOpCode()) != 37) {
            return null;
        }
        if (basePacket.getType() == 1) {
            return new AlarmExpandCmd(new AlarmExpandCmd.Param((byte) 0, new byte[0]));
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, opCode, basePacket.getOpCodeSn());
        AlarmExpandCmd alarmExpandCmd = command != null ? (AlarmExpandCmd) command : new AlarmExpandCmd(new AlarmExpandCmd.ReadRtcBellArgsParams((byte) 0));
        byte b3 = basePacket.getParamData()[0];
        if (b3 == 0) {
            int length = basePacket.getParamData().length - 1;
            byte[] bArr = new byte[length];
            System.arraycopy(basePacket.getParamData(), 1, bArr, 0, length);
            readRtcBellArgsResponse = new AlarmExpandCmd.ReadRtcBellArgsResponse(b3, bArr);
        } else if (b3 == 1) {
            readRtcBellArgsResponse = new AlarmExpandCmd.Response(b3);
        }
        if (readRtcBellArgsResponse != null) {
            readRtcBellArgsResponse.setRawData(basePacket.getParamData());
        }
        alarmExpandCmd.setStatus(basePacket.getStatus());
        alarmExpandCmd.setResponse(readRtcBellArgsResponse);
        alarmExpandCmd.setOpCodeSn(basePacket.getOpCodeSn());
        return alarmExpandCmd;
    }
}
