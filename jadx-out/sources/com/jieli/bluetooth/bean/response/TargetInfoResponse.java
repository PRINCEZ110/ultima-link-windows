package com.jieli.bluetooth.bean.response;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.base.LtvData;
import com.jieli.bluetooth.bean.device.AIPlatform;
import com.jieli.bluetooth.bean.device.BleInfo;
import com.jieli.bluetooth.bean.device.ClassicBtInfo;
import com.jieli.bluetooth.bean.device.FileOpConfiguration;
import com.jieli.bluetooth.bean.device.FunctionConfiguration;
import com.jieli.bluetooth.bean.device.OTASettings;
import com.jieli.bluetooth.bean.device.OTAState;
import com.jieli.bluetooth.bean.device.ProductInfo;
import com.jieli.bluetooth.bean.device.ProtocolMTU;
import com.jieli.bluetooth.bean.device.ProtocolVersion;
import com.jieli.bluetooth.bean.device.SysExpandFunc;
import com.jieli.bluetooth.bean.device.SystemInfo;
import com.jieli.bluetooth.bean.device.TransmitterInfo;
import com.jieli.bluetooth.bean.device.Version;
import com.jieli.bluetooth.constant.JLChipFlag;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class TargetInfoResponse extends CommonResponse implements IDataOp, Parcelable {
    public static final Parcelable.Creator<TargetInfoResponse> CREATOR = new Parcelable.Creator<TargetInfoResponse>() { // from class: com.jieli.bluetooth.bean.response.TargetInfoResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TargetInfoResponse createFromParcel(Parcel parcel) {
            return new TargetInfoResponse(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TargetInfoResponse[] newArray(int i3) {
            return new TargetInfoResponse[i3];
        }
    };
    private final AIPlatform aiPlatform;
    private int allowConnectFlag;
    private String authKey;
    private final BleInfo bleInfo;
    private final ClassicBtInfo classicBtInfo;
    private String customVersionMsg;
    private final FileOpConfiguration fileOpConfiguration;
    private final FunctionConfiguration functionConfiguration;

    @Deprecated
    private String name;
    private final OTASettings otaSettings;
    private final OTAState otaState;
    private final ProductInfo productInfo;
    private String projectCode;
    private final ProtocolMTU protocolMtu;
    private final ProtocolVersion protocolVersion;
    private int sdkType;
    private final SysExpandFunc sysExpandFunc;
    private final SystemInfo systemInfo;
    private final TransmitterInfo transmitterInfo;
    private final Version uBootVersion;
    private final Version version;

    public TargetInfoResponse() {
        this.protocolVersion = new ProtocolVersion();
        this.systemInfo = new SystemInfo();
        this.classicBtInfo = new ClassicBtInfo();
        this.aiPlatform = new AIPlatform();
        this.functionConfiguration = new FunctionConfiguration();
        this.version = new Version();
        this.uBootVersion = new Version();
        this.otaSettings = new OTASettings();
        this.otaState = new OTAState();
        this.productInfo = new ProductInfo();
        this.protocolMtu = new ProtocolMTU();
        this.bleInfo = new BleInfo();
        this.transmitterInfo = new TransmitterInfo();
        this.sysExpandFunc = new SysExpandFunc();
        this.fileOpConfiguration = new FileOpConfiguration();
    }

    private static byte[] stringToData(String str) {
        return str == null ? new byte[0] : str.getBytes();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AIPlatform getAiPlatform() {
        return this.aiPlatform;
    }

    public int getAllowConnectFlag() {
        return this.allowConnectFlag;
    }

    public String getAuthKey() {
        return this.authKey;
    }

    public String getBleAddr() {
        return this.bleInfo.getBleAddr();
    }

    public BleInfo getBleInfo() {
        return this.bleInfo;
    }

    public ClassicBtInfo getClassicBtInfo() {
        return this.classicBtInfo;
    }

    public byte getCurFunction() {
        return CHexConver.intToByte(this.functionConfiguration.getCurFunction());
    }

    public String getCustomVersionMsg() {
        return this.customVersionMsg;
    }

    public String getEdrAddr() {
        return this.classicBtInfo.getEdrAddr();
    }

    public int getEdrProfile() {
        return this.classicBtInfo.getEdrProfile();
    }

    public int getEdrStatus() {
        return this.classicBtInfo.getEdrStatus();
    }

    public int getEmitterStatus() {
        return this.transmitterInfo.getEmitterStatus();
    }

    public int getExpandMode() {
        return this.otaState.getExpandMode();
    }

    public FileOpConfiguration getFileOpConfiguration() {
        return this.fileOpConfiguration;
    }

    public FunctionConfiguration getFunctionConfiguration() {
        return this.functionConfiguration;
    }

    public int getFunctionMask() {
        return this.functionConfiguration.getFunctionMask();
    }

    public String getLicense() {
        return this.aiPlatform.getLicense();
    }

    public int getLowPowerLimit() {
        return this.systemInfo.getLowPowerLimit();
    }

    public int getMandatoryUpgradeFlag() {
        return this.otaState.getMandatoryUpgradeFlag();
    }

    public int getMaxVol() {
        return this.systemInfo.getMaxVol();
    }

    @Deprecated
    public String getName() {
        return this.name;
    }

    public OTASettings getOtaSettings() {
        return this.otaSettings;
    }

    public OTAState getOtaState() {
        return this.otaState;
    }

    public int getPid() {
        return this.productInfo.getPid();
    }

    public int getPlatform() {
        return this.aiPlatform.getPlatform();
    }

    public ProductInfo getProductInfo() {
        return this.productInfo;
    }

    public String getProjectCode() {
        return this.projectCode;
    }

    public String getProtocolVersion() {
        return this.protocolVersion.getVersionName();
    }

    public ProtocolVersion getProtocolVersionInfo() {
        return this.protocolVersion;
    }

    public int getQuantity() {
        return this.systemInfo.getQuantity();
    }

    public int getReceiveMtu() {
        return this.protocolMtu.getReceiveMtu();
    }

    public int getRequestOtaFlag() {
        return this.otaState.getRequestOtaFlag();
    }

    public int getSdkType() {
        return this.sdkType;
    }

    public int getSendMtu() {
        return this.protocolMtu.getSendMtu();
    }

    public int getSingleBackupOtaWay() {
        return this.otaSettings.getSingleBackupOtaWay();
    }

    public SysExpandFunc getSysExpandFunc() {
        return this.sysExpandFunc;
    }

    public SystemInfo getSystemInfo() {
        return this.systemInfo;
    }

    public TransmitterInfo getTransmitterInfo() {
        return this.transmitterInfo;
    }

    public int getUbootVersionCode() {
        return this.uBootVersion.getVersionCode();
    }

    public String getUbootVersionName() {
        return this.uBootVersion.getVersionName();
    }

    public int getUid() {
        return this.productInfo.getUid();
    }

    public int getVersionCode() {
        return this.version.getVersionCode();
    }

    public String getVersionName() {
        return this.version.getVersionName();
    }

    public int getVid() {
        return this.productInfo.getVid();
    }

    public int getVolume() {
        return this.systemInfo.getVolume();
    }

    public boolean isBLEToSppWay() {
        return this.bleInfo.isBLEToSppWay();
    }

    public boolean isBanEq() {
        return this.sysExpandFunc.isBanEq();
    }

    public boolean isBleOnly() {
        return this.bleInfo.isBleOnly();
    }

    public boolean isContactsTransferBySmallFile() {
        return this.fileOpConfiguration.isSupportSmallFileTransfer();
    }

    public boolean isEmitterSupport() {
        return this.transmitterInfo.isEmitterSupport();
    }

    public boolean isGameMode() {
        return this.sysExpandFunc.isGameMode();
    }

    public boolean isGetFileByNameWithDev() {
        return this.fileOpConfiguration.isSupportFileByNameWithDev();
    }

    public boolean isHideNetRadio() {
        return this.functionConfiguration.isHideNetRadio();
    }

    public boolean isLeAudioConnected() {
        return this.bleInfo.isLeAudioConnected();
    }

    public boolean isMandatoryUpgrade() {
        return getMandatoryUpgradeFlag() == 1;
    }

    public boolean isNeedBootLoader() {
        return this.otaSettings.isNeedBootLoader();
    }

    public boolean isSupportAdaptiveANC() {
        return this.sysExpandFunc.isSupportAdaptiveANC();
    }

    public boolean isSupportAnc() {
        return this.sysExpandFunc.isSupportAnc();
    }

    public boolean isSupportDevConfigure() {
        return this.sysExpandFunc.isSupportDevConfigure();
    }

    public boolean isSupportDoubleBackup() {
        return this.otaSettings.isSupportDoubleBackup();
    }

    public boolean isSupportDoubleConnection() {
        return this.sysExpandFunc.isSupportDoubleConnection();
    }

    public boolean isSupportExternalFlashTransfer() {
        return this.sysExpandFunc.isSupportExternalFlashTransfer();
    }

    public boolean isSupportHearingAssist() {
        return this.sysExpandFunc.isSupportHearingAssist();
    }

    public boolean isSupportLeAudio() {
        return this.bleInfo.isSupportLeAudio();
    }

    public boolean isSupportMD5() {
        return this.sysExpandFunc.isSupportMD5();
    }

    public boolean isSupportOfflineShow() {
        return this.functionConfiguration.isSupportOfflineShow();
    }

    public boolean isSupportPackageCrc16() {
        return this.fileOpConfiguration.isSupportPackageCrc16();
    }

    public boolean isSupportReadErrorMSg() {
        return this.sysExpandFunc.isSupportReadErrorMSg();
    }

    public boolean isSupportReuseSpaceOTA() {
        return this.otaSettings.isSupportReuseSpaceOTA();
    }

    public boolean isSupportSceneDenoising() {
        return this.sysExpandFunc.isSupportSceneDenoising();
    }

    public boolean isSupportSd0() {
        return this.functionConfiguration.isSupportSd0();
    }

    public boolean isSupportSd1() {
        return this.functionConfiguration.isSupportSd1();
    }

    public boolean isSupportSearchDevice() {
        return this.sysExpandFunc.isSupportSearchDevice();
    }

    public boolean isSupportSmartNoPick() {
        return this.sysExpandFunc.isSupportSmartNoPick();
    }

    public boolean isSupportSoundCard() {
        return this.sysExpandFunc.isSupportSoundCard();
    }

    public boolean isSupportUsb() {
        return this.functionConfiguration.isSupportUsb();
    }

    public boolean isSupportVocalBooster() {
        return this.sysExpandFunc.isSupportVocalBooster();
    }

    public boolean isSupportVolumeSync() {
        return this.systemInfo.isSupportVolumeSync();
    }

    public boolean isSupportWindNoiseDetection() {
        return this.sysExpandFunc.isSupportWindNoiseDetection();
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        for (LtvData ltvData : LtvData.parseLTVData(bArr)) {
            byte[] data = ltvData.getData();
            int type = ltvData.getType();
            if (type == 21) {
                this.fileOpConfiguration.parseData(data);
            } else if (type != 31) {
                switch (type) {
                    case 0:
                        this.protocolVersion.parseData(data);
                        break;
                    case 1:
                        this.systemInfo.parseData(data);
                        break;
                    case 2:
                        this.classicBtInfo.parseData(data);
                        break;
                    case 3:
                        this.aiPlatform.parseData(data);
                        break;
                    case 4:
                        this.functionConfiguration.parseData(data);
                        break;
                    case 5:
                        this.version.parseData(data);
                        break;
                    case 6:
                        if (data != null && data.length != 0) {
                            setSdkType(CHexConver.byteToInt(data[0]));
                            if (!isSupportVolumeSync()) {
                                this.systemInfo.setSupportVolumeSync(getSdkType() == 2 || getSdkType() == 4);
                            }
                        }
                        break;
                    case 7:
                        this.uBootVersion.parseData(data);
                        break;
                    case 8:
                        this.otaSettings.parseData(data);
                        break;
                    case 9:
                        this.otaState.parseData(data);
                        break;
                    case 10:
                        this.productInfo.parseData(data);
                        break;
                    case 11:
                        if (data != null) {
                            try {
                                setAuthKey(new String(data));
                            } catch (Exception e7) {
                                e7.printStackTrace();
                            }
                        }
                        break;
                    case 12:
                        if (data != null) {
                            try {
                                setProjectCode(new String(data));
                            } catch (Exception e8) {
                                e8.printStackTrace();
                            }
                        }
                        break;
                    case 13:
                        this.protocolMtu.parseData(data);
                        break;
                    case 14:
                        if (data != null && data.length != 0) {
                            setAllowConnectFlag(CHexConver.byteToInt(data[0]));
                        }
                        break;
                    default:
                        switch (type) {
                            case 16:
                                if (data != null) {
                                    try {
                                        setName(new String(data));
                                    } catch (Exception e9) {
                                        e9.printStackTrace();
                                    }
                                }
                                break;
                            case 17:
                                this.bleInfo.parseData(data);
                                break;
                            case 18:
                                this.transmitterInfo.parseData(data);
                                break;
                            case 19:
                                this.sysExpandFunc.parseData(data);
                                break;
                        }
                        break;
                }
            } else if (data != null) {
                try {
                    setCustomVersionMsg(new String(data));
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        return bArr.length;
    }

    public TargetInfoResponse setAllowConnectFlag(int i3) {
        this.allowConnectFlag = i3;
        return this;
    }

    public TargetInfoResponse setAuthKey(String str) {
        this.authKey = str;
        return this;
    }

    public TargetInfoResponse setCurFunction(int i3) {
        this.functionConfiguration.setCurFunction(i3);
        return this;
    }

    public TargetInfoResponse setCustomVersionMsg(String str) {
        this.customVersionMsg = str;
        return this;
    }

    public TargetInfoResponse setEdrAddr(String str) {
        this.classicBtInfo.setEdrAddr(str);
        return this;
    }

    public TargetInfoResponse setEdrProfile(int i3) {
        this.classicBtInfo.setEdrProfile(i3);
        return this;
    }

    public TargetInfoResponse setEdrStatus(int i3) {
        this.classicBtInfo.setEdrStatus(i3);
        return this;
    }

    public TargetInfoResponse setFunctionMask(int i3) {
        this.functionConfiguration.setFunctionMask(i3);
        return this;
    }

    public TargetInfoResponse setHideNetRadio(boolean z4) {
        this.functionConfiguration.setHideNetRadio(z4);
        return this;
    }

    public TargetInfoResponse setLicense(String str) {
        this.aiPlatform.setLicense(str);
        return this;
    }

    public TargetInfoResponse setMaxVol(int i3) {
        this.systemInfo.setMaxVol(i3);
        return this;
    }

    @Deprecated
    public TargetInfoResponse setName(String str) {
        this.name = str;
        return this;
    }

    public TargetInfoResponse setPid(int i3) {
        this.productInfo.setPid(i3);
        return this;
    }

    public TargetInfoResponse setPlatform(int i3) {
        this.aiPlatform.setPlatform(i3);
        return this;
    }

    public TargetInfoResponse setProjectCode(String str) {
        this.projectCode = str;
        return this;
    }

    public TargetInfoResponse setQuantity(int i3) {
        this.systemInfo.setQuantity(i3);
        return this;
    }

    public TargetInfoResponse setSdkType(int i3) {
        this.sdkType = i3;
        return this;
    }

    public TargetInfoResponse setSupportOfflineShow(boolean z4) {
        this.functionConfiguration.setSupportOfflineShow(z4);
        return this;
    }

    public TargetInfoResponse setSupportSd0(boolean z4) {
        this.functionConfiguration.setSupportSd0(z4);
        return this;
    }

    public TargetInfoResponse setSupportSd1(boolean z4) {
        this.functionConfiguration.setSupportSd1(z4);
        return this;
    }

    public TargetInfoResponse setSupportUsb(boolean z4) {
        this.functionConfiguration.setSupportUsb(z4);
        return this;
    }

    public TargetInfoResponse setSupportVolumeSync(boolean z4) {
        this.systemInfo.setSupportVolumeSync(z4);
        return this;
    }

    public TargetInfoResponse setUid(int i3) {
        this.productInfo.setUid(i3);
        return this;
    }

    public TargetInfoResponse setVersionCode(int i3) {
        this.version.setVersionCode(i3);
        return this;
    }

    public TargetInfoResponse setVersionName(String str) {
        this.version.setVersionName(str);
        return this;
    }

    public TargetInfoResponse setVid(int i3) {
        this.productInfo.setVid(i3);
        return this;
    }

    public TargetInfoResponse setVolume(int i3) {
        this.systemInfo.setVolume(i3);
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (this.protocolVersion.getVersionName() != null && !this.protocolVersion.getVersionName().isEmpty()) {
                byteArrayOutputStream.write(new LtvData(0, this.protocolVersion.toData()).toData());
            }
            byteArrayOutputStream.write(new LtvData(1, this.systemInfo.toData()).toData());
            if (CHexConver.checkBluetoothAddress(this.classicBtInfo.getEdrAddr())) {
                byteArrayOutputStream.write(new LtvData(2, this.classicBtInfo.toData()).toData());
            }
            if (this.aiPlatform.getLicense() != null && !this.aiPlatform.getLicense().isEmpty()) {
                byteArrayOutputStream.write(new LtvData(3, this.aiPlatform.toData()).toData());
            }
            byteArrayOutputStream.write(new LtvData(4, this.functionConfiguration.toData()).toData());
            if (this.version.getVersionName() != null && !this.version.getVersionName().isEmpty()) {
                byteArrayOutputStream.write(new LtvData(5, this.version.toData()).toData());
            }
            byteArrayOutputStream.write(new LtvData(6, new byte[]{CHexConver.intToByte(this.sdkType)}).toData());
            if (this.uBootVersion.getVersionName() != null && !this.uBootVersion.getVersionName().isEmpty()) {
                byteArrayOutputStream.write(new LtvData(7, this.uBootVersion.toData()).toData());
            }
            byteArrayOutputStream.write(new LtvData(8, this.otaSettings.toData()).toData());
            byteArrayOutputStream.write(new LtvData(9, this.otaState.toData()).toData());
            byteArrayOutputStream.write(new LtvData(10, this.productInfo.toData()).toData());
            String str = this.authKey;
            if (str != null && !str.isEmpty()) {
                byteArrayOutputStream.write(new LtvData(11, stringToData(this.authKey)).toData());
            }
            String str2 = this.projectCode;
            if (str2 != null && !str2.isEmpty()) {
                byteArrayOutputStream.write(new LtvData(12, stringToData(this.projectCode)).toData());
            }
            byteArrayOutputStream.write(new LtvData(13, this.protocolMtu.toData()).toData());
            byteArrayOutputStream.write(new LtvData(14, new byte[]{CHexConver.intToByte(this.allowConnectFlag)}).toData());
            String str3 = this.name;
            if (str3 != null && !str3.isEmpty()) {
                byteArrayOutputStream.write(new LtvData(16, stringToData(this.name)).toData());
            }
            if (CHexConver.checkBluetoothAddress(this.bleInfo.getBleAddr())) {
                byteArrayOutputStream.write(new LtvData(17, this.bleInfo.toData()).toData());
            }
            byteArrayOutputStream.write(new LtvData(18, this.transmitterInfo.toData()).toData());
            byteArrayOutputStream.write(new LtvData(19, this.sysExpandFunc.toData()).toData());
            byteArrayOutputStream.write(new LtvData(21, this.fileOpConfiguration.toData()).toData());
            String str4 = this.customVersionMsg;
            if (str4 != null && !str4.isEmpty()) {
                byteArrayOutputStream.write(new LtvData(31, stringToData(this.customVersionMsg)).toData());
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("TargetInfoResponse{protocolVersion=");
        sb.append(this.protocolVersion);
        sb.append(", \nsystemInfo=");
        sb.append(this.systemInfo);
        sb.append(", \nclassicBtInfo=");
        sb.append(this.classicBtInfo);
        sb.append(", \naiPlatform=");
        sb.append(this.aiPlatform);
        sb.append(", \nfunctionConfiguration=");
        sb.append(this.functionConfiguration);
        sb.append(", \nversion=");
        sb.append(this.version);
        sb.append(", \nsdkType=");
        sb.append(JLChipFlag.printSDKType(this.sdkType));
        sb.append(", \nuBootVersion=");
        sb.append(this.uBootVersion);
        sb.append(", \notaSettings=");
        sb.append(this.otaSettings);
        sb.append(", \notaState=");
        sb.append(this.otaState);
        sb.append(", \nproductInfo=");
        sb.append(this.productInfo);
        sb.append(", \nauthKey='");
        sb.append(this.authKey);
        sb.append("', \nprojectCode='");
        sb.append(this.projectCode);
        sb.append("', \nprotocolMtu=");
        sb.append(this.protocolMtu);
        sb.append(", \nallowConnectFlag=");
        sb.append(this.allowConnectFlag);
        sb.append(", \nname='");
        sb.append(this.name);
        sb.append("', \nbleInfo=");
        sb.append(this.bleInfo);
        sb.append(", \ntransmitterInfo=");
        sb.append(this.transmitterInfo);
        sb.append(", \nsysExpandFunc=");
        sb.append(this.sysExpandFunc);
        sb.append(", \nfileOpConfiguration=");
        sb.append(this.fileOpConfiguration);
        sb.append(", \ncustomVersionMsg='");
        return n.m(sb, this.customVersionMsg, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.protocolVersion, i3);
        parcel.writeParcelable(this.systemInfo, i3);
        parcel.writeParcelable(this.classicBtInfo, i3);
        parcel.writeParcelable(this.aiPlatform, i3);
        parcel.writeParcelable(this.functionConfiguration, i3);
        parcel.writeParcelable(this.version, i3);
        parcel.writeInt(this.sdkType);
        parcel.writeParcelable(this.uBootVersion, i3);
        parcel.writeParcelable(this.otaSettings, i3);
        parcel.writeParcelable(this.otaState, i3);
        parcel.writeParcelable(this.productInfo, i3);
        parcel.writeString(this.authKey);
        parcel.writeString(this.projectCode);
        parcel.writeParcelable(this.protocolMtu, i3);
        parcel.writeInt(this.allowConnectFlag);
        parcel.writeString(this.name);
        parcel.writeParcelable(this.bleInfo, i3);
        parcel.writeParcelable(this.transmitterInfo, i3);
        parcel.writeParcelable(this.sysExpandFunc, i3);
        parcel.writeParcelable(this.fileOpConfiguration, i3);
        parcel.writeString(this.customVersionMsg);
    }

    public TargetInfoResponse(Parcel parcel) {
        this.protocolVersion = (ProtocolVersion) parcel.readParcelable(ProtocolVersion.class.getClassLoader());
        this.systemInfo = (SystemInfo) parcel.readParcelable(SystemInfo.class.getClassLoader());
        this.classicBtInfo = (ClassicBtInfo) parcel.readParcelable(ClassicBtInfo.class.getClassLoader());
        this.aiPlatform = (AIPlatform) parcel.readParcelable(AIPlatform.class.getClassLoader());
        this.functionConfiguration = (FunctionConfiguration) parcel.readParcelable(FunctionConfiguration.class.getClassLoader());
        this.version = (Version) parcel.readParcelable(Version.class.getClassLoader());
        this.sdkType = parcel.readInt();
        this.uBootVersion = (Version) parcel.readParcelable(Version.class.getClassLoader());
        this.otaSettings = (OTASettings) parcel.readParcelable(OTASettings.class.getClassLoader());
        this.otaState = (OTAState) parcel.readParcelable(OTAState.class.getClassLoader());
        this.productInfo = (ProductInfo) parcel.readParcelable(ProductInfo.class.getClassLoader());
        this.authKey = parcel.readString();
        this.projectCode = parcel.readString();
        this.protocolMtu = (ProtocolMTU) parcel.readParcelable(ProtocolMTU.class.getClassLoader());
        this.allowConnectFlag = parcel.readInt();
        this.name = parcel.readString();
        this.bleInfo = (BleInfo) parcel.readParcelable(BleInfo.class.getClassLoader());
        this.transmitterInfo = (TransmitterInfo) parcel.readParcelable(TransmitterInfo.class.getClassLoader());
        this.sysExpandFunc = (SysExpandFunc) parcel.readParcelable(SysExpandFunc.class.getClassLoader());
        this.fileOpConfiguration = (FileOpConfiguration) parcel.readParcelable(FileOpConfiguration.class.getClassLoader());
        this.customVersionMsg = parcel.readString();
    }
}
