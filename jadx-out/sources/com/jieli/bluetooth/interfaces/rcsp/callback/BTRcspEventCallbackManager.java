package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.VoiceData;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.VoiceMode;
import com.jieli.bluetooth.bean.device.DevBroadcastMsg;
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
import com.jieli.bluetooth.bean.parameter.SearchDevParam;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BTRcspEventCallbackManager extends BTRcspEventCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<BTRcspEventCallback> f5725a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f5726b = new Handler(Looper.getMainLooper());

    public static class CallbackRunnable implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<BTRcspEventCallback> f5727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final EventHandler f5728b;

        public CallbackRunnable(List<BTRcspEventCallback> list, EventHandler eventHandler) {
            this.f5727a = list;
            this.f5728b = eventHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<BTRcspEventCallback> list;
            if (this.f5728b == null || (list = this.f5727a) == null || list.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f5727a);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                this.f5728b.onHandle((BTRcspEventCallback) obj);
            }
        }
    }

    public interface EventHandler {
        void onHandle(BTRcspEventCallback bTRcspEventCallback);
    }

    public boolean addBTRcspEventCallback(BTRcspEventCallback bTRcspEventCallback) {
        if (bTRcspEventCallback == null) {
            return false;
        }
        boolean zContains = this.f5725a.contains(bTRcspEventCallback);
        return !zContains ? this.f5725a.add(bTRcspEventCallback) : zContains;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3) {
        a(new b(bluetoothDevice, i3, 2));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onAdapterStatus(boolean z4, boolean z6) {
        a(new k(z4, z6, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAlarmDefaultBellListChange(BluetoothDevice bluetoothDevice, List<DefaultAlarmBell> list) {
        a(new g(bluetoothDevice, 2, list));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAlarmListChange(BluetoothDevice bluetoothDevice, AlarmListInfo alarmListInfo) {
        a(new a(bluetoothDevice, alarmListInfo, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAlarmNotify(BluetoothDevice bluetoothDevice, AlarmBean alarmBean) {
        a(new c(bluetoothDevice, alarmBean, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAlarmStop(BluetoothDevice bluetoothDevice, AlarmBean alarmBean) {
        a(new c(bluetoothDevice, alarmBean, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onAuxStatusChange(BluetoothDevice bluetoothDevice, boolean z4) {
        a(new e(bluetoothDevice, 0, z4));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onBatteryChange(BluetoothDevice bluetoothDevice, BatteryInfo batteryInfo) {
        a(new a(bluetoothDevice, batteryInfo, 18));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onBondStatus(BluetoothDevice bluetoothDevice, int i3) {
        a(new b(bluetoothDevice, i3, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onConnectedBtInfo(BluetoothDevice bluetoothDevice, ConnectedBtInfo connectedBtInfo) {
        a(new a(bluetoothDevice, connectedBtInfo, 17));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
        a(new b(bluetoothDevice, i3, 8));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onCurrentVoiceMode(BluetoothDevice bluetoothDevice, VoiceMode voiceMode) {
        a(new a(bluetoothDevice, voiceMode, 23));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onDevStorageInfoChange(BluetoothDevice bluetoothDevice, DevStorageInfo devStorageInfo) {
        a(new a(bluetoothDevice, devStorageInfo, 24));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback
    public void onDeviceBroadcast(BluetoothDevice bluetoothDevice, DevBroadcastMsg devBroadcastMsg) {
        a(new a(bluetoothDevice, devBroadcastMsg, 25));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        a(new h(bluetoothDevice, commandBase, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        a(new o(bluetoothDevice, 0, bArr));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onDeviceModeChange(BluetoothDevice bluetoothDevice, int i3) {
        a(new b(bluetoothDevice, i3, 3));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback
    public void onDeviceRequestOp(BluetoothDevice bluetoothDevice, int i3) {
        a(new b(bluetoothDevice, i3, 6));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        a(new h(bluetoothDevice, commandBase, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback
    public void onDeviceSettingsInfo(BluetoothDevice bluetoothDevice, int i3, ADVInfoResponse aDVInfoResponse) {
        a(new i(bluetoothDevice, i3, aDVInfoResponse, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceVadEnd(BluetoothDevice bluetoothDevice) {
        a(new d(1, bluetoothDevice));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    @Deprecated
    public void onDeviceVoiceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        a(new o(bluetoothDevice, 1, bArr));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDiscovery(BluetoothDevice bluetoothDevice) {
        a(new d(0, bluetoothDevice));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDiscoveryStatus(boolean z4, boolean z6) {
        a(new k(z4, z6, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onDoubleConnectionChange(BluetoothDevice bluetoothDevice, DoubleConnectionState doubleConnectionState) {
        a(new a(bluetoothDevice, doubleConnectionState, 9));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onDynamicLimiter(BluetoothDevice bluetoothDevice, DynamicLimiterParam dynamicLimiterParam) {
        a(new a(bluetoothDevice, dynamicLimiterParam, 22));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onEqChange(BluetoothDevice bluetoothDevice, EqInfo eqInfo) {
        a(new f(bluetoothDevice, eqInfo, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onEqPresetChange(BluetoothDevice bluetoothDevice, EqPresetInfo eqPresetInfo) {
        a(new a(bluetoothDevice, eqPresetInfo, 15));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onError(BaseError baseError) {
        a(new d(4, baseError));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onExpandFunction(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        a(new i(bluetoothDevice, i3, bArr, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onFileFormatChange(BluetoothDevice bluetoothDevice, String str) {
        a(new a(bluetoothDevice, str, 2));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onFmChannelsChange(BluetoothDevice bluetoothDevice, List<ChannelInfo> list) {
        a(new g(bluetoothDevice, 0, list));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onFmStatusChange(BluetoothDevice bluetoothDevice, FmStatusInfo fmStatusInfo) {
        a(new a(bluetoothDevice, fmStatusInfo, 11));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onFrequencyTx(final BluetoothDevice bluetoothDevice, final float f) {
        a(new EventHandler() { // from class: com.jieli.bluetooth.interfaces.rcsp.callback.p
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
            public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
                bTRcspEventCallback.onFrequencyTx(bluetoothDevice, f);
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onHearingAssistInfo(BluetoothDevice bluetoothDevice, HearingAssistInfo hearingAssistInfo) {
        a(new a(bluetoothDevice, hearingAssistInfo, 21));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onHearingChannelsStatus(BluetoothDevice bluetoothDevice, HearingChannelsStatus hearingChannelsStatus) {
        a(new a(bluetoothDevice, hearingChannelsStatus, 7));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onHfpStatus(BluetoothDevice bluetoothDevice, int i3) {
        a(new b(bluetoothDevice, i3, 7));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onHighAndBassChange(final BluetoothDevice bluetoothDevice, final int i3, final int i6) {
        a(new EventHandler() { // from class: com.jieli.bluetooth.interfaces.rcsp.callback.m
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
            public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
                bTRcspEventCallback.onHighAndBassChange(bluetoothDevice, i3, i6);
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onID3MusicInfo(BluetoothDevice bluetoothDevice, ID3MusicInfo iD3MusicInfo) {
        a(new a(bluetoothDevice, iD3MusicInfo, 5));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onLightControlInfo(BluetoothDevice bluetoothDevice, LightControlInfo lightControlInfo) {
        a(new a(bluetoothDevice, lightControlInfo, 4));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback
    public void onMandatoryUpgrade(BluetoothDevice bluetoothDevice) {
        a(new d(2, bluetoothDevice));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onMusicNameChange(BluetoothDevice bluetoothDevice, MusicNameInfo musicNameInfo) {
        a(new a(bluetoothDevice, musicNameInfo, 13));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onMusicStatusChange(BluetoothDevice bluetoothDevice, MusicStatusInfo musicStatusInfo) {
        a(new a(bluetoothDevice, musicStatusInfo, 6));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPCSlavePlayStatusChange(BluetoothDevice bluetoothDevice, PCSlavePlayStatusInfo pCSlavePlayStatusInfo) {
        a(new a(bluetoothDevice, pCSlavePlayStatusInfo, 3));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPeripheralsConnectStatusChange(final BluetoothDevice bluetoothDevice, final boolean z4, final String str) {
        a(new EventHandler() { // from class: com.jieli.bluetooth.interfaces.rcsp.callback.n
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
            public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
                bTRcspEventCallback.onPeripheralsConnectStatusChange(bluetoothDevice, z4, str);
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPeripheralsModeChange(BluetoothDevice bluetoothDevice, int i3) {
        a(new b(bluetoothDevice, i3, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPhoneCallStatusChange(BluetoothDevice bluetoothDevice, int i3) {
        a(new b(bluetoothDevice, i3, 4));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onPlayModeChange(BluetoothDevice bluetoothDevice, PlayModeInfo playModeInfo) {
        a(new a(bluetoothDevice, playModeInfo, 0));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onReverberation(BluetoothDevice bluetoothDevice, ReverberationParam reverberationParam) {
        a(new a(bluetoothDevice, reverberationParam, 20));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onSPDIFAudioSourceInfoChange(BluetoothDevice bluetoothDevice, SPDIFAudioSourceInfo sPDIFAudioSourceInfo) {
        a(new a(bluetoothDevice, sPDIFAudioSourceInfo, 10));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onSPDIFPlayStatusChange(BluetoothDevice bluetoothDevice, SPDIFPlayStatusInfo sPDIFPlayStatusInfo) {
        a(new a(bluetoothDevice, sPDIFPlayStatusInfo, 19));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback
    public void onSearchDevice(BluetoothDevice bluetoothDevice, SearchDevParam searchDevParam) {
        a(new a(bluetoothDevice, searchDevParam, 14));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onShowDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        a(new l(bluetoothDevice, bleScanMessage, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onSoundCardEqChange(BluetoothDevice bluetoothDevice, EqInfo eqInfo) {
        a(new f(bluetoothDevice, eqInfo, 1));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onSoundCardStatusChange(final BluetoothDevice bluetoothDevice, final long j2, final byte[] bArr) {
        a(new EventHandler() { // from class: com.jieli.bluetooth.interfaces.rcsp.callback.j
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
            public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
                bTRcspEventCallback.onSoundCardStatusChange(bluetoothDevice, j2, bArr);
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onSppStatus(BluetoothDevice bluetoothDevice, int i3) {
        a(new b(bluetoothDevice, i3, 5));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
        a(new d(3, bluetoothDevice));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback
    public void onTwsStatusChange(BluetoothDevice bluetoothDevice, boolean z4) {
        a(new e(bluetoothDevice, 1, z4));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onVoiceFunctionChange(BluetoothDevice bluetoothDevice, VoiceFunc voiceFunc) {
        a(new a(bluetoothDevice, voiceFunc, 16));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onVoiceModeList(BluetoothDevice bluetoothDevice, List<VoiceMode> list) {
        a(new g(bluetoothDevice, 1, list));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
    public void onVolumeChange(BluetoothDevice bluetoothDevice, VolumeInfo volumeInfo) {
        a(new a(bluetoothDevice, volumeInfo, 8));
    }

    public void release() {
        this.f5725a.clear();
        this.f5726b.removeCallbacksAndMessages(null);
    }

    public void removeBTRcspEventCallback(BTRcspEventCallback bTRcspEventCallback) {
        if (bTRcspEventCallback == null || this.f5725a.isEmpty()) {
            return;
        }
        this.f5725a.remove(bTRcspEventCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceVoiceData(BluetoothDevice bluetoothDevice, VoiceData voiceData) {
        a(new a(bluetoothDevice, voiceData, 12));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        a(new l(bluetoothDevice, bleScanMessage, 0));
    }

    public final void a(EventHandler eventHandler) {
        if (eventHandler == null) {
            return;
        }
        CallbackRunnable callbackRunnable = new CallbackRunnable(this.f5725a, eventHandler);
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            callbackRunnable.run();
        } else {
            this.f5726b.post(callbackRunnable);
        }
    }
}
