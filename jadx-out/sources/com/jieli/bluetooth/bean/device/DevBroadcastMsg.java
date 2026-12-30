package com.jieli.bluetooth.bean.device;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class DevBroadcastMsg {
    private int action;
    private int chargingBinQuantity;
    private int deviceType;
    private String edrAddr;
    private boolean isDeviceCharging;
    private boolean isLeftCharging;
    private boolean isRightCharging;
    private int leftDeviceQuantity;
    private int pid;
    private int rightDeviceQuantity;
    private int seq;
    private boolean showDialog;
    private int uid;
    private int version;
    private int vid;

    public int getAction() {
        return this.action;
    }

    public int getChargingBinQuantity() {
        return this.chargingBinQuantity;
    }

    public int getDeviceType() {
        return this.deviceType;
    }

    public String getEdrAddr() {
        return this.edrAddr;
    }

    public int getLeftDeviceQuantity() {
        return this.leftDeviceQuantity;
    }

    public int getPid() {
        return this.pid;
    }

    public int getRightDeviceQuantity() {
        return this.rightDeviceQuantity;
    }

    public int getSeq() {
        return this.seq;
    }

    public int getUid() {
        return this.uid;
    }

    public int getVersion() {
        return this.version;
    }

    public int getVid() {
        return this.vid;
    }

    public boolean isDeviceCharging() {
        return this.isDeviceCharging;
    }

    public boolean isLeftCharging() {
        return this.isLeftCharging;
    }

    public boolean isRightCharging() {
        return this.isRightCharging;
    }

    public boolean isShowDialog() {
        return this.showDialog;
    }

    public void setAction(int i3) {
        this.action = i3;
    }

    public void setChargingBinQuantity(int i3) {
        this.chargingBinQuantity = i3;
    }

    public void setDeviceCharging(boolean z4) {
        this.isDeviceCharging = z4;
    }

    public void setDeviceType(int i3) {
        this.deviceType = i3;
    }

    public void setEdrAddr(String str) {
        this.edrAddr = str;
    }

    public void setLeftCharging(boolean z4) {
        this.isLeftCharging = z4;
    }

    public void setLeftDeviceQuantity(int i3) {
        this.leftDeviceQuantity = i3;
    }

    public void setPid(int i3) {
        this.pid = i3;
    }

    public void setRightCharging(boolean z4) {
        this.isRightCharging = z4;
    }

    public void setRightDeviceQuantity(int i3) {
        this.rightDeviceQuantity = i3;
    }

    public void setSeq(int i3) {
        this.seq = i3;
    }

    public void setShowDialog(boolean z4) {
        this.showDialog = z4;
    }

    public void setUid(int i3) {
        this.uid = i3;
    }

    public void setVersion(int i3) {
        this.version = i3;
    }

    public void setVid(int i3) {
        this.vid = i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DevBroadcastMsg{pid=");
        sb.append(this.pid);
        sb.append(", vid=");
        sb.append(this.vid);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", deviceType=");
        sb.append(this.deviceType);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", showDialog=");
        sb.append(this.showDialog);
        sb.append(", edrAddr='");
        sb.append(this.edrAddr);
        sb.append("', seq=");
        sb.append(this.seq);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", leftDeviceQuantity=");
        sb.append(this.leftDeviceQuantity);
        sb.append(", isLeftCharging=");
        sb.append(this.isLeftCharging);
        sb.append(", rightDeviceQuantity=");
        sb.append(this.rightDeviceQuantity);
        sb.append(", isRightCharging=");
        sb.append(this.isRightCharging);
        sb.append(", chargingBinQuantity=");
        sb.append(this.chargingBinQuantity);
        sb.append(", isDeviceCharging=");
        return n.n(sb, this.isDeviceCharging, '}');
    }
}
