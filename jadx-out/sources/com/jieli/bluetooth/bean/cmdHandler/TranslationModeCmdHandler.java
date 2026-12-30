package com.jieli.bluetooth.bean.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.translation.TranslationModeCmd;
import com.jieli.bluetooth.exception.ParseDataException;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.tool.CommandHelper;

/* JADX INFO: loaded from: classes.dex */
public class TranslationModeCmdHandler implements ICmdHandler {
    @Override // com.jieli.bluetooth.interfaces.command.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        int opCode;
        if (basePacket == null || (opCode = basePacket.getOpCode()) != 52) {
            return null;
        }
        byte[] paramData = basePacket.getParamData();
        int i3 = 1;
        if (basePacket.getType() != 1) {
            CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, opCode, basePacket.getOpCodeSn());
            try {
                TranslationModeCmd.Response response = new TranslationModeCmd.Response(paramData);
                int op = response.getOp();
                if (op == 0) {
                    response = new TranslationModeCmd.ReadModeResponse(paramData);
                } else if (op == 1) {
                    response = new TranslationModeCmd.SetModeResponse(paramData);
                } else if (op == 4) {
                    response = new TranslationModeCmd.CheckCacheInfoResponse(paramData);
                }
                TranslationModeCmd translationModeCmd = command != null ? (TranslationModeCmd) command : new TranslationModeCmd(new TranslationModeCmd.Param(new byte[0]));
                translationModeCmd.setResponse(response).setOpCodeSn(basePacket.getOpCodeSn()).setStatus(basePacket.getStatus());
                return translationModeCmd;
            } catch (ParseDataException e7) {
                e7.printStackTrace();
                return null;
            }
        }
        try {
            TranslationModeCmd.Param param = new TranslationModeCmd.Param(paramData);
            int op2 = param.getOp();
            if (op2 == 0) {
                param = new TranslationModeCmd.ReadModeParam(paramData);
            } else if (op2 == 1) {
                param = new TranslationModeCmd.SetModeParam(paramData);
            } else if (op2 == 2) {
                param = new TranslationModeCmd.NotifyModeParam(paramData);
            } else if (op2 == 3) {
                param = new TranslationModeCmd.PushAudioDataParam(paramData);
            } else if (op2 == 4) {
                param = new TranslationModeCmd.CheckCacheInfoParam(paramData);
            } else if (op2 == 5) {
                param = new TranslationModeCmd.NotifyCacheInfoParam(paramData);
            }
            if (op2 != 2 && op2 != 3 && op2 != 5) {
                i3 = 2;
            }
            return new TranslationModeCmd(i3, param).setOpCodeSn(basePacket.getOpCodeSn());
        } catch (ParseDataException e8) {
            e8.printStackTrace();
            return null;
        }
    }
}
