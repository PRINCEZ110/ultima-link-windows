package com.jieli.bluetooth.utils;

import a3.n;
import android.text.TextUtils;
import com.bluetrum.fota.OtaConstants;
import com.jieli.bluetooth.bean.Peripherals;
import com.jieli.bluetooth.bean.base.AttrBean;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.VoiceMode;
import com.jieli.bluetooth.bean.command.AlarmExpandCmd;
import com.jieli.bluetooth.bean.command.FunctionCmd;
import com.jieli.bluetooth.bean.command.GetSysInfoCmd;
import com.jieli.bluetooth.bean.command.GetTargetInfoCmd;
import com.jieli.bluetooth.bean.command.PhoneCallRequestCmd;
import com.jieli.bluetooth.bean.command.SetDevStorageCmd;
import com.jieli.bluetooth.bean.command.SetSysInfoCmd;
import com.jieli.bluetooth.bean.command.StartClassBluetoothScanCmd;
import com.jieli.bluetooth.bean.command.StopPeripheralsScanCmd;
import com.jieli.bluetooth.bean.command.UpdatePeripheralsResultCmd;
import com.jieli.bluetooth.bean.command.custom.CustomCmd;
import com.jieli.bluetooth.bean.command.data.DataCmd;
import com.jieli.bluetooth.bean.command.double_connect.QueryPhoneBtInfoCmd;
import com.jieli.bluetooth.bean.command.file_op.NotifyPrepareEnvCmd;
import com.jieli.bluetooth.bean.command.file_op.StartFileBrowseCmd;
import com.jieli.bluetooth.bean.command.file_op.StartFileTransferCmd;
import com.jieli.bluetooth.bean.command.file_op.StopFileTransferCmd;
import com.jieli.bluetooth.bean.command.ota.RebootDeviceCmd;
import com.jieli.bluetooth.bean.command.search_dev.SearchDevCmd;
import com.jieli.bluetooth.bean.command.tws.GetADVInfoCmd;
import com.jieli.bluetooth.bean.command.tws.SetADVInfoCmd;
import com.jieli.bluetooth.bean.command.tws.SetDeviceNotifyAdvInfoCmd;
import com.jieli.bluetooth.bean.device.double_connect.DeviceBtInfo;
import com.jieli.bluetooth.bean.device.hearing.HearingFrequenciesInfo;
import com.jieli.bluetooth.bean.device.hearing.HearingFrequencyInfo;
import com.jieli.bluetooth.bean.device.voice.AdaptiveData;
import com.jieli.bluetooth.bean.device.voice.SceneDenoising;
import com.jieli.bluetooth.bean.device.voice.SmartNoPick;
import com.jieli.bluetooth.bean.device.voice.VocalBooster;
import com.jieli.bluetooth.bean.device.voice.WindNoiseDetection;
import com.jieli.bluetooth.bean.message.MessageInfo;
import com.jieli.bluetooth.bean.parameter.CustomParam;
import com.jieli.bluetooth.bean.parameter.DataParam;
import com.jieli.bluetooth.bean.parameter.FunctionParam;
import com.jieli.bluetooth.bean.parameter.GetADVInfoParam;
import com.jieli.bluetooth.bean.parameter.GetSysInfoParam;
import com.jieli.bluetooth.bean.parameter.GetTargetInfoParam;
import com.jieli.bluetooth.bean.parameter.PhoneCallRequestParam;
import com.jieli.bluetooth.bean.parameter.RebootDeviceParam;
import com.jieli.bluetooth.bean.parameter.SearchDevParam;
import com.jieli.bluetooth.bean.parameter.SetADVInfoParam;
import com.jieli.bluetooth.bean.parameter.SetDeviceNotifyAdvInfoParam;
import com.jieli.bluetooth.bean.parameter.SetSysInfoParam;
import com.jieli.bluetooth.bean.parameter.StartFileBrowseParam;
import com.jieli.bluetooth.bean.parameter.StartFileTransferParam;
import com.jieli.bluetooth.bean.parameter.StartPeripheralsScanParam;
import com.jieli.bluetooth.bean.parameter.StopFileTransferParam;
import com.jieli.bluetooth.bean.parameter.StopPeripheralsScanParam;
import com.jieli.bluetooth.bean.parameter.UpdateClassBluetoothResultParam;
import com.jieli.bluetooth.constant.GattError;
import com.jieli.filebrowse.bean.PathData;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CommandBuilder {
    public static CommandBase buildAuditionAlarmBellCmd(byte b3, byte b5, int i3) {
        byte[] bArr = {1, b3, b5, 0, 0, 0, 0};
        System.arraycopy(CHexConver.intToBigBytes(i3), 0, bArr, 3, 4);
        AttrBean attrBean = new AttrBean();
        attrBean.setType((byte) 6);
        attrBean.setAttrData(bArr);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBean);
        return buildSetSysInfoCmd((byte) 2, arrayList);
    }

    public static CommandBase buildAuxPlayOrPauseCmd() {
        return buildFunctionCmd((byte) 3, (byte) 1, null);
    }

    public static CommandBase buildCustomCmd(byte[] bArr) {
        return new CustomCmd(new CustomParam(bArr));
    }

    public static CommandBase buildCustomCmdWithoutResponse(byte[] bArr) {
        return new CustomCmd(1, new CustomParam(bArr));
    }

    public static DataCmd buildDataCmd(CommandBase commandBase, byte[] bArr) {
        if (commandBase == null) {
            return null;
        }
        return buildDataCmd(commandBase.getId(), bArr);
    }

    public static DataCmd buildDataCmdWithResponse(CommandBase commandBase, byte[] bArr) {
        if (commandBase == null) {
            return null;
        }
        return buildDataCmdWithResponse(commandBase.getId(), bArr);
    }

    public static CommandBase buildDelAlarmCmd(AttrBean attrBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBean);
        return buildSetSysInfoCmd((byte) 2, arrayList);
    }

    public static CommandBase buildErrCmd(byte b3) {
        AttrBean attrBeanC = n.c((byte) 3);
        attrBeanC.setAttrData(new byte[]{b3});
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetPublicSysInfoCmd(arrayList);
    }

    public static CommandBase buildFastForwardCmd(short s4) {
        return buildFunctionCmd((byte) 1, (byte) 7, CHexConver.shortToBigBytes(s4));
    }

    public static CommandBase buildFmDelChannelCmd(byte b3) {
        return buildFunctionCmd((byte) 4, (byte) 8, new byte[]{b3});
    }

    public static CommandBase buildFmFunctionCmd(byte b3, byte[] bArr) {
        return buildFunctionCmd((byte) 4, b3, bArr);
    }

    public static CommandBase buildFmNextChannelCmd() {
        return buildFunctionCmd((byte) 4, (byte) 5, null);
    }

    public static CommandBase buildFmNextFreqCmd() {
        return buildFunctionCmd((byte) 4, (byte) 3, null);
    }

    public static CommandBase buildFmPlayOrPauseCmd() {
        return buildFunctionCmd((byte) 4, (byte) 1, null);
    }

    public static CommandBase buildFmPrevChannelCmd() {
        return buildFunctionCmd((byte) 4, (byte) 4, null);
    }

    public static CommandBase buildFmPrevFreqCmd() {
        return buildFunctionCmd((byte) 4, (byte) 2, null);
    }

    public static CommandBase buildFmScanCmd(byte b3) {
        return buildFunctionCmd((byte) 4, (byte) 6, new byte[]{b3});
    }

    public static CommandBase buildFmSelChannelCmd(byte b3) {
        return buildFunctionCmd((byte) 4, (byte) 7, new byte[]{b3});
    }

    public static CommandBase buildFmSelectFreqCmd(float f) {
        int i3 = (int) (f * 10.0f);
        return buildFunctionCmd((byte) 4, (byte) 9, new byte[]{(byte) ((i3 >> 8) & 255), (byte) (i3 & 255)});
    }

    public static CommandBase buildFunctionCmd(byte b3, byte b5, byte[] bArr) {
        FunctionParam functionParam = new FunctionParam(b3, b5);
        functionParam.setExtend(bArr);
        return new FunctionCmd(functionParam);
    }

    public static CommandBase buildGetADVInfoCmd(int i3) {
        return new GetADVInfoCmd(new GetADVInfoParam(i3));
    }

    public static CommandBase buildGetADVInfoCmdWithAll() {
        return buildGetADVInfoCmd(-1);
    }

    public static CommandBase buildGetAdaptiveDataCmd() {
        return buildGetPublicSysInfoCmd(2097152);
    }

    public static CommandBase buildGetAlarmCmd() {
        return buildGetSysInfoCmd((byte) 2, 146);
    }

    public static CommandBase buildGetAllVoiceModes() {
        return buildGetSysInfoCmd((byte) -1, 16384);
    }

    public static CommandBase buildGetAuxPlayStatueCmd() {
        return buildGetSysInfoCmd((byte) 3, 1);
    }

    public static CommandBase buildGetBatteryCmd() {
        return buildGetPublicSysInfoCmd(1);
    }

    public static CommandBase buildGetBrowseFileTypeCmd() {
        return buildGetPublicSysInfoCmd(32);
    }

    public static CommandBase buildGetBtSysInfoCmd() {
        return buildGetBtSysInfoCmd(4095);
    }

    public static CommandBase buildGetCurrentVoiceMode() {
        return buildGetSysInfoCmd((byte) -1, 8192);
    }

    public static CommandBase buildGetDefaultBellList() {
        return buildGetSysInfoCmd((byte) 2, 32);
    }

    public static CommandBase buildGetDevInfoCmd() {
        return buildGetPublicSysInfoCmd(4);
    }

    public static CommandBase buildGetDeviceInfoCmd(int i3) {
        return new GetTargetInfoCmd(new GetTargetInfoParam(i3));
    }

    public static CommandBase buildGetDeviceInfoCmdForAll() {
        return buildGetDeviceInfoCmd(-1);
    }

    public static CommandBase buildGetEmitterModeCmd() {
        return buildGetSysInfoCmd((byte) -1, MessageInfo.LIMIT_TOTAL_LEN);
    }

    public static CommandBase buildGetEmitterStatusCmd() {
        return buildGetSysInfoCmd((byte) -1, 1024);
    }

    public static CommandBase buildGetEqPresetAndEqValueCmd() {
        return buildGetPublicSysInfoCmd(4112);
    }

    public static CommandBase buildGetEqPresetValueCmd() {
        return buildGetPublicSysInfoCmd(OtaConstants.DEFAULT_BLOCK_SIZE);
    }

    public static CommandBase buildGetEqValueCmd() {
        return buildGetPublicSysInfoCmd(16);
    }

    public static CommandBase buildGetFixedLenDataCmd() {
        return buildGetSysInfoCmd((byte) -1, 65536);
    }

    public static CommandBase buildGetFmChannelCmd() {
        return buildGetSysInfoCmd((byte) 4, 2);
    }

    public static CommandBase buildGetFmStatueCmd() {
        return buildGetSysInfoCmd((byte) 4, 1);
    }

    public static CommandBase buildGetFmSysInfoCmd(byte b3) {
        return buildGetSysInfoCmd((byte) 4, b3);
    }

    public static CommandBase buildGetFrequencyTxInfoCmd() {
        return buildGetSysInfoCmd((byte) -1, GattError.GATT_CONN_CANCEL);
    }

    public static CommandBase buildGetHearingAssistInfo() {
        return buildGetPublicSysInfoCmd(1048576);
    }

    public static CommandBase buildGetHighAndBassCmd() {
        return buildGetSysInfoCmd((byte) -1, 2048);
    }

    public static CommandBase buildGetLightControlInfoCmd() {
        return buildGetSysInfoCmd((byte) -1, 128);
    }

    public static CommandBase buildGetMusicFileInfoCmd() {
        return buildGetMusicSysInfoCmd(2);
    }

    public static CommandBase buildGetMusicPlayModeCmd() {
        return buildGetMusicSysInfoCmd(4);
    }

    public static CommandBase buildGetMusicStatusInfoCmd() {
        return buildGetMusicSysInfoCmd(1);
    }

    public static CommandBase buildGetMusicSysInfoCmd() {
        return buildGetMusicSysInfoCmd(4095);
    }

    public static CommandBase buildGetPCSlavePlayInfoCmd() {
        return buildGetSysInfoCmd((byte) 9, 1);
    }

    public static CommandBase buildGetPublicSysInfoCmd() {
        return buildGetPublicSysInfoCmd(65527);
    }

    public static CommandBase buildGetSPDIFInfoCmd() {
        return buildGetSysInfoCmd((byte) 8, 3);
    }

    public static CommandBase buildGetSceneDenoisingCmd() {
        return buildGetPublicSysInfoCmd(8388608);
    }

    public static CommandBase buildGetSmartNoPickCmd() {
        return buildGetPublicSysInfoCmd(4194304);
    }

    public static CommandBase buildGetSoundCardEqInfo() {
        return buildGetPublicSysInfoCmd(393216);
    }

    public static CommandBase buildGetSoundCardStatusInfo() {
        return buildGetPublicSysInfoCmd(524288);
    }

    public static CommandBase buildGetSysInfoCmd(byte b3, int i3) {
        return new GetSysInfoCmd(new GetSysInfoParam(b3, i3));
    }

    public static GetTargetInfoCmd buildGetTargetInfoCmd(int i3) {
        return buildGetTargetInfoCmd(i3, (byte) 0);
    }

    public static CommandBase buildGetVocalBoosterCmd() {
        return buildGetPublicSysInfoCmd(33554432);
    }

    public static CommandBase buildGetVolumeCmd() {
        return buildGetPublicSysInfoCmd(2);
    }

    public static CommandBase buildGetWindNoiseDetectionCmd() {
        return buildGetPublicSysInfoCmd(16777216);
    }

    public static CommandBase buildID3DataPushSwitch(byte b3) {
        return buildFunctionCmd((byte) 0, (byte) 4, new byte[]{b3});
    }

    public static CommandBase buildID3PlayNextCmd() {
        return buildFunctionCmd((byte) 0, (byte) 3, null);
    }

    public static CommandBase buildID3PlayOrPauseCmd() {
        return buildFunctionCmd((byte) 0, (byte) 1, null);
    }

    public static CommandBase buildID3PlayPrevCmd() {
        return buildFunctionCmd((byte) 0, (byte) 2, null);
    }

    public static CommandBase buildNextEqModeCmd() {
        return buildFunctionCmd((byte) 1, (byte) 5, null);
    }

    public static CommandBase buildNextPlaymodeCmd() {
        return buildFunctionCmd((byte) 1, (byte) 4, null);
    }

    public static CommandBase buildNotifyPrepareEnvCmd(byte b3) {
        return new NotifyPrepareEnvCmd(new NotifyPrepareEnvCmd.Param(b3));
    }

    public static CommandBase buildPhoneCallCmd(String str) {
        return new PhoneCallRequestCmd(new PhoneCallRequestParam(str).setType(1));
    }

    public static CommandBase buildPlayNextCmd() {
        return buildFunctionCmd((byte) 1, (byte) 3, null);
    }

    public static CommandBase buildPlayOrPauseCmd() {
        return buildFunctionCmd((byte) 1, (byte) 1, null);
    }

    public static CommandBase buildPlayPrevCmd() {
        return buildFunctionCmd((byte) 1, (byte) 2, null);
    }

    public static CommandBase buildPushStartTtsCmd() {
        return new CommandBase(17, "PushStartTtsCmd");
    }

    public static CommandBase buildQueryConnectedPhoneBtInfoCmd(DeviceBtInfo deviceBtInfo) {
        return new QueryPhoneBtInfoCmd().setParam(new QueryPhoneBtInfoCmd.Param().setDeviceBtInfo(deviceBtInfo));
    }

    public static CommandBase buildReadBellArgsCmd(byte b3) {
        return new AlarmExpandCmd(new AlarmExpandCmd.ReadRtcBellArgsParams(b3));
    }

    public static CommandBase buildRebootCmd() {
        return new RebootDeviceCmd(new RebootDeviceParam(0));
    }

    public static CommandBase buildRestoreCmd() {
        return buildRestoreCmd((byte) 0);
    }

    public static CommandBase buildRestoreModeCmd() {
        return buildRestoreCmd((byte) 1);
    }

    public static CommandBase buildRestorePauseCmd() {
        return buildRestoreCmd((byte) 4);
    }

    public static CommandBase buildRestorePlayCmd() {
        return buildRestoreCmd((byte) 5);
    }

    public static CommandBase buildRestorePlayNextCmd() {
        return buildRestoreCmd((byte) 3);
    }

    public static CommandBase buildRestorePlayPrevCmd() {
        return buildRestoreCmd((byte) 2);
    }

    public static CommandBase buildRetreatQuicklyCmd(short s4) {
        return buildFunctionCmd((byte) 1, (byte) 6, CHexConver.shortToBigBytes(s4));
    }

    public static CommandBase buildSearchDevCmd(int i3, int i6) {
        return buildSearchDevCmd(i3, i6, 0, 0);
    }

    public static CommandBase buildSearchDevStatusCmd() {
        return new SearchDevCmd(new SearchDevParam(2, 0, 0, 0, 0));
    }

    public static CommandBase buildSendPathDataCmd(PathData pathData) {
        return new StartFileBrowseCmd(new StartFileBrowseParam(pathData));
    }

    public static CommandBase buildSetADVInfoCmd(byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        return new SetADVInfoCmd(new SetADVInfoParam(bArr));
    }

    public static CommandBase buildSetAdaptiveDataCmd(AdaptiveData adaptiveData) {
        AttrBean attrBeanC = n.c((byte) 21);
        attrBeanC.setAttrData(adaptiveData.toRawData());
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetSysInfoCmd((byte) -1, arrayList);
    }

    public static CommandBase buildSetAlarmCmd(AttrBean attrBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBean);
        return buildSetSysInfoCmd((byte) 2, arrayList);
    }

    public static CommandBase buildSetBellArgsCmd(AlarmExpandCmd.BellArg bellArg) {
        return new AlarmExpandCmd(new AlarmExpandCmd.SetRtcBellArgsParams(bellArg));
    }

    public static CommandBase buildSetBrowseFileTypeCmd(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("文件类型参数不能为null");
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[bytes.length + 1];
        bArr[0] = (byte) bytes.length;
        System.arraycopy(bytes, 0, bArr, 1, bytes.length);
        AttrBean attrBean = new AttrBean();
        attrBean.setType((byte) 5);
        attrBean.setAttrData(bArr);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBean);
        return buildSetPublicSysInfoCmd(arrayList);
    }

    public static CommandBase buildSetBtSysInfoCmd(List<AttrBean> list) {
        return buildSetSysInfoCmd((byte) 0, list);
    }

    public static CommandBase buildSetCurrentVoiceMode(VoiceMode voiceMode) {
        if (voiceMode == null) {
            return null;
        }
        AttrBean attrBeanC = n.c((byte) 13);
        attrBeanC.setAttrData(voiceMode.getBytes());
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetSysInfoCmd((byte) -1, arrayList);
    }

    public static CommandBase buildSetDeviceNotifyADVInfoCmd(int i3) {
        return new SetDeviceNotifyAdvInfoCmd(new SetDeviceNotifyAdvInfoParam(i3));
    }

    public static CommandBase buildSetDeviceStorageCmd(int i3) {
        return new SetDevStorageCmd(i3);
    }

    public static CommandBase buildSetEmitterModeCmd(int i3) {
        ArrayList arrayList = new ArrayList();
        AttrBean attrBeanC = n.c((byte) 9);
        attrBeanC.setAttrData(new byte[]{(byte) i3});
        arrayList.add(attrBeanC);
        return buildSetSysInfoCmd((byte) -1, arrayList);
    }

    public static CommandBase buildSetEmitterStatusCmd(boolean z4, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        AttrBean attrBeanC = n.c((byte) 10);
        byte[] bArr2 = new byte[7];
        bArr2[0] = z4 ? (byte) 1 : (byte) 0;
        if (z4) {
            System.arraycopy(bArr, 0, bArr2, 1, 6);
        }
        attrBeanC.setAttrData(bArr2);
        arrayList.add(attrBeanC);
        System.out.println(CHexConver.byte2HexStr(bArr2, 7));
        return buildSetSysInfoCmd((byte) -1, arrayList);
    }

    @Deprecated
    public static CommandBase buildSetEqValueCmd(byte b3, byte[] bArr) {
        AttrBean attrBeanC = n.c((byte) 4);
        byte[] bArr2 = new byte[11];
        bArr2[0] = b3;
        if (bArr != null && bArr.length == 10) {
            System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        }
        attrBeanC.setAttrData(bArr2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetPublicSysInfoCmd(arrayList);
    }

    public static CommandBase buildSetFixedLenDataCmd(int i3, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        byte[] bArr2 = new byte[bArr.length + 4];
        byte[] bArrIntToBigBytes = CHexConver.intToBigBytes(i3);
        System.arraycopy(bArrIntToBigBytes, 0, bArr2, 0, bArrIntToBigBytes.length);
        System.arraycopy(bArr, 0, bArr2, bArrIntToBigBytes.length, bArr.length);
        AttrBean attrBean = new AttrBean();
        attrBean.setType((byte) 16);
        attrBean.setAttrData(bArr2);
        arrayList.add(attrBean);
        return buildSetSysInfoCmd((byte) -1, arrayList);
    }

    public static CommandBase buildSetFrequencyTxInfoCmd(byte[] bArr) {
        AttrBean attrBean = new AttrBean();
        attrBean.setType((byte) 8);
        attrBean.setAttrData(bArr);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBean);
        return buildSetSysInfoCmd((byte) -1, arrayList);
    }

    public static CommandBase buildSetHearingAssistFrequencies(HearingFrequenciesInfo hearingFrequenciesInfo) {
        if (hearingFrequenciesInfo == null) {
            return null;
        }
        AttrBean attrBeanC = n.c((byte) 20);
        attrBeanC.setAttrData(hearingFrequenciesInfo.getPacketData());
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetSysInfoCmd((byte) -1, arrayList);
    }

    public static CommandBase buildSetHearingAssistFrequency(HearingFrequencyInfo hearingFrequencyInfo) {
        if (hearingFrequencyInfo == null) {
            return null;
        }
        AttrBean attrBeanC = n.c((byte) 20);
        attrBeanC.setAttrData(hearingFrequencyInfo.getPacketData());
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetSysInfoCmd((byte) -1, arrayList);
    }

    public static CommandBase buildSetHighAndBassCmd(int i3, int i6) {
        ArrayList arrayList = new ArrayList();
        AttrBean attrBeanC = n.c((byte) 11);
        byte[] bArr = new byte[8];
        byte[] bArrIntToBigBytes = CHexConver.intToBigBytes(i3);
        System.arraycopy(CHexConver.intToBigBytes(i6), 0, bArr, 0, 4);
        System.arraycopy(bArrIntToBigBytes, 0, bArr, 4, 4);
        attrBeanC.setAttrData(bArr);
        arrayList.add(attrBeanC);
        return buildSetSysInfoCmd((byte) -1, arrayList);
    }

    public static CommandBase buildSetLightControlInfoCmd(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        AttrBean attrBean = new AttrBean();
        attrBean.setType((byte) 7);
        attrBean.setAttrData(bArr);
        arrayList.add(attrBean);
        return buildSetSysInfoCmd((byte) -1, arrayList);
    }

    public static CommandBase buildSetMusicPlayModeCmd(byte b3) {
        byte[] bArr = {b3};
        AttrBean attrBean = new AttrBean();
        attrBean.setType((byte) 2);
        attrBean.setAttrData(bArr);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBean);
        return buildSetMusicSysInfoCmd(arrayList);
    }

    public static CommandBase buildSetMusicSysInfoCmd(List<AttrBean> list) {
        return buildSetSysInfoCmd((byte) 1, list);
    }

    public static CommandBase buildSetPCSlavePlayInfoCmd(int i3) {
        byte[] bArr = {(byte) i3};
        AttrBean attrBean = new AttrBean();
        attrBean.setType((byte) 0);
        attrBean.setAttrData(bArr);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBean);
        return buildSetSysInfoCmd((byte) 9, arrayList);
    }

    public static CommandBase buildSetPCSlavePlayPreOrNextCmd(int i3) {
        byte[] bArr = {(byte) i3};
        AttrBean attrBean = new AttrBean();
        attrBean.setType((byte) 1);
        attrBean.setAttrData(bArr);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBean);
        return buildSetSysInfoCmd((byte) 9, arrayList);
    }

    public static CommandBase buildSetPublicSysInfoCmd(List<AttrBean> list) {
        return buildSetSysInfoCmd((byte) -1, list);
    }

    public static CommandBase buildSetSPDIFAudioSourceCmd(int i3) {
        byte[] bArr = {(byte) i3};
        AttrBean attrBean = new AttrBean();
        attrBean.setType((byte) 1);
        attrBean.setAttrData(bArr);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBean);
        return buildSetSysInfoCmd((byte) 8, arrayList);
    }

    public static CommandBase buildSetSPDIFPlayInfoCmd(int i3) {
        byte[] bArr = {(byte) i3};
        AttrBean attrBean = new AttrBean();
        attrBean.setType((byte) 0);
        attrBean.setAttrData(bArr);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBean);
        return buildSetSysInfoCmd((byte) 8, arrayList);
    }

    public static CommandBase buildSetSceneDenoisingCmd(SceneDenoising sceneDenoising) {
        AttrBean attrBeanC = n.c((byte) 23);
        attrBeanC.setAttrData(sceneDenoising.toRawData());
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetPublicSysInfoCmd(arrayList);
    }

    public static CommandBase buildSetSmartNoPickCmd(SmartNoPick smartNoPick) {
        AttrBean attrBeanC = n.c((byte) 22);
        attrBeanC.setAttrData(smartNoPick.toRawData());
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetPublicSysInfoCmd(arrayList);
    }

    public static CommandBase buildSetSoundCardEqValue(byte[] bArr) {
        AttrBean attrBeanC = n.c((byte) 18);
        byte[] bArr2 = new byte[bArr.length + 1];
        bArr2[0] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        attrBeanC.setAttrData(bArr2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetPublicSysInfoCmd(arrayList);
    }

    public static CommandBase buildSetSoundCardInfo(byte b3, int i3) {
        AttrBean attrBeanC = n.c((byte) 19);
        attrBeanC.setAttrData(new byte[]{b3, (byte) ((i3 >> 8) & 255), (byte) (i3 & 255)});
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetPublicSysInfoCmd(arrayList);
    }

    public static CommandBase buildSetSysInfoCmd(byte b3, List<AttrBean> list) {
        return new SetSysInfoCmd(new SetSysInfoParam(b3, list));
    }

    public static CommandBase buildSetVocalBoosterCmd(VocalBooster vocalBooster) {
        AttrBean attrBeanC = n.c((byte) 25);
        attrBeanC.setAttrData(vocalBooster.toRawData());
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetPublicSysInfoCmd(arrayList);
    }

    public static CommandBase buildSetVolumeCmd(int i3) {
        AttrBean attrBeanC = n.c((byte) 1);
        attrBeanC.setAttrData(new byte[]{(byte) i3});
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetPublicSysInfoCmd(arrayList);
    }

    public static CommandBase buildSetWindNoiseDetectionCmd(WindNoiseDetection windNoiseDetection) {
        AttrBean attrBeanC = n.c((byte) 24);
        attrBeanC.setAttrData(windNoiseDetection.toRawData());
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetPublicSysInfoCmd(arrayList);
    }

    public static CommandBase buildShutdownCmd() {
        return new RebootDeviceCmd(new RebootDeviceParam(1));
    }

    public static CommandBase buildStartFileTransferCmd(String str, int i3, boolean z4) {
        StartFileTransferParam startFileTransferParam = new StartFileTransferParam(str, i3);
        startFileTransferParam.enableDataNeedResponse(z4);
        return new StartFileTransferCmd(startFileTransferParam);
    }

    public static CommandBase buildStartPeripheralsScanCmd(short s4) {
        return new StartClassBluetoothScanCmd(new StartPeripheralsScanParam(s4));
    }

    public static CommandBase buildStopAlarmCmd() {
        AttrBean attrBeanC = n.c((byte) 1);
        attrBeanC.setAttrData(new byte[]{2});
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetSysInfoCmd((byte) 2, arrayList);
    }

    public static CommandBase buildStopAuditionAlarmBellCmd() {
        AttrBean attrBean = new AttrBean();
        attrBean.setType((byte) 6);
        attrBean.setAttrData(new byte[1]);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBean);
        return buildSetSysInfoCmd((byte) 2, arrayList);
    }

    public static CommandBase buildStopDeviceNotifyADVInfoCmd() {
        return buildSetDeviceNotifyADVInfoCmd(0);
    }

    public static CommandBase buildStopFileTransferCmd(int i3) {
        return new StopFileTransferCmd(new StopFileTransferParam(i3));
    }

    public static CommandBase buildStopPeripheralsScanCmd(int i3) {
        return new StopPeripheralsScanCmd(new StopPeripheralsScanParam(i3));
    }

    @Deprecated
    public static CommandBase buildSwitchAuxModeCmd() {
        return buildFunctionCmd((byte) -1, (byte) 3, null);
    }

    public static CommandBase buildSwitchBtModeCmd() {
        return buildFunctionCmd((byte) -1, (byte) 0, null);
    }

    public static CommandBase buildSwitchFMModeCmd() {
        return buildFunctionCmd((byte) -1, (byte) 4, null);
    }

    public static CommandBase buildSwitchLineInModeCmd() {
        return buildFunctionCmd((byte) -1, (byte) 3, null);
    }

    public static CommandBase buildSwitchModeCmd(byte b3) {
        return buildFunctionCmd((byte) -1, b3, null);
    }

    public static CommandBase buildSwitchMusicModeCmd() {
        return buildFunctionCmd((byte) -1, (byte) 1, null);
    }

    public static CommandBase buildSwitchRtcModeCmd() {
        return buildFunctionCmd((byte) -1, (byte) 2, null);
    }

    public static CommandBase buildSyncTimeCmd(Calendar calendar) {
        AttrBean attrBeanC = n.c((byte) 0);
        int i3 = calendar.get(1);
        attrBeanC.setAttrData(new byte[]{(byte) ((i3 >> 8) & 255), (byte) (i3 & 255), (byte) (calendar.get(2) + 1), (byte) calendar.get(5), (byte) calendar.get(11), (byte) calendar.get(12), (byte) calendar.get(13)});
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetSysInfoCmd((byte) 2, arrayList);
    }

    public static CommandBase buildUpdateClassBluetoothResultCmd(Peripherals peripherals) {
        return new UpdatePeripheralsResultCmd(new UpdateClassBluetoothResultParam(peripherals));
    }

    public static DataCmd buildDataCmd(int i3, byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        DataParam dataParam = new DataParam(bArr);
        dataParam.setXmOpCode(i3);
        return new DataCmd(dataParam);
    }

    public static DataCmd buildDataCmdWithResponse(int i3, byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        DataParam dataParam = new DataParam(bArr);
        dataParam.setXmOpCode(i3);
        return new DataCmd(dataParam, 2);
    }

    public static CommandBase buildGetBtSysInfoCmd(int i3) {
        return buildGetSysInfoCmd((byte) 0, i3);
    }

    public static CommandBase buildGetDeviceInfoCmd(int i3, byte b3) {
        return new GetTargetInfoCmd(new GetTargetInfoParam(i3).setPlatform(b3));
    }

    public static CommandBase buildGetMusicSysInfoCmd(int i3) {
        return buildGetSysInfoCmd((byte) 1, i3);
    }

    public static CommandBase buildGetPublicSysInfoCmd(int i3) {
        return buildGetSysInfoCmd((byte) -1, i3);
    }

    public static GetTargetInfoCmd buildGetTargetInfoCmd(int i3, byte b3) {
        return new GetTargetInfoCmd(new GetTargetInfoParam(i3).setPlatform(b3));
    }

    public static CommandBase buildRestoreCmd(byte b3) {
        return buildFunctionCmd((byte) 0, (byte) 1, new byte[]{b3});
    }

    public static CommandBase buildSearchDevCmd(int i3, int i6, int i7, int i8) {
        return new SearchDevCmd(new SearchDevParam(1, i3, i6, i7, i8));
    }

    public static CommandBase buildSetFrequencyTxInfoCmd(float f) {
        return buildSetFrequencyTxInfoCmd(CHexConver.int2byte2((int) Math.floor(f * 10.0f)));
    }

    public static CommandBase buildSetEqValueCmd(boolean z4, byte b3, byte[] bArr) {
        if (!z4) {
            return buildSetEqValueCmd(b3, bArr);
        }
        AttrBean attrBeanC = n.c((byte) 4);
        byte[] bArr2 = new byte[bArr.length + 2];
        bArr2[0] = (byte) (b3 | 128);
        bArr2[1] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
        attrBeanC.setAttrData(bArr2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attrBeanC);
        return buildSetPublicSysInfoCmd(arrayList);
    }

    public static CommandBase buildSyncTimeCmd() {
        return buildSyncTimeCmd(Calendar.getInstance());
    }
}
