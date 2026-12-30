package com.jieli.bluetooth.bean.base;

import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.utils.CommonUtil;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CommandBase<P extends BaseParameter, R extends CommonResponse> {
    public static final int FLAG_HAVE_PARAMETER_AND_RESPONSE = 2;
    public static final int FLAG_HAVE_PARAMETER_NO_RESPONSE = 1;
    public static final int FLAG_NO_PARAMETER_AND_RESPONSE = 0;
    public static final int FLAG_NO_PARAMETER_HAVE_RESPONSE = 3;
    private int OpCodeSn;
    private final String name;
    private final int opCode;
    private P param;
    private R response;
    private int status;
    private final int type;

    public CommandBase(int i3, String str) {
        this(i3, str, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            CommandBase commandBase = (CommandBase) obj;
            if (this.OpCodeSn == commandBase.OpCodeSn && this.opCode == commandBase.opCode) {
                return true;
            }
        }
        return false;
    }

    public int getId() {
        return this.opCode;
    }

    public String getName() {
        return this.name;
    }

    public int getOpCodeSn() {
        return this.OpCodeSn;
    }

    public P getParam() {
        return this.param;
    }

    public R getResponse() {
        return this.response;
    }

    public int getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.OpCodeSn), Integer.valueOf(this.opCode));
    }

    public boolean isResponseCmd() {
        int i3 = this.type;
        if (i3 != 2) {
            return i3 == 3 && this.param == null && this.response != null;
        }
        return (this.param == null || this.response == null) ? false : true;
    }

    public CommandBase setOpCodeSn(int i3) {
        this.OpCodeSn = i3;
        return this;
    }

    public CommandBase setParam(P p5) {
        this.param = p5;
        return this;
    }

    public CommandBase setResponse(R r3) {
        this.response = r3;
        return this;
    }

    public CommandBase setStatus(int i3) {
        this.status = i3;
        return this;
    }

    public String toString() {
        return "CommandBase{OpCodeSn=" + this.OpCodeSn + ", opCode=" + CommonUtil.formatInt(this.opCode) + ", name='" + this.name + "', type=" + this.type + ", status=" + this.status + ", param=" + this.param + ", response=" + this.response + '}';
    }

    public CommandBase(int i3, String str, int i6) {
        this.opCode = i3;
        this.name = str;
        this.type = i6;
    }
}
