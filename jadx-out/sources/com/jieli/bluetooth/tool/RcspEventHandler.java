package com.jieli.bluetooth.tool;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.graphics.Color;
import com.jieli.bluetooth.bean.base.AttrBean;
import com.jieli.bluetooth.bean.base.VoiceMode;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.device.ExpandFunction;
import com.jieli.bluetooth.bean.device.alarm.AlarmBean;
import com.jieli.bluetooth.bean.device.alarm.AlarmListInfo;
import com.jieli.bluetooth.bean.device.alarm.DefaultAlarmBell;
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
import com.jieli.bluetooth.bean.device.voice.AdaptiveData;
import com.jieli.bluetooth.bean.device.voice.SceneDenoising;
import com.jieli.bluetooth.bean.device.voice.SmartNoPick;
import com.jieli.bluetooth.bean.device.voice.VocalBooster;
import com.jieli.bluetooth.bean.device.voice.VolumeInfo;
import com.jieli.bluetooth.bean.device.voice.WindNoiseDetection;
import com.jieli.bluetooth.tool.callback.RcspEventListenerManager;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.JL_Log;
import com.yscoco.lib.util.LicenseUtil;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RcspEventHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f5890b = "rcsp_handler";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5891c = 64;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcspEventListenerManager f5892a;

    public RcspEventHandler(RcspEventListenerManager rcspEventListenerManager) {
        this.f5892a = rcspEventListenerManager;
    }

    public final DeviceInfo a(BluetoothDevice bluetoothDevice) {
        return DeviceStatusManager.getInstance().getDeviceInfo(bluetoothDevice);
    }

    public final void b(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfoA;
        String str;
        String str2;
        String str3;
        if (list == null || (deviceInfoA = a(bluetoothDevice)) == null) {
            return;
        }
        ID3MusicInfo iD3MusicInfo = deviceInfoA.getiD3MusicInfo();
        if (iD3MusicInfo == null) {
            iD3MusicInfo = new ID3MusicInfo();
        }
        boolean z4 = false;
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0) {
                String str4 = null;
                switch (attrBean.getType()) {
                    case 0:
                        try {
                            str2 = new String(attrData, 0, attrData.length, StandardCharsets.UTF_8);
                        } catch (Exception e7) {
                            e7.printStackTrace();
                            str2 = null;
                        }
                        if (str2 != null && attrData.length == 64) {
                            str2 = str2.substring(0, str2.length() - 1) + "...";
                        }
                        if (CHexConver.byte2HexStr(attrData, attrData.length).equals("00")) {
                            iD3MusicInfo.setTitle(null);
                        } else {
                            iD3MusicInfo.setTitle(str2);
                        }
                        break;
                    case 1:
                        try {
                            str = new String(attrData, 0, attrData.length, StandardCharsets.UTF_8);
                        } catch (Exception e8) {
                            e8.printStackTrace();
                            str = null;
                        }
                        if (str != null && attrData.length == 64) {
                            str = str.substring(0, str.length() - 1) + "...";
                        }
                        if (CHexConver.byte2HexStr(attrData, attrData.length).equals("00")) {
                            iD3MusicInfo.setArtist(null);
                        } else {
                            iD3MusicInfo.setArtist(str);
                        }
                        break;
                    case 2:
                        try {
                            str3 = new String(attrData, 0, attrData.length, StandardCharsets.UTF_8);
                        } catch (Exception e9) {
                            e9.printStackTrace();
                            str3 = null;
                        }
                        if (str3 != null && attrData.length == 64) {
                            str3 = str3.substring(0, str3.length() - 1) + "...";
                        }
                        if (CHexConver.byte2HexStr(attrData, attrData.length).equals("00")) {
                            iD3MusicInfo.setAlbum(null);
                        } else {
                            iD3MusicInfo.setAlbum(str3);
                        }
                        break;
                    case 3:
                        iD3MusicInfo.setNumber(CHexConver.byteToInt(attrData[0]));
                        break;
                    case 4:
                        iD3MusicInfo.setTotal(attrData.length >= 2 ? CHexConver.bytesToInt(attrData, 0, 2) : 0);
                        break;
                    case 5:
                        try {
                            str4 = new String(attrData, 0, attrData.length, StandardCharsets.UTF_8);
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                        iD3MusicInfo.setGenre(str4);
                        break;
                    case 6:
                        iD3MusicInfo.setTotalTime(attrData.length >= 2 ? CHexConver.bytesToInt(attrData, 0, 2) : 0);
                        break;
                    case 7:
                        iD3MusicInfo.setPlayStatus((attrData[0] & 1) == 1);
                        break;
                    case 8:
                        iD3MusicInfo.setCurrentTime(attrData.length >= 4 ? CHexConver.bytesToInt(attrData, 0, 4) / LicenseUtil.VALIDATE_LINE : 0);
                        break;
                    default:
                        continue;
                }
                z4 = true;
            }
        }
        if (z4) {
            deviceInfoA.setiD3MusicInfo(iD3MusicInfo);
            this.f5892a.onID3MusicInfo(bluetoothDevice, iD3MusicInfo);
        }
    }

    public final void c(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfoA;
        if (list == null || (deviceInfoA = a(bluetoothDevice)) == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0) {
                byte type = attrBean.getType();
                int i3 = 1;
                if (type == 0) {
                    FmStatusInfo fmStatusInfo = new FmStatusInfo(CHexConver.byteToInt(attrData[0]) == 1, attrData.length > 1 ? CHexConver.byteToInt(attrData[1]) : 0, attrData.length > 3 ? CHexConver.bytesToInt(attrData[2], attrData[3]) / 10.0f : 0.0f, attrData.length > 4 ? CHexConver.byteToInt(attrData[4]) : 0);
                    deviceInfoA.setFmStatusInfo(fmStatusInfo);
                    this.f5892a.onFmStatusChange(bluetoothDevice, fmStatusInfo);
                } else if (type == 1) {
                    ArrayList arrayList = new ArrayList();
                    int length = attrData.length;
                    while (length - i3 >= 3) {
                        int iByteToInt = CHexConver.byteToInt(attrData[i3]);
                        float fBytesToInt = CHexConver.bytesToInt(attrData[i3 + 1], attrData[i3 + 2]) / 10.0f;
                        i3 += 3;
                        arrayList.add(new ChannelInfo(iByteToInt, fBytesToInt));
                    }
                    deviceInfoA.setChannelInfos(arrayList);
                    this.f5892a.onFmChannelsChange(bluetoothDevice, arrayList);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    public final void d(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfoA;
        String str;
        int iBytesToInt;
        int iBytesToInt2;
        if (list == null || (deviceInfoA = a(bluetoothDevice)) == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0) {
                byte type = attrBean.getType();
                int iByteToInt = 0;
                if (type == 0) {
                    boolean z4 = (attrData[0] & 1) == 1;
                    if (attrData.length > 4) {
                        byte[] bArr = new byte[4];
                        System.arraycopy(attrData, 1, bArr, 0, 4);
                        iBytesToInt2 = CHexConver.bytesToInt(bArr) * LicenseUtil.VALIDATE_LINE;
                        if (attrData.length > 8) {
                            System.arraycopy(attrData, 5, bArr, 0, 4);
                            iBytesToInt = CHexConver.bytesToInt(bArr) * LicenseUtil.VALIDATE_LINE;
                            if (attrData.length > 9) {
                                iByteToInt = CHexConver.byteToInt(attrData[9]);
                            }
                        } else {
                            iBytesToInt = 0;
                        }
                    } else {
                        iBytesToInt = 0;
                        iBytesToInt2 = 0;
                    }
                    MusicStatusInfo musicStatusInfo = new MusicStatusInfo(z4, iBytesToInt2, iBytesToInt, iByteToInt);
                    deviceInfoA.setCurrentDevIndex(CHexConver.intToByte(iByteToInt));
                    deviceInfoA.setMusicStatusInfo(musicStatusInfo);
                    this.f5892a.onMusicStatusChange(bluetoothDevice, musicStatusInfo);
                } else if (type != 1) {
                    if (type == 2) {
                        int iByteToInt2 = CHexConver.byteToInt(attrData[0]);
                        JL_Log.d(f5890b, "parseMusicData", "music play mode : " + iByteToInt2);
                        PlayModeInfo playModeInfo = new PlayModeInfo(iByteToInt2);
                        deviceInfoA.setPlayModeInfo(playModeInfo);
                        this.f5892a.onPlayModeChange(bluetoothDevice, playModeInfo);
                    }
                } else if (attrData.length > 3) {
                    byte[] bArr2 = new byte[4];
                    System.arraycopy(attrData, 0, bArr2, 0, 4);
                    int iBytesToInt3 = CHexConver.bytesToInt(bArr2);
                    if (attrData.length <= 4) {
                        str = null;
                    } else {
                        boolean z6 = (attrData[4] & 255) == 1;
                        if (attrData.length > 5) {
                            try {
                                str = new String(attrData, 5, attrData.length - 5, z6 ? "gbk" : "utf-16le");
                            } catch (UnsupportedEncodingException e7) {
                                e7.printStackTrace();
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                    }
                    MusicNameInfo musicNameInfo = new MusicNameInfo(iBytesToInt3, str);
                    deviceInfoA.setCluster(iBytesToInt3);
                    deviceInfoA.setMusicNameInfo(musicNameInfo);
                    this.f5892a.onMusicNameChange(bluetoothDevice, musicNameInfo);
                }
            }
        }
    }

    public final void e(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfoA;
        if (list == null || (deviceInfoA = a(bluetoothDevice)) == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0 && attrBean.getType() == 0) {
                PCSlavePlayStatusInfo pCSlavePlayStatusInfo = new PCSlavePlayStatusInfo();
                pCSlavePlayStatusInfo.setPlayStatus(CHexConver.byteToInt(attrData[0]));
                JL_Log.d(f5890b, "parsePCSlaveData", "pcSlavePlayStatusInfo : " + pCSlavePlayStatusInfo.toString());
                deviceInfoA.setPcSlavePlayStatusInfo(pCSlavePlayStatusInfo);
                this.f5892a.onPCSlavePlayStatusChange(bluetoothDevice, pCSlavePlayStatusInfo);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void f(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        int i3;
        DeviceInfo deviceInfoA = a(bluetoothDevice);
        if (deviceInfoA == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != 0 && attrData.length != 0) {
                String str = null;
                int i6 = 1;
                int i7 = 1;
                int iBytesToInt = 0;
                switch (attrBean.getType()) {
                    case 0:
                        this.f5892a.onBatteryChange(bluetoothDevice, new BatteryInfo(CHexConver.byteToInt(attrData[0])));
                        break;
                    case 1:
                        int maxVol = deviceInfoA.getMaxVol();
                        boolean zIsSupportVolumeSync = deviceInfoA.isSupportVolumeSync();
                        int iByteToInt = CHexConver.byteToInt(attrData[0]);
                        deviceInfoA.setVolume(iByteToInt);
                        this.f5892a.onVolumeChange(bluetoothDevice, new VolumeInfo(maxVol, iByteToInt, zIsSupportVolumeSync));
                        break;
                    case 2:
                        DevStorageInfo devStorageInfo = new DevStorageInfo();
                        devStorageInfo.parseData(attrData);
                        JL_Log.d(f5890b, "parsePublicData", devStorageInfo.toString());
                        deviceInfoA.setDevStorageInfo(devStorageInfo);
                        this.f5892a.onDevStorageInfoChange(bluetoothDevice, devStorageInfo);
                        break;
                    case 4:
                        byte b3 = attrData[0];
                        boolean z4 = (b3 & 128) == 128;
                        int iByteToInt2 = CHexConver.byteToInt(b3) & 127;
                        EqInfo eqInfo = new EqInfo();
                        eqInfo.setMode(iByteToInt2);
                        eqInfo.setDynamic(z4);
                        if (z4) {
                            int i8 = attrData[1];
                            byte[] bArr = new byte[i8];
                            System.arraycopy(attrData, 2, bArr, 0, i8);
                            eqInfo.setValue(bArr);
                            EqPresetInfo eqPresetInfoA = a(list);
                            if (eqPresetInfoA == null) {
                                eqPresetInfoA = deviceInfoA.getEqPresetInfo();
                            }
                            if (eqPresetInfoA != null) {
                                eqInfo.setFreqs(eqPresetInfoA.getFreqs());
                            }
                            JL_Log.d(f5890b, "parsePublicData", "" + eqPresetInfoA);
                        } else {
                            byte[] bArr2 = new byte[0];
                            if (attrData.length > 10) {
                                bArr2 = new byte[10];
                                System.arraycopy(attrData, 1, bArr2, 0, 10);
                            }
                            eqInfo.setValue(bArr2);
                        }
                        deviceInfoA.setEqInfo(eqInfo);
                        this.f5892a.onEqChange(bluetoothDevice, eqInfo);
                        break;
                    case 5:
                        try {
                            str = new String(attrData);
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                        deviceInfoA.setPlayFileFormat(str);
                        this.f5892a.onFileFormatChange(bluetoothDevice, str);
                        break;
                    case 6:
                        int iByteToInt3 = CHexConver.byteToInt(attrData[0]);
                        deviceInfoA.setCurFunction(attrData[0]);
                        JL_Log.d(f5890b, "parsePublicData", "currentMode : " + iByteToInt3);
                        this.f5892a.onDeviceModeChange(bluetoothDevice, iByteToInt3);
                        break;
                    case 7:
                        int iByteToInt4 = CHexConver.byteToInt(attrData[0]);
                        int iByteToInt5 = CHexConver.byteToInt(attrData[1]);
                        int iByteToInt6 = CHexConver.byteToInt(attrData[2]);
                        int iByteToInt7 = CHexConver.byteToInt(attrData[3]);
                        int iByteToInt8 = CHexConver.byteToInt(attrData[4]);
                        int iByteToInt9 = CHexConver.byteToInt(attrData[5]);
                        int iByteToInt10 = CHexConver.byteToInt(attrData[6]);
                        LightControlInfo luminance = new LightControlInfo().setSwitchState(iByteToInt4 & 3).setLightMode((iByteToInt4 & 12) >>> 2).setColor(Color.rgb(iByteToInt5, iByteToInt6, iByteToInt7)).setTwinkleMode(iByteToInt8).setTwinkleFreq(iByteToInt9).setSceneMode(iByteToInt10).setHue(CHexConver.bytesToInt(attrData[7], attrData[8])).setSaturation(CHexConver.byteToInt(attrData[9])).setLuminance(CHexConver.byteToInt(attrData[10]));
                        deviceInfoA.setLightControlInfo(luminance);
                        this.f5892a.onLightControlInfo(bluetoothDevice, luminance);
                        break;
                    case 8:
                        if (attrData.length >= 2) {
                            i3 = 4;
                            if (attrData.length < 4) {
                                byte[] bArr3 = new byte[2];
                                System.arraycopy(attrData, 0, bArr3, 0, 2);
                                iBytesToInt = CHexConver.bytesToInt(bArr3[0], bArr3[1]);
                            }
                            float f = iBytesToInt / 10.0f;
                            deviceInfoA.setFrequency(f);
                            this.f5892a.onFrequencyTx(bluetoothDevice, f);
                        } else {
                            i3 = 4;
                        }
                        if (attrData.length >= i3) {
                            byte[] bArr4 = new byte[i3];
                            System.arraycopy(attrData, 0, bArr4, 0, i3);
                            iBytesToInt = CHexConver.bytesToInt(bArr4);
                        }
                        float f3 = iBytesToInt / 10.0f;
                        deviceInfoA.setFrequency(f3);
                        this.f5892a.onFrequencyTx(bluetoothDevice, f3);
                        break;
                    case 9:
                        this.f5892a.onPeripheralsModeChange(bluetoothDevice, CHexConver.byteToInt(attrData[0]));
                        break;
                    case 10:
                        byte[] bArr5 = new byte[0];
                        boolean z6 = attrData[0] == 1;
                        if (z6 && attrData.length > 6) {
                            bArr5 = new byte[6];
                            System.arraycopy(attrData, 1, bArr5, 0, 6);
                        }
                        this.f5892a.onPeripheralsConnectStatusChange(bluetoothDevice, z6, ParseHelper.hexDataCovetToAddress(bArr5));
                        break;
                    case 11:
                        if (attrData.length >= 8) {
                            this.f5892a.onHighAndBassChange(bluetoothDevice, CHexConver.bytesToInt(attrData, 4, 4), CHexConver.bytesToInt(attrData, 0, 4));
                        }
                        break;
                    case 12:
                        EqPresetInfo eqPresetInfoA2 = a(attrBean);
                        deviceInfoA.setEqPresetInfo(eqPresetInfoA2);
                        this.f5892a.onEqPresetChange(bluetoothDevice, eqPresetInfoA2);
                        break;
                    case 13:
                        if (attrData.length >= 9) {
                            byte[] bArr6 = new byte[9];
                            System.arraycopy(attrData, 0, bArr6, 0, 9);
                            VoiceMode voiceMode = VoiceMode.parse(bArr6);
                            deviceInfoA.setCurrentVoiceMode(voiceMode);
                            this.f5892a.onCurrentVoiceMode(bluetoothDevice, voiceMode);
                        }
                        break;
                    case 14:
                        int i9 = attrData[0];
                        if (i9 > 0 && attrData.length >= (i9 * 9) + 1) {
                            int i10 = 9;
                            byte[] bArr7 = new byte[9];
                            ArrayList arrayList = new ArrayList();
                            int i11 = 0;
                            while (i11 < i9) {
                                System.arraycopy(attrData, i6, bArr7, 0, i10);
                                i6 += i10;
                                arrayList.add(VoiceMode.parse(bArr7));
                                i11++;
                                i10 = 9;
                            }
                            deviceInfoA.setVoiceModeList(arrayList);
                            this.f5892a.onVoiceModeList(bluetoothDevice, arrayList);
                        }
                        break;
                    case 15:
                        JL_Log.d(f5890b, "parsePublicData", "phone status change ：" + CHexConver.byte2HexStr(attrData, attrData.length));
                        int iByteToInt11 = CHexConver.byteToInt(attrData[0]);
                        deviceInfoA.setPhoneStatus(iByteToInt11);
                        this.f5892a.onPhoneCallStatusChange(bluetoothDevice, iByteToInt11);
                        break;
                    case 16:
                        int length = attrData.length;
                        byte[] bArr8 = new byte[length];
                        System.arraycopy(attrData, 0, bArr8, 0, length);
                        a(bluetoothDevice, bArr8);
                        break;
                    case 17:
                        EqInfo eqInfo2 = new EqInfo();
                        eqInfo2.setDynamic(true);
                        eqInfo2.setMode(0);
                        int i12 = attrData[0];
                        int[] iArr = new int[i12];
                        while (iBytesToInt < i12) {
                            iArr[iBytesToInt] = CHexConver.bytesToInt(attrData, i7, 2);
                            iBytesToInt++;
                            i7 += 2;
                        }
                        eqInfo2.setFreqs(iArr);
                        deviceInfoA.setSoundCardEqInfo(eqInfo2);
                        break;
                    case 18:
                        EqInfo soundCardEqInfo = deviceInfoA.getSoundCardEqInfo();
                        if (soundCardEqInfo != null) {
                            int i13 = attrData[0];
                            byte[] bArr9 = new byte[i13];
                            System.arraycopy(attrData, 1, bArr9, 0, i13);
                            soundCardEqInfo.setValue(bArr9);
                            deviceInfoA.setSoundCardEqInfo(soundCardEqInfo);
                            this.f5892a.onSoundCardEqChange(bluetoothDevice, soundCardEqInfo);
                        }
                        break;
                    case 19:
                        JL_Log.d(f5890b, "parsePublicData", "sound card state ：" + CHexConver.byte2HexStr(attrData));
                        if (attrData.length >= 8) {
                            long jBytesToLong = CHexConver.bytesToLong(attrData, 0, 8);
                            JL_Log.d(f5890b, "parsePublicData", "mask  ->  " + CHexConver.byte2HexStr(attrData));
                            byte[] bArr10 = new byte[0];
                            if (attrData.length > 8) {
                                int length2 = attrData.length - 8;
                                byte[] bArr11 = new byte[length2];
                                System.arraycopy(attrData, 8, bArr11, 0, length2);
                                JL_Log.d(f5890b, "parsePublicData", "values  ->  " + CHexConver.byte2HexStr(bArr11));
                                bArr10 = bArr11;
                            }
                            this.f5892a.onSoundCardStatusChange(bluetoothDevice, jBytesToLong, bArr10);
                        }
                        break;
                    case 20:
                        if (attrData.length <= 3) {
                            continue;
                        } else {
                            int i14 = attrData[0];
                            int iBytesToInt2 = CHexConver.bytesToInt(attrData[1], attrData[2]);
                            JL_Log.d(f5890b, "parsePublicData", "SYS_INFO_ATTR_HEARING_ASSIST " + CHexConver.byte2HexStr(attrData) + " cmd : " + i14 + " payloadLen : " + iBytesToInt2);
                            if (i14 == 80 && iBytesToInt2 == attrData.length - 3) {
                                HearingAssistInfo hearingAssistInfo = new HearingAssistInfo();
                                hearingAssistInfo.setVersion(attrData[3]);
                                int i15 = attrData[4];
                                hearingAssistInfo.setChannels(i15);
                                int i16 = i15 * 2;
                                int length3 = attrData.length - 5;
                                if (i16 > length3) {
                                    JL_Log.e(f5890b, "parsePublicData", "Not enough data:" + i16 + ", " + length3);
                                    return;
                                }
                                byte[] bArr12 = new byte[length3];
                                System.arraycopy(attrData, 5, bArr12, 0, length3);
                                int[] iArr2 = new int[i15];
                                int i17 = 0;
                                while (iBytesToInt < i16) {
                                    iArr2[i17] = CHexConver.bytesToInt(bArr12[iBytesToInt], bArr12[iBytesToInt + 1]);
                                    iBytesToInt += 2;
                                    i17++;
                                }
                                hearingAssistInfo.setFrequencies(iArr2);
                                this.f5892a.onHearingAssistInfo(bluetoothDevice, hearingAssistInfo);
                            } else if (i14 == 83 && attrData.length - 3 >= iBytesToInt2) {
                                char c2 = attrData[3];
                                HearingChannelsStatus hearingChannelsStatus = new HearingChannelsStatus();
                                hearingChannelsStatus.setLeftChannelStatus(Boolean.valueOf((c2 & 1) == 1));
                                hearingChannelsStatus.setRightChannelStatus(Boolean.valueOf((c2 & 2) == 2));
                                this.f5892a.onHearingChannelsStatus(bluetoothDevice, hearingChannelsStatus);
                            }
                        }
                        break;
                    case 21:
                        if (attrData.length >= 3) {
                            AdaptiveData adaptiveData = deviceInfoA.getAdaptiveData();
                            if (adaptiveData == null) {
                                adaptiveData = new AdaptiveData();
                            }
                            adaptiveData.parseRawData(attrData);
                            deviceInfoA.setAdaptiveData(adaptiveData);
                            JL_Log.d(f5890b, "parsePublicData", "" + adaptiveData);
                            this.f5892a.onVoiceFunctionChange(bluetoothDevice, adaptiveData);
                        }
                        break;
                    case 22:
                        SmartNoPick smartNoPick = deviceInfoA.getSmartNoPick();
                        if (smartNoPick == null) {
                            smartNoPick = new SmartNoPick();
                        }
                        smartNoPick.parseRawData(attrData);
                        deviceInfoA.setSmartNoPick(smartNoPick);
                        this.f5892a.onVoiceFunctionChange(bluetoothDevice, smartNoPick);
                        break;
                    case 23:
                        SceneDenoising sceneDenoising = deviceInfoA.getSceneDenoising();
                        if (sceneDenoising == null) {
                            sceneDenoising = new SceneDenoising();
                        }
                        sceneDenoising.parseRawData(attrData);
                        JL_Log.d(f5890b, "parsePublicData", "" + sceneDenoising);
                        deviceInfoA.setSceneDenoising(sceneDenoising);
                        this.f5892a.onVoiceFunctionChange(bluetoothDevice, sceneDenoising);
                        break;
                    case 24:
                        WindNoiseDetection windNoiseDetection = deviceInfoA.getWindNoiseDetection();
                        if (windNoiseDetection == null) {
                            windNoiseDetection = new WindNoiseDetection();
                        }
                        windNoiseDetection.parseRawData(attrData);
                        JL_Log.d(f5890b, "parsePublicData", "" + windNoiseDetection);
                        deviceInfoA.setWindNoiseDetection(windNoiseDetection);
                        this.f5892a.onVoiceFunctionChange(bluetoothDevice, windNoiseDetection);
                        break;
                    case 25:
                        VocalBooster vocalBooster = deviceInfoA.getVocalBooster();
                        if (vocalBooster == null) {
                            vocalBooster = new VocalBooster();
                        }
                        vocalBooster.parseRawData(attrData);
                        deviceInfoA.setVocalBooster(vocalBooster);
                        this.f5892a.onVoiceFunctionChange(bluetoothDevice, vocalBooster);
                        break;
                    case 27:
                        DoubleConnectionState doubleConnectionState = deviceInfoA.getDoubleConnectionState();
                        if (doubleConnectionState == null) {
                            doubleConnectionState = new DoubleConnectionState();
                        }
                        doubleConnectionState.parseStateData(attrData);
                        deviceInfoA.setDoubleConnectionState(doubleConnectionState);
                        if (!doubleConnectionState.isOn()) {
                            deviceInfoA.setConnectedBtInfo(null);
                        }
                        JL_Log.d(f5890b, "parsePublicData", "SYS_INFO_ATTR_DOUBLE_CONNECT >>>");
                        this.f5892a.onDoubleConnectionChange(bluetoothDevice, doubleConnectionState);
                        break;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfoA;
        Iterator<AttrBean> it;
        String str;
        int i3;
        String str2;
        int iBytesToInt;
        byte b3;
        byte b5;
        AlarmBean alarmBean;
        List<AlarmBean> alarmBeans;
        if (list == null || (deviceInfoA = a(bluetoothDevice)) == null) {
            return;
        }
        int iB = b(list);
        Iterator<AttrBean> it2 = list.iterator();
        while (it2.hasNext()) {
            AttrBean next = it2.next();
            byte[] attrData = next.getAttrData();
            if (attrData == 0 || attrData.length == 0) {
                it = it2;
            } else {
                byte type = next.getType();
                int i6 = 4;
                int i7 = 1;
                boolean z4 = false;
                if (type != 1) {
                    if (type == 2 || type == 3) {
                        int iByteToInt = CHexConver.byteToInt(attrData[0]);
                        if (deviceInfoA.getAlarmListInfo() != null && (alarmBeans = deviceInfoA.getAlarmListInfo().getAlarmBeans()) != null && !alarmBeans.isEmpty()) {
                            Iterator<AlarmBean> it3 = alarmBeans.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    alarmBean = null;
                                    break;
                                }
                                AlarmBean next2 = it3.next();
                                if (iByteToInt == next2.getIndex()) {
                                    alarmBean = next2.copy();
                                    break;
                                }
                            }
                        } else {
                            alarmBean = null;
                            break;
                        }
                        if (alarmBean == null) {
                            alarmBean = new AlarmBean();
                            alarmBean.setIndex((byte) iByteToInt);
                            alarmBean.setName("Alarm");
                            Calendar calendar = Calendar.getInstance();
                            alarmBean.setHour((byte) calendar.get(11));
                            alarmBean.setMin((byte) calendar.get(12));
                        }
                        if (next.getType() == 3) {
                            this.f5892a.onAlarmStop(bluetoothDevice, alarmBean);
                        } else {
                            this.f5892a.onAlarmNotify(bluetoothDevice, alarmBean);
                        }
                    } else if (type == 4) {
                        deviceInfoA.setAlarmVersion(iB);
                        if (deviceInfoA.getAlarmListInfo() == null) {
                            deviceInfoA.setAlarmListInfo(new AlarmListInfo(iB, new ArrayList()));
                        } else {
                            deviceInfoA.getAlarmListInfo().setVersion(iB);
                        }
                    } else if (type == 5) {
                        int i8 = attrData[0] & 15;
                        ArrayList arrayList = new ArrayList();
                        while (i7 < attrData.length && arrayList.size() < i8) {
                            int i9 = i7 + 1;
                            int i10 = attrData[i7];
                            int i11 = i7 + 2;
                            int i12 = attrData[i9];
                            byte[] bArr = new byte[i12];
                            System.arraycopy(attrData, i11, bArr, 0, i12);
                            i7 = i11 + i12;
                            arrayList.add(new DefaultAlarmBell(i10, new String(bArr), false));
                        }
                        deviceInfoA.setAlarmDefaultBells(arrayList);
                        this.f5892a.onAlarmDefaultBellListChange(bluetoothDevice, arrayList);
                    } else if (type == 7) {
                        deviceInfoA.setAlarmExpandFlag(attrData[0]);
                    }
                    it = it2;
                } else {
                    int iByteToInt2 = CHexConver.byteToInt(attrData[0]);
                    ArrayList arrayList2 = new ArrayList();
                    if (iByteToInt2 > 0) {
                        int i13 = 1;
                        int i14 = 0;
                        while (i14 < iByteToInt2 && attrData.length - i13 > i6) {
                            byte b7 = attrData[i13];
                            int i15 = i13 + 2;
                            boolean z6 = CHexConver.byteToInt(attrData[i13 + 1]) == i7 ? i7 : z4;
                            byte b8 = attrData[i15];
                            byte b9 = attrData[i13 + 3];
                            byte b10 = attrData[i13 + 4];
                            int i16 = i13 + 6;
                            int i17 = iB;
                            int iByteToInt3 = CHexConver.byteToInt(attrData[i13 + 5]);
                            if (iByteToInt3 > 0) {
                                try {
                                    str = new String(attrData, i16, iByteToInt3);
                                } catch (Exception e7) {
                                    e7.printStackTrace();
                                    str = null;
                                }
                            } else {
                                str = null;
                            }
                            int i18 = i16 + iByteToInt3;
                            iB = i17 == 0 ? deviceInfoA.getAlarmVersion() : i17;
                            Iterator<AttrBean> it4 = it2;
                            if (iB == 1) {
                                byte b11 = attrData[i18];
                                int i19 = i18 + 2;
                                byte b12 = attrData[i18 + 1];
                                byte[] bArr2 = new byte[4];
                                System.arraycopy(attrData, i19, bArr2, 0, 4);
                                iBytesToInt = CHexConver.bytesToInt(bArr2);
                                int i20 = i18 + 7;
                                int i21 = attrData[i18 + 6] & 255;
                                str2 = new String(attrData, i20, i21);
                                i3 = i20 + i21;
                                b3 = b12;
                                b5 = b11;
                            } else {
                                i3 = i18;
                                str2 = "";
                                iBytesToInt = 0;
                                b3 = 0;
                                b5 = 0;
                            }
                            byte[] bArr3 = attrData;
                            arrayList2.add(new AlarmBean().setVersion(iB).setIndex(b7).setRepeatMode(b8).setName(str).setDevIndex(b3).setHour(b9).setMin(b10).setBellCluster(iBytesToInt).setBellName(str2).setBellType(b5).setOpen(z6));
                            i14++;
                            it2 = it4;
                            i13 = i3;
                            attrData = bArr3;
                            iByteToInt2 = iByteToInt2;
                            i6 = 4;
                            i7 = 1;
                            z4 = false;
                        }
                        it = it2;
                        iB = iB;
                    } else {
                        it = it2;
                    }
                    AlarmListInfo alarmListInfo = new AlarmListInfo(arrayList2);
                    alarmListInfo.setVersion(iB);
                    deviceInfoA.setAlarmListInfo(alarmListInfo);
                    this.f5892a.onAlarmListChange(bluetoothDevice, alarmListInfo);
                }
            }
            it2 = it;
        }
    }

    public final void h(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfoA;
        if (list == null || (deviceInfoA = a(bluetoothDevice)) == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0) {
                if (attrBean.getType() == 0) {
                    SPDIFPlayStatusInfo sPDIFPlayStatusInfo = new SPDIFPlayStatusInfo();
                    sPDIFPlayStatusInfo.setPlayStatus(CHexConver.byteToInt(attrData[0]));
                    JL_Log.d(f5890b, "parseSPDIFData", "spdifPlayStatusInfo : " + sPDIFPlayStatusInfo.toString());
                    deviceInfoA.setSPDIFPlayStatusInfo(sPDIFPlayStatusInfo);
                    this.f5892a.onSPDIFPlayStatusChange(bluetoothDevice, sPDIFPlayStatusInfo);
                } else if (attrBean.getType() == 1) {
                    SPDIFAudioSourceInfo sPDIFAudioSourceInfo = new SPDIFAudioSourceInfo();
                    sPDIFAudioSourceInfo.setAudioSource(CHexConver.byteToInt(attrData[0]));
                    JL_Log.d(f5890b, "parseSPDIFData", "spdifAudioSourceInfo : " + sPDIFAudioSourceInfo.toString());
                    deviceInfoA.setSPDIFAudioSourceInfo(sPDIFAudioSourceInfo);
                    this.f5892a.onSPDIFAudioSourceInfoChange(bluetoothDevice, sPDIFAudioSourceInfo);
                }
            }
        }
    }

    public void parseAttrMessage(BluetoothDevice bluetoothDevice, byte b3, List<AttrBean> list) {
        if (bluetoothDevice == null || list == null) {
            return;
        }
        if (b3 == -1) {
            f(bluetoothDevice, list);
            return;
        }
        if (b3 == 0) {
            b(bluetoothDevice, list);
            return;
        }
        if (b3 == 1) {
            d(bluetoothDevice, list);
            return;
        }
        if (b3 == 2) {
            g(bluetoothDevice, list);
            return;
        }
        if (b3 == 3) {
            a(bluetoothDevice, list);
            return;
        }
        if (b3 == 4) {
            c(bluetoothDevice, list);
        } else if (b3 == 8) {
            h(bluetoothDevice, list);
        } else {
            if (b3 != 9) {
                return;
            }
            e(bluetoothDevice, list);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfoA;
        if (list == null || (deviceInfoA = a(bluetoothDevice)) == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0 && attrBean.getType() == 0) {
                boolean z4 = CHexConver.byteToInt(attrData[0]) == 1;
                n.v("isPlay : ", z4, f5890b, "parseAUXData");
                deviceInfoA.setAuxPlay(z4);
                this.f5892a.onAuxStatusChange(bluetoothDevice, z4);
            }
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        JL_Log.d(f5890b, "parseFixedLenData", "-->" + CHexConver.byte2HexStr(bArr));
        DeviceInfo deviceInfoA = a(bluetoothDevice);
        if (deviceInfoA == null) {
            return;
        }
        ExpandFunction expandFunction = deviceInfoA.getExpandFunction();
        int i3 = 4;
        if (bArr.length >= 4) {
            int iBytesToInt = CHexConver.bytesToInt(bArr, 0, 4);
            if (expandFunction == null) {
                expandFunction = new ExpandFunction();
                expandFunction.setMask(iBytesToInt);
            } else {
                expandFunction.setMask(expandFunction.getMask() | iBytesToInt);
            }
            deviceInfoA.setExpandFunction(expandFunction);
            if ((iBytesToInt & 1) == 1 && bArr.length >= 9) {
                byte[] bArr2 = new byte[5];
                System.arraycopy(bArr, 4, bArr2, 0, 5);
                expandFunction.putData(0, bArr2);
                this.f5892a.onExpandFunction(bluetoothDevice, 0, bArr2);
                ReverberationParam data = ReverberationParam.parseData(bArr2);
                if (data != null) {
                    this.f5892a.onReverberation(bluetoothDevice, data);
                }
                i3 = 9;
            }
            if ((iBytesToInt & 2) != 2 || bArr.length < i3 + 2) {
                return;
            }
            byte[] bArr3 = new byte[2];
            System.arraycopy(bArr, i3, bArr3, 0, 2);
            expandFunction.putData(1, bArr3);
            this.f5892a.onExpandFunction(bluetoothDevice, 1, bArr3);
            DynamicLimiterParam data2 = DynamicLimiterParam.parseData(bArr3);
            if (data2 != null) {
                this.f5892a.onDynamicLimiter(bluetoothDevice, data2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public final EqPresetInfo a(List<AttrBean> list) {
        for (AttrBean attrBean : list) {
            if (attrBean.getType() == 12) {
                if (attrBean == null) {
                    return null;
                }
                return a(attrBean);
            }
        }
        attrBean = null;
        if (attrBean == null) {
            return null;
        }
        return a(attrBean);
    }

    public final EqPresetInfo a(AttrBean attrBean) {
        EqPresetInfo eqPresetInfo = new EqPresetInfo();
        byte[] attrData = attrBean.getAttrData();
        ArrayList arrayList = new ArrayList();
        int i3 = attrData[0];
        int[] iArr = new int[i3];
        int i6 = 1;
        for (int i7 = 0; i7 < i3; i7++) {
            iArr[i7] = ((attrData[i6] & 255) << 8) | (attrData[i6 + 1] & 255);
            i6 += 2;
        }
        for (int i8 = 0; i8 < 7; i8++) {
            byte[] bArr = new byte[i3];
            byte b3 = (byte) (attrData[i6] & 127);
            System.arraycopy(attrData, i6 + 1, bArr, 0, i3);
            EqInfo eqInfo = new EqInfo(b3, bArr, iArr);
            eqInfo.setDynamic((attrData[i6] & 128) == 128);
            arrayList.add(eqInfo);
            i6 += i3 + 1;
        }
        eqPresetInfo.setNumber(i3);
        eqPresetInfo.setFreqs(iArr);
        eqPresetInfo.setEqInfos(arrayList);
        JL_Log.d(f5890b, "parseEqPresetInfo", "eq--->" + eqPresetInfo);
        return eqPresetInfo;
    }

    public final int b(List<AttrBean> list) {
        for (AttrBean attrBean : list) {
            if (attrBean.getType() == 4) {
                return attrBean.getAttrData()[0] & 7;
            }
        }
        return 0;
    }
}
