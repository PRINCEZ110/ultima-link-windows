package com.jieli.bluetooth.bean.command.double_connect;

import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.device.double_connect.ConnectedBtInfo;
import com.jieli.bluetooth.bean.device.double_connect.DeviceBtInfo;

/* JADX INFO: loaded from: classes.dex */
public class QueryPhoneBtInfoCmd extends CommandBase<Param, Response> {

    public static class NotifyParam extends Param {
        private final ConnectedBtInfo connectedBtInfo = new ConnectedBtInfo();

        public ConnectedBtInfo getConnectedBtInfo() {
            return this.connectedBtInfo;
        }

        @Override // com.jieli.bluetooth.bean.command.double_connect.QueryPhoneBtInfoCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return this.connectedBtInfo.toData();
        }

        @Override // com.jieli.bluetooth.bean.command.double_connect.QueryPhoneBtInfoCmd.Param
        public int parseData(byte[] bArr) {
            return this.connectedBtInfo.parseConnectedDeviceBtData(bArr);
        }

        @Override // com.jieli.bluetooth.bean.command.double_connect.QueryPhoneBtInfoCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return "NotifyParam{connectedBtInfo=" + this.connectedBtInfo + "} ";
        }
    }

    public static class Param extends BaseParameter {
        private DeviceBtInfo deviceBtInfo;

        public DeviceBtInfo getDeviceBtInfo() {
            return this.deviceBtInfo;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            DeviceBtInfo deviceBtInfo = this.deviceBtInfo;
            return deviceBtInfo != null ? deviceBtInfo.toData() : new byte[0];
        }

        public int parseData(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            DeviceBtInfo deviceBtInfo = new DeviceBtInfo();
            int data = deviceBtInfo.parseData(bArr);
            if (data > 0) {
                setDeviceBtInfo(deviceBtInfo);
            }
            return data;
        }

        public Param setDeviceBtInfo(DeviceBtInfo deviceBtInfo) {
            this.deviceBtInfo = deviceBtInfo;
            return this;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return "Param{deviceBtInfo=" + this.deviceBtInfo + '}';
        }
    }

    public static class Response extends CommonResponse {
        private final ConnectedBtInfo connectedBtInfo = new ConnectedBtInfo();

        public ConnectedBtInfo getConnectedBtInfo() {
            return this.connectedBtInfo;
        }

        public int parseData(byte[] bArr) {
            return this.connectedBtInfo.parseConnectedDeviceBtData(bArr);
        }

        @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            return "Response{connectedBtInfo=" + this.connectedBtInfo + '}';
        }
    }

    public QueryPhoneBtInfoCmd() {
        this(2);
        setParam(new Param());
    }

    public QueryPhoneBtInfoCmd(int i3) {
        super(49, "QueryPhoneBtInfoCmd", i3);
    }
}
