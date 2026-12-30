package com.jieli.bluetooth.impl.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.VoiceMode;
import com.jieli.bluetooth.bean.command.AlarmExpandCmd;
import com.jieli.bluetooth.bean.configuration.DeviceConfiguration;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.device.alarm.AlarmBean;
import com.jieli.bluetooth.bean.device.alarm.AuditionParam;
import com.jieli.bluetooth.bean.device.double_connect.DeviceBtInfo;
import com.jieli.bluetooth.bean.device.double_connect.DoubleConnectionState;
import com.jieli.bluetooth.bean.device.eq.DynamicLimiterParam;
import com.jieli.bluetooth.bean.device.eq.EqInfo;
import com.jieli.bluetooth.bean.device.eq.ReverberationParam;
import com.jieli.bluetooth.bean.device.hearing.HearingFrequenciesInfo;
import com.jieli.bluetooth.bean.device.hearing.HearingFrequencyInfo;
import com.jieli.bluetooth.bean.device.light.LightControlInfo;
import com.jieli.bluetooth.bean.device.spdif.SPDIFAudioSourceInfo;
import com.jieli.bluetooth.bean.device.spdif.SPDIFPlayStatusInfo;
import com.jieli.bluetooth.bean.device.voice.AdaptiveData;
import com.jieli.bluetooth.bean.device.voice.SceneDenoising;
import com.jieli.bluetooth.bean.device.voice.SmartNoPick;
import com.jieli.bluetooth.bean.device.voice.VocalBooster;
import com.jieli.bluetooth.bean.device.voice.WindNoiseDetection;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.interfaces.rcsp.ISPDIFOp;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnAdaptiveANCListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnTwsEventListener;
import com.jieli.bluetooth.tool.DeviceStatusManager;
import com.jieli.bluetooth.utils.CommandBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SPDIFImpl extends SoundCardImpl implements ISPDIFOp {
    public SPDIFImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void addOnTwsEventListener(OnTwsEventListener onTwsEventListener) {
        super.addOnTwsEventListener(onTwsEventListener);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.RTCImpl, com.jieli.bluetooth.interfaces.rcsp.IRTCOp
    public /* bridge */ /* synthetic */ void addOrModifyAlarm(BluetoothDevice bluetoothDevice, AlarmBean alarmBean, OnRcspActionCallback onRcspActionCallback) {
        super.addOrModifyAlarm(bluetoothDevice, alarmBean, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.VolumeControlImpl, com.jieli.bluetooth.interfaces.rcsp.IVolumeOp
    public /* bridge */ /* synthetic */ void adjustVolume(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback onRcspActionCallback) {
        super.adjustVolume(bluetoothDevice, i3, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.RTCImpl, com.jieli.bluetooth.interfaces.rcsp.IRTCOp
    public /* bridge */ /* synthetic */ void auditionAlarmBell(BluetoothDevice bluetoothDevice, AuditionParam auditionParam, OnRcspActionCallback onRcspActionCallback) {
        super.auditionAlarmBell(bluetoothDevice, auditionParam, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.AuxControlImpl, com.jieli.bluetooth.interfaces.rcsp.IAuxOp
    public /* bridge */ /* synthetic */ void auxPlayOrPause(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.auxPlayOrPause(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void closeID3MusicNotification(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.closeID3MusicNotification(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void configDeviceName(BluetoothDevice bluetoothDevice, String str, OnRcspActionCallback onRcspActionCallback) {
        super.configDeviceName(bluetoothDevice, str, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.EqOpImpl, com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public /* bridge */ /* synthetic */ void configEqInfo(BluetoothDevice bluetoothDevice, EqInfo eqInfo, OnRcspActionCallback onRcspActionCallback) {
        super.configEqInfo(bluetoothDevice, eqInfo, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void configKeySettings(BluetoothDevice bluetoothDevice, List list, OnRcspActionCallback onRcspActionCallback) {
        super.configKeySettings(bluetoothDevice, list, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void configLedSettings(BluetoothDevice bluetoothDevice, List list, OnRcspActionCallback onRcspActionCallback) {
        super.configLedSettings(bluetoothDevice, list, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public /* bridge */ /* synthetic */ void configure(BluetoothOption bluetoothOption) {
        super.configure(bluetoothOption);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void controlAdvBroadcast(BluetoothDevice bluetoothDevice, boolean z4, OnRcspActionCallback onRcspActionCallback) {
        super.controlAdvBroadcast(bluetoothDevice, z4, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.RTCImpl, com.jieli.bluetooth.interfaces.rcsp.IRTCOp
    public /* bridge */ /* synthetic */ void deleteAlarm(BluetoothDevice bluetoothDevice, AlarmBean alarmBean, OnRcspActionCallback onRcspActionCallback) {
        super.deleteAlarm(bluetoothDevice, alarmBean, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public /* bridge */ /* synthetic */ void destroy() {
        super.destroy();
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void fmBackwardSearchChannels(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.fmBackwardSearchChannels(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void fmForwardSearchChannels(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.fmForwardSearchChannels(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void fmPlayNextChannel(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.fmPlayNextChannel(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void fmPlayNextFrequency(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.fmPlayNextFrequency(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void fmPlayOrPause(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.fmPlayOrPause(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void fmPlayPrevChannel(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.fmPlayPrevChannel(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void fmPlayPrevFrequency(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.fmPlayPrevFrequency(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void fmPlaySelectedFrequency(BluetoothDevice bluetoothDevice, float f, OnRcspActionCallback onRcspActionCallback) {
        super.fmPlaySelectedFrequency(bluetoothDevice, f, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void fmSearchAllChannels(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.fmSearchAllChannels(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void fmStopSearch(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.fmStopSearch(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ ADVInfoResponse getADVInfo(BluetoothDevice bluetoothDevice) {
        return super.getADVInfo(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void getAdaptiveANCData(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getAdaptiveANCData(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void getAllVoiceModes(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getAllVoiceModes(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.AuxControlImpl, com.jieli.bluetooth.interfaces.rcsp.IAuxOp
    public /* bridge */ /* synthetic */ void getAuxStatusInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getAuxStatusInfo(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ BluetoothOption getBluetoothOption() {
        return super.getBluetoothOption();
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public /* bridge */ /* synthetic */ void getCurrentDevModeInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getCurrentDevModeInfo(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void getCurrentVoiceMode(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getCurrentVoiceMode(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.VolumeControlImpl, com.jieli.bluetooth.interfaces.rcsp.IVolumeOp
    public /* bridge */ /* synthetic */ void getCurrentVolume(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getCurrentVolume(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public /* bridge */ /* synthetic */ void getDevStorageInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getDevStorageInfo(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public /* bridge */ /* synthetic */ void getDevSysInfo(BluetoothDevice bluetoothDevice, int i3, int i6, OnRcspActionCallback onRcspActionCallback) {
        super.getDevSysInfo(bluetoothDevice, i3, i6, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ DeviceConfiguration getDeviceConfiguration(BluetoothDevice bluetoothDevice) {
        return super.getDeviceConfiguration(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ DeviceInfo getDeviceInfo() {
        return super.getDeviceInfo();
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void getDeviceMusicInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getDeviceMusicInfo(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void getDeviceMusicStatusInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getDeviceMusicStatusInfo(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void getDeviceSettingsInfo(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback onRcspActionCallback) {
        super.getDeviceSettingsInfo(bluetoothDevice, i3, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.EqOpImpl, com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public /* bridge */ /* synthetic */ void getEqInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getEqInfo(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.EqOpImpl, com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public /* bridge */ /* synthetic */ void getExpandDataInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getExpandDataInfo(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void getFmChannels(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getFmChannels(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void getFmFrequency(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getFmFrequency(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void getFmInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getFmInfo(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.EqOpImpl, com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public /* bridge */ /* synthetic */ void getHearingAssistInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getHearingAssistInfo(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.VolumeControlImpl, com.jieli.bluetooth.interfaces.rcsp.IVolumeOp
    public /* bridge */ /* synthetic */ void getHighAndBassValue(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getHighAndBassValue(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void getID3MusicInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getID3MusicInfo(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.LightControlImpl, com.jieli.bluetooth.interfaces.rcsp.ILightOp
    public /* bridge */ /* synthetic */ void getLightControlInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getLightControlInfo(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.VolumeControlImpl, com.jieli.bluetooth.interfaces.rcsp.IVolumeOp
    public /* bridge */ /* synthetic */ int getMaxVolume(BluetoothDevice bluetoothDevice) {
        return super.getMaxVolume(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void getPlayFileFormat(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getPlayFileFormat(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl
    public /* bridge */ /* synthetic */ RcspOpImpl getRcspOp() {
        return super.getRcspOp();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.ISPDIFOp
    public void getSPDIFInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetSPDIFInfoCmd(), new BooleanRcspActionCallback("getSPDIFPlayStatusInfo", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void getSceneDenoising(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getSceneDenoising(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void getSmartNoPick(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getSmartNoPick(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.SoundCardImpl, com.jieli.bluetooth.interfaces.rcsp.ISoundCardOp
    public /* bridge */ /* synthetic */ void getSoundCardEqInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getSoundCardEqInfo(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.SoundCardImpl, com.jieli.bluetooth.interfaces.rcsp.ISoundCardOp
    public /* bridge */ /* synthetic */ void getSoundCardStatusInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getSoundCardStatusInfo(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl
    public /* bridge */ /* synthetic */ DeviceStatusManager getStatusManager() {
        return super.getStatusManager();
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void getVocalBooster(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getVocalBooster(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void getWindNoiseDetection(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.getWindNoiseDetection(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void iD3MusicPlayNext(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.iD3MusicPlayNext(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void iD3MusicPlayOrPause(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.iD3MusicPlayOrPause(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void iD3MusicPlayPrev(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.iD3MusicPlayPrev(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ boolean isRcspInit() {
        return super.isRcspInit();
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ boolean isSupportAdaptiveANC(BluetoothDevice bluetoothDevice) {
        return super.isSupportAdaptiveANC(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ boolean isSupportDoubleConnection(BluetoothDevice bluetoothDevice) {
        return super.isSupportDoubleConnection(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ boolean isSupportSceneDenoising(BluetoothDevice bluetoothDevice) {
        return super.isSupportSceneDenoising(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ boolean isSupportSmartNoPick(BluetoothDevice bluetoothDevice) {
        return super.isSupportSmartNoPick(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ boolean isSupportVocalBooster(BluetoothDevice bluetoothDevice) {
        return super.isSupportVocalBooster(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ boolean isSupportWindNoiseDetection(BluetoothDevice bluetoothDevice) {
        return super.isSupportWindNoiseDetection(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void modifyDeviceSettingsInfo(BluetoothDevice bluetoothDevice, int i3, byte[] bArr, OnRcspActionCallback onRcspActionCallback) {
        super.modifyDeviceSettingsInfo(bluetoothDevice, i3, bArr, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void musicPlayNext(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.musicPlayNext(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void musicPlayOrPause(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.musicPlayOrPause(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void musicPlayPrev(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.musicPlayPrev(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void musicSeekToProgress(BluetoothDevice bluetoothDevice, int i3, short s4, OnRcspActionCallback onRcspActionCallback) {
        super.musicSeekToProgress(bluetoothDevice, i3, s4, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void musicSwitchNextPlayMode(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.musicSwitchNextPlayMode(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void openID3MusicNotification(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.openID3MusicNotification(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void queryConnectedPhoneBtInfo(BluetoothDevice bluetoothDevice, DeviceBtInfo deviceBtInfo, OnRcspActionCallback onRcspActionCallback) {
        super.queryConnectedPhoneBtInfo(bluetoothDevice, deviceBtInfo, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void queryDoubleConnectionState(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.queryDoubleConnectionState(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.RTCImpl, com.jieli.bluetooth.interfaces.rcsp.IRTCOp
    public /* bridge */ /* synthetic */ void readAlarmBellArgs(BluetoothDevice bluetoothDevice, byte b3, OnRcspActionCallback onRcspActionCallback) {
        super.readAlarmBellArgs(bluetoothDevice, b3, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.RTCImpl, com.jieli.bluetooth.interfaces.rcsp.IRTCOp
    public /* bridge */ /* synthetic */ void readAlarmDefaultBellList(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.readAlarmDefaultBellList(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.RTCImpl, com.jieli.bluetooth.interfaces.rcsp.IRTCOp
    public /* bridge */ /* synthetic */ void readAlarmList(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.readAlarmList(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public /* bridge */ /* synthetic */ void readDeviceConfiguration(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.readDeviceConfiguration(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public /* bridge */ /* synthetic */ void rebootDevice(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.rebootDevice(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ void registerOnRcspCallback(OnRcspCallback onRcspCallback) {
        super.registerOnRcspCallback(onRcspCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ void registerOnRcspEventListener(OnRcspEventListener onRcspEventListener) {
        super.registerOnRcspEventListener(onRcspEventListener);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void removeOnTwsEventListener(OnTwsEventListener onTwsEventListener) {
        super.removeOnTwsEventListener(onTwsEventListener);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public /* bridge */ /* synthetic */ void requestDeviceInfo(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback onRcspActionCallback) {
        super.requestDeviceInfo(bluetoothDevice, i3, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ void sendCommandAsync(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, RcspCommandCallback rcspCommandCallback) {
        super.sendCommandAsync(bluetoothDevice, commandBase, i3, rcspCommandCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ void sendCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase, RcspCommandCallback rcspCommandCallback) {
        super.sendCommandResponse(bluetoothDevice, commandBase, rcspCommandCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ void sendRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, RcspCommandCallback rcspCommandCallback) {
        super.sendRcspCommand(bluetoothDevice, commandBase, i3, rcspCommandCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ void sendRcspResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        super.sendRcspResponse(bluetoothDevice, commandBase);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void setAdaptiveANCData(BluetoothDevice bluetoothDevice, AdaptiveData adaptiveData, OnRcspActionCallback onRcspActionCallback) {
        super.setAdaptiveANCData(bluetoothDevice, adaptiveData, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.RTCImpl, com.jieli.bluetooth.interfaces.rcsp.IRTCOp
    public /* bridge */ /* synthetic */ void setAlarmBellArg(BluetoothDevice bluetoothDevice, AlarmExpandCmd.BellArg bellArg, OnRcspActionCallback onRcspActionCallback) {
        super.setAlarmBellArg(bluetoothDevice, bellArg, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void setCurrentVoiceMode(BluetoothDevice bluetoothDevice, VoiceMode voiceMode, OnRcspActionCallback onRcspActionCallback) {
        super.setCurrentVoiceMode(bluetoothDevice, voiceMode, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.MusicControlImpl, com.jieli.bluetooth.interfaces.rcsp.IMusicOp
    public /* bridge */ /* synthetic */ void setDevStorage(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback onRcspActionCallback) {
        super.setDevStorage(bluetoothDevice, i3, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public /* bridge */ /* synthetic */ void setDevSysInfo(BluetoothDevice bluetoothDevice, int i3, List list, OnRcspActionCallback onRcspActionCallback) {
        super.setDevSysInfo(bluetoothDevice, i3, list, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void setDoubleConnectionState(BluetoothDevice bluetoothDevice, DoubleConnectionState doubleConnectionState, OnRcspActionCallback onRcspActionCallback) {
        super.setDoubleConnectionState(bluetoothDevice, doubleConnectionState, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.EqOpImpl, com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public /* bridge */ /* synthetic */ void setDynamicLimiterParameter(BluetoothDevice bluetoothDevice, DynamicLimiterParam dynamicLimiterParam, OnRcspActionCallback onRcspActionCallback) {
        super.setDynamicLimiterParameter(bluetoothDevice, dynamicLimiterParam, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.EqOpImpl, com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public /* bridge */ /* synthetic */ void setExpandDataInfo(BluetoothDevice bluetoothDevice, int i3, byte[] bArr, OnRcspActionCallback onRcspActionCallback) {
        super.setExpandDataInfo(bluetoothDevice, i3, bArr, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.FMControlImpl, com.jieli.bluetooth.interfaces.rcsp.IFmOp
    public /* bridge */ /* synthetic */ void setFmFrequency(BluetoothDevice bluetoothDevice, float f, OnRcspActionCallback onRcspActionCallback) {
        super.setFmFrequency(bluetoothDevice, f, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.EqOpImpl, com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public /* bridge */ /* synthetic */ void setHearingAssistFrequencies(BluetoothDevice bluetoothDevice, HearingFrequenciesInfo hearingFrequenciesInfo, OnRcspActionCallback onRcspActionCallback) {
        super.setHearingAssistFrequencies(bluetoothDevice, hearingFrequenciesInfo, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.EqOpImpl, com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public /* bridge */ /* synthetic */ void setHearingAssistFrequency(BluetoothDevice bluetoothDevice, HearingFrequencyInfo hearingFrequencyInfo, OnRcspActionCallback onRcspActionCallback) {
        super.setHearingAssistFrequency(bluetoothDevice, hearingFrequencyInfo, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.VolumeControlImpl, com.jieli.bluetooth.interfaces.rcsp.IVolumeOp
    public /* bridge */ /* synthetic */ void setHighAndBassValue(BluetoothDevice bluetoothDevice, int i3, int i6, OnRcspActionCallback onRcspActionCallback) {
        super.setHighAndBassValue(bluetoothDevice, i3, i6, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.LightControlImpl, com.jieli.bluetooth.interfaces.rcsp.ILightOp
    public /* bridge */ /* synthetic */ void setLightControlInfo(BluetoothDevice bluetoothDevice, LightControlInfo lightControlInfo, OnRcspActionCallback onRcspActionCallback) {
        super.setLightControlInfo(bluetoothDevice, lightControlInfo, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.EqOpImpl, com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public /* bridge */ /* synthetic */ void setReverberationParameter(BluetoothDevice bluetoothDevice, ReverberationParam reverberationParam, OnRcspActionCallback onRcspActionCallback) {
        super.setReverberationParameter(bluetoothDevice, reverberationParam, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.ISPDIFOp
    public void setSPDIFPlayStatusInfo(BluetoothDevice bluetoothDevice, SPDIFPlayStatusInfo sPDIFPlayStatusInfo, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetSPDIFPlayInfoCmd(sPDIFPlayStatusInfo.getPlayStatus()), new BooleanRcspActionCallback("setSPDIFPlayStatusInfo", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.ISPDIFOp
    public void setSPDIFSPDIFAudioSourceInfo(BluetoothDevice bluetoothDevice, SPDIFAudioSourceInfo sPDIFAudioSourceInfo, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetSPDIFAudioSourceCmd(sPDIFAudioSourceInfo.getAudioSource()), new BooleanRcspActionCallback("setSPDIFPlayStatusInfo", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void setSceneDenoising(BluetoothDevice bluetoothDevice, SceneDenoising sceneDenoising, OnRcspActionCallback onRcspActionCallback) {
        super.setSceneDenoising(bluetoothDevice, sceneDenoising, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void setSmartNoPickParam(BluetoothDevice bluetoothDevice, SmartNoPick smartNoPick, OnRcspActionCallback onRcspActionCallback) {
        super.setSmartNoPickParam(bluetoothDevice, smartNoPick, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.SoundCardImpl, com.jieli.bluetooth.interfaces.rcsp.ISoundCardOp
    public /* bridge */ /* synthetic */ void setSoundCardEqInfo(BluetoothDevice bluetoothDevice, byte[] bArr, OnRcspActionCallback onRcspActionCallback) {
        super.setSoundCardEqInfo(bluetoothDevice, bArr, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.SoundCardImpl, com.jieli.bluetooth.interfaces.rcsp.ISoundCardOp
    public /* bridge */ /* synthetic */ void setSoundCardFunction(BluetoothDevice bluetoothDevice, byte b3, int i3, OnRcspActionCallback onRcspActionCallback) {
        super.setSoundCardFunction(bluetoothDevice, b3, i3, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void setVocalBooster(BluetoothDevice bluetoothDevice, VocalBooster vocalBooster, OnRcspActionCallback onRcspActionCallback) {
        super.setVocalBooster(bluetoothDevice, vocalBooster, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void setWindNoiseDetection(BluetoothDevice bluetoothDevice, WindNoiseDetection windNoiseDetection, OnRcspActionCallback onRcspActionCallback) {
        super.setWindNoiseDetection(bluetoothDevice, windNoiseDetection, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void startAdaptiveANC(BluetoothDevice bluetoothDevice, OnAdaptiveANCListener onAdaptiveANCListener) {
        super.startAdaptiveANC(bluetoothDevice, onAdaptiveANCListener);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.RTCImpl, com.jieli.bluetooth.interfaces.rcsp.IRTCOp
    public /* bridge */ /* synthetic */ void stopAlarmBell(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.stopAlarmBell(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.EqOpImpl, com.jieli.bluetooth.interfaces.rcsp.IEqOp
    public /* bridge */ /* synthetic */ void stopHearingAssistFitting(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.stopHearingAssistFitting(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.RTCImpl, com.jieli.bluetooth.interfaces.rcsp.IRTCOp
    public /* bridge */ /* synthetic */ void stopPlayAlarmBell(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.stopPlayAlarmBell(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public /* bridge */ /* synthetic */ void switchConnectedDevice(BluetoothDevice bluetoothDevice) {
        super.switchConnectedDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public /* bridge */ /* synthetic */ void switchDeviceMode(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback onRcspActionCallback) {
        super.switchDeviceMode(bluetoothDevice, i3, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.RTCImpl, com.jieli.bluetooth.interfaces.rcsp.IRTCOp
    public /* bridge */ /* synthetic */ void syncTime(BluetoothDevice bluetoothDevice, OnRcspActionCallback onRcspActionCallback) {
        super.syncTime(bluetoothDevice, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ void unregisterOnRcspCallback(OnRcspCallback onRcspCallback) {
        super.unregisterOnRcspCallback(onRcspCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ void unregisterOnRcspEventListener(OnRcspEventListener onRcspEventListener) {
        super.unregisterOnRcspEventListener(onRcspEventListener);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void updateConnectedTime(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback onRcspActionCallback) {
        super.updateConnectedTime(bluetoothDevice, i3, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.interfaces.rcsp.ITwsOp
    public /* bridge */ /* synthetic */ void updateFunctionValue(BluetoothDevice bluetoothDevice, int i3, byte b3, OnRcspActionCallback onRcspActionCallback) {
        super.updateFunctionValue(bluetoothDevice, i3, b3, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ DeviceInfo getDeviceInfo(BluetoothDevice bluetoothDevice) {
        return super.getDeviceInfo(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ boolean isRcspInit(BluetoothDevice bluetoothDevice) {
        return super.isRcspInit(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public /* bridge */ /* synthetic */ void sendRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase, RcspCommandCallback rcspCommandCallback) {
        super.sendRcspCommand(bluetoothDevice, commandBase, rcspCommandCallback);
    }
}
