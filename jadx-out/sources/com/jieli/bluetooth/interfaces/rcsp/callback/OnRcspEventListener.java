package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.VoiceMode;
import com.jieli.bluetooth.bean.device.alarm.AlarmBean;
import com.jieli.bluetooth.bean.device.alarm.AlarmListInfo;
import com.jieli.bluetooth.bean.device.alarm.DefaultAlarmBell;
import com.jieli.bluetooth.bean.device.double_connect.ConnectedBtInfo;
import com.jieli.bluetooth.bean.device.double_connect.DoubleConnectionState;
import com.jieli.bluetooth.bean.device.eq.DynamicLimiterParam;
import com.jieli.bluetooth.bean.device.eq.EqInfo;
import com.jieli.bluetooth.bean.device.eq.EqPresetInfo;
import com.jieli.bluetooth.bean.device.eq.ReverberationParam;
import com.jieli.bluetooth.bean.device.fm.ChannelInfo;
import com.jieli.bluetooth.bean.device.fm.FmStatusInfo;
import com.jieli.bluetooth.bean.device.hearing.HearingAssistInfo;
import com.jieli.bluetooth.bean.device.hearing.HearingChannelsStatus;
import com.jieli.bluetooth.bean.device.light.LightControlInfo;
import com.jieli.bluetooth.bean.device.music.ID3MusicInfo;
import com.jieli.bluetooth.bean.device.music.MusicNameInfo;
import com.jieli.bluetooth.bean.device.music.MusicStatusInfo;
import com.jieli.bluetooth.bean.device.music.PlayModeInfo;
import com.jieli.bluetooth.bean.device.pc_slave.PCSlavePlayStatusInfo;
import com.jieli.bluetooth.bean.device.spdif.SPDIFAudioSourceInfo;
import com.jieli.bluetooth.bean.device.spdif.SPDIFPlayStatusInfo;
import com.jieli.bluetooth.bean.device.status.BatteryInfo;
import com.jieli.bluetooth.bean.device.status.DevStorageInfo;
import com.jieli.bluetooth.bean.device.voice.VoiceFunc;
import com.jieli.bluetooth.bean.device.voice.VolumeInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class OnRcspEventListener implements IRcspEventListener {
    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAlarmDefaultBellListChange(BluetoothDevice bluetoothDevice, List<DefaultAlarmBell> list) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAlarmListChange(BluetoothDevice bluetoothDevice, AlarmListInfo alarmListInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAlarmNotify(BluetoothDevice bluetoothDevice, AlarmBean alarmBean) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAlarmStop(BluetoothDevice bluetoothDevice, AlarmBean alarmBean) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAuxStatusChange(BluetoothDevice bluetoothDevice, boolean z4) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onBatteryChange(BluetoothDevice bluetoothDevice, BatteryInfo batteryInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onConnectedBtInfo(BluetoothDevice bluetoothDevice, ConnectedBtInfo connectedBtInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onCurrentVoiceMode(BluetoothDevice bluetoothDevice, VoiceMode voiceMode) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onDevStorageInfoChange(BluetoothDevice bluetoothDevice, DevStorageInfo devStorageInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onDeviceModeChange(BluetoothDevice bluetoothDevice, int i3) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onDoubleConnectionChange(BluetoothDevice bluetoothDevice, DoubleConnectionState doubleConnectionState) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onDynamicLimiter(BluetoothDevice bluetoothDevice, DynamicLimiterParam dynamicLimiterParam) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onEqChange(BluetoothDevice bluetoothDevice, EqInfo eqInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onEqPresetChange(BluetoothDevice bluetoothDevice, EqPresetInfo eqPresetInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onExpandFunction(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onFileFormatChange(BluetoothDevice bluetoothDevice, String str) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onFmChannelsChange(BluetoothDevice bluetoothDevice, List<ChannelInfo> list) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onFmStatusChange(BluetoothDevice bluetoothDevice, FmStatusInfo fmStatusInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onFrequencyTx(BluetoothDevice bluetoothDevice, float f) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onHearingAssistInfo(BluetoothDevice bluetoothDevice, HearingAssistInfo hearingAssistInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onHearingChannelsStatus(BluetoothDevice bluetoothDevice, HearingChannelsStatus hearingChannelsStatus) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onHighAndBassChange(BluetoothDevice bluetoothDevice, int i3, int i6) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onID3MusicInfo(BluetoothDevice bluetoothDevice, ID3MusicInfo iD3MusicInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onLightControlInfo(BluetoothDevice bluetoothDevice, LightControlInfo lightControlInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onMusicNameChange(BluetoothDevice bluetoothDevice, MusicNameInfo musicNameInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onMusicStatusChange(BluetoothDevice bluetoothDevice, MusicStatusInfo musicStatusInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPCSlavePlayStatusChange(BluetoothDevice bluetoothDevice, PCSlavePlayStatusInfo pCSlavePlayStatusInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPeripheralsConnectStatusChange(BluetoothDevice bluetoothDevice, boolean z4, String str) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPeripheralsModeChange(BluetoothDevice bluetoothDevice, int i3) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPhoneCallStatusChange(BluetoothDevice bluetoothDevice, int i3) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPlayModeChange(BluetoothDevice bluetoothDevice, PlayModeInfo playModeInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onReverberation(BluetoothDevice bluetoothDevice, ReverberationParam reverberationParam) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onSPDIFAudioSourceInfoChange(BluetoothDevice bluetoothDevice, SPDIFAudioSourceInfo sPDIFAudioSourceInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onSPDIFPlayStatusChange(BluetoothDevice bluetoothDevice, SPDIFPlayStatusInfo sPDIFPlayStatusInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onSoundCardEqChange(BluetoothDevice bluetoothDevice, EqInfo eqInfo) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onSoundCardStatusChange(BluetoothDevice bluetoothDevice, long j2, byte[] bArr) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onVoiceFunctionChange(BluetoothDevice bluetoothDevice, VoiceFunc voiceFunc) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onVoiceModeList(BluetoothDevice bluetoothDevice, List<VoiceMode> list) {
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onVolumeChange(BluetoothDevice bluetoothDevice, VolumeInfo volumeInfo) {
    }
}
