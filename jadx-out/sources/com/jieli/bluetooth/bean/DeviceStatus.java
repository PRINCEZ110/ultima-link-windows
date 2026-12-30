package com.jieli.bluetooth.bean;

import com.jieli.bluetooth.bean.configuration.DeviceConfiguration;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;
import com.jieli.bluetooth.bean.response.ExternalFlashMsgResponse;
import com.jieli.bluetooth.bean.response.GetLowLatencySettingsResponse;

/* JADX INFO: loaded from: classes.dex */
public class DeviceStatus {
    public static final int STATE_DATA_TRANSFER = 2;
    public static final int STATE_FILE_OP = 1;
    public static final int STATE_NORMAL = 0;
    public static final int STATE_OTA = 0;
    public static final int STATE_RECORD = 3;
    public static final int STATE_SCAN_AURACAST_BROADCAST = 5;
    public static final int STATE_TRANSLATION = 4;
    private boolean isAuthDevice;
    private boolean isEnableLatencyMode;
    private boolean isEnterLowPowerMode;
    private boolean isMandatoryUpgrade;
    private boolean isTwsConnected;
    private ADVInfoResponse mADVInfo;
    private DeviceConfiguration mConfiguration;
    private String mDevMD5;
    private DeviceInfo mDeviceInfo;
    private ExternalFlashMsgResponse mExtFlashMSg;
    private GetLowLatencySettingsResponse mLatencySettings;
    private VoiceData mVoiceData;
    private int status;
    private int maxCommunicationMtu = 530;
    private int maxReceiveMtu = 530;
    private int workState = 0;

    public ADVInfoResponse getADVInfo() {
        return this.mADVInfo;
    }

    public DeviceConfiguration getConfiguration() {
        return this.mConfiguration;
    }

    public String getDevMD5() {
        return this.mDevMD5;
    }

    public DeviceInfo getDeviceInfo() {
        return this.mDeviceInfo;
    }

    public ExternalFlashMsgResponse getExtFlashMSg() {
        return this.mExtFlashMSg;
    }

    public GetLowLatencySettingsResponse getLatencySettings() {
        return this.mLatencySettings;
    }

    public int getMaxCommunicationMtu() {
        return this.maxCommunicationMtu;
    }

    public int getMaxReceiveMtu() {
        return this.maxReceiveMtu;
    }

    public int getStatus() {
        return this.status;
    }

    public VoiceData getVoiceData() {
        return this.mVoiceData;
    }

    public int getWorkState() {
        return this.workState;
    }

    public boolean isAuthDevice() {
        return this.isAuthDevice;
    }

    public boolean isEnableLatencyMode() {
        return this.isEnableLatencyMode;
    }

    public boolean isEnterLowPowerMode() {
        return this.isEnterLowPowerMode;
    }

    public boolean isMandatoryUpgrade() {
        return this.isMandatoryUpgrade;
    }

    public boolean isTwsConnected() {
        return this.isTwsConnected;
    }

    public DeviceStatus setADVInfo(ADVInfoResponse aDVInfoResponse) {
        this.mADVInfo = aDVInfoResponse;
        setTwsConnected(aDVInfoResponse != null && aDVInfoResponse.getLeftDeviceQuantity() > 0 && aDVInfoResponse.getRightDeviceQuantity() > 0);
        return this;
    }

    public DeviceStatus setAuthDevice(boolean z4) {
        this.isAuthDevice = z4;
        return this;
    }

    public DeviceStatus setConfiguration(DeviceConfiguration deviceConfiguration) {
        this.mConfiguration = deviceConfiguration;
        return this;
    }

    public DeviceStatus setDevMD5(String str) {
        this.mDevMD5 = str;
        return this;
    }

    public DeviceStatus setDeviceInfo(DeviceInfo deviceInfo) {
        this.mDeviceInfo = DeviceInfo.mergeTargetInfos(this.mDeviceInfo, deviceInfo);
        return this;
    }

    public DeviceStatus setEnableLatencyMode(boolean z4) {
        this.isEnableLatencyMode = z4;
        return this;
    }

    public DeviceStatus setEnterLowPowerMode(boolean z4) {
        this.isEnterLowPowerMode = z4;
        return this;
    }

    public DeviceStatus setExtFlashMSg(ExternalFlashMsgResponse externalFlashMsgResponse) {
        this.mExtFlashMSg = externalFlashMsgResponse;
        return this;
    }

    public DeviceStatus setLatencySettings(GetLowLatencySettingsResponse getLowLatencySettingsResponse) {
        this.mLatencySettings = getLowLatencySettingsResponse;
        return this;
    }

    public DeviceStatus setMandatoryUpgrade(boolean z4) {
        this.isMandatoryUpgrade = z4;
        return this;
    }

    public DeviceStatus setMaxCommunicationMtu(int i3) {
        this.maxCommunicationMtu = i3;
        return this;
    }

    public DeviceStatus setMaxReceiveMtu(int i3) {
        this.maxReceiveMtu = i3;
        return this;
    }

    public DeviceStatus setStatus(int i3) {
        this.status = i3;
        return this;
    }

    public DeviceStatus setTwsConnected(boolean z4) {
        this.isTwsConnected = z4;
        return this;
    }

    public DeviceStatus setVoiceData(VoiceData voiceData) {
        this.mVoiceData = voiceData;
        return this;
    }

    public DeviceStatus setWorkState(int i3) {
        this.workState = i3;
        return this;
    }

    public String toString() {
        return "DeviceStatus{status=" + this.status + ", workState=" + this.workState + ", isAuthDevice=" + this.isAuthDevice + ", isEnterLowPowerMode=" + this.isEnterLowPowerMode + ", isMandatoryUpgrade=" + this.isMandatoryUpgrade + ", isEnableLatencyMode=" + this.isEnableLatencyMode + ", isTwsConnected=" + this.isTwsConnected + ", maxCommunicationMtu=" + this.maxCommunicationMtu + ", maxReceiveMtu=" + this.maxReceiveMtu + ", \nDeviceInfo=" + this.mDeviceInfo + ", \nADVInfo=" + this.mADVInfo + ", \nDevMD5='" + this.mDevMD5 + "', \nLatencySettings=" + this.mLatencySettings + ", \nVoiceData=" + this.mVoiceData + ", \nExtFlashMSg=" + this.mExtFlashMSg + ", \nConfiguration=" + this.mConfiguration + '}';
    }
}
