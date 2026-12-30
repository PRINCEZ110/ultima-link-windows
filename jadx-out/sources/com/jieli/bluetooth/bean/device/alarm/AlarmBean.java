package com.jieli.bluetooth.bean.device.alarm;

import a3.n;
import com.jieli.bluetooth.bean.base.AttrBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AlarmBean {
    private int bellCluster;
    private String bellName;
    private byte bellType;
    private byte devIndex;
    private byte hour;
    private byte index;
    private byte min;
    private String name;
    private boolean open;
    private byte repeatMode;
    private String reserved;
    private int version;

    public static AttrBean toAttrbean(List<AlarmBean> list, boolean z4) {
        byte[] bArr;
        AttrBean attrBeanC = n.c((byte) 1);
        int i3 = 2;
        if (z4) {
            bArr = new byte[list.size() + 2];
            bArr[0] = 1;
            bArr[1] = (byte) list.size();
            Iterator<AlarmBean> it = list.iterator();
            while (it.hasNext()) {
                bArr[i3] = it.next().getIndex();
                i3++;
            }
        } else {
            ArrayList arrayList = new ArrayList();
            for (AlarmBean alarmBean : list) {
                arrayList.add(Byte.valueOf(alarmBean.getIndex()));
                arrayList.add(Byte.valueOf(alarmBean.isOpen() ? (byte) 1 : (byte) 0));
                arrayList.add(Byte.valueOf(alarmBean.getRepeatMode()));
                arrayList.add(Byte.valueOf(alarmBean.getHour()));
                arrayList.add(Byte.valueOf(alarmBean.getMin()));
                byte[] bytes = alarmBean.getName().getBytes();
                arrayList.add(Byte.valueOf((byte) bytes.length));
                for (byte b3 : bytes) {
                    arrayList.add(Byte.valueOf(b3));
                }
                if (alarmBean.version == 1) {
                    arrayList.add(Byte.valueOf(alarmBean.bellType));
                    arrayList.add(Byte.valueOf(alarmBean.devIndex));
                    arrayList.add(Byte.valueOf((byte) (alarmBean.bellCluster >> 24)));
                    arrayList.add(Byte.valueOf((byte) ((alarmBean.bellCluster >> 16) & 255)));
                    arrayList.add(Byte.valueOf((byte) ((alarmBean.bellCluster >> 8) & 255)));
                    arrayList.add(Byte.valueOf((byte) (alarmBean.bellCluster & 255)));
                    byte[] bytes2 = alarmBean.getBellName().getBytes();
                    arrayList.add(Byte.valueOf((byte) bytes2.length));
                    for (byte b5 : bytes2) {
                        arrayList.add(Byte.valueOf(b5));
                    }
                }
            }
            byte[] bArr2 = new byte[arrayList.size() + 2];
            bArr2[0] = 0;
            bArr2[1] = (byte) list.size();
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                bArr2[i6 + 2] = ((Byte) arrayList.get(i6)).byteValue();
            }
            bArr = bArr2;
        }
        attrBeanC.setAttrData(bArr);
        return attrBeanC;
    }

    public AlarmBean copy() {
        return new AlarmBean().setIndex(getIndex()).setHour(getHour()).setMin(getMin()).setName(getName()).setRepeatMode(getRepeatMode()).setReserved(getReserved()).setBellType(this.bellType).setBellName(this.bellName).setBellCluster(this.bellCluster).setVersion(this.version).setDevIndex(this.devIndex).setOpen(isOpen());
    }

    public int getBellCluster() {
        return this.bellCluster;
    }

    public String getBellName() {
        return this.bellName;
    }

    public byte getBellType() {
        return this.bellType;
    }

    public byte getDevIndex() {
        return this.devIndex;
    }

    public byte getHour() {
        return this.hour;
    }

    public byte getIndex() {
        return this.index;
    }

    public byte getMin() {
        return this.min;
    }

    public String getName() {
        String str = this.name;
        return str == null ? "" : str;
    }

    public byte getRepeatMode() {
        return this.repeatMode;
    }

    public String getReserved() {
        return this.reserved;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean isOpen() {
        return this.open;
    }

    public AlarmBean setBellCluster(int i3) {
        this.bellCluster = i3;
        return this;
    }

    public AlarmBean setBellName(String str) {
        this.bellName = str;
        return this;
    }

    public AlarmBean setBellType(byte b3) {
        this.bellType = b3;
        return this;
    }

    public AlarmBean setDevIndex(byte b3) {
        this.devIndex = b3;
        return this;
    }

    public AlarmBean setHour(byte b3) {
        this.hour = b3;
        return this;
    }

    public AlarmBean setIndex(byte b3) {
        this.index = b3;
        return this;
    }

    public AlarmBean setMin(byte b3) {
        this.min = b3;
        return this;
    }

    public AlarmBean setName(String str) {
        this.name = str;
        return this;
    }

    public AlarmBean setOpen(boolean z4) {
        this.open = z4;
        return this;
    }

    public AlarmBean setRepeatMode(byte b3) {
        this.repeatMode = b3;
        return this;
    }

    public AlarmBean setReserved(String str) {
        this.reserved = str;
        return this;
    }

    public AlarmBean setVersion(int i3) {
        this.version = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AlarmBean{index=");
        sb.append((int) this.index);
        sb.append(", name='");
        sb.append(this.name);
        sb.append("', hour=");
        sb.append((int) this.hour);
        sb.append(", min=");
        sb.append((int) this.min);
        sb.append(", repeatMode=");
        sb.append((int) this.repeatMode);
        sb.append(", reserved='");
        sb.append(this.reserved);
        sb.append("', open=");
        sb.append(this.open);
        sb.append(", bellType=");
        sb.append((int) this.bellType);
        sb.append(", bellCluster=");
        sb.append(this.bellCluster);
        sb.append(", bellName='");
        sb.append(this.bellName);
        sb.append("', devIndex='");
        sb.append((int) this.devIndex);
        sb.append("', version='");
        return n.l(sb, this.version, "'}");
    }

    public static AttrBean toAttrbean(AlarmBean alarmBean, boolean z4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(alarmBean);
        return toAttrbean(arrayList, z4);
    }
}
