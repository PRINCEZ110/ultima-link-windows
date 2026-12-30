package com.jieli.bluetooth.bean.command.file_op;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class NotifyPrepareEnvCmd extends CommandWithParamAndResponse<Param, CommonResponse> {
    public static final byte ENV_DELETE_FILE = 1;
    public static final byte ENV_FORMAT_DEVICE = 2;
    public static final byte ENV_TRANSFER_LARGE_FILE = 0;

    public static class NotifyPrepareTransferLargeFileParam extends Param {
        public NotifyPrepareTransferLargeFileParam() {
            super((byte) 0);
        }
    }

    public static class Param extends BaseParameter {
        private byte env;

        public Param(byte b3) {
            this.env = b3;
        }

        public byte getEnv() {
            return this.env;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return new byte[]{this.env};
        }

        public void setEnv(byte b3) {
            this.env = b3;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return n.k(new StringBuilder("Param{env="), this.env, '}');
        }
    }

    public NotifyPrepareEnvCmd(Param param) {
        super(33, "NotifyPrepareEnvCmd", param);
    }
}
