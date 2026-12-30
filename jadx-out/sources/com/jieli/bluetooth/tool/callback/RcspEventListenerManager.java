package com.jieli.bluetooth.tool.callback;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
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
import com.jieli.bluetooth.impl.callback.m;
import com.jieli.bluetooth.impl.callback.n;
import com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RcspEventListenerManager extends CbBasicHelper<IRcspEventListener> implements IRcspEventListener {
    public RcspEventListenerManager() {
        this(new Handler(Looper.getMainLooper()));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAlarmDefaultBellListChange(BluetoothDevice bluetoothDevice, List<DefaultAlarmBell> list) {
        postCbEvent(new c(bluetoothDevice, 1, list));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAlarmListChange(BluetoothDevice bluetoothDevice, AlarmListInfo alarmListInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(22, bluetoothDevice, alarmListInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAlarmNotify(BluetoothDevice bluetoothDevice, AlarmBean alarmBean) {
        postCbEvent(new d(bluetoothDevice, alarmBean, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAlarmStop(BluetoothDevice bluetoothDevice, AlarmBean alarmBean) {
        postCbEvent(new d(bluetoothDevice, alarmBean, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAuxStatusChange(BluetoothDevice bluetoothDevice, boolean z4) {
        postCbEvent(new g(bluetoothDevice, 0, z4));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onBatteryChange(BluetoothDevice bluetoothDevice, BatteryInfo batteryInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(3, bluetoothDevice, batteryInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onConnectedBtInfo(BluetoothDevice bluetoothDevice, ConnectedBtInfo connectedBtInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(1, bluetoothDevice, connectedBtInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onCurrentVoiceMode(BluetoothDevice bluetoothDevice, VoiceMode voiceMode) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(10, bluetoothDevice, voiceMode));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onDevStorageInfoChange(BluetoothDevice bluetoothDevice, DevStorageInfo devStorageInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(2, bluetoothDevice, devStorageInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onDeviceModeChange(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 22));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onDoubleConnectionChange(BluetoothDevice bluetoothDevice, DoubleConnectionState doubleConnectionState) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(23, bluetoothDevice, doubleConnectionState));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onDynamicLimiter(BluetoothDevice bluetoothDevice, DynamicLimiterParam dynamicLimiterParam) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(11, bluetoothDevice, dynamicLimiterParam));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onEqChange(BluetoothDevice bluetoothDevice, EqInfo eqInfo) {
        postCbEvent(new h(bluetoothDevice, eqInfo, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onEqPresetChange(BluetoothDevice bluetoothDevice, EqPresetInfo eqPresetInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(13, bluetoothDevice, eqPresetInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onExpandFunction(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        postCbEvent(new n(bluetoothDevice, i3, bArr, 2));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onFileFormatChange(BluetoothDevice bluetoothDevice, String str) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(14, bluetoothDevice, str));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onFmChannelsChange(BluetoothDevice bluetoothDevice, List<ChannelInfo> list) {
        postCbEvent(new c(bluetoothDevice, 0, list));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onFmStatusChange(BluetoothDevice bluetoothDevice, FmStatusInfo fmStatusInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(21, bluetoothDevice, fmStatusInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onFrequencyTx(final BluetoothDevice bluetoothDevice, final float f) {
        postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.tool.callback.f
            @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
            public final void onCallback(Object obj) {
                ((IRcspEventListener) obj).onFrequencyTx(bluetoothDevice, f);
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onHearingAssistInfo(BluetoothDevice bluetoothDevice, HearingAssistInfo hearingAssistInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(8, bluetoothDevice, hearingAssistInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onHearingChannelsStatus(BluetoothDevice bluetoothDevice, HearingChannelsStatus hearingChannelsStatus) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(18, bluetoothDevice, hearingChannelsStatus));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onHighAndBassChange(BluetoothDevice bluetoothDevice, int i3, int i6) {
        postCbEvent(new m(bluetoothDevice, i3, i6, 2));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onID3MusicInfo(BluetoothDevice bluetoothDevice, ID3MusicInfo iD3MusicInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(7, bluetoothDevice, iD3MusicInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onLightControlInfo(BluetoothDevice bluetoothDevice, LightControlInfo lightControlInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(4, bluetoothDevice, lightControlInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onMusicNameChange(BluetoothDevice bluetoothDevice, MusicNameInfo musicNameInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(17, bluetoothDevice, musicNameInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onMusicStatusChange(BluetoothDevice bluetoothDevice, MusicStatusInfo musicStatusInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(9, bluetoothDevice, musicStatusInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPCSlavePlayStatusChange(BluetoothDevice bluetoothDevice, PCSlavePlayStatusInfo pCSlavePlayStatusInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(19, bluetoothDevice, pCSlavePlayStatusInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPeripheralsConnectStatusChange(final BluetoothDevice bluetoothDevice, final boolean z4, final String str) {
        postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.tool.callback.e
            @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
            public final void onCallback(Object obj) {
                ((IRcspEventListener) obj).onPeripheralsConnectStatusChange(bluetoothDevice, z4, str);
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPeripheralsModeChange(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 23));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPhoneCallStatusChange(BluetoothDevice bluetoothDevice, int i3) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.a(bluetoothDevice, i3, 24));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPlayModeChange(BluetoothDevice bluetoothDevice, PlayModeInfo playModeInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(5, bluetoothDevice, playModeInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onReverberation(BluetoothDevice bluetoothDevice, ReverberationParam reverberationParam) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(6, bluetoothDevice, reverberationParam));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onSPDIFAudioSourceInfoChange(BluetoothDevice bluetoothDevice, SPDIFAudioSourceInfo sPDIFAudioSourceInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(20, bluetoothDevice, sPDIFAudioSourceInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onSPDIFPlayStatusChange(BluetoothDevice bluetoothDevice, SPDIFPlayStatusInfo sPDIFPlayStatusInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(16, bluetoothDevice, sPDIFPlayStatusInfo));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onSoundCardEqChange(BluetoothDevice bluetoothDevice, EqInfo eqInfo) {
        postCbEvent(new h(bluetoothDevice, eqInfo, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onSoundCardStatusChange(final BluetoothDevice bluetoothDevice, final long j2, final byte[] bArr) {
        postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.tool.callback.i
            @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
            public final void onCallback(Object obj) {
                ((IRcspEventListener) obj).onSoundCardStatusChange(bluetoothDevice, j2, bArr);
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onVoiceFunctionChange(BluetoothDevice bluetoothDevice, VoiceFunc voiceFunc) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(12, bluetoothDevice, voiceFunc));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onVoiceModeList(BluetoothDevice bluetoothDevice, List<VoiceMode> list) {
        postCbEvent(new c(bluetoothDevice, 2, list));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onVolumeChange(BluetoothDevice bluetoothDevice, VolumeInfo volumeInfo) {
        postCbEvent(new com.jieli.bluetooth.impl.callback.h(15, bluetoothDevice, volumeInfo));
    }

    public void registerRcspEventListener(OnRcspEventListener onRcspEventListener) {
        addCallback(onRcspEventListener);
    }

    public void unregisterRcspEventListener(OnRcspEventListener onRcspEventListener) {
        removeCallback(onRcspEventListener);
    }

    public RcspEventListenerManager(Handler handler) {
        super(handler);
    }
}
