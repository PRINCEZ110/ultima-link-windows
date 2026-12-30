package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.command.speech.CancelSpeechCmd;
import com.jieli.bluetooth.bean.command.speech.StartSpeechCmd;
import com.jieli.bluetooth.bean.command.speech.StopSpeechCmd;
import com.jieli.bluetooth.bean.parameter.StartSpeechParam;
import com.jieli.bluetooth.bean.parameter.StopSpeechParam;
import com.jieli.bluetooth.bean.response.StartSpeechResponse;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;

/* JADX INFO: loaded from: classes.dex */
public class SpeechCmdHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        byte b3;
        if (basePacket == null) {
            return null;
        }
        int opCode = basePacket.getOpCode();
        if (opCode == 210 || opCode == 4 || opCode == 5) {
            byte[] paramData = basePacket.getParamData();
            byte b5 = 16;
            byte b7 = 0;
            byte b8 = 1;
            if (basePacket.getType() != 1) {
                CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, opCode, basePacket.getOpCodeSn());
                if (opCode == 4) {
                    StartSpeechResponse startSpeechResponse = new StartSpeechResponse();
                    startSpeechResponse.setRawData(paramData);
                    if (command != null) {
                        StartSpeechCmd startSpeechCmd = (StartSpeechCmd) command;
                        startSpeechCmd.setStatus(basePacket.getStatus());
                        startSpeechCmd.setResponse(startSpeechResponse);
                        return startSpeechCmd;
                    }
                    StartSpeechCmd startSpeechCmd2 = new StartSpeechCmd(new StartSpeechParam((byte) 1, (byte) 16, (byte) 1));
                    startSpeechCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                    startSpeechCmd2.setStatus(basePacket.getStatus());
                    startSpeechCmd2.setResponse(startSpeechResponse);
                    return startSpeechCmd2;
                }
                if (opCode == 5) {
                    CommonResponse commonResponse = new CommonResponse();
                    commonResponse.setRawData(paramData);
                    if (command != null) {
                        StopSpeechCmd stopSpeechCmd = (StopSpeechCmd) command;
                        stopSpeechCmd.setStatus(basePacket.getStatus());
                        stopSpeechCmd.setResponse(commonResponse);
                        return stopSpeechCmd;
                    }
                    StopSpeechCmd stopSpeechCmd2 = new StopSpeechCmd(new StopSpeechParam().setReason((byte) 0));
                    stopSpeechCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                    stopSpeechCmd2.setStatus(basePacket.getStatus());
                    stopSpeechCmd2.setResponse(commonResponse);
                    return stopSpeechCmd2;
                }
                if (opCode == 210) {
                    CommonResponse commonResponse2 = new CommonResponse();
                    commonResponse2.setRawData(paramData);
                    if (command != null) {
                        CancelSpeechCmd cancelSpeechCmd = (CancelSpeechCmd) command;
                        cancelSpeechCmd.setStatus(basePacket.getStatus());
                        cancelSpeechCmd.setResponse(commonResponse2);
                        return cancelSpeechCmd;
                    }
                    CancelSpeechCmd cancelSpeechCmd2 = new CancelSpeechCmd();
                    cancelSpeechCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                    cancelSpeechCmd2.setStatus(basePacket.getStatus());
                    cancelSpeechCmd2.setResponse(commonResponse2);
                    return cancelSpeechCmd2;
                }
            } else {
                if (opCode == 4) {
                    if (paramData == null || paramData.length < 2) {
                        b3 = 1;
                    } else {
                        byte b9 = paramData[0];
                        b5 = paramData[1];
                        b8 = b9;
                        b3 = paramData.length >= 3 ? paramData[2] : (byte) 1;
                    }
                    return new StartSpeechCmd(new StartSpeechParam(b8, b5, b3)).setOpCodeSn(basePacket.getOpCodeSn());
                }
                if (opCode == 5) {
                    if (paramData != null && paramData.length > 0) {
                        b7 = paramData[0];
                    }
                    return new StopSpeechCmd(new StopSpeechParam().setReason(b7)).setOpCodeSn(basePacket.getOpCodeSn());
                }
                if (opCode == 210) {
                    return new CancelSpeechCmd().setOpCodeSn(basePacket.getOpCodeSn());
                }
            }
        }
        return null;
    }
}
