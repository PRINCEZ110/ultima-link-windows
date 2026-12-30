package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.bean.command.auracast.param.ActionParam;
import com.jieli.bluetooth.bean.command.auracast.param.AddSourceParam;
import com.jieli.bluetooth.bean.command.auracast.param.AuracastBroadcastSettingsParam;
import com.jieli.bluetooth.bean.command.auracast.param.AuracastCtrlParam;
import com.jieli.bluetooth.bean.command.auracast.param.DeviceStateParam;
import com.jieli.bluetooth.bean.command.auracast.param.GetOperatingSourceParam;
import com.jieli.bluetooth.bean.command.auracast.param.LoginParam;
import com.jieli.bluetooth.bean.command.auracast.param.ModifyLoginPwdParam;
import com.jieli.bluetooth.bean.command.auracast.param.NotifyAuracastBroadcastParam;
import com.jieli.bluetooth.bean.command.auracast.param.NotifyAuracastBroadcastSettingsParam;
import com.jieli.bluetooth.bean.command.auracast.param.NotifyAuracastBroadcastStateParam;
import com.jieli.bluetooth.bean.command.auracast.param.NotifyDeviceStateParam;
import com.jieli.bluetooth.bean.command.auracast.param.ReadAuracastBroadcastSettingsParam;
import com.jieli.bluetooth.bean.command.auracast.param.ReadDeviceStateParam;
import com.jieli.bluetooth.bean.command.auracast.param.RebootParam;
import com.jieli.bluetooth.bean.command.auracast.param.RemoveSourceParam;
import com.jieli.bluetooth.bean.command.auracast.param.ScanParam;
import com.jieli.bluetooth.bean.command.auracast.param.SetAuracastBroadcastSettingsParam;
import com.jieli.bluetooth.bean.command.auracast.response.ActionResponse;
import com.jieli.bluetooth.bean.command.auracast.response.AuracastBroadcastSettingsResponse;
import com.jieli.bluetooth.bean.command.auracast.response.AuracastCtrlResponse;
import com.jieli.bluetooth.bean.command.auracast.response.DeviceStateResponse;
import com.jieli.bluetooth.bean.command.auracast.response.GetOperatingSourceResponse;
import com.jieli.bluetooth.bean.command.auracast.response.ReadAuracastBroadcastSettingsResponse;
import com.jieli.bluetooth.bean.command.auracast.response.ReadDeviceStateResponse;
import com.jieli.bluetooth.bean.command.auracast.response.ResultResponse;
import com.jieli.bluetooth.bean.command.auracast.response.ScanResponse;
import com.jieli.bluetooth.bean.command.auracast.response.SetAuracastBroadcastSettingsResponse;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;

/* JADX INFO: loaded from: classes.dex */
public class AuracastAssistantCmdHandler implements ICmdHandler {
    /* JADX WARN: Code duplicated, block: B:34:0x0062 A[PHI: r5
  0x0062: PHI (r5v7 com.jieli.bluetooth.bean.command.auracast.param.ActionParam) = 
  (r5v6 com.jieli.bluetooth.bean.command.auracast.param.ActionParam)
  (r5v8 com.jieli.bluetooth.bean.command.auracast.param.ActionParam)
 binds: [B:47:0x00a2, B:33:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x013c A[PHI: r3
  0x013c: PHI (r3v5 com.jieli.bluetooth.bean.command.auracast.response.ActionResponse) = 
  (r3v4 com.jieli.bluetooth.bean.command.auracast.response.ActionResponse)
  (r3v6 com.jieli.bluetooth.bean.command.auracast.response.ActionResponse)
  (r3v9 com.jieli.bluetooth.bean.command.auracast.response.ActionResponse)
 binds: [B:100:0x0182, B:94:0x016a, B:84:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd$Response] */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.jieli.bluetooth.bean.base.CommonResponse] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v8, types: [com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd$Param] */
    /* JADX WARN: Type inference failed for: r9v9, types: [com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd$Param] */
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        ActionResponse deviceStateResponse;
        ActionParam auracastCtrlParam;
        IDataOp scanResponse = null;
        if (basePacket == null || basePacket.getOpCode() != 53) {
            return null;
        }
        byte[] paramData = basePacket.getParamData();
        int i3 = basePacket.getHasResponse() == 1 ? 2 : 1;
        if (basePacket.getType() != 1) {
            CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
            ?? response = new AuracastAssistantCmd.Response();
            if (response.parseData(paramData) <= 0) {
                return null;
            }
            int op = response.getOp();
            if (op == 1) {
                scanResponse = new ScanResponse();
            } else if (op == 3) {
                deviceStateResponse = new DeviceStateResponse();
                if (deviceStateResponse.parseData(paramData) > 0) {
                    if (deviceStateResponse.getAction() == 0) {
                        scanResponse = new ReadDeviceStateResponse();
                    } else {
                        scanResponse = deviceStateResponse;
                    }
                }
            } else if (op != 4) {
                switch (op) {
                    case 32:
                        scanResponse = new ResultResponse(32);
                        break;
                    case 33:
                        scanResponse = new ResultResponse(33);
                        break;
                    case 34:
                        deviceStateResponse = new AuracastBroadcastSettingsResponse();
                        if (deviceStateResponse.parseData(paramData) > 0) {
                            int action = deviceStateResponse.getAction();
                            if (action == 0) {
                                scanResponse = new ReadAuracastBroadcastSettingsResponse();
                            } else if (action == 1) {
                                scanResponse = new SetAuracastBroadcastSettingsResponse();
                            } else {
                                scanResponse = deviceStateResponse;
                            }
                        }
                        break;
                }
            } else {
                deviceStateResponse = new AuracastCtrlResponse();
                if (deviceStateResponse.parseData(paramData) > 0) {
                    if (deviceStateResponse.getAction() == 3) {
                        scanResponse = new GetOperatingSourceResponse();
                    } else {
                        scanResponse = deviceStateResponse;
                    }
                }
            }
            if (scanResponse != null && scanResponse.parseData(paramData) > 0) {
                response = scanResponse;
            }
            return (command instanceof AuracastAssistantCmd ? (AuracastAssistantCmd) command : new AuracastAssistantCmd(new AuracastAssistantCmd.Param())).setResponse(response).setStatus(basePacket.getStatus()).setOpCodeSn(basePacket.getOpCodeSn());
        }
        ?? param = new AuracastAssistantCmd.Param();
        if (param.parseData(paramData) <= 0) {
            return null;
        }
        int op2 = param.getOp();
        if (op2 == 1) {
            scanResponse = new ScanParam();
        } else if (op2 == 2) {
            scanResponse = new NotifyAuracastBroadcastParam();
        } else if (op2 == 3) {
            DeviceStateParam deviceStateParam = new DeviceStateParam();
            if (deviceStateParam.parseData(paramData) > 0) {
                int action2 = deviceStateParam.getAction();
                scanResponse = action2 != 2 ? action2 != 35 ? deviceStateParam : new ReadDeviceStateParam() : new NotifyDeviceStateParam();
            }
        } else if (op2 == 4) {
            auracastCtrlParam = new AuracastCtrlParam();
            if (auracastCtrlParam.parseData(paramData) > 0) {
                int action3 = auracastCtrlParam.getAction();
                if (action3 == 1) {
                    scanResponse = new AddSourceParam();
                } else if (action3 == 2) {
                    scanResponse = new RemoveSourceParam();
                } else if (action3 != 3) {
                    scanResponse = auracastCtrlParam;
                } else {
                    scanResponse = new GetOperatingSourceParam();
                }
            }
        } else if (op2 != 5) {
            switch (op2) {
                case 32:
                    scanResponse = new LoginParam();
                    break;
                case 33:
                    scanResponse = new ModifyLoginPwdParam();
                    break;
                case 34:
                    auracastCtrlParam = new AuracastBroadcastSettingsParam();
                    if (auracastCtrlParam.parseData(paramData) > 0) {
                        int action4 = auracastCtrlParam.getAction();
                        if (action4 == 0) {
                            scanResponse = new ReadAuracastBroadcastSettingsParam();
                        } else if (action4 == 1) {
                            scanResponse = new SetAuracastBroadcastSettingsParam();
                        } else if (action4 == 2) {
                            scanResponse = new NotifyAuracastBroadcastSettingsParam();
                        } else {
                            scanResponse = auracastCtrlParam;
                        }
                    }
                    break;
                case 35:
                    scanResponse = new RebootParam();
                    break;
            }
        } else {
            scanResponse = new NotifyAuracastBroadcastStateParam();
        }
        if (scanResponse != null && scanResponse.parseData(paramData) > 0) {
            param = scanResponse;
        }
        return new AuracastAssistantCmd(i3, param).setOpCodeSn(basePacket.getOpCodeSn());
    }
}
