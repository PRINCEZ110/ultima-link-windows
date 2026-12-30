package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.BaseResponse;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.file_op.ReadFileFromDeviceCmd;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class ReadFileFromDeviceCmdHandler implements ICmdHandler {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        byte[] paramData;
        BaseResponse startResponse;
        ReadFileFromDeviceCmd.Param param;
        if (basePacket == null || (paramData = basePacket.getParamData()) == null || paramData.length == 0) {
            return null;
        }
        if (basePacket.getType() == 1) {
            byte b3 = paramData[0];
            if (b3 == -128) {
                param = new ReadFileFromDeviceCmd.StopParam(basePacket.getStatus() == 0 ? paramData[1] : (byte) 0);
            } else if (b3 == -127) {
                param = new ReadFileFromDeviceCmd.CancelParam(basePacket.getStatus() == 0 ? paramData[1] : (byte) 0);
            } else {
                param = new ReadFileFromDeviceCmd.Param((byte) -1);
            }
            ReadFileFromDeviceCmd readFileFromDeviceCmd = new ReadFileFromDeviceCmd(param);
            readFileFromDeviceCmd.setOpCodeSn(basePacket.getOpCodeSn());
            return readFileFromDeviceCmd;
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        if (command == null) {
            ReadFileFromDeviceCmd readFileFromDeviceCmd2 = new ReadFileFromDeviceCmd(null);
            readFileFromDeviceCmd2.setOpCodeSn(basePacket.getOpCodeSn());
            return readFileFromDeviceCmd2;
        }
        ReadFileFromDeviceCmd readFileFromDeviceCmd3 = (ReadFileFromDeviceCmd) command;
        byte b5 = ((ReadFileFromDeviceCmd.Param) readFileFromDeviceCmd3.getParam()).op;
        if (b5 == 0 || b5 == 1 || b5 == 2) {
            startResponse = new ReadFileFromDeviceCmd.StartResponse(basePacket.getStatus() == 0 ? CHexConver.bytesToInt(paramData, 1, 4) : 0);
        } else {
            startResponse = new ReadFileFromDeviceCmd.Response();
        }
        startResponse.setRawData(basePacket.getParamData());
        readFileFromDeviceCmd3.setStatus(basePacket.getStatus());
        readFileFromDeviceCmd3.setResponse(startResponse);
        readFileFromDeviceCmd3.setOpCodeSn(basePacket.getOpCodeSn());
        return readFileFromDeviceCmd3;
    }
}
