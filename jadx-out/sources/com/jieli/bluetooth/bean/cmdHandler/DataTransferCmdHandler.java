package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.data.DataTransferCmd;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;

/* JADX INFO: loaded from: classes.dex */
public class DataTransferCmdHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null || basePacket.getOpCode() != 48) {
            return null;
        }
        int i3 = basePacket.getHasResponse() == 0 ? 1 : 2;
        byte[] paramData = basePacket.getParamData();
        if (basePacket.getType() == 1) {
            DataTransferCmd.Param param = new DataTransferCmd.Param(paramData);
            int op = param.getOp();
            if (op == 0) {
                param = new DataTransferCmd.TransferParam(paramData).getWay() == 1 ? new DataTransferCmd.SendDataParam(paramData) : new DataTransferCmd.ReadDataParam(paramData);
            } else if (op == 1) {
                param = new DataTransferCmd.DataTransferParam(paramData);
            } else if (op == 2) {
                param = new DataTransferCmd.CancelTransferParam(paramData);
            }
            return new DataTransferCmd(i3, param).setOpCodeSn(basePacket.getOpCodeSn());
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        DataTransferCmd dataTransferCmd = command == null ? new DataTransferCmd(new DataTransferCmd.Param(new byte[0])) : (DataTransferCmd) command;
        DataTransferCmd.Response response = new DataTransferCmd.Response(paramData);
        int op2 = response.getOp();
        if (op2 == 0) {
            response = new DataTransferCmd.TransferParamResponse(paramData).getWay() == 1 ? new DataTransferCmd.SendDataResponse(paramData) : new DataTransferCmd.ReadDataResponse(paramData);
        } else if (op2 == 1) {
            response = new DataTransferCmd.DataTransferResponse(paramData);
        }
        dataTransferCmd.setResponse(response);
        dataTransferCmd.setStatus(basePacket.getStatus());
        dataTransferCmd.setOpCodeSn(basePacket.getOpCodeSn());
        return dataTransferCmd;
    }
}
