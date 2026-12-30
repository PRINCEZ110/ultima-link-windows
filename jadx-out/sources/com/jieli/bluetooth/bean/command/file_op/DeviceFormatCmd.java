package com.jieli.bluetooth.bean.command.file_op;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public final class DeviceFormatCmd extends CommandWithParamAndResponse<Param, Response> {

    public static final class Param extends BaseParameter {
        private int devHandle;

        public Param(int i3) {
            this.devHandle = i3;
        }

        public int getDevHandle() {
            return this.devHandle;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return CHexConver.intToBigBytes(this.devHandle);
        }

        public void setDevHandle(int i3) {
            this.devHandle = i3;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return n.k(new StringBuilder("Param{devHandle="), this.devHandle, '}');
        }
    }

    public static final class Response extends CommonResponse {
        private int reason;

        public Response(int i3) {
            this.reason = i3;
        }

        public int getReason() {
            return this.reason;
        }

        public void setReason(int i3) {
            this.reason = i3;
        }

        @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            return n.k(new StringBuilder("Response{reason="), this.reason, '}');
        }
    }

    public DeviceFormatCmd(Param param) {
        super(34, "DelDevFileCmd", param);
    }
}
