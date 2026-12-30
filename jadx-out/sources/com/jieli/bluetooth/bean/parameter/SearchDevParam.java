package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class SearchDevParam extends BaseParameter {
    private int type = -1;
    private int op = -1;
    private int timeoutSec = -1;
    private int way = -1;
    private int player = -1;

    public static class SearchDevResultParam extends SearchDevParam {
        private final int result;

        public SearchDevResultParam(int i3) {
            this.result = i3;
        }

        @Override // com.jieli.bluetooth.bean.parameter.SearchDevParam, com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return new byte[]{CHexConver.intToByte(this.result)};
        }

        public int getResult() {
            return this.result;
        }

        @Override // com.jieli.bluetooth.bean.parameter.SearchDevParam, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return "SearchDevResultParam{result=" + this.result + ", type=" + getResult() + ", op=" + getOp() + ", timeoutSec=" + getTimeoutSec() + ", way=" + getWay() + ", player=" + getPlayer() + '}';
        }
    }

    public SearchDevParam() {
    }

    public int getOp() {
        return this.op;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        byte[] bArrInt2byte2 = CHexConver.int2byte2(this.timeoutSec);
        byte[] bArr = {CHexConver.intToByte(this.type), CHexConver.intToByte(this.op), 0, 0, CHexConver.intToByte(this.way), CHexConver.intToByte(this.player)};
        System.arraycopy(bArrInt2byte2, 0, bArr, 2, bArrInt2byte2.length);
        return bArr;
    }

    public int getPlayer() {
        return this.player;
    }

    public int getTimeoutSec() {
        return this.timeoutSec;
    }

    public int getType() {
        return this.type;
    }

    public int getWay() {
        return this.way;
    }

    public SearchDevParam setOp(int i3) {
        this.op = i3;
        return this;
    }

    public SearchDevParam setPlayer(int i3) {
        this.player = i3;
        return this;
    }

    public SearchDevParam setTimeoutSec(int i3) {
        this.timeoutSec = i3;
        return this;
    }

    public SearchDevParam setType(int i3) {
        this.type = i3;
        return this;
    }

    public SearchDevParam setWay(int i3) {
        this.way = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("SearchDevParam{type=");
        sb.append(this.type);
        sb.append(", op=");
        sb.append(this.op);
        sb.append(", timeoutSec=");
        sb.append(this.timeoutSec);
        sb.append(", way=");
        sb.append(this.way);
        sb.append(", player=");
        return n.k(sb, this.player, '}');
    }

    public SearchDevParam(int i3, int i6, int i7, int i8, int i9) {
        setType(i3).setOp(i6).setTimeoutSec(i7).setWay(i8).setPlayer(i9);
    }
}
