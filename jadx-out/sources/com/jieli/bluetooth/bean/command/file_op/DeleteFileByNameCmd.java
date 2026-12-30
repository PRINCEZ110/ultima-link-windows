package com.jieli.bluetooth.bean.command.file_op;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class DeleteFileByNameCmd extends CommandWithParamAndResponse<Param, Response> {

    public static class Param extends BaseParameter {
        private final String name;

        public Param(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            int length = this.name.length();
            byte[] bArr = new byte[length + 1];
            System.arraycopy(this.name.getBytes(), 0, bArr, 1, length);
            return bArr;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return n.m(new StringBuilder("Param{name='"), this.name, "'}");
        }
    }

    public static class Response extends CommonResponse {
    }

    public DeleteFileByNameCmd(Param param) {
        super(35, DeleteFileByNameCmd.class.getCanonicalName(), param);
    }
}
