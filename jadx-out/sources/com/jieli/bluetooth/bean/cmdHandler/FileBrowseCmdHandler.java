package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.command.file_op.DelDevFileCmd;
import com.jieli.bluetooth.bean.command.file_op.DeleteFileByNameCmd;
import com.jieli.bluetooth.bean.command.file_op.DeviceFormatCmd;
import com.jieli.bluetooth.bean.command.file_op.StartFileBrowseCmd;
import com.jieli.bluetooth.bean.command.file_op.StopFileBrowseCmd;
import com.jieli.bluetooth.bean.parameter.DelDevFileParam;
import com.jieli.bluetooth.bean.parameter.StartFileBrowseParam;
import com.jieli.bluetooth.bean.parameter.StopFileBrowseParam;
import com.jieli.bluetooth.bean.response.DelDevFileResponse;
import com.jieli.bluetooth.bean.response.StartFileBrowseResponse;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.filebrowse.bean.PathData;

/* JADX INFO: loaded from: classes.dex */
public class FileBrowseCmdHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null) {
            return null;
        }
        int opCode = basePacket.getOpCode();
        byte[] paramData = basePacket.getParamData();
        byte b3 = -1;
        int iByteToInt = 0;
        if (basePacket.getType() != 1) {
            CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, opCode, basePacket.getOpCodeSn());
            if (opCode == 12) {
                StartFileBrowseResponse startFileBrowseResponse = new StartFileBrowseResponse();
                startFileBrowseResponse.setRawData(paramData);
                if (paramData != null) {
                    int length = paramData.length;
                    if (length == 1) {
                        iByteToInt = CHexConver.byteToInt(paramData[0]);
                    } else if (length == 2) {
                        iByteToInt = CHexConver.bytesToInt(paramData[0], paramData[1]);
                    } else if (length == 4) {
                        iByteToInt = CHexConver.bytesToInt(paramData);
                    }
                }
                startFileBrowseResponse.setTotalFile(iByteToInt);
                if (command != null) {
                    StartFileBrowseCmd startFileBrowseCmd = (StartFileBrowseCmd) command;
                    startFileBrowseCmd.setStatus(basePacket.getStatus());
                    startFileBrowseCmd.setResponse(startFileBrowseResponse);
                    return startFileBrowseCmd;
                }
                StartFileBrowseCmd startFileBrowseCmd2 = new StartFileBrowseCmd(new StartFileBrowseParam(new PathData()));
                startFileBrowseCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                startFileBrowseCmd2.setStatus(basePacket.getStatus());
                startFileBrowseCmd2.setResponse(startFileBrowseResponse);
                return startFileBrowseCmd2;
            }
            if (opCode == 13) {
                CommonResponse commonResponse = new CommonResponse();
                commonResponse.setRawData(paramData);
                if (command != null) {
                    StopFileBrowseCmd stopFileBrowseCmd = (StopFileBrowseCmd) command;
                    stopFileBrowseCmd.setStatus(basePacket.getStatus());
                    stopFileBrowseCmd.setResponse(commonResponse);
                    return stopFileBrowseCmd;
                }
                StopFileBrowseCmd stopFileBrowseCmd2 = new StopFileBrowseCmd(new StopFileBrowseParam((byte) -1));
                stopFileBrowseCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                stopFileBrowseCmd2.setStatus(basePacket.getStatus());
                stopFileBrowseCmd2.setResponse(commonResponse);
                return stopFileBrowseCmd2;
            }
            if (opCode == 31) {
                DelDevFileCmd delDevFileCmd = command != null ? (DelDevFileCmd) command : new DelDevFileCmd(new DelDevFileParam(0, (byte) 0, 0, false));
                delDevFileCmd.setResponse(new DelDevFileResponse());
                delDevFileCmd.setStatus(basePacket.getStatus());
                delDevFileCmd.setOpCodeSn(basePacket.getOpCodeSn());
                return delDevFileCmd;
            }
            if (opCode == 34) {
                DeviceFormatCmd deviceFormatCmd = command != null ? (DeviceFormatCmd) command : new DeviceFormatCmd(new DeviceFormatCmd.Param(0));
                deviceFormatCmd.setResponse(new DeviceFormatCmd.Response(paramData[0]));
                deviceFormatCmd.setOpCodeSn(basePacket.getOpCodeSn());
                deviceFormatCmd.setStatus(basePacket.getStatus());
                return deviceFormatCmd;
            }
            if (opCode == 35) {
                DeleteFileByNameCmd deleteFileByNameCmd = command != null ? (DeleteFileByNameCmd) command : new DeleteFileByNameCmd(new DeleteFileByNameCmd.Param(""));
                deleteFileByNameCmd.setResponse(new DeleteFileByNameCmd.Response());
                deleteFileByNameCmd.setStatus(basePacket.getStatus());
                deleteFileByNameCmd.setOpCodeSn(basePacket.getOpCodeSn());
                return deleteFileByNameCmd;
            }
        } else {
            if (opCode == 12) {
                PathData pathData = new PathData();
                pathData.parseData(paramData);
                return new StartFileBrowseCmd(new StartFileBrowseParam(pathData)).setOpCodeSn(basePacket.getOpCodeSn());
            }
            if (opCode == 13) {
                if (paramData != null && paramData.length > 0) {
                    b3 = paramData[0];
                }
                return new StopFileBrowseCmd(new StopFileBrowseParam(b3)).setOpCodeSn(basePacket.getOpCodeSn());
            }
        }
        return null;
    }
}
