package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.AttrBean;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.utils.ParseDataUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UpdateSysInfoParam extends BaseParameter {
    private List<AttrBean> attrBeanList;
    private byte function;

    public UpdateSysInfoParam() {
        this((byte) -1, new ArrayList());
    }

    public List<AttrBean> getAttrBeanList() {
        return this.attrBeanList;
    }

    public byte getFunction() {
        return this.function;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.function);
        List<AttrBean> list = this.attrBeanList;
        if (list != null) {
            try {
                Iterator<AttrBean> it = list.iterator();
                while (it.hasNext()) {
                    byteArrayOutputStream.write(it.next().toData());
                }
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.function = byteBufferWrap.get();
        if (byteBufferWrap.hasRemaining()) {
            byte[] bArr2 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr2);
            this.attrBeanList = ParseDataUtil.coverParamDataToAttrBeans(bArr2);
        }
        return bArr.length;
    }

    public UpdateSysInfoParam setAttrBeanList(List<AttrBean> list) {
        this.attrBeanList = list;
        return this;
    }

    public UpdateSysInfoParam setFunction(byte b3) {
        this.function = b3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("UpdateSysInfoParam{attrBeanList=");
        sb.append(this.attrBeanList);
        sb.append(", function=");
        return n.l(sb, this.function, "} ");
    }

    public UpdateSysInfoParam(byte b3, List<AttrBean> list) {
        setAttrBeanList(list);
        setFunction(b3);
    }
}
