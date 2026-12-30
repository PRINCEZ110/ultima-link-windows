package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.jieli.jl_bt_ota.constant.Command;
import com.jieli.jl_bt_ota.interfaces.command.ICmdHandler;
import com.jieli.jl_bt_ota.model.base.BasePacket;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.model.cmdHandler.RcspCmdHandler;
import com.jieli.jl_bt_ota.model.parameter.tws.NotifyAdvInfoParam;
import com.jieli.jl_bt_ota.model.response.TargetInfoResponse;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.umeng.analytics.pro.bc;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ParseHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f6249a = "ParseHelper";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte f6250b = -2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte f6251c = -36;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte f6252d = -70;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte f6253e = -17;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static byte[] f6254g;
    private static final byte[] f = {-2, -36, -70};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f6255h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final char[] f6256i = "0123456789ABCDEF".toCharArray();

    private static int a(byte[] bArr, int i3, int i6) {
        int length = bArr.length;
        while (i3 < length) {
            if (bArr[i3] == -2) {
                int i7 = length - i3;
                byte[] bArr2 = f;
                if (i7 < bArr2.length) {
                    b(bArr, i3, i7);
                    return -1;
                }
                int length2 = bArr2.length;
                byte[] bArr3 = new byte[length2];
                System.arraycopy(bArr, i3, bArr3, 0, length2);
                if (!Arrays.equals(bArr3, bArr2)) {
                    continue;
                } else {
                    if (i7 <= bArr2.length + 4) {
                        b(bArr, i3, i7);
                        return -1;
                    }
                    int length3 = bArr2.length + i3;
                    byte[] bArr4 = new byte[2];
                    System.arraycopy(bArr, length3 + 2, bArr4, 0, 2);
                    int iBytesToInt = CHexConver.bytesToInt(bArr4[0], bArr4[1]);
                    if (iBytesToInt > i6 - 8) {
                        JL_Log.e(f6249a, "findPacketData", CommonUtil.formatString("data length[%d] over MAX_RECEIVE_MTU[%d], cast away", Integer.valueOf(iBytesToInt), Integer.valueOf(i6)));
                    } else {
                        if (i7 <= bArr2.length + 4 + iBytesToInt) {
                            int i8 = length - length3;
                            byte[] bArr5 = new byte[i8];
                            System.arraycopy(bArr, length3, bArr5, 0, i8);
                            int iA = a(bArr5, 0, i6);
                            String str = f6249a;
                            JL_Log.i(str, "findPacketData", "check left data, index = " + iA);
                            if (iA < bArr2.length) {
                                b(bArr, i3, i7);
                                return -1;
                            }
                            int i9 = length3 + iA;
                            JL_Log.w(str, "findPacketData", "found headIndex = " + i9);
                            return i9;
                        }
                        if (bArr[length3 + 4 + iBytesToInt] == -17) {
                            return length3;
                        }
                    }
                    i3 = length3 - 1;
                }
            }
            i3++;
        }
        return -1;
    }

    private static byte[] b(byte[] bArr) {
        int length = bArr.length;
        int i3 = f6255h;
        if (i3 <= 0) {
            return (byte[]) bArr.clone();
        }
        byte[] bArr2 = new byte[i3 + length];
        System.arraycopy(f6254g, 0, bArr2, 0, i3);
        System.arraycopy(bArr, 0, bArr2, f6255h, length);
        f6255h = 0;
        return bArr2;
    }

    private static BasePacket c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int i3 = 4;
        if (bArr.length < 4) {
            return null;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(bArr[0]);
        int iByteToInt = CHexConver.byteToInt(bArr[1]);
        int iBytesToInt = CHexConver.bytesToInt(bArr, 2, 2);
        BasePacket basePacket = new BasePacket();
        int iByteToInt2 = CHexConver.byteToInt(booleanArrayBig[7]);
        int iByteToInt3 = CHexConver.byteToInt(booleanArrayBig[6]);
        basePacket.setType(iByteToInt2);
        basePacket.setHasResponse(iByteToInt3);
        basePacket.setOpCode(iByteToInt);
        basePacket.setParamLen(iBytesToInt);
        if (iBytesToInt > 0) {
            if (iByteToInt2 == 0) {
                basePacket.setStatus(CHexConver.byteToInt(bArr[4]));
                i3 = 5;
            }
            basePacket.setOpCodeSn(CHexConver.byteToInt(bArr[i3]));
            int i6 = i3 + 1;
            if (iByteToInt == 1) {
                basePacket.setXmOpCode(CHexConver.byteToInt(bArr[i6]));
                i6 = i3 + 2;
            }
            int i7 = iBytesToInt - (i6 - 4);
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            basePacket.setParamData(bArr2);
            JL_Log.d(f6249a, "parsePacketData", CommonUtil.formatString("packet type : %d, opCode : %d, sn :%d", Integer.valueOf(basePacket.getType()), Integer.valueOf(basePacket.getOpCode()), Integer.valueOf(basePacket.getOpCodeSn())));
        }
        return basePacket;
    }

    public static BasePacket convert2BasePacket(CommandBase commandBase, int i3) {
        if (commandBase == null) {
            return null;
        }
        int i6 = 0;
        boolean z4 = i3 == 1;
        int type = commandBase.getType();
        if (z4 && (type == 2 || type == 3)) {
            i6 = 1;
        }
        BasePacket status = new BasePacket().setType(i3).setHasResponse(i6).setOpCode(commandBase.getId()).setOpCodeSn(commandBase.getOpCodeSn()).setStatus(commandBase.getStatus());
        int length = z4 ? 1 : 2;
        if (commandBase.getParam() != null) {
            if (status.getOpCode() == 1) {
                status.setXmOpCode(commandBase.getParam().getXmOpCode());
                length++;
            }
            byte[] paramData = commandBase.getParam().getParamData();
            if (paramData != null && paramData.length > 0) {
                status.setParamData(paramData);
                length += paramData.length;
            }
        }
        status.setParamLen(length);
        return status;
    }

    public static CommandBase convert2Command(BasePacket basePacket, CommandBase commandBase) {
        if (basePacket == null) {
            return null;
        }
        CommandBase commandBaseA = a(basePacket, commandBase);
        return commandBaseA != null ? commandBaseA : new RcspCmdHandler().parseDataToCmd(basePacket, commandBase);
    }

    public static int convertVersionByString(String str) {
        if (!TextUtils.isEmpty(str)) {
            JL_Log.i(f6249a, "convertVersionByString", "version = " + str);
            String[] strArrSplit = str.replace(ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "").replace(bc.aK, "").split("\\.");
            int length = strArrSplit.length;
            int[] iArr = new int[length];
            for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                String str2 = strArrSplit[i3];
                if (TextUtils.isDigitsOnly(str2)) {
                    iArr[i3] = Integer.parseInt(str2);
                }
            }
            if (length == 4) {
                byte[] booleanArray = CHexConver.getBooleanArray((byte) iArr[0]);
                byte[] booleanArray2 = CHexConver.getBooleanArray((byte) iArr[1]);
                byte[] bArr = new byte[8];
                System.arraycopy(booleanArray, 4, bArr, 0, 4);
                System.arraycopy(booleanArray2, 4, bArr, 4, 4);
                byte bA = (byte) a(bArr);
                byte[] booleanArray3 = CHexConver.getBooleanArray((byte) iArr[2]);
                byte[] booleanArray4 = CHexConver.getBooleanArray((byte) iArr[3]);
                byte[] bArr2 = new byte[8];
                System.arraycopy(booleanArray3, 4, bArr2, 0, 4);
                System.arraycopy(booleanArray4, 4, bArr2, 4, 4);
                byte bA2 = (byte) a(bArr2);
                JL_Log.i(f6249a, "convertVersionByString", "versionCode : 0, heightValue : " + CHexConver.byte2HexStr(bArr) + ", lowValue : " + CHexConver.byte2HexStr(bArr2));
                return CHexConver.bytesToInt(bA, bA2);
            }
        }
        return 0;
    }

    public static ArrayList<BasePacket> findPacketData(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        return findPacketData(i3, bArr);
    }

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i3 = 0; i3 < bArr.length; i3++) {
                char[] cArr = f6256i;
                sb.append(cArr[(bArr[i3] & 255) >> 4]);
                sb.append(cArr[bArr[i3] & 15]);
                if (i3 != bArr.length - 1) {
                    sb.append(":");
                }
            }
        }
        return sb.toString();
    }

    public static byte[] packSendBasePacket(BasePacket basePacket) {
        int i3;
        int i6;
        if (basePacket == null) {
            return null;
        }
        int paramLen = basePacket.getParamLen();
        int i7 = paramLen + 4;
        byte[] bArr = new byte[paramLen + 8];
        byte[] bArr2 = new byte[i7];
        byte[] bArr3 = new byte[2];
        if (basePacket.getType() == 1) {
            bArr3[0] = (byte) (bArr3[0] | 128);
        }
        if (basePacket.getHasResponse() == 1) {
            bArr3[0] = (byte) (bArr3[0] | 64);
        }
        bArr3[1] = (byte) basePacket.getOpCode();
        byte[] bArrInt2byte2 = CHexConver.int2byte2(paramLen);
        byte[] bArr4 = new byte[paramLen];
        byte[] bArr5 = {(byte) basePacket.getStatus()};
        byte[] bArr6 = {(byte) basePacket.getOpCodeSn()};
        if (basePacket.getType() == 1) {
            System.arraycopy(bArr6, 0, bArr4, 0, 1);
            if (basePacket.getOpCode() == 1) {
                System.arraycopy(new byte[]{(byte) basePacket.getXmOpCode()}, 0, bArr4, 1, 1);
                i3 = 2;
            } else {
                i3 = 1;
            }
            if (basePacket.getParamData() != null && basePacket.getParamData().length >= (i6 = paramLen - i3)) {
                System.arraycopy(basePacket.getParamData(), 0, bArr4, i3, i6);
                i3 += i6;
            }
        } else {
            System.arraycopy(bArr5, 0, bArr4, 0, 1);
            System.arraycopy(bArr6, 0, bArr4, 1, 1);
            if (basePacket.getOpCode() == 1) {
                System.arraycopy(new byte[]{(byte) basePacket.getXmOpCode()}, 0, bArr4, 2, 1);
                i3 = 3;
            } else {
                i3 = 2;
            }
            if (basePacket.getParamData() != null) {
                int i8 = paramLen - i3;
                System.arraycopy(basePacket.getParamData(), 0, bArr4, i3, i8);
                i3 += i8;
            }
        }
        if (i3 != paramLen) {
            JL_Log.e(f6249a, "packSendBasePacket", "param data is error. index : " + i3 + ", paramLen : " + paramLen);
            return null;
        }
        System.arraycopy(bArr3, 0, bArr2, 0, 2);
        System.arraycopy(bArrInt2byte2, 0, bArr2, 2, 2);
        System.arraycopy(bArr4, 0, bArr2, 4, paramLen);
        System.arraycopy(new byte[]{-2, -36, -70}, 0, bArr, 0, 3);
        System.arraycopy(bArr2, 0, bArr, 3, i7);
        System.arraycopy(new byte[]{-17}, 0, bArr, paramLen + 7, 1);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        return byteBufferWrap.array();
    }

    public static void parseNotifyADVInfo(NotifyAdvInfoParam notifyAdvInfoParam, BasePacket basePacket) {
        byte[] paramData;
        if (basePacket == null || (paramData = basePacket.getParamData()) == null || paramData.length < 18) {
            return;
        }
        byte[] bArr = new byte[2];
        System.arraycopy(paramData, 0, bArr, 0, 2);
        int iBytesToInt = CHexConver.bytesToInt(bArr[0], bArr[1]);
        System.arraycopy(paramData, 2, bArr, 0, 2);
        int iBytesToInt2 = CHexConver.bytesToInt(bArr[0], bArr[1]);
        System.arraycopy(paramData, 4, bArr, 0, 2);
        int iBytesToInt3 = CHexConver.bytesToInt(bArr[0], bArr[1]);
        byte b3 = paramData[6];
        byte[] bArr2 = new byte[6];
        System.arraycopy(paramData, 7, bArr2, 0, 6);
        String strHexDataCovetToAddress = hexDataCovetToAddress(bArr2);
        int iByteToInt = CHexConver.byteToInt(paramData[13]);
        byte b5 = paramData[14];
        int i3 = (b5 >> 7) & 1;
        int i6 = b5 & 127;
        byte b7 = paramData[15];
        int i7 = (b7 >> 7) & 1;
        int i8 = b7 & 127;
        byte b8 = paramData[16];
        int i9 = (b8 >> 7) & 1;
        notifyAdvInfoParam.setVid(iBytesToInt).setUid(iBytesToInt2).setPid(iBytesToInt3).setDeviceType((b3 >> 4) & 255).setVersion(b3 & 15).setEdrAddr(strHexDataCovetToAddress).setAction(iByteToInt).setLeftCharging(i3 == 1).setLeftDeviceQuantity(i6).setRightCharging(i7 == 1).setRightDeviceQuantity(i8).setDeviceCharging(i9 == 1).setChargingBinQuantity(b8 & 127).setSeq(CHexConver.byteToInt(paramData[17]));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public static void parseTargetInfo(TargetInfoResponse targetInfoResponse, BasePacket basePacket) {
        int i3;
        String str;
        String str2;
        int iBytesToInt;
        byte[] paramData = basePacket.getParamData();
        if (paramData == null || paramData.length <= 0) {
            return;
        }
        int length = paramData.length;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int i8 = i7 + 2;
            if (i8 > length) {
                JL_Log.i(f6249a, "parseTargetInfo", "" + targetInfoResponse);
                return;
            }
            int iByteToInt = CHexConver.byteToInt(paramData[i7]);
            if (iByteToInt <= 0 || iByteToInt >= length) {
                JL_Log.e(f6249a, "parseTargetInfo", CommonUtil.formatString("data length[%d] over paramDataLen[%d], cast away", Integer.valueOf(iByteToInt), Integer.valueOf(length)));
                return;
            }
            int iByteToInt2 = CHexConver.byteToInt(paramData[i7 + 1]);
            int i9 = iByteToInt - 1;
            byte[] bArr = new byte[i9];
            if (i9 <= 0 || i9 + i7 + 2 > length) {
                i3 = i6;
                if (i9 != 0) {
                    JL_Log.w(f6249a, "parseTargetInfo", "over limit.");
                    return;
                }
                JL_Log.w(f6249a, "parseTargetInfo", "dataBuf is empty.");
            } else {
                System.arraycopy(paramData, i8, bArr, i6, i9);
                i8 = iByteToInt + 1 + i7;
                String str3 = f6249a;
                StringBuilder sbP = a3.n.p(iByteToInt2, "type= ", "\t data=");
                sbP.append(CHexConver.byte2HexStr(bArr, i9));
                JL_Log.d(str3, "parseTargetInfo", sbP.toString());
                if (iByteToInt2 != 0) {
                    if (iByteToInt2 != 1) {
                        int i10 = i6;
                        if (iByteToInt2 != 2) {
                            if (iByteToInt2 == 16) {
                                try {
                                    targetInfoResponse.setName(new String(bArr));
                                } catch (Exception e7) {
                                    e7.printStackTrace();
                                }
                            } else if (iByteToInt2 == 17) {
                                i3 = i10;
                                targetInfoResponse.setBleOnly(bArr[i3] == 1 ? 1 : i3);
                                if (i9 > 6) {
                                    byte[] bArr2 = new byte[6];
                                    System.arraycopy(bArr, 1, bArr2, i3, 6);
                                    targetInfoResponse.setBleAddr(hexDataCovetToAddress(bArr2));
                                }
                            } else if (iByteToInt2 == 19) {
                                byte b3 = bArr[i10];
                                targetInfoResponse.setSupportMD5((b3 & 1) == 1).setGameMode(((b3 >> 1) & 1) == 1);
                            } else if (iByteToInt2 != 31) {
                                switch (iByteToInt2) {
                                    case 4:
                                        if (i9 >= 5) {
                                            byte[] bArr3 = new byte[4];
                                            System.arraycopy(bArr, 0, bArr3, 0, 4);
                                            targetInfoResponse.setFunctionMask(CHexConver.bytesToInt(bArr3)).setCurFunction(bArr[4]);
                                        }
                                        break;
                                    case 5:
                                        i3 = i10;
                                        if (i9 >= 2) {
                                            int iBytesToInt2 = CHexConver.bytesToInt(bArr[i3], bArr[1]);
                                            targetInfoResponse.setVersionCode(iBytesToInt2).setVersionName("V_" + ((iBytesToInt2 >> 12) & 15) + "." + ((iBytesToInt2 >> 8) & 15) + "." + ((iBytesToInt2 >> 4) & 15) + "." + (iBytesToInt2 & 15));
                                        }
                                        break;
                                    case 6:
                                        i3 = i10;
                                        targetInfoResponse.setSdkType(CHexConver.byteToInt(bArr[i3]));
                                        break;
                                    case 7:
                                        if (i9 != 2) {
                                            String strReplace = new String(bArr).replace(ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "").replace(bc.aK, "");
                                            targetInfoResponse.setUbootVersionName(strReplace);
                                            char[] charArray = strReplace.replace(".", "").toCharArray();
                                            if (charArray.length >= 4) {
                                                i3 = 0;
                                                targetInfoResponse.setUbootVersionCode(CHexConver.bytesToInt(CHexConver.decodeHexChar(charArray[0], charArray[1]), CHexConver.decodeHexChar(charArray[2], charArray[3])));
                                            }
                                        } else {
                                            byte[] booleanArray = CHexConver.getBooleanArray(bArr[i10]);
                                            byte[] booleanArray2 = CHexConver.getBooleanArray(bArr[1]);
                                            StringBuilder sb = new StringBuilder();
                                            byte[] bArr4 = new byte[8];
                                            System.arraycopy(booleanArray, i10, bArr4, 4, 4);
                                            sb.append(a(bArr4));
                                            sb.append(".");
                                            System.arraycopy(booleanArray, 4, bArr4, 4, 4);
                                            sb.append(a(bArr4));
                                            sb.append(".");
                                            System.arraycopy(booleanArray2, i10, bArr4, 4, 4);
                                            sb.append(a(bArr4));
                                            sb.append(".");
                                            System.arraycopy(booleanArray2, 4, bArr4, 4, 4);
                                            sb.append(a(bArr4));
                                            targetInfoResponse.setUbootVersionName(sb.toString()).setUbootVersionCode(CHexConver.bytesToInt(bArr[i10], bArr[1]));
                                        }
                                        break;
                                    case 8:
                                        targetInfoResponse.setSupportDoubleBackup(CHexConver.byteToInt(bArr[i10]) == 1 ? 1 : i10);
                                        if (i9 >= 2) {
                                            targetInfoResponse.setNeedBootLoader(CHexConver.byteToInt(bArr[1]) != 1 ? i10 : 1);
                                        }
                                        if (i9 >= 3) {
                                            targetInfoResponse.setSingleBackupOtaWay(CHexConver.byteToInt(bArr[2]));
                                        }
                                        i3 = i10;
                                        break;
                                    case 9:
                                        targetInfoResponse.setMandatoryUpgradeFlag(CHexConver.byteToInt(bArr[i10]));
                                        if (i9 >= 2) {
                                            targetInfoResponse.setRequestOtaFlag(CHexConver.byteToInt(bArr[1]));
                                        }
                                        if (i9 >= 3) {
                                            targetInfoResponse.setExpandMode(CHexConver.byteToInt(bArr[2]));
                                        }
                                        i3 = i10;
                                        break;
                                    case 10:
                                        if (i9 >= 4) {
                                            targetInfoResponse.setVid(CHexConver.bytesToInt(bArr[i10], bArr[1])).setPid(CHexConver.bytesToInt(bArr[2], bArr[3]));
                                            if (i9 >= 6) {
                                                targetInfoResponse.setUid(CHexConver.bytesToInt(bArr[4], bArr[5]));
                                            } else {
                                                targetInfoResponse.setUid(targetInfoResponse.getVid());
                                            }
                                        }
                                        i3 = i10;
                                        break;
                                    case 11:
                                        try {
                                            str2 = new String(bArr);
                                        } catch (Exception e8) {
                                            e8.printStackTrace();
                                            str2 = null;
                                        }
                                        targetInfoResponse.setAuthKey(str2);
                                        i3 = i10;
                                        break;
                                    case 12:
                                        try {
                                            str = new String(bArr);
                                        } catch (Exception e9) {
                                            e9.printStackTrace();
                                            str = null;
                                        }
                                        targetInfoResponse.setProjectCode(str);
                                        i3 = i10;
                                        break;
                                    case 13:
                                        if (i9 >= 2) {
                                            int iBytesToInt3 = CHexConver.bytesToInt(bArr[i10], bArr[1]);
                                            if (iBytesToInt3 > 0) {
                                                targetInfoResponse.setCommunicationMtu(iBytesToInt3).setReceiveMtu(iBytesToInt3);
                                            }
                                            if (i9 >= 4 && (iBytesToInt = CHexConver.bytesToInt(bArr[2], bArr[3])) > 0) {
                                                targetInfoResponse.setReceiveMtu(iBytesToInt3);
                                                targetInfoResponse.setCommunicationMtu(iBytesToInt);
                                            }
                                        }
                                        i3 = i10;
                                        break;
                                    case 14:
                                        targetInfoResponse.setAllowConnectFlag(CHexConver.byteToInt(bArr[i10]));
                                        i3 = i10;
                                        break;
                                    default:
                                        i3 = i10;
                                        break;
                                }
                            } else {
                                try {
                                    targetInfoResponse.setCustomVersionMsg(new String(bArr));
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                }
                            }
                        } else if (i9 >= 6) {
                            byte[] bArr5 = new byte[6];
                            System.arraycopy(bArr, 0, bArr5, 0, 6);
                            targetInfoResponse.setEdrAddr(hexDataCovetToAddress(bArr5));
                            if (i9 >= 8) {
                                targetInfoResponse.setEdrProfile(bArr[6]).setEdrStatus(bArr[7]);
                            }
                        }
                    } else if (i9 >= 3) {
                        targetInfoResponse.setQuantity(CHexConver.byteToInt(bArr[0])).setVolume(bArr[1]).setMaxVol(bArr[2]);
                        if (i9 > 4) {
                            targetInfoResponse.setLowPowerLimit(CHexConver.byteToInt(bArr[4]));
                        }
                    }
                    i3 = 0;
                } else {
                    i3 = i6;
                    byte b5 = bArr[i3];
                    targetInfoResponse.setProtocolVersion("V_" + ((b5 >> 4) & 15) + "." + (b5 & 15));
                }
            }
            i7 = i8;
            i6 = i3;
        }
    }

    public static ArrayList<BasePacket> findPacketData(int i3, byte[] bArr) {
        if (i3 == 0 || bArr == null || bArr.length == 0) {
            return null;
        }
        ArrayList<BasePacket> arrayList = new ArrayList<>();
        byte[] bArrB = b(bArr);
        int length = bArrB.length;
        JL_Log.d(f6249a, "findPacketData", "data : " + CHexConver.byte2HexStr(bArrB));
        int i6 = 0;
        while (i6 < length) {
            int iA = a(bArrB, i6, i3);
            if (iA < f.length) {
                JL_Log.w(f6249a, "findPacketData", "not find head data : ");
                return arrayList;
            }
            JL_Log.i(f6249a, "findPacketData", "prefixIndex = " + iA);
            int iBytesToInt = CHexConver.bytesToInt(bArrB, iA + 2, 2);
            int i7 = iBytesToInt + 4;
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArrB, iA, bArr2, 0, i7);
            BasePacket basePacketC = c(bArr2);
            if (basePacketC != null) {
                arrayList.add(basePacketC);
            }
            i6 = iA + 4 + iBytesToInt + 1;
        }
        return arrayList;
    }

    private static void b(byte[] bArr, int i3, int i6) {
        if (bArr == null || bArr.length <= 0 || i3 < 0 || i6 <= 0 || i3 + i6 > bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[i6];
        f6254g = bArr2;
        System.arraycopy(bArr, i3, bArr2, 0, i6);
        f6255h = i6;
    }

    private static CommandBase a(BasePacket basePacket, CommandBase commandBase) {
        Map<Integer, ICmdHandler> validCommandList;
        ICmdHandler iCmdHandler;
        if (basePacket == null || (validCommandList = Command.getValidCommandList()) == null || (iCmdHandler = validCommandList.get(Integer.valueOf(basePacket.getOpCode()))) == null) {
            return null;
        }
        return iCmdHandler.parseDataToCmd(basePacket, commandBase);
    }

    private static int a(byte[] bArr) {
        if (bArr != null && bArr.length == 8) {
            StringBuilder sb = new StringBuilder();
            for (byte b3 : bArr) {
                sb.append(b3 & 255);
            }
            try {
                return Integer.valueOf(sb.toString(), 2).intValue();
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        return 0;
    }
}
