package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.bean.file.small.param.AddSmallFileParam;
import com.jieli.bluetooth.bean.file.small.param.DeleteSmallFileParam;
import com.jieli.bluetooth.bean.file.small.param.QuerySmallFileParam;
import com.jieli.bluetooth.bean.file.small.param.ReadSmallFileParam;
import com.jieli.bluetooth.bean.file.small.param.UpdateSmallFileParam;
import com.jieli.bluetooth.bean.file.small.response.AddSmallFileResponse;
import com.jieli.bluetooth.bean.file.small.response.DeleteSmallFileResponse;
import com.jieli.bluetooth.bean.file.small.response.QuerySmallFileResponse;
import com.jieli.bluetooth.bean.file.small.response.ReadSmallFileResponse;
import com.jieli.bluetooth.bean.file.small.response.UpdateSmallFileResponse;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;

/* JADX INFO: loaded from: classes.dex */
public class SmallFileTransferCmdHandler implements ICmdHandler {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd$Param] */
    /* JADX WARN: Type inference failed for: r10v6, types: [com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd$Param] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd$Response] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.jieli.bluetooth.bean.base.CommonResponse] */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        IDataOp querySmallFileResponse = null;
        if (basePacket == null || basePacket.getOpCode() != 40) {
            return null;
        }
        byte[] paramData = basePacket.getParamData();
        if (basePacket.getType() == 1) {
            ?? param = new SmallFileTransferCmd.Param();
            if (param.parseData(paramData) <= 0) {
                return null;
            }
            int op = param.getOp();
            if (op == 0) {
                querySmallFileResponse = new QuerySmallFileParam();
            } else if (op == 1) {
                querySmallFileResponse = new ReadSmallFileParam();
            } else if (op == 2) {
                querySmallFileResponse = new AddSmallFileParam();
            } else if (op == 3) {
                querySmallFileResponse = new UpdateSmallFileParam();
            } else if (op == 4) {
                querySmallFileResponse = new DeleteSmallFileParam();
            }
            if (querySmallFileResponse != null && querySmallFileResponse.parseData(paramData) > 0) {
                param = querySmallFileResponse;
            }
            SmallFileTransferCmd smallFileTransferCmd = new SmallFileTransferCmd(param);
            smallFileTransferCmd.setOpCodeSn(basePacket.getOpCodeSn());
            return smallFileTransferCmd;
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        ?? response = new SmallFileTransferCmd.Response();
        if (response.parseData(paramData) <= 0) {
            return null;
        }
        SmallFileTransferCmd smallFileTransferCmd2 = command instanceof SmallFileTransferCmd ? (SmallFileTransferCmd) command : new SmallFileTransferCmd(new SmallFileTransferCmd.Param());
        int op2 = response.getOp();
        if (op2 == 0) {
            SmallFileTransferCmd.Param param2 = (SmallFileTransferCmd.Param) smallFileTransferCmd2.getParam();
            querySmallFileResponse = new QuerySmallFileResponse(param2 instanceof QuerySmallFileParam ? ((QuerySmallFileParam) param2).getFileType() : 0);
        } else if (op2 == 1) {
            querySmallFileResponse = new ReadSmallFileResponse();
        } else if (op2 == 2) {
            querySmallFileResponse = new AddSmallFileResponse();
        } else if (op2 == 3) {
            querySmallFileResponse = new UpdateSmallFileResponse();
        } else if (op2 == 4) {
            querySmallFileResponse = new DeleteSmallFileResponse();
        }
        if (querySmallFileResponse != null && querySmallFileResponse.parseData(paramData) > 0) {
            response = querySmallFileResponse;
        }
        smallFileTransferCmd2.setResponse(response).setOpCodeSn(basePacket.getOpCodeSn()).setStatus(basePacket.getStatus());
        return smallFileTransferCmd2;
    }
}
