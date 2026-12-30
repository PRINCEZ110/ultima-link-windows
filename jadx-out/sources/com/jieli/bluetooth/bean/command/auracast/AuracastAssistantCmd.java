package com.jieli.bluetooth.bean.command.auracast;

import a3.n;
import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;
import com.jieli.bluetooth.bean.auracast.transmitter.TransmitterSettings;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.command.auracast.param.AddSourceParam;
import com.jieli.bluetooth.bean.command.auracast.param.GetOperatingSourceParam;
import com.jieli.bluetooth.bean.command.auracast.param.LoginParam;
import com.jieli.bluetooth.bean.command.auracast.param.ModifyLoginPwdParam;
import com.jieli.bluetooth.bean.command.auracast.param.ReadDeviceStateParam;
import com.jieli.bluetooth.bean.command.auracast.param.RebootParam;
import com.jieli.bluetooth.bean.command.auracast.param.RemoveSourceParam;
import com.jieli.bluetooth.bean.command.auracast.param.ScanParam;
import com.jieli.bluetooth.bean.command.auracast.param.SetAuracastBroadcastSettingsParam;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class AuracastAssistantCmd extends CommandBase<Param, Response> {
    public static final int ACTION_ADD_SOURCE = 1;
    public static final int ACTION_GET_LISTENING_SOURCE = 3;
    public static final int ACTION_NOTIFY = 2;
    public static final int ACTION_READ = 0;
    public static final int ACTION_REBOOT = 1;
    public static final int ACTION_REMOVE_SOURCE = 2;
    public static final int ACTION_RESET = 2;
    public static final int ACTION_SET = 1;
    public static final int ACTION_SHUTDOWN = 0;
    public static final int OP_AURACAST_BROADCAST_CTRL = 4;
    public static final int OP_AURACAST_BROADCAST_SETTINGS = 34;
    public static final int OP_DEVICE_LOGIN = 32;
    public static final int OP_DEVICE_STATE = 3;
    public static final int OP_MODIFY_LOGIN_PASSWORD = 33;
    public static final int OP_NOTIFY_AURACAST_BROADCAST_STATE = 5;
    public static final int OP_NOTIFY_AURCAST_BROADCAST_INFO = 2;
    public static final int OP_REBOOT_DEVICE = 35;
    public static final int OP_SCAN_AURACAST_BROADCAST = 1;

    public static class Param extends BaseParameter implements IDataOp {
        private int op;
        private byte[] parameter;

        public Param() {
            this(0, new byte[0]);
        }

        public int getOp() {
            return this.op;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        public byte[] getParameter() {
            return this.parameter;
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            if (bArr == null || bArr.length < 1) {
                return 0;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            this.op = CHexConver.byteToInt(byteBufferWrap.get());
            if (byteBufferWrap.hasRemaining()) {
                byte[] bArr2 = new byte[byteBufferWrap.remaining()];
                this.parameter = bArr2;
                byteBufferWrap.get(bArr2);
            } else {
                this.parameter = new byte[0];
            }
            return byteBufferWrap.position();
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(this.op);
            byte[] bArr = this.parameter;
            if (bArr != null && bArr.length > 0) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException unused) {
                }
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            StringBuilder sb = new StringBuilder("Param{op=");
            sb.append(this.op);
            sb.append(", parameter=");
            return n.o(this.parameter, sb, '}');
        }

        public Param(int i3, byte[] bArr) {
            this.op = i3;
            this.parameter = bArr;
        }
    }

    public static class Response extends CommonResponse implements IDataOp {
        private int op;
        private byte[] responseData;

        public Response() {
            this(0, new byte[0]);
        }

        public int getOp() {
            return this.op;
        }

        public byte[] getResponseData() {
            return this.responseData;
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            if (bArr == null || bArr.length < 1) {
                return 0;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            setRawData(bArr);
            this.op = CHexConver.byteToInt(byteBufferWrap.get());
            if (byteBufferWrap.hasRemaining()) {
                byte[] bArr2 = new byte[byteBufferWrap.remaining()];
                this.responseData = bArr2;
                byteBufferWrap.get(bArr2);
            } else {
                this.responseData = new byte[0];
            }
            return byteBufferWrap.position();
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(this.op);
            byte[] bArr = this.responseData;
            if (bArr != null && bArr.length > 0) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException unused) {
                }
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            StringBuilder sb = new StringBuilder("Response{op=");
            sb.append(this.op);
            sb.append(", responseData=");
            return n.o(this.responseData, sb, '}');
        }

        public Response(int i3, byte[] bArr) {
            this.op = i3;
            this.responseData = bArr;
        }
    }

    public AuracastAssistantCmd(Param param) {
        this(2, param);
    }

    public static AuracastAssistantCmd buildAddSourceCmd(AuracastBroadcast auracastBroadcast) {
        return new AuracastAssistantCmd(new AddSourceParam(auracastBroadcast));
    }

    public static AuracastAssistantCmd buildGetOperatingSourceCmd() {
        return new AuracastAssistantCmd(new GetOperatingSourceParam());
    }

    public static AuracastAssistantCmd buildLoginCmd(String str) {
        return new AuracastAssistantCmd(new LoginParam(str));
    }

    public static AuracastAssistantCmd buildModifyLoginPwdCmd(String str, String str2) {
        return new AuracastAssistantCmd(new ModifyLoginPwdParam(str, str2));
    }

    public static AuracastAssistantCmd buildReadDeviceStateCmd(int... iArr) {
        return new AuracastAssistantCmd(new ReadDeviceStateParam(iArr));
    }

    public static AuracastAssistantCmd buildRebootCmd() {
        return new AuracastAssistantCmd(new RebootParam(1));
    }

    public static AuracastAssistantCmd buildRemoveSourceCmd() {
        return new AuracastAssistantCmd(new RemoveSourceParam());
    }

    public static AuracastAssistantCmd buildResetCmd() {
        return new AuracastAssistantCmd(new RebootParam(2));
    }

    public static AuracastAssistantCmd buildScanAuracastBroadcastCmd(int i3) {
        return new AuracastAssistantCmd(new ScanParam(i3));
    }

    public static AuracastAssistantCmd buildSetAuracastBroadcastSettingsCmd(TransmitterSettings transmitterSettings) {
        return new AuracastAssistantCmd(new SetAuracastBroadcastSettingsParam(transmitterSettings));
    }

    public static AuracastAssistantCmd buildShutdownCmd() {
        return new AuracastAssistantCmd(new RebootParam(0));
    }

    public AuracastAssistantCmd(int i3, Param param) {
        super(53, "AuracastAssistantCmd", i3);
        setParam(param);
    }
}
