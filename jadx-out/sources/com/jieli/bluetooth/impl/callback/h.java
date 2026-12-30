package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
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
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.ITwsEventListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.yscoco.kanha.util.LocationUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements BaseCbManager.CallbackImpl, CbBasicHelper.ICallbackHandler, y3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5248c;

    public /* synthetic */ h(int i3, Object obj, Object obj2) {
        this.f5246a = i3;
        this.f5247b = obj;
        this.f5248c = obj2;
    }

    @Override // y3.a
    public void a(y3.b bVar) {
        ((LocationUtils) this.f5247b).lambda$startLocation$1((String) this.f5248c, bVar);
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager.CallbackImpl, com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public void onCallback(Object obj) {
        switch (this.f5246a) {
            case 0:
                ((OnBtBleListener) obj).onCharacteristicChanged((BluetoothGatt) this.f5247b, (BluetoothGattCharacteristic) this.f5248c);
                break;
            case 1:
                ((IRcspEventListener) obj).onConnectedBtInfo((BluetoothDevice) this.f5247b, (ConnectedBtInfo) this.f5248c);
                break;
            case 2:
                ((IRcspEventListener) obj).onDevStorageInfoChange((BluetoothDevice) this.f5247b, (DevStorageInfo) this.f5248c);
                break;
            case 3:
                ((IRcspEventListener) obj).onBatteryChange((BluetoothDevice) this.f5247b, (BatteryInfo) this.f5248c);
                break;
            case 4:
                ((IRcspEventListener) obj).onLightControlInfo((BluetoothDevice) this.f5247b, (LightControlInfo) this.f5248c);
                break;
            case 5:
                ((IRcspEventListener) obj).onPlayModeChange((BluetoothDevice) this.f5247b, (PlayModeInfo) this.f5248c);
                break;
            case 6:
                ((IRcspEventListener) obj).onReverberation((BluetoothDevice) this.f5247b, (ReverberationParam) this.f5248c);
                break;
            case 7:
                ((IRcspEventListener) obj).onID3MusicInfo((BluetoothDevice) this.f5247b, (ID3MusicInfo) this.f5248c);
                break;
            case 8:
                ((IRcspEventListener) obj).onHearingAssistInfo((BluetoothDevice) this.f5247b, (HearingAssistInfo) this.f5248c);
                break;
            case 9:
                ((IRcspEventListener) obj).onMusicStatusChange((BluetoothDevice) this.f5247b, (MusicStatusInfo) this.f5248c);
                break;
            case 10:
                ((IRcspEventListener) obj).onCurrentVoiceMode((BluetoothDevice) this.f5247b, (VoiceMode) this.f5248c);
                break;
            case 11:
                ((IRcspEventListener) obj).onDynamicLimiter((BluetoothDevice) this.f5247b, (DynamicLimiterParam) this.f5248c);
                break;
            case 12:
                ((IRcspEventListener) obj).onVoiceFunctionChange((BluetoothDevice) this.f5247b, (VoiceFunc) this.f5248c);
                break;
            case 13:
                ((IRcspEventListener) obj).onEqPresetChange((BluetoothDevice) this.f5247b, (EqPresetInfo) this.f5248c);
                break;
            case 14:
                ((IRcspEventListener) obj).onFileFormatChange((BluetoothDevice) this.f5247b, (String) this.f5248c);
                break;
            case 15:
                ((IRcspEventListener) obj).onVolumeChange((BluetoothDevice) this.f5247b, (VolumeInfo) this.f5248c);
                break;
            case 16:
                ((IRcspEventListener) obj).onSPDIFPlayStatusChange((BluetoothDevice) this.f5247b, (SPDIFPlayStatusInfo) this.f5248c);
                break;
            case 17:
                ((IRcspEventListener) obj).onMusicNameChange((BluetoothDevice) this.f5247b, (MusicNameInfo) this.f5248c);
                break;
            case 18:
                ((IRcspEventListener) obj).onHearingChannelsStatus((BluetoothDevice) this.f5247b, (HearingChannelsStatus) this.f5248c);
                break;
            case 19:
                ((IRcspEventListener) obj).onPCSlavePlayStatusChange((BluetoothDevice) this.f5247b, (PCSlavePlayStatusInfo) this.f5248c);
                break;
            case 20:
                ((IRcspEventListener) obj).onSPDIFAudioSourceInfoChange((BluetoothDevice) this.f5247b, (SPDIFAudioSourceInfo) this.f5248c);
                break;
            case 21:
                ((IRcspEventListener) obj).onFmStatusChange((BluetoothDevice) this.f5247b, (FmStatusInfo) this.f5248c);
                break;
            case 22:
                ((IRcspEventListener) obj).onAlarmListChange((BluetoothDevice) this.f5247b, (AlarmListInfo) this.f5248c);
                break;
            case 23:
                ((IRcspEventListener) obj).onDoubleConnectionChange((BluetoothDevice) this.f5247b, (DoubleConnectionState) this.f5248c);
                break;
            default:
                ((ITwsEventListener) obj).onDeviceBroadcast((BluetoothDevice) this.f5247b, (DevBroadcastMsg) this.f5248c);
                break;
        }
    }
}
