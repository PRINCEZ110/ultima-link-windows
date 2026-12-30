package com.jieli.bluetooth.bean;

import a3.n;
import com.jieli.bluetooth.constant.JL_DeviceType;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class BleScanMessage implements Serializable {
    private int action;
    private int chargingBinMode;
    private int chargingBinQuantity;
    private int chargingBinStatus;
    private int connectWay;
    private String edrAddr;
    private int edrStatus;
    private String flagContent;
    private byte[] hash;
    private boolean isDeviceCharging;
    private boolean isLeAudioConnected;
    private boolean isLeftCharging;
    private boolean isOTA;
    private boolean isReuseLeAudioAddress;
    private boolean isRightCharging;
    private boolean isSupportChargingCase;
    private boolean isSupportLeAudio;
    private int leftDeviceQuantity;
    private int mainDevFlag;
    private byte[] otaADVReserve;
    private int otaADVVersion;
    private String otaBleAddress;
    private int pid;
    private byte[] rawData;
    private int rightDeviceQuantity;
    private int rssi;
    private int seq;
    private boolean showDialog;
    private int twsFlag;
    private int uid;
    private int version;
    private int vid;
    private int deviceType = -1;
    private boolean isEnableConnect = true;

    private int formatQuantity(int i3) {
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 > 100) {
            return 100;
        }
        return i3;
    }

    public boolean baseEquals(BleScanMessage bleScanMessage) {
        return bleScanMessage != null && bleScanMessage.getEdrAddr() != null && bleScanMessage.getEdrAddr().equals(this.edrAddr) && bleScanMessage.getVid() == this.vid && bleScanMessage.getUid() == this.uid && bleScanMessage.getPid() == this.pid;
    }

    public int getAction() {
        return this.action;
    }

    public int getChargingBinMode() {
        return this.chargingBinMode;
    }

    public int getChargingBinQuantity() {
        return this.chargingBinQuantity;
    }

    public int getChargingBinStatus() {
        return this.chargingBinStatus;
    }

    public int getConnectWay() {
        return this.connectWay;
    }

    public int getDeviceType() {
        return this.deviceType;
    }

    public String getEdrAddr() {
        return this.edrAddr;
    }

    public int getEdrStatus() {
        return this.edrStatus;
    }

    public String getFlagContent() {
        return this.flagContent;
    }

    public byte[] getHash() {
        return this.hash;
    }

    public int getLeftDeviceQuantity() {
        return this.leftDeviceQuantity;
    }

    public int getMainDevFlag() {
        return this.mainDevFlag;
    }

    public byte[] getOtaADVReserve() {
        return this.otaADVReserve;
    }

    public int getOtaADVVersion() {
        return this.otaADVVersion;
    }

    public String getOtaBleAddress() {
        return this.otaBleAddress;
    }

    public int getPid() {
        return this.pid;
    }

    public byte[] getRawData() {
        return this.rawData;
    }

    public int getRightDeviceQuantity() {
        return this.rightDeviceQuantity;
    }

    public int getRssi() {
        return this.rssi;
    }

    public int getSeq() {
        return this.seq;
    }

    public int getTwsFlag() {
        return this.twsFlag;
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

    public boolean isEnableConnect() {
        return this.isEnableConnect;
    }

    public boolean isLeAudioConnected() {
        return this.isLeAudioConnected;
    }

    public boolean isLeftCharging() {
        return this.isLeftCharging;
    }

    public boolean isOTA() {
        return this.isOTA;
    }

    public boolean isReuseLeAudioAddress() {
        return this.isReuseLeAudioAddress;
    }

    public boolean isRightCharging() {
        return this.isRightCharging;
    }

    public boolean isShowDialog() {
        return this.showDialog;
    }

    public boolean isSupportChargingCase() {
        return this.isSupportChargingCase;
    }

    public boolean isSupportLeAudio() {
        return this.isSupportLeAudio;
    }

    public BleScanMessage setAction(int i3) {
        this.action = i3;
        return this;
    }

    public BleScanMessage setChargingBinMode(int i3) {
        this.chargingBinMode = i3;
        return this;
    }

    public BleScanMessage setChargingBinQuantity(int i3) {
        this.chargingBinQuantity = formatQuantity(i3);
        return this;
    }

    public BleScanMessage setChargingBinStatus(int i3) {
        this.chargingBinStatus = i3;
        return this;
    }

    public BleScanMessage setConnectWay(int i3) {
        this.connectWay = i3;
        return this;
    }

    public BleScanMessage setDeviceCharging(boolean z4) {
        this.isDeviceCharging = z4;
        return this;
    }

    public BleScanMessage setDeviceType(int i3) {
        this.deviceType = i3;
        return this;
    }

    public BleScanMessage setEdrAddr(String str) {
        this.edrAddr = str;
        return this;
    }

    public BleScanMessage setEdrStatus(int i3) {
        this.edrStatus = i3;
        return this;
    }

    public BleScanMessage setEnableConnect(boolean z4) {
        this.isEnableConnect = z4;
        return this;
    }

    public BleScanMessage setFlagContent(String str) {
        this.flagContent = str;
        return this;
    }

    public BleScanMessage setHash(byte[] bArr) {
        this.hash = bArr;
        return this;
    }

    public BleScanMessage setLeAudioConnected(boolean z4) {
        this.isLeAudioConnected = z4;
        return this;
    }

    public BleScanMessage setLeftCharging(boolean z4) {
        this.isLeftCharging = z4;
        return this;
    }

    public BleScanMessage setLeftDeviceQuantity(int i3) {
        this.leftDeviceQuantity = formatQuantity(i3);
        return this;
    }

    public BleScanMessage setMainDevFlag(int i3) {
        this.mainDevFlag = i3;
        return this;
    }

    public BleScanMessage setOTA(boolean z4) {
        this.isOTA = z4;
        return this;
    }

    public BleScanMessage setOtaADVReserve(byte[] bArr) {
        this.otaADVReserve = bArr;
        return this;
    }

    public BleScanMessage setOtaADVVersion(int i3) {
        this.otaADVVersion = i3;
        return this;
    }

    public BleScanMessage setOtaBleAddress(String str) {
        this.otaBleAddress = str;
        return this;
    }

    public BleScanMessage setPid(int i3) {
        this.pid = i3;
        return this;
    }

    public BleScanMessage setRawData(byte[] bArr) {
        this.rawData = bArr;
        return this;
    }

    public BleScanMessage setReuseLeAudioAddress(boolean z4) {
        this.isReuseLeAudioAddress = z4;
        return this;
    }

    public BleScanMessage setRightCharging(boolean z4) {
        this.isRightCharging = z4;
        return this;
    }

    public BleScanMessage setRightDeviceQuantity(int i3) {
        this.rightDeviceQuantity = formatQuantity(i3);
        return this;
    }

    public BleScanMessage setRssi(int i3) {
        this.rssi = i3;
        return this;
    }

    public BleScanMessage setSeq(int i3) {
        this.seq = i3;
        return this;
    }

    public BleScanMessage setShowDialog(boolean z4) {
        this.showDialog = z4;
        return this;
    }

    public BleScanMessage setSupportChargingCase(boolean z4) {
        this.isSupportChargingCase = z4;
        return this;
    }

    public BleScanMessage setSupportLeAudio(boolean z4) {
        this.isSupportLeAudio = z4;
        return this;
    }

    public BleScanMessage setTwsFlag(int i3) {
        this.twsFlag = i3;
        return this;
    }

    public BleScanMessage setUid(int i3) {
        this.uid = i3;
        return this;
    }

    public BleScanMessage setVersion(int i3) {
        this.version = i3;
        return this;
    }

    public BleScanMessage setVid(int i3) {
        this.vid = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BleScanMessage{flagContent='");
        sb.append(this.flagContent);
        sb.append("', pid=");
        sb.append(this.pid);
        sb.append(", vid=");
        sb.append(this.vid);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", seq=");
        sb.append(this.seq);
        sb.append(",\ndeviceType=");
        sb.append(JL_DeviceType.printDeviceType(this.deviceType));
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", showDialog=");
        sb.append(this.showDialog);
        sb.append(", edrAddr='");
        sb.append(this.edrAddr);
        sb.append("', edrStatus=");
        sb.append(this.edrStatus);
        sb.append(",\nleftDeviceQuantity=");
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
        sb.append(this.isDeviceCharging);
        sb.append(", twsFlag=");
        sb.append(this.twsFlag);
        sb.append(", chargingBinStatus=");
        sb.append(this.chargingBinStatus);
        sb.append(", mainDevFlag=");
        sb.append(this.mainDevFlag);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", seq=");
        sb.append(this.seq);
        sb.append(", chargingBinMode=");
        sb.append(this.chargingBinMode);
        sb.append(", rssi=");
        sb.append(this.rssi);
        sb.append(", isEnableConnect=");
        sb.append(this.isEnableConnect);
        sb.append(", connectWay=");
        sb.append(this.connectWay);
        sb.append(",\nisSupportChargingCase=");
        sb.append(this.isSupportChargingCase);
        sb.append(", isSupportLeAudio=");
        sb.append(this.isSupportLeAudio);
        sb.append(", isLeAudioConnected=");
        sb.append(this.isLeAudioConnected);
        sb.append(", isReuseLeAudioAddress=");
        sb.append(this.isReuseLeAudioAddress);
        sb.append(",\nisOTA=");
        sb.append(this.isOTA);
        sb.append(", otaADVVersion=");
        sb.append(this.otaADVVersion);
        sb.append(", otaBleAddress='");
        sb.append(this.otaBleAddress);
        sb.append("', otaADVReserve=");
        return n.o(this.otaADVReserve, sb, '}');
    }
}
