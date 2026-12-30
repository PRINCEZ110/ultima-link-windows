package com.jieli.jl_bt_ota.model.response;

import a3.n;
import com.jieli.jl_bt_ota.model.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class TargetInfoResponse extends CommonResponse {
    private int allowConnectFlag;
    private String authKey;
    private String bleAddr;
    private boolean bleOnly;
    private int communicationMtu;
    private byte curFunction;
    private String customVersionMsg;
    private String edrAddr;
    private int expandMode;
    private int functionMask;
    private boolean isGameMode;
    private boolean isNeedBootLoader;
    private boolean isSupportDoubleBackup;
    private boolean isSupportMD5;
    private int mandatoryUpgradeFlag;
    private int maxVol;
    private String name;
    private int pid;
    private String projectCode;
    private String protocolVersion;
    private int quantity;
    private int receiveMtu;
    private int requestOtaFlag;
    private int sdkType;
    private int singleBackupOtaWay;
    private int ubootVersionCode;
    private String ubootVersionName;
    private int uid;
    private int versionCode;
    private String versionName;
    private int vid;
    private int volume;
    private int edrStatus = 0;
    private int edrProfile = 0;
    private int lowPowerLimit = 30;

    public int getAllowConnectFlag() {
        return this.allowConnectFlag;
    }

    public String getAuthKey() {
        return this.authKey;
    }

    public String getBleAddr() {
        return this.bleAddr;
    }

    public int getCommunicationMtu() {
        return this.communicationMtu;
    }

    public byte getCurFunction() {
        return this.curFunction;
    }

    public String getCustomVersionMsg() {
        return this.customVersionMsg;
    }

    public String getEdrAddr() {
        return this.edrAddr;
    }

    public int getEdrProfile() {
        return this.edrProfile;
    }

    public int getEdrStatus() {
        return this.edrStatus;
    }

    public int getExpandMode() {
        return this.expandMode;
    }

    public int getFunctionMask() {
        return this.functionMask;
    }

    public int getLowPowerLimit() {
        return this.lowPowerLimit;
    }

    public int getMandatoryUpgradeFlag() {
        return this.mandatoryUpgradeFlag;
    }

    public int getMaxVol() {
        return this.maxVol;
    }

    public String getName() {
        return this.name;
    }

    public int getPid() {
        return this.pid;
    }

    public String getProjectCode() {
        return this.projectCode;
    }

    public String getProtocolVersion() {
        return this.protocolVersion;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public int getReceiveMtu() {
        return this.receiveMtu;
    }

    public int getRequestOtaFlag() {
        return this.requestOtaFlag;
    }

    public int getSdkType() {
        return this.sdkType;
    }

    public int getSingleBackupOtaWay() {
        return this.singleBackupOtaWay;
    }

    public int getUbootVersionCode() {
        return this.ubootVersionCode;
    }

    public String getUbootVersionName() {
        return this.ubootVersionName;
    }

    public int getUid() {
        return this.uid;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public int getVid() {
        return this.vid;
    }

    public int getVolume() {
        return this.volume;
    }

    public boolean isBleOnly() {
        return this.bleOnly;
    }

    public boolean isGameMode() {
        return this.isGameMode;
    }

    public boolean isMandatoryUpgrade() {
        return getMandatoryUpgradeFlag() == 1;
    }

    public boolean isNeedBootLoader() {
        return this.isNeedBootLoader;
    }

    public boolean isSupportDoubleBackup() {
        return this.isSupportDoubleBackup;
    }

    public boolean isSupportMD5() {
        return this.isSupportMD5;
    }

    public TargetInfoResponse setAllowConnectFlag(int i3) {
        this.allowConnectFlag = i3;
        return this;
    }

    public TargetInfoResponse setAuthKey(String str) {
        this.authKey = str;
        return this;
    }

    public TargetInfoResponse setBleAddr(String str) {
        this.bleAddr = str;
        return this;
    }

    public TargetInfoResponse setBleOnly(boolean z4) {
        this.bleOnly = z4;
        return this;
    }

    public TargetInfoResponse setCommunicationMtu(int i3) {
        this.communicationMtu = i3;
        return this;
    }

    public TargetInfoResponse setCurFunction(byte b3) {
        this.curFunction = b3;
        return this;
    }

    public TargetInfoResponse setCustomVersionMsg(String str) {
        this.customVersionMsg = str;
        return this;
    }

    public TargetInfoResponse setEdrAddr(String str) {
        this.edrAddr = str;
        return this;
    }

    public TargetInfoResponse setEdrProfile(int i3) {
        this.edrProfile = i3;
        return this;
    }

    public TargetInfoResponse setEdrStatus(int i3) {
        this.edrStatus = i3;
        return this;
    }

    public TargetInfoResponse setExpandMode(int i3) {
        this.expandMode = i3;
        return this;
    }

    public TargetInfoResponse setFunctionMask(int i3) {
        this.functionMask = i3;
        return this;
    }

    public TargetInfoResponse setGameMode(boolean z4) {
        this.isGameMode = z4;
        return this;
    }

    public TargetInfoResponse setLowPowerLimit(int i3) {
        this.lowPowerLimit = i3;
        return this;
    }

    public TargetInfoResponse setMandatoryUpgradeFlag(int i3) {
        this.mandatoryUpgradeFlag = i3;
        return this;
    }

    public TargetInfoResponse setMaxVol(int i3) {
        this.maxVol = i3;
        return this;
    }

    public TargetInfoResponse setName(String str) {
        this.name = str;
        return this;
    }

    public TargetInfoResponse setNeedBootLoader(boolean z4) {
        this.isNeedBootLoader = z4;
        return this;
    }

    public TargetInfoResponse setPid(int i3) {
        this.pid = i3;
        return this;
    }

    public TargetInfoResponse setProjectCode(String str) {
        this.projectCode = str;
        return this;
    }

    public TargetInfoResponse setProtocolVersion(String str) {
        this.protocolVersion = str;
        return this;
    }

    public TargetInfoResponse setQuantity(int i3) {
        this.quantity = i3;
        return this;
    }

    public TargetInfoResponse setReceiveMtu(int i3) {
        this.receiveMtu = i3;
        return this;
    }

    public void setRequestOtaFlag(int i3) {
        this.requestOtaFlag = i3;
    }

    public TargetInfoResponse setSdkType(int i3) {
        this.sdkType = i3;
        return this;
    }

    public TargetInfoResponse setSingleBackupOtaWay(int i3) {
        this.singleBackupOtaWay = i3;
        return this;
    }

    public TargetInfoResponse setSupportDoubleBackup(boolean z4) {
        this.isSupportDoubleBackup = z4;
        return this;
    }

    public TargetInfoResponse setSupportMD5(boolean z4) {
        this.isSupportMD5 = z4;
        return this;
    }

    public TargetInfoResponse setUbootVersionCode(int i3) {
        this.ubootVersionCode = i3;
        return this;
    }

    public TargetInfoResponse setUbootVersionName(String str) {
        this.ubootVersionName = str;
        return this;
    }

    public TargetInfoResponse setUid(int i3) {
        this.uid = i3;
        return this;
    }

    public TargetInfoResponse setVersionCode(int i3) {
        this.versionCode = i3;
        return this;
    }

    public TargetInfoResponse setVersionName(String str) {
        this.versionName = str;
        return this;
    }

    public TargetInfoResponse setVid(int i3) {
        this.vid = i3;
        return this;
    }

    public TargetInfoResponse setVolume(int i3) {
        this.volume = i3;
        return this;
    }

    @Override // com.jieli.jl_bt_ota.model.base.CommonResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("TargetInfoResponse{versionName='");
        sb.append(this.versionName);
        sb.append("', versionCode=");
        sb.append(this.versionCode);
        sb.append(", protocolVersion='");
        sb.append(this.protocolVersion);
        sb.append("', edrAddr='");
        sb.append(this.edrAddr);
        sb.append("', edrStatus=");
        sb.append(this.edrStatus);
        sb.append(", edrProfile=");
        sb.append(this.edrProfile);
        sb.append(", bleAddr='");
        sb.append(this.bleAddr);
        sb.append("', volume=");
        sb.append(this.volume);
        sb.append(", maxVol=");
        sb.append(this.maxVol);
        sb.append(", quantity=");
        sb.append(this.quantity);
        sb.append(", lowPowerLimit=");
        sb.append(this.lowPowerLimit);
        sb.append(", functionMask=");
        sb.append(this.functionMask);
        sb.append(", curFunction=");
        sb.append((int) this.curFunction);
        sb.append(", sdkType=");
        sb.append(this.sdkType);
        sb.append(", name='");
        sb.append(this.name);
        sb.append("', pid=");
        sb.append(this.pid);
        sb.append(", vid=");
        sb.append(this.vid);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", mandatoryUpgradeFlag=");
        sb.append(this.mandatoryUpgradeFlag);
        sb.append(", requestOtaFlag=");
        sb.append(this.requestOtaFlag);
        sb.append(", ubootVersionCode=");
        sb.append(this.ubootVersionCode);
        sb.append(", ubootVersionName='");
        sb.append(this.ubootVersionName);
        sb.append("', isSupportDoubleBackup=");
        sb.append(this.isSupportDoubleBackup);
        sb.append(", isNeedBootLoader=");
        sb.append(this.isNeedBootLoader);
        sb.append(", singleBackupOtaWay=");
        sb.append(this.singleBackupOtaWay);
        sb.append(", allowConnectFlag=");
        sb.append(this.allowConnectFlag);
        sb.append(", authKey='");
        sb.append(this.authKey);
        sb.append("', projectCode='");
        sb.append(this.projectCode);
        sb.append("', customVersionMsg='");
        sb.append(this.customVersionMsg);
        sb.append("', bleOnly=");
        sb.append(this.bleOnly);
        sb.append(", isSupportMD5=");
        sb.append(this.isSupportMD5);
        sb.append(", isGameMode=");
        sb.append(this.isGameMode);
        sb.append(", expandMode=");
        sb.append(this.expandMode);
        sb.append(", communicationMtu=");
        sb.append(this.communicationMtu);
        sb.append(", receiveMtu=");
        return n.l(sb, this.receiveMtu, "} ");
    }
}
