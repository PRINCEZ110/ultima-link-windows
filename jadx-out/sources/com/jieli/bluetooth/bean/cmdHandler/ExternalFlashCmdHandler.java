package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.bluetooth.bean.command.external_flash.GetExternalFlashMsgCmd;
import com.jieli.bluetooth.bean.parameter.flash.CreateFlashFileParam;
import com.jieli.bluetooth.bean.parameter.flash.DeleteFlashFileParam;
import com.jieli.bluetooth.bean.parameter.flash.EraseDataParam;
import com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam;
import com.jieli.bluetooth.bean.parameter.flash.GetFlashFileInfoParam;
import com.jieli.bluetooth.bean.parameter.flash.GetFlashFreeSpaceParam;
import com.jieli.bluetooth.bean.parameter.flash.QueryWriteResultParam;
import com.jieli.bluetooth.bean.parameter.flash.ReadDataParam;
import com.jieli.bluetooth.bean.parameter.flash.RestoreSystemParam;
import com.jieli.bluetooth.bean.parameter.flash.SetUpdateDialFlagParam;
import com.jieli.bluetooth.bean.parameter.flash.SetUpdateResourceFlagParam;
import com.jieli.bluetooth.bean.parameter.flash.WriteDataParam;
import com.jieli.bluetooth.bean.parameter.flash.WriteProtectionParam;
import com.jieli.bluetooth.bean.parameter.flash.action.DialActionParam;
import com.jieli.bluetooth.bean.parameter.flash.action.EnableCustomDialBgParam;
import com.jieli.bluetooth.bean.parameter.flash.action.GetDialBgParam;
import com.jieli.bluetooth.bean.parameter.flash.action.GetDialExternalInfoParam;
import com.jieli.bluetooth.bean.parameter.flash.action.GetUsingDialParam;
import com.jieli.bluetooth.bean.parameter.flash.action.NotifyDialBgParam;
import com.jieli.bluetooth.bean.parameter.flash.action.NotifyDialParam;
import com.jieli.bluetooth.bean.parameter.flash.action.SetUsingDialParam;
import com.jieli.bluetooth.bean.response.ExternalFlashMsgResponse;
import com.jieli.bluetooth.bean.response.flash.ExternalFlashIOCtrlResponse;
import com.jieli.bluetooth.bean.response.flash.FlashFileResponse;
import com.jieli.bluetooth.bean.response.flash.GetDialExternalInfoResponse;
import com.jieli.bluetooth.bean.response.flash.GetFlashFileInfoResponse;
import com.jieli.bluetooth.bean.response.flash.GetFlashFreeSpaceResponse;
import com.jieli.bluetooth.bean.response.flash.WriteDataResultResponse;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;

/* JADX INFO: loaded from: classes.dex */
public class ExternalFlashCmdHandler implements ICmdHandler {
    /* JADX WARN: Code duplicated, block: B:96:0x017f  */
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd;
        ExternalFlashIOCtrlParam param;
        ExternalFlashIOCtrlResponse flashFileResponse = null;
        ExternalFlashIOCtrlParam writeDataParam = null;
        flashFileResponse = null;
        flashFileResponse = null;
        if (basePacket == null) {
            return null;
        }
        int opCode = basePacket.getOpCode();
        if (opCode != 214 && opCode != 26) {
            return null;
        }
        byte[] paramData = basePacket.getParamData();
        if (basePacket.getType() != 1) {
            CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, opCode, basePacket.getOpCodeSn());
            if (opCode != 26) {
                if (opCode != 214) {
                    return null;
                }
                ExternalFlashMsgResponse externalFlashMsgResponse = new ExternalFlashMsgResponse();
                if (externalFlashMsgResponse.parseData(paramData) <= 0) {
                    return null;
                }
                externalFlashMsgResponse.setRawData(paramData);
                GetExternalFlashMsgCmd getExternalFlashMsgCmd = command != null ? (GetExternalFlashMsgCmd) command : new GetExternalFlashMsgCmd();
                getExternalFlashMsgCmd.setResponse(externalFlashMsgResponse).setStatus(basePacket.getStatus()).setOpCodeSn(basePacket.getOpCodeSn());
                return getExternalFlashMsgCmd;
            }
            if (!(command instanceof ExternalFlashIOCtrlCmd) || (param = (externalFlashIOCtrlCmd = (ExternalFlashIOCtrlCmd) command).getParam()) == null) {
                return null;
            }
            ExternalFlashIOCtrlResponse externalFlashIOCtrlResponse = new ExternalFlashIOCtrlResponse();
            if (externalFlashIOCtrlResponse.parseData(paramData) <= 0) {
                return null;
            }
            externalFlashIOCtrlResponse.setRawData(paramData);
            int op = param.getOp();
            if (op == 3) {
                int flag = param.getFlag();
                if (flag == 0) {
                    flashFileResponse = new FlashFileResponse();
                } else if (flag == 3) {
                    flashFileResponse = new GetDialExternalInfoResponse();
                } else if (flag == 5) {
                    flashFileResponse = new FlashFileResponse();
                }
            } else if (op != 8) {
                if (op == 11) {
                    flashFileResponse = new GetFlashFileInfoResponse();
                } else if (op == 12) {
                    flashFileResponse = new GetFlashFreeSpaceResponse();
                }
            } else if (param.getFlag() == 1) {
                flashFileResponse = new WriteDataResultResponse();
            }
            if (flashFileResponse != null && flashFileResponse.parseData(paramData) > 0) {
                externalFlashIOCtrlResponse = flashFileResponse;
            }
            externalFlashIOCtrlCmd.setResponse(externalFlashIOCtrlResponse).setStatus(basePacket.getStatus()).setOpCodeSn(basePacket.getOpCodeSn());
            return externalFlashIOCtrlCmd;
        }
        if (opCode != 26) {
            if (opCode != 214) {
                return null;
            }
            return new GetExternalFlashMsgCmd().setOpCodeSn(basePacket.getOpCodeSn());
        }
        ExternalFlashIOCtrlParam externalFlashIOCtrlParam = new ExternalFlashIOCtrlParam();
        if (externalFlashIOCtrlParam.parseData(paramData) <= 0) {
            return null;
        }
        switch (externalFlashIOCtrlParam.getOp()) {
            case 0:
                writeDataParam = new WriteDataParam();
                break;
            case 1:
                writeDataParam = new ReadDataParam();
                break;
            case 2:
                writeDataParam = new CreateFlashFileParam();
                break;
            case 3:
                writeDataParam = new DialActionParam();
                switch (externalFlashIOCtrlParam.getFlag()) {
                    case 0:
                        writeDataParam = new GetUsingDialParam();
                        break;
                    case 1:
                        writeDataParam = new SetUsingDialParam();
                        break;
                    case 2:
                        writeDataParam = new NotifyDialParam();
                        break;
                    case 3:
                        writeDataParam = new GetDialExternalInfoParam();
                        break;
                    case 4:
                        writeDataParam = new EnableCustomDialBgParam();
                        break;
                    case 5:
                        writeDataParam = new GetDialBgParam();
                        break;
                    case 6:
                        writeDataParam = new NotifyDialBgParam();
                        break;
                }
                break;
            case 4:
                writeDataParam = new EraseDataParam();
                break;
            case 5:
                writeDataParam = new DeleteFlashFileParam();
                break;
            case 6:
                writeDataParam = new WriteProtectionParam();
                break;
            case 7:
                writeDataParam = new SetUpdateDialFlagParam();
                break;
            case 8:
                writeDataParam = new QueryWriteResultParam();
                break;
            case 9:
                writeDataParam = new SetUpdateResourceFlagParam();
                break;
            case 10:
                writeDataParam = new RestoreSystemParam();
                break;
            case 11:
                writeDataParam = new GetFlashFileInfoParam();
                break;
            case 12:
                writeDataParam = new GetFlashFreeSpaceParam();
                break;
        }
        if (writeDataParam != null && writeDataParam.parseData(paramData) > 0) {
            externalFlashIOCtrlParam = writeDataParam;
        }
        return new ExternalFlashIOCtrlCmd(basePacket.getHasResponse() == 1 ? 2 : 1, externalFlashIOCtrlParam).setOpCodeSn(basePacket.getOpCodeSn());
    }
}
