package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.BatchCmd;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;

/* JADX INFO: loaded from: classes.dex */
public class BatchHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null || basePacket.getOpCode() != 38) {
            return null;
        }
        byte[] paramData = basePacket.getParamData();
        int i3 = basePacket.getHasResponse() == 1 ? 2 : 1;
        if (basePacket.getType() == 1) {
            int length = paramData.length - 2;
            byte[] bArr = new byte[length];
            System.arraycopy(paramData, 2, bArr, 0, length);
            BatchCmd batchCmd = new BatchCmd(i3, new BatchCmd.Param(paramData[0], bArr));
            batchCmd.setOpCodeSn(basePacket.getOpCodeSn());
            return batchCmd;
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        if (command == null) {
            command = new BatchCmd(i3, new BatchCmd.Param(paramData[0], new byte[0]));
        }
        BatchCmd.Response response = new BatchCmd.Response(paramData[0], paramData[1]);
        response.setRawData(paramData);
        response.setXmOpCode(basePacket.getXmOpCode());
        BatchCmd batchCmd2 = (BatchCmd) command;
        batchCmd2.setOpCodeSn(basePacket.getOpCodeSn());
        batchCmd2.setResponse(response);
        batchCmd2.setStatus(basePacket.getStatus());
        return command;
    }
}
