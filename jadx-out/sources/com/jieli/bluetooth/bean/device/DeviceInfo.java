package com.jieli.bluetooth.bean.device;

import com.jieli.bluetooth.bean.auracast.state.DeviceStateData;
import com.jieli.bluetooth.bean.auracast.transmitter.TransmitterSettings;
import com.jieli.bluetooth.bean.base.VoiceMode;
import com.jieli.bluetooth.bean.device.alarm.AlarmListInfo;
import com.jieli.bluetooth.bean.device.alarm.DefaultAlarmBell;
import com.jieli.bluetooth.bean.device.double_connect.ConnectedBtInfo;
import com.jieli.bluetooth.bean.device.double_connect.DoubleConnectionState;
import com.jieli.bluetooth.bean.device.eq.EqInfo;
import com.jieli.bluetooth.bean.device.eq.EqPresetInfo;
import com.jieli.bluetooth.bean.device.fm.ChannelInfo;
import com.jieli.bluetooth.bean.device.fm.FmStatusInfo;
import com.jieli.bluetooth.bean.device.light.LightControlInfo;
import com.jieli.bluetooth.bean.device.music.ID3MusicInfo;
import com.jieli.bluetooth.bean.device.music.MusicNameInfo;
import com.jieli.bluetooth.bean.device.music.MusicStatusInfo;
import com.jieli.bluetooth.bean.device.music.PlayModeInfo;
import com.jieli.bluetooth.bean.device.pc_slave.PCSlavePlayStatusInfo;
import com.jieli.bluetooth.bean.device.spdif.SPDIFAudioSourceInfo;
import com.jieli.bluetooth.bean.device.spdif.SPDIFPlayStatusInfo;
import com.jieli.bluetooth.bean.device.status.DevStorageInfo;
import com.jieli.bluetooth.bean.device.voice.AdaptiveData;
import com.jieli.bluetooth.bean.device.voice.SceneDenoising;
import com.jieli.bluetooth.bean.device.voice.SmartNoPick;
import com.jieli.bluetooth.bean.device.voice.VocalBooster;
import com.jieli.bluetooth.bean.device.voice.WindNoiseDetection;
import com.jieli.bluetooth.bean.response.TargetInfoResponse;
import com.jieli.bluetooth.bean.translation.TranslationMode;
import com.jieli.bluetooth.utils.CHexConver;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DeviceInfo extends TargetInfoResponse {
    private AdaptiveData adaptiveData;
    private List<DefaultAlarmBell> alarmDefaultBells;
    private byte alarmExpandFlag = 0;
    private AlarmListInfo alarmListInfo;
    private int alarmVersion;
    private List<ChannelInfo> channelInfos;
    private int cluster;
    private ConnectedBtInfo connectedBtInfo;
    private byte currentDevIndex;
    private VoiceMode currentVoiceMode;
    private DevStorageInfo devStorageInfo;
    private DeviceStateData deviceStateData;
    private DoubleConnectionState doubleConnectionState;
    private EqInfo eqInfo;
    private EqPresetInfo eqPresetInfo;
    private ExpandFunction expandFunction;
    private FmStatusInfo fmStatusInfo;
    private float frequency;
    private ID3MusicInfo iD3MusicInfo;
    private boolean isAuxPlay;
    private LightControlInfo lightControlInfo;
    private MusicNameInfo musicNameInfo;
    private MusicStatusInfo musicStatusInfo;
    private PCSlavePlayStatusInfo pcSlavePlayStatusInfo;
    private int phoneStatus;
    private String playFileFormat;
    private PlayModeInfo playModeInfo;
    private SceneDenoising sceneDenoising;
    private SmartNoPick smartNoPick;
    private EqInfo soundCardEqInfo;
    private SPDIFAudioSourceInfo spdifAudioSourceInfo;
    private SPDIFPlayStatusInfo spdifPlayStatusInfo;
    private TranslationMode translationMode;
    private TransmitterSettings transmitterSettings;
    private VocalBooster vocalBooster;
    private List<VoiceMode> voiceModeList;
    private WindNoiseDetection windNoiseDetection;

    public static DeviceInfo convertFromTargetInfo(TargetInfoResponse targetInfoResponse) {
        if (targetInfoResponse == null) {
            return null;
        }
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.parseData(targetInfoResponse.toData());
        return deviceInfo;
    }

    public static DeviceInfo mergeTargetInfos(DeviceInfo deviceInfo, DeviceInfo deviceInfo2) {
        if (deviceInfo2 == null) {
            return null;
        }
        if (deviceInfo == null) {
            return deviceInfo2;
        }
        deviceInfo2.setVoiceModeList(deviceInfo.getVoiceModeList()).setCurrentVoiceMode(deviceInfo.getCurrentVoiceMode()).setAlarmVersion(deviceInfo.getAlarmVersion()).setAlarmDefaultBells(deviceInfo.getAlarmDefaultBells()).setAlarmExpandFlag(deviceInfo.getAlarmExpandFlag()).setAlarmListInfo(deviceInfo.getAlarmListInfo()).setMusicNameInfo(deviceInfo.getMusicNameInfo()).setMusicStatusInfo(deviceInfo.getMusicStatusInfo()).setPlayModeInfo(deviceInfo.getPlayModeInfo()).setPlayFileFormat(deviceInfo.getPlayFileFormat()).setPhoneStatus(deviceInfo.getPhoneStatus()).setEqInfo(deviceInfo.getEqInfo()).setEqPresetInfo(deviceInfo.getEqPresetInfo()).setSoundCardEqInfo(deviceInfo.getSoundCardEqInfo()).setLightControlInfo(deviceInfo.getLightControlInfo()).setCluster(deviceInfo.getCluster()).setCurrentDevIndex(deviceInfo.getCurrentDevIndex()).setFrequency(deviceInfo.getFrequency()).setFmStatusInfo(deviceInfo.getFmStatusInfo()).setAuxPlay(deviceInfo.isAuxPlay()).setSPDIFPlayStatusInfo(deviceInfo.getSPDIFPlayStatusInfo()).setSPDIFAudioSourceInfo(deviceInfo.getSPDIFAudioSourceInfo()).setPcSlavePlayStatusInfo(deviceInfo.getPcSlavePlayStatusInfo()).setiD3MusicInfo(deviceInfo.getiD3MusicInfo()).setAdaptiveData(deviceInfo.getAdaptiveData()).setSmartNoPick(deviceInfo.getSmartNoPick()).setSceneDenoising(deviceInfo.getSceneDenoising()).setWindNoiseDetection(deviceInfo.getWindNoiseDetection()).setVocalBooster(deviceInfo.getVocalBooster()).setSPDIFPlayStatusInfo(deviceInfo.getSPDIFPlayStatusInfo()).setSPDIFAudioSourceInfo(deviceInfo.getSPDIFAudioSourceInfo()).setPcSlavePlayStatusInfo(deviceInfo.getPcSlavePlayStatusInfo()).setTranslationMode(deviceInfo.getTranslationMode()).setDeviceStateData(deviceInfo.getDeviceStateData()).setTransmitterSettings(deviceInfo.getTransmitterSettings());
        return deviceInfo2;
    }

    public boolean checkDevModeExist(byte b3) {
        return b3 <= 32 && ((getFunctionMask() >> CHexConver.byteToInt(b3)) & 1) == 1;
    }

    public AdaptiveData getAdaptiveData() {
        return this.adaptiveData;
    }

    public List<DefaultAlarmBell> getAlarmDefaultBells() {
        return this.alarmDefaultBells;
    }

    public byte getAlarmExpandFlag() {
        return this.alarmExpandFlag;
    }

    public AlarmListInfo getAlarmListInfo() {
        return this.alarmListInfo;
    }

    public int getAlarmVersion() {
        return this.alarmVersion;
    }

    public List<ChannelInfo> getChannelInfos() {
        return this.channelInfos;
    }

    public int getCluster() {
        return this.cluster;
    }

    public ConnectedBtInfo getConnectedBtInfo() {
        return this.connectedBtInfo;
    }

    public byte getCurrentDevIndex() {
        return this.currentDevIndex;
    }

    public VoiceMode getCurrentVoiceMode() {
        return this.currentVoiceMode;
    }

    public DevStorageInfo getDevStorageInfo() {
        return this.devStorageInfo;
    }

    public DeviceStateData getDeviceStateData() {
        return this.deviceStateData;
    }

    public DoubleConnectionState getDoubleConnectionState() {
        return this.doubleConnectionState;
    }

    public EqInfo getEqInfo() {
        return this.eqInfo;
    }

    public EqPresetInfo getEqPresetInfo() {
        return this.eqPresetInfo;
    }

    public ExpandFunction getExpandFunction() {
        return this.expandFunction;
    }

    public FmStatusInfo getFmStatusInfo() {
        return this.fmStatusInfo;
    }

    public float getFrequency() {
        return this.frequency;
    }

    public LightControlInfo getLightControlInfo() {
        return this.lightControlInfo;
    }

    public MusicNameInfo getMusicNameInfo() {
        return this.musicNameInfo;
    }

    public MusicStatusInfo getMusicStatusInfo() {
        return this.musicStatusInfo;
    }

    public PCSlavePlayStatusInfo getPcSlavePlayStatusInfo() {
        return this.pcSlavePlayStatusInfo;
    }

    public int getPhoneStatus() {
        return this.phoneStatus;
    }

    public String getPlayFileFormat() {
        return this.playFileFormat;
    }

    public PlayModeInfo getPlayModeInfo() {
        return this.playModeInfo;
    }

    public SPDIFAudioSourceInfo getSPDIFAudioSourceInfo() {
        return this.spdifAudioSourceInfo;
    }

    public SPDIFPlayStatusInfo getSPDIFPlayStatusInfo() {
        return this.spdifPlayStatusInfo;
    }

    public SceneDenoising getSceneDenoising() {
        return this.sceneDenoising;
    }

    public SmartNoPick getSmartNoPick() {
        return this.smartNoPick;
    }

    public EqInfo getSoundCardEqInfo() {
        return this.soundCardEqInfo;
    }

    public TranslationMode getTranslationMode() {
        return this.translationMode;
    }

    public TransmitterSettings getTransmitterSettings() {
        return this.transmitterSettings;
    }

    public VocalBooster getVocalBooster() {
        return this.vocalBooster;
    }

    public List<VoiceMode> getVoiceModeList() {
        return this.voiceModeList;
    }

    public WindNoiseDetection getWindNoiseDetection() {
        return this.windNoiseDetection;
    }

    public ID3MusicInfo getiD3MusicInfo() {
        return this.iD3MusicInfo;
    }

    public boolean isAuxEnable() {
        return checkDevModeExist((byte) 3);
    }

    public boolean isAuxPlay() {
        return this.isAuxPlay;
    }

    public boolean isBtEnable() {
        return getFunctionMask() == 0 || checkDevModeExist((byte) 0);
    }

    public boolean isDevMusicEnable() {
        return checkDevModeExist((byte) 1);
    }

    public boolean isEqEnable() {
        return checkDevModeExist((byte) 4);
    }

    public boolean isFmEnable() {
        return checkDevModeExist((byte) 4);
    }

    public boolean isFmTxEnable() {
        return checkDevModeExist((byte) 6);
    }

    public boolean isLightEnable() {
        return checkDevModeExist((byte) 5);
    }

    @Override // com.jieli.bluetooth.bean.response.TargetInfoResponse
    public boolean isMandatoryUpgrade() {
        return getMandatoryUpgradeFlag() == 1 || getRequestOtaFlag() == 1;
    }

    public boolean isPCSlaveEnable() {
        return checkDevModeExist((byte) 9);
    }

    public boolean isRTCEnable() {
        return checkDevModeExist((byte) 2);
    }

    public boolean isSPDIFEnable() {
        return checkDevModeExist((byte) 8);
    }

    public DeviceInfo setAdaptiveData(AdaptiveData adaptiveData) {
        this.adaptiveData = adaptiveData;
        return this;
    }

    public DeviceInfo setAlarmDefaultBells(List<DefaultAlarmBell> list) {
        this.alarmDefaultBells = list;
        return this;
    }

    public DeviceInfo setAlarmExpandFlag(byte b3) {
        this.alarmExpandFlag = b3;
        return this;
    }

    public DeviceInfo setAlarmListInfo(AlarmListInfo alarmListInfo) {
        this.alarmListInfo = alarmListInfo;
        return this;
    }

    public DeviceInfo setAlarmVersion(int i3) {
        this.alarmVersion = i3;
        return this;
    }

    public DeviceInfo setAuxPlay(boolean z4) {
        this.isAuxPlay = z4;
        return this;
    }

    public DeviceInfo setChannelInfos(List<ChannelInfo> list) {
        this.channelInfos = list;
        return this;
    }

    public DeviceInfo setCluster(int i3) {
        this.cluster = i3;
        return this;
    }

    public DeviceInfo setConnectedBtInfo(ConnectedBtInfo connectedBtInfo) {
        this.connectedBtInfo = connectedBtInfo;
        return this;
    }

    public DeviceInfo setCurrentDevIndex(byte b3) {
        this.currentDevIndex = b3;
        return this;
    }

    public DeviceInfo setCurrentVoiceMode(VoiceMode voiceMode) {
        this.currentVoiceMode = voiceMode;
        return this;
    }

    public DeviceInfo setDevStorageInfo(DevStorageInfo devStorageInfo) {
        this.devStorageInfo = devStorageInfo;
        return this;
    }

    public DeviceInfo setDeviceStateData(DeviceStateData deviceStateData) {
        DeviceStateData deviceStateData2 = this.deviceStateData;
        if (deviceStateData2 == null) {
            this.deviceStateData = deviceStateData;
            return this;
        }
        deviceStateData2.merge(deviceStateData);
        return this;
    }

    public DeviceInfo setDoubleConnectionState(DoubleConnectionState doubleConnectionState) {
        this.doubleConnectionState = doubleConnectionState;
        return this;
    }

    public DeviceInfo setEqInfo(EqInfo eqInfo) {
        this.eqInfo = eqInfo;
        return this;
    }

    public DeviceInfo setEqPresetInfo(EqPresetInfo eqPresetInfo) {
        this.eqPresetInfo = eqPresetInfo;
        return this;
    }

    public DeviceInfo setExpandFunction(ExpandFunction expandFunction) {
        this.expandFunction = expandFunction;
        return this;
    }

    public DeviceInfo setFmStatusInfo(FmStatusInfo fmStatusInfo) {
        this.fmStatusInfo = fmStatusInfo;
        return this;
    }

    public DeviceInfo setFrequency(float f) {
        this.frequency = f;
        return this;
    }

    public DeviceInfo setLightControlInfo(LightControlInfo lightControlInfo) {
        this.lightControlInfo = lightControlInfo;
        return this;
    }

    public DeviceInfo setMusicNameInfo(MusicNameInfo musicNameInfo) {
        this.musicNameInfo = musicNameInfo;
        return this;
    }

    public DeviceInfo setMusicStatusInfo(MusicStatusInfo musicStatusInfo) {
        this.musicStatusInfo = musicStatusInfo;
        return this;
    }

    public DeviceInfo setPcSlavePlayStatusInfo(PCSlavePlayStatusInfo pCSlavePlayStatusInfo) {
        this.pcSlavePlayStatusInfo = pCSlavePlayStatusInfo;
        return this;
    }

    public DeviceInfo setPhoneStatus(int i3) {
        this.phoneStatus = i3;
        return this;
    }

    public DeviceInfo setPlayFileFormat(String str) {
        this.playFileFormat = str;
        return this;
    }

    public DeviceInfo setPlayModeInfo(PlayModeInfo playModeInfo) {
        this.playModeInfo = playModeInfo;
        return this;
    }

    public DeviceInfo setSPDIFAudioSourceInfo(SPDIFAudioSourceInfo sPDIFAudioSourceInfo) {
        this.spdifAudioSourceInfo = sPDIFAudioSourceInfo;
        return this;
    }

    public DeviceInfo setSPDIFPlayStatusInfo(SPDIFPlayStatusInfo sPDIFPlayStatusInfo) {
        this.spdifPlayStatusInfo = sPDIFPlayStatusInfo;
        return this;
    }

    public DeviceInfo setSceneDenoising(SceneDenoising sceneDenoising) {
        this.sceneDenoising = sceneDenoising;
        return this;
    }

    public DeviceInfo setSmartNoPick(SmartNoPick smartNoPick) {
        this.smartNoPick = smartNoPick;
        return this;
    }

    public DeviceInfo setSoundCardEqInfo(EqInfo eqInfo) {
        this.soundCardEqInfo = eqInfo;
        return this;
    }

    public DeviceInfo setTranslationMode(TranslationMode translationMode) {
        this.translationMode = translationMode;
        return this;
    }

    public DeviceInfo setTransmitterSettings(TransmitterSettings transmitterSettings) {
        this.transmitterSettings = transmitterSettings;
        return this;
    }

    public DeviceInfo setVocalBooster(VocalBooster vocalBooster) {
        this.vocalBooster = vocalBooster;
        return this;
    }

    public DeviceInfo setVoiceModeList(List<VoiceMode> list) {
        this.voiceModeList = list;
        return this;
    }

    public DeviceInfo setWindNoiseDetection(WindNoiseDetection windNoiseDetection) {
        this.windNoiseDetection = windNoiseDetection;
        return this;
    }

    public DeviceInfo setiD3MusicInfo(ID3MusicInfo iD3MusicInfo) {
        this.iD3MusicInfo = iD3MusicInfo;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.response.TargetInfoResponse, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return "DeviceInfo{alarmListInfo=" + this.alarmListInfo + ",\nalarmDefaultBells=" + this.alarmDefaultBells + ", alarmVersion=" + this.alarmVersion + ", alarmExpandFlag=" + ((int) this.alarmExpandFlag) + ",\nmusicNameInfo=" + this.musicNameInfo + ",\nmusicStatusInfo=" + this.musicStatusInfo + ", playModeInfo=" + this.playModeInfo + ", isAuxPlay=" + this.isAuxPlay + ", playFileFormat='" + this.playFileFormat + "', cluster=" + this.cluster + ", currentDevIndex=" + ((int) this.currentDevIndex) + ", eqPresetInfo=" + this.eqPresetInfo + ",\neqInfo=" + this.eqInfo + ",\ndevStorageInfo=" + this.devStorageInfo + ",\nlightControlInfo=" + this.lightControlInfo + ",\nsoundCardEqInfo=" + this.soundCardEqInfo + ",\nchannelInfos=" + this.channelInfos + ",\nfmStatusInfo=" + this.fmStatusInfo + ", frequency=" + this.frequency + ",\niD3MusicInfo=" + this.iD3MusicInfo + ",\ncurrentVoiceMode=" + this.currentVoiceMode + ",\nvoiceModeList=" + this.voiceModeList + ", phoneStatus=" + this.phoneStatus + ",\nexpandFunction=" + this.expandFunction + ",\nadaptiveData=" + this.adaptiveData + ",\ndoubleConnectionState=" + this.doubleConnectionState + ",\nconnectedBtInfo=" + this.connectedBtInfo + ",\nspdifPlayStatusInfo=" + this.spdifPlayStatusInfo + ",\nspdifAudioSourceInfo=" + this.spdifAudioSourceInfo + ",\npcSlavePlayStatusInfo=" + this.pcSlavePlayStatusInfo + ",\ntranslationMode=" + this.translationMode + ",\ndeviceStateData=" + this.deviceStateData + ",\ntransmitterSettings=" + this.transmitterSettings + "} \n" + super.toString();
    }
}
