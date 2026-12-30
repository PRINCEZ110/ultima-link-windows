package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.VoiceData;
import com.jieli.bluetooth.bean.base.VoiceMode;
import com.jieli.bluetooth.bean.device.DevBroadcastMsg;
import com.jieli.bluetooth.bean.device.alarm.AlarmListInfo;
import com.jieli.bluetooth.bean.device.double_connect.ConnectedBtInfo;
import com.jieli.bluetooth.bean.device.double_connect.DoubleConnectionState;
import com.jieli.bluetooth.bean.device.eq.DynamicLimiterParam;
import com.jieli.bluetooth.bean.device.eq.EqPresetInfo;
import com.jieli.bluetooth.bean.device.eq.ReverberationParam;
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
import com.jieli.bluetooth.bean.parameter.SearchDevParam;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements BTRcspEventCallbackManager.EventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f5735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5736c;

    public /* synthetic */ a(BluetoothDevice bluetoothDevice, Object obj, int i3) {
        this.f5734a = i3;
        this.f5735b = bluetoothDevice;
        this.f5736c = obj;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
    public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
        switch (this.f5734a) {
            case 0:
                bTRcspEventCallback.onPlayModeChange(this.f5735b, (PlayModeInfo) this.f5736c);
                break;
            case 1:
                bTRcspEventCallback.onAlarmListChange(this.f5735b, (AlarmListInfo) this.f5736c);
                break;
            case 2:
                bTRcspEventCallback.onFileFormatChange(this.f5735b, (String) this.f5736c);
                break;
            case 3:
                bTRcspEventCallback.onPCSlavePlayStatusChange(this.f5735b, (PCSlavePlayStatusInfo) this.f5736c);
                break;
            case 4:
                bTRcspEventCallback.onLightControlInfo(this.f5735b, (LightControlInfo) this.f5736c);
                break;
            case 5:
                bTRcspEventCallback.onID3MusicInfo(this.f5735b, (ID3MusicInfo) this.f5736c);
                break;
            case 6:
                bTRcspEventCallback.onMusicStatusChange(this.f5735b, (MusicStatusInfo) this.f5736c);
                break;
            case 7:
                bTRcspEventCallback.onHearingChannelsStatus(this.f5735b, (HearingChannelsStatus) this.f5736c);
                break;
            case 8:
                bTRcspEventCallback.onVolumeChange(this.f5735b, (VolumeInfo) this.f5736c);
                break;
            case 9:
                bTRcspEventCallback.onDoubleConnectionChange(this.f5735b, (DoubleConnectionState) this.f5736c);
                break;
            case 10:
                bTRcspEventCallback.onSPDIFAudioSourceInfoChange(this.f5735b, (SPDIFAudioSourceInfo) this.f5736c);
                break;
            case 11:
                bTRcspEventCallback.onFmStatusChange(this.f5735b, (FmStatusInfo) this.f5736c);
                break;
            case 12:
                bTRcspEventCallback.onDeviceVoiceData(this.f5735b, (VoiceData) this.f5736c);
                break;
            case 13:
                bTRcspEventCallback.onMusicNameChange(this.f5735b, (MusicNameInfo) this.f5736c);
                break;
            case 14:
                bTRcspEventCallback.onSearchDevice(this.f5735b, (SearchDevParam) this.f5736c);
                break;
            case 15:
                bTRcspEventCallback.onEqPresetChange(this.f5735b, (EqPresetInfo) this.f5736c);
                break;
            case 16:
                bTRcspEventCallback.onVoiceFunctionChange(this.f5735b, (VoiceFunc) this.f5736c);
                break;
            case 17:
                bTRcspEventCallback.onConnectedBtInfo(this.f5735b, (ConnectedBtInfo) this.f5736c);
                break;
            case 18:
                bTRcspEventCallback.onBatteryChange(this.f5735b, (BatteryInfo) this.f5736c);
                break;
            case 19:
                bTRcspEventCallback.onSPDIFPlayStatusChange(this.f5735b, (SPDIFPlayStatusInfo) this.f5736c);
                break;
            case 20:
                bTRcspEventCallback.onReverberation(this.f5735b, (ReverberationParam) this.f5736c);
                break;
            case 21:
                bTRcspEventCallback.onHearingAssistInfo(this.f5735b, (HearingAssistInfo) this.f5736c);
                break;
            case 22:
                bTRcspEventCallback.onDynamicLimiter(this.f5735b, (DynamicLimiterParam) this.f5736c);
                break;
            case 23:
                bTRcspEventCallback.onCurrentVoiceMode(this.f5735b, (VoiceMode) this.f5736c);
                break;
            case 24:
                bTRcspEventCallback.onDevStorageInfoChange(this.f5735b, (DevStorageInfo) this.f5736c);
                break;
            default:
                bTRcspEventCallback.onDeviceBroadcast(this.f5735b, (DevBroadcastMsg) this.f5736c);
                break;
        }
    }
}
