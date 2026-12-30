package com.jieli.bluetooth.impl.rcsp;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.VoiceData;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.VoiceMode;
import com.jieli.bluetooth.bean.command.search_dev.SearchDevCmd;
import com.jieli.bluetooth.bean.device.DevBroadcastMsg;
import com.jieli.bluetooth.bean.device.DeviceInfo;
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
import com.jieli.bluetooth.bean.history.HistoryBluetoothDevice;
import com.jieli.bluetooth.bean.parameter.SearchDevParam;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;
import com.jieli.bluetooth.bean.response.SearchDevResponse;
import com.jieli.bluetooth.bean.response.SearchDevStatusResponse;
import com.jieli.bluetooth.impl.BluetoothOperationImpl;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import com.jieli.bluetooth.interfaces.IActionCallback;
import com.jieli.bluetooth.interfaces.OnReconnectHistoryRecordListener;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation;
import com.jieli.bluetooth.interfaces.rcsp.IRcspControl;
import com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager;
import com.jieli.bluetooth.interfaces.rcsp.callback.CommonResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnTwsEventListener;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CommandBuilder;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.filebrowse.FileBrowseManager;
import com.jieli.filebrowse.impl.RcspFileBrowseImpl;
import com.jieli.filebrowse.impl.RcspLrcReadImpl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RCSPController extends PCSlaveImpl implements IRcspControl {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile RCSPController f5302i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BTRcspEventCallbackManager f5303e;
    public final IBluetoothEventListener f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OnRcspEventListener f5304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final OnTwsEventListener f5305h;

    public RCSPController(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
        IBluetoothEventListener iBluetoothEventListener = new IBluetoothEventListener() { // from class: com.jieli.bluetooth.impl.rcsp.RCSPController.3
            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3) {
                RCSPController.this.f5303e.onA2dpStatus(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onAdapterStatus(boolean z4, boolean z6) {
                RCSPController.this.f5303e.onAdapterStatus(z4, z6);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onBondStatus(BluetoothDevice bluetoothDevice, int i3) {
                RCSPController.this.f5303e.onBondStatus(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
                JL_Log.d(RCSPController.this.tag, "onConnection", "callback ---> device : " + BluetoothUtil.printBtDeviceInfo(bluetoothDevice) + ", status : " + BluetoothUtil.printConnectionState(i3));
                RCSPController.this.f5303e.onConnection(bluetoothDevice, i3);
                if (i3 == 1) {
                    RCSPController.this.b(bluetoothDevice);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDeviceCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                RCSPController.this.f5303e.onDeviceCommand(bluetoothDevice, commandBase);
                RCSPController.this.b(bluetoothDevice, commandBase);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
                RCSPController.this.f5303e.onDeviceData(bluetoothDevice, bArr);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDeviceResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                RCSPController.this.f5303e.onDeviceResponse(bluetoothDevice, commandBase);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDeviceVadEnd(BluetoothDevice bluetoothDevice) {
                RCSPController.this.f5303e.onDeviceVadEnd(bluetoothDevice);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            @Deprecated
            public void onDeviceVoiceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
                RCSPController.this.f5303e.onDeviceVoiceData(bluetoothDevice, bArr);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            @Deprecated
            public void onDiscovery(BluetoothDevice bluetoothDevice) {
                RCSPController.this.f5303e.onDiscovery(bluetoothDevice);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDiscoveryStatus(boolean z4, boolean z6) {
                RCSPController.this.f5303e.onDiscoveryStatus(z4, z6);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onError(BaseError baseError) {
                RCSPController.this.f5303e.onError(baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onHfpStatus(BluetoothDevice bluetoothDevice, int i3) {
                RCSPController.this.f5303e.onHfpStatus(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onShowDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                RCSPController.this.f5303e.onShowDialog(bluetoothDevice, bleScanMessage);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onSppStatus(BluetoothDevice bluetoothDevice, int i3) {
                RCSPController.this.f5303e.onSppStatus(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
                RCSPController.this.f5303e.onSwitchConnectedDevice(bluetoothDevice);
                RCSPController.this.b(bluetoothDevice);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDeviceVoiceData(BluetoothDevice bluetoothDevice, VoiceData voiceData) {
                RCSPController.this.f5303e.onDeviceVoiceData(bluetoothDevice, voiceData);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                RCSPController.this.f5303e.onDiscovery(bluetoothDevice, bleScanMessage);
            }
        };
        this.f = iBluetoothEventListener;
        OnRcspEventListener onRcspEventListener = new OnRcspEventListener() { // from class: com.jieli.bluetooth.impl.rcsp.RCSPController.4
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onAlarmDefaultBellListChange(BluetoothDevice bluetoothDevice, List<DefaultAlarmBell> list) {
                RCSPController.this.f5303e.onAlarmDefaultBellListChange(bluetoothDevice, list);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onAlarmListChange(BluetoothDevice bluetoothDevice, AlarmListInfo alarmListInfo) {
                RCSPController.this.f5303e.onAlarmListChange(bluetoothDevice, alarmListInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onAlarmNotify(BluetoothDevice bluetoothDevice, AlarmBean alarmBean) {
                JL_Log.d(RCSPController.this.tag, "onAlarmNotify", "device : " + bluetoothDevice + ", " + alarmBean);
                RCSPController.this.f5303e.onAlarmNotify(bluetoothDevice, alarmBean);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onAlarmStop(BluetoothDevice bluetoothDevice, AlarmBean alarmBean) {
                JL_Log.d(RCSPController.this.tag, "onAlarmStop", "device : " + bluetoothDevice + ", " + alarmBean);
                RCSPController.this.f5303e.onAlarmStop(bluetoothDevice, alarmBean);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onAuxStatusChange(BluetoothDevice bluetoothDevice, boolean z4) {
                RCSPController.this.f5303e.onAuxStatusChange(bluetoothDevice, z4);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onBatteryChange(BluetoothDevice bluetoothDevice, BatteryInfo batteryInfo) {
                RCSPController.this.f5303e.onBatteryChange(bluetoothDevice, batteryInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onConnectedBtInfo(BluetoothDevice bluetoothDevice, ConnectedBtInfo connectedBtInfo) {
                RCSPController.this.f5303e.onConnectedBtInfo(bluetoothDevice, connectedBtInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onCurrentVoiceMode(BluetoothDevice bluetoothDevice, VoiceMode voiceMode) {
                RCSPController.this.f5303e.onCurrentVoiceMode(bluetoothDevice, voiceMode);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onDevStorageInfoChange(BluetoothDevice bluetoothDevice, DevStorageInfo devStorageInfo) {
                RCSPController.this.f5303e.onDevStorageInfoChange(bluetoothDevice, devStorageInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onDeviceModeChange(BluetoothDevice bluetoothDevice, int i3) {
                RCSPController.this.f5303e.onDeviceModeChange(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onDoubleConnectionChange(BluetoothDevice bluetoothDevice, DoubleConnectionState doubleConnectionState) {
                RCSPController.this.f5303e.onDoubleConnectionChange(bluetoothDevice, doubleConnectionState);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onDynamicLimiter(BluetoothDevice bluetoothDevice, DynamicLimiterParam dynamicLimiterParam) {
                RCSPController.this.f5303e.onDynamicLimiter(bluetoothDevice, dynamicLimiterParam);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onEqChange(BluetoothDevice bluetoothDevice, EqInfo eqInfo) {
                RCSPController.this.f5303e.onEqChange(bluetoothDevice, eqInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onEqPresetChange(BluetoothDevice bluetoothDevice, EqPresetInfo eqPresetInfo) {
                RCSPController.this.f5303e.onEqPresetChange(bluetoothDevice, eqPresetInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onExpandFunction(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
                RCSPController.this.f5303e.onExpandFunction(bluetoothDevice, i3, bArr);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onFileFormatChange(BluetoothDevice bluetoothDevice, String str) {
                RCSPController.this.f5303e.onFileFormatChange(bluetoothDevice, str);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onFmChannelsChange(BluetoothDevice bluetoothDevice, List<ChannelInfo> list) {
                RCSPController.this.f5303e.onFmChannelsChange(bluetoothDevice, list);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onFmStatusChange(BluetoothDevice bluetoothDevice, FmStatusInfo fmStatusInfo) {
                RCSPController.this.f5303e.onFmStatusChange(bluetoothDevice, fmStatusInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onFrequencyTx(BluetoothDevice bluetoothDevice, float f) {
                RCSPController.this.f5303e.onFrequencyTx(bluetoothDevice, f);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onHearingAssistInfo(BluetoothDevice bluetoothDevice, HearingAssistInfo hearingAssistInfo) {
                RCSPController.this.f5303e.onHearingAssistInfo(bluetoothDevice, hearingAssistInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onHearingChannelsStatus(BluetoothDevice bluetoothDevice, HearingChannelsStatus hearingChannelsStatus) {
                RCSPController.this.f5303e.onHearingChannelsStatus(bluetoothDevice, hearingChannelsStatus);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onHighAndBassChange(BluetoothDevice bluetoothDevice, int i3, int i6) {
                RCSPController.this.f5303e.onHighAndBassChange(bluetoothDevice, i3, i6);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onID3MusicInfo(BluetoothDevice bluetoothDevice, ID3MusicInfo iD3MusicInfo) {
                RCSPController.this.f5303e.onID3MusicInfo(bluetoothDevice, iD3MusicInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onLightControlInfo(BluetoothDevice bluetoothDevice, LightControlInfo lightControlInfo) {
                RCSPController.this.f5303e.onLightControlInfo(bluetoothDevice, lightControlInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onMusicNameChange(BluetoothDevice bluetoothDevice, MusicNameInfo musicNameInfo) {
                RCSPController.this.f5303e.onMusicNameChange(bluetoothDevice, musicNameInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onMusicStatusChange(BluetoothDevice bluetoothDevice, MusicStatusInfo musicStatusInfo) {
                RCSPController.this.f5303e.onMusicStatusChange(bluetoothDevice, musicStatusInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onPCSlavePlayStatusChange(BluetoothDevice bluetoothDevice, PCSlavePlayStatusInfo pCSlavePlayStatusInfo) {
                RCSPController.this.f5303e.onPCSlavePlayStatusChange(bluetoothDevice, pCSlavePlayStatusInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onPeripheralsConnectStatusChange(BluetoothDevice bluetoothDevice, boolean z4, String str) {
                RCSPController.this.f5303e.onPeripheralsConnectStatusChange(bluetoothDevice, z4, str);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onPeripheralsModeChange(BluetoothDevice bluetoothDevice, int i3) {
                RCSPController.this.f5303e.onPeripheralsModeChange(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onPhoneCallStatusChange(BluetoothDevice bluetoothDevice, int i3) {
                RCSPController.this.f5303e.onPhoneCallStatusChange(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onPlayModeChange(BluetoothDevice bluetoothDevice, PlayModeInfo playModeInfo) {
                RCSPController.this.f5303e.onPlayModeChange(bluetoothDevice, playModeInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onReverberation(BluetoothDevice bluetoothDevice, ReverberationParam reverberationParam) {
                RCSPController.this.f5303e.onReverberation(bluetoothDevice, reverberationParam);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onSPDIFAudioSourceInfoChange(BluetoothDevice bluetoothDevice, SPDIFAudioSourceInfo sPDIFAudioSourceInfo) {
                RCSPController.this.f5303e.onSPDIFAudioSourceInfoChange(bluetoothDevice, sPDIFAudioSourceInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onSPDIFPlayStatusChange(BluetoothDevice bluetoothDevice, SPDIFPlayStatusInfo sPDIFPlayStatusInfo) {
                RCSPController.this.f5303e.onSPDIFPlayStatusChange(bluetoothDevice, sPDIFPlayStatusInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onSoundCardEqChange(BluetoothDevice bluetoothDevice, EqInfo eqInfo) {
                RCSPController.this.f5303e.onSoundCardEqChange(bluetoothDevice, eqInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onSoundCardStatusChange(BluetoothDevice bluetoothDevice, long j2, byte[] bArr) {
                RCSPController.this.f5303e.onSoundCardStatusChange(bluetoothDevice, j2, bArr);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onVoiceFunctionChange(BluetoothDevice bluetoothDevice, VoiceFunc voiceFunc) {
                RCSPController.this.f5303e.onVoiceFunctionChange(bluetoothDevice, voiceFunc);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onVoiceModeList(BluetoothDevice bluetoothDevice, List<VoiceMode> list) {
                RCSPController.this.f5303e.onVoiceModeList(bluetoothDevice, list);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onVolumeChange(BluetoothDevice bluetoothDevice, VolumeInfo volumeInfo) {
                RCSPController.this.f5303e.onVolumeChange(bluetoothDevice, volumeInfo);
            }
        };
        this.f5304g = onRcspEventListener;
        OnTwsEventListener onTwsEventListener = new OnTwsEventListener() { // from class: com.jieli.bluetooth.impl.rcsp.RCSPController.5
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnTwsEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.ITwsEventListener
            public void onDeviceBroadcast(BluetoothDevice bluetoothDevice, DevBroadcastMsg devBroadcastMsg) {
                RCSPController.this.f5303e.onDeviceBroadcast(bluetoothDevice, devBroadcastMsg);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnTwsEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.ITwsEventListener
            public void onDeviceRequestOp(BluetoothDevice bluetoothDevice, int i3) {
                RCSPController.this.f5303e.onDeviceRequestOp(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnTwsEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.ITwsEventListener
            public void onDeviceSettingsInfo(BluetoothDevice bluetoothDevice, int i3, ADVInfoResponse aDVInfoResponse) {
                RCSPController.this.f5303e.onDeviceSettingsInfo(bluetoothDevice, i3, aDVInfoResponse);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnTwsEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.ITwsEventListener
            public void onTwsStatusChange(BluetoothDevice bluetoothDevice, boolean z4) {
                RCSPController.this.f5303e.onTwsStatusChange(bluetoothDevice, z4);
            }
        };
        this.f5305h = onTwsEventListener;
        this.f5303e = new BTRcspEventCallbackManager();
        addOnTwsEventListener(onTwsEventListener);
        registerOnRcspEventListener(onRcspEventListener);
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        if (bluetoothManager != null) {
            bluetoothManager.addEventListener(iBluetoothEventListener);
        } else {
            FileBrowseManager.getInstance().setFileBrowseOperator(new RcspFileBrowseImpl(rcspOpImpl));
            FileBrowseManager.getInstance().setLrcReadOperator(new RcspLrcReadImpl(rcspOpImpl));
        }
    }

    public static RCSPController getInstance() {
        return f5302i;
    }

    public static void init(Context context, BluetoothOption bluetoothOption) {
        if (isInit()) {
            return;
        }
        f5302i = new RCSPController(context, bluetoothOption);
    }

    public static boolean isInit() {
        return f5302i != null;
    }

    public void addBTRcspEventCallback(BTRcspEventCallback bTRcspEventCallback) {
        if (this.f5303e.addBTRcspEventCallback(bTRcspEventCallback)) {
            b(getUsingDevice());
        }
    }

    public final void b(BluetoothDevice bluetoothDevice) {
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null && deviceInfo.isMandatoryUpgrade()) {
            this.f5303e.onMandatoryUpgrade(bluetoothDevice);
        }
    }

    public boolean checkDeviceIsConnecting(BluetoothDevice bluetoothDevice) {
        BluetoothOperationImpl bluetoothOperationImpl;
        if (bluetoothDevice == null || (bluetoothOperationImpl = (BluetoothOperationImpl) getBtOperation()) == null) {
            return false;
        }
        return (bluetoothOperationImpl.isConnecting() && BluetoothUtil.deviceEquals(bluetoothDevice, bluetoothOperationImpl.getConnectingDevice())) || BluetoothUtil.deviceEquals(bluetoothDevice, bluetoothOperationImpl.getConnectingBrEdrDevice());
    }

    public void connectDevice(BluetoothDevice bluetoothDevice) {
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        if (bluetoothManager == null) {
            return;
        }
        bluetoothManager.connect(bluetoothDevice);
    }

    public void connectHistoryBtDevice(HistoryBluetoothDevice historyBluetoothDevice, int i3, OnReconnectHistoryRecordListener onReconnectHistoryRecordListener) {
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        if (bluetoothManager == null) {
            return;
        }
        bluetoothManager.reconnectHistoryBluetoothDevice(historyBluetoothDevice, i3, onReconnectHistoryRecordListener);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.SPDIFImpl, com.jieli.bluetooth.impl.rcsp.TwsOpImpl, com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public void destroy() {
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        if (bluetoothManager != null) {
            bluetoothManager.removeEventListener(this.f);
        }
        removeOnTwsEventListener(this.f5305h);
        unregisterOnRcspEventListener(this.f5304g);
        this.f5303e.release();
        super.destroy();
        f5302i = null;
    }

    public void disconnectDevice(BluetoothDevice bluetoothDevice) {
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        if (bluetoothManager == null) {
            return;
        }
        bluetoothManager.disconnect(bluetoothDevice);
    }

    public void fastConnect() {
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        if (bluetoothManager == null) {
            return;
        }
        bluetoothManager.fastConnect();
    }

    public HistoryBluetoothDevice findHistoryBluetoothDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.deviceAddrManager.findHistoryBluetoothDevice(bluetoothDevice.getAddress());
    }

    public JL_BluetoothManager getBluetoothManager() {
        RcspOpImpl rcspOpImpl = this.rcspOp;
        if (rcspOpImpl instanceof JL_BluetoothManager) {
            return (JL_BluetoothManager) rcspOpImpl;
        }
        return null;
    }

    public IBluetoothOperation getBtOperation() {
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        if (bluetoothManager == null) {
            return null;
        }
        return bluetoothManager.getBluetoothOperation();
    }

    public BTRcspEventCallbackManager getCallbackManager() {
        return this.f5303e;
    }

    public List<BluetoothDevice> getConnectedDeviceList() {
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        if (bluetoothManager == null) {
            return null;
        }
        return bluetoothManager.getConnectedDeviceList() == null ? new ArrayList() : bluetoothManager.getConnectedDeviceList();
    }

    public List<HistoryBluetoothDevice> getHistoryBluetoothDeviceList() {
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        return bluetoothManager == null ? new ArrayList() : bluetoothManager.getHistoryBluetoothDeviceList();
    }

    public String getMappedDeviceAddress(String str) {
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        if (bluetoothManager == null) {
            return null;
        }
        return bluetoothManager.getMappedDeviceAddress(str);
    }

    public BluetoothDevice getUsingDevice() {
        return this.rcspOp.getConnectedDevice();
    }

    public boolean isConnecting() {
        IBluetoothOperation btOperation = getBtOperation();
        if (btOperation == null) {
            return false;
        }
        return btOperation.isConnecting();
    }

    public boolean isDeviceConnected() {
        return isDeviceConnected(getUsingDevice());
    }

    public boolean isScanning() {
        IBluetoothOperation btOperation = getBtOperation();
        if (btOperation == null) {
            return false;
        }
        return btOperation.isScanning();
    }

    public boolean isUsingDevice(BluetoothDevice bluetoothDevice) {
        return isDeviceConnected(bluetoothDevice) && BluetoothUtil.deviceEquals(bluetoothDevice, getUsingDevice());
    }

    public void removeBTRcspEventCallback(BTRcspEventCallback bTRcspEventCallback) {
        this.f5303e.removeBTRcspEventCallback(bTRcspEventCallback);
    }

    public void removeHistoryBtDevice(HistoryBluetoothDevice historyBluetoothDevice, IActionCallback<HistoryBluetoothDevice> iActionCallback) {
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        if (bluetoothManager == null) {
            return;
        }
        bluetoothManager.removeHistoryDevice(historyBluetoothDevice, iActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspControl
    public void searchDev(BluetoothDevice bluetoothDevice, int i3, int i6, int i7, int i8, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSearchDevCmd(i3, i6, i7, i8), new CustomRcspActionCallback("searchDev", onRcspActionCallback, new CommonResponseParser<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.RCSPController.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public Boolean obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (commandBase != null && commandBase.getStatus() == 0 && (commandBase.getResponse() instanceof SearchDevResponse)) {
                    return Boolean.valueOf(((SearchDevResponse) commandBase.getResponse()).getResult() == 0);
                }
                return Boolean.FALSE;
            }
        }));
    }

    public boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        return this.rcspOp.sendDataToDevice(bluetoothDevice, bArr);
    }

    public boolean startBleScan(int i3) {
        return startBtScan(0, i3);
    }

    public boolean startBtScan(int i3, int i6) {
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        return bluetoothManager != null && bluetoothManager.scan(i3, i6) == 0;
    }

    public void stopScan() {
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        if (bluetoothManager == null) {
            return;
        }
        bluetoothManager.stopScan();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspControl
    public void stopSearchDevice(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        searchDev(bluetoothDevice, 0, 0, 0, 0, onRcspActionCallback);
    }

    public void switchUsingDevice(BluetoothDevice bluetoothDevice) {
        this.rcspOp.switchConnectedDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspControl
    public void syncSearchDeviceStatus(BluetoothDevice bluetoothDevice, OnRcspActionCallback<SearchDevStatusResponse> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSearchDevStatusCmd(), new CustomRcspActionCallback("syncSearchDeviceStatus", onRcspActionCallback, new CommonResponseParser<SearchDevStatusResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.RCSPController.2
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public SearchDevStatusResponse obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (commandBase != null && commandBase.getStatus() == 0 && (commandBase.getResponse() instanceof SearchDevStatusResponse)) {
                    return (SearchDevStatusResponse) commandBase.getResponse();
                }
                return null;
            }
        }));
    }

    public HistoryBluetoothDevice findHistoryBluetoothDevice(String str) {
        return this.deviceAddrManager.findHistoryBluetoothDevice(str);
    }

    public boolean isDeviceConnected(BluetoothDevice bluetoothDevice) {
        return this.rcspOp.isDeviceConnected(bluetoothDevice) && getDeviceInfo(bluetoothDevice) != null;
    }

    public static void init(RcspOpImpl rcspOpImpl) {
        if (isInit()) {
            return;
        }
        f5302i = new RCSPController(rcspOpImpl);
    }

    public void connectDevice(BluetoothDevice bluetoothDevice, int i3) {
        JL_BluetoothManager bluetoothManager = getBluetoothManager();
        if (bluetoothManager == null) {
            return;
        }
        bluetoothManager.connect(bluetoothDevice, i3);
    }

    public final void b(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (commandBase.getId() != 25) {
            return;
        }
        SearchDevCmd searchDevCmd = (SearchDevCmd) commandBase;
        SearchDevParam param = searchDevCmd.getParam();
        if (param != null) {
            this.f5303e.onSearchDevice(bluetoothDevice, param);
        }
        if (searchDevCmd.getType() == 2) {
            searchDevCmd.setResponse(new SearchDevResponse(0));
            searchDevCmd.setParam(new SearchDevParam.SearchDevResultParam(0));
            sendCommandResponse(bluetoothDevice, searchDevCmd, null);
        }
    }

    public RCSPController(Context context, BluetoothOption bluetoothOption) {
        this(JL_BluetoothManager.getInstance(context, bluetoothOption));
    }
}
