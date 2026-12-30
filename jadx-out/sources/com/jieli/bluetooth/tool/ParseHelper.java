package com.jieli.bluetooth.tool;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.jieli.bluetooth.bean.base.AttrBean;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.cmdHandler.RcspCmdHandler;
import com.jieli.bluetooth.bean.parameter.NotifyAdvInfoParam;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;
import com.jieli.bluetooth.bean.response.SysInfoResponse;
import com.jieli.bluetooth.bean.response.TargetInfoResponse;
import com.jieli.bluetooth.constant.Command;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.bluetooth.utils.ParseDataUtil;
import com.umeng.analytics.pro.bc;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ParseHelper {
    public static final byte END_FLAG = -17;
    public static final byte PREFIX_FLAG_FIRST = -2;
    public static final byte PREFIX_FLAG_SECOND = -36;
    public static final byte PREFIX_FLAG_THIRD = -70;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f5888a = "ParseHelper";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f5889b = "0123456789ABCDEF".toCharArray();

    public static CommandBase a(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        Map<Integer, ICmdHandler> validCommandList;
        ICmdHandler iCmdHandler;
        if (basePacket == null || (validCommandList = Command.getValidCommandList()) == null || validCommandList.isEmpty() || (iCmdHandler = validCommandList.get(Integer.valueOf(basePacket.getOpCode()))) == null) {
            return null;
        }
        return iCmdHandler.parseDataToCmd(bluetoothDevice, basePacket);
    }

    public static List<ADVInfoResponse.KeySettings> b(byte[] bArr) {
        int i3;
        if (bArr == null || bArr.length < 3) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr2 = new byte[3];
        int i6 = 0;
        while (i6 < bArr.length && (i3 = i6 + 3) <= bArr.length) {
            System.arraycopy(bArr, i6, bArr2, 0, 3);
            ADVInfoResponse.KeySettings keySettings = new ADVInfoResponse.KeySettings();
            keySettings.setKeyNum(CHexConver.byteToInt(bArr2[0]));
            keySettings.setAction(CHexConver.byteToInt(bArr2[1]));
            keySettings.setFunction(CHexConver.byteToInt(bArr2[2]));
            arrayList.add(keySettings);
            i6 = i3;
        }
        return arrayList;
    }

    public static List<ADVInfoResponse.LedSettings> c(byte[] bArr) {
        int i3;
        ArrayList arrayList = null;
        if (bArr != null && bArr.length >= 2) {
            byte[] bArr2 = new byte[2];
            int i6 = 0;
            while (i6 < bArr.length && (i3 = i6 + 2) <= bArr.length) {
                System.arraycopy(bArr, i6, bArr2, 0, 2);
                ADVInfoResponse.LedSettings ledSettings = new ADVInfoResponse.LedSettings();
                ledSettings.setScene(CHexConver.byteToInt(bArr2[0]));
                ledSettings.setEffect(CHexConver.byteToInt(bArr2[1]));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(ledSettings);
                i6 = i3;
            }
        }
        return arrayList;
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

    public static CommandBase convert2Command(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null) {
            return null;
        }
        CommandBase commandBaseA = a(bluetoothDevice, basePacket);
        return commandBaseA != null ? commandBaseA : new RcspCmdHandler().parseDataToCmd(bluetoothDevice, basePacket);
    }

    public static int convertVersionByString(String str) {
        if (!TextUtils.isEmpty(str)) {
            JL_Log.d(f5888a, "convertVersionByString", "version : " + str);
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
                JL_Log.d(f5888a, "convertVersionByString", "versionCode : 0, heightValue : " + CHexConver.byte2HexStr(bArr, 8) + ", lowValue : " + CHexConver.byte2HexStr(bArr2, 8));
                return CHexConver.bytesToInt(bA, bA2);
            }
        }
        return 0;
    }

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i3 = 0; i3 < bArr.length; i3++) {
                char[] cArr = f5889b;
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
            return new byte[0];
        }
        int paramLen = basePacket.getParamLen();
        int i7 = paramLen + 4;
        byte[] bArr = new byte[paramLen + 8];
        byte[] bArr2 = new byte[i7];
        byte[] bArr3 = new byte[2];
        bArr3[0] = 0;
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
                i6 = paramLen - i3;
                System.arraycopy(basePacket.getParamData(), 0, bArr4, i3, i6);
                i3 += i6;
            }
        }
        if (i3 != paramLen) {
            JL_Log.w(f5888a, "packSendBasePacket", "param data is error. index : " + i3 + ", paramLen : " + paramLen);
            return new byte[0];
        }
        System.arraycopy(bArr3, 0, bArr2, 0, 2);
        System.arraycopy(bArrInt2byte2, 0, bArr2, 2, 2);
        System.arraycopy(bArr4, 0, bArr2, 4, paramLen);
        System.arraycopy(new byte[]{-2, -36, -70}, 0, bArr, 0, 3);
        System.arraycopy(bArr2, 0, bArr, 3, i7);
        System.arraycopy(new byte[]{-17}, 0, bArr, paramLen + 7, 1);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        byte[] bArrArray = byteBufferWrap.array();
        JL_Log.d(f5888a, "packSendBasePacket", CommonUtil.formatString("opCode : %s, sn : %s", CommonUtil.formatInt(basePacket.getOpCode()), CommonUtil.formatInt(basePacket.getOpCodeSn())));
        return bArrArray;
    }

    public static void parseADVInfo(BluetoothDevice bluetoothDevice, ADVInfoResponse aDVInfoResponse, BasePacket basePacket) {
        byte[] paramData = basePacket.getParamData();
        if (paramData == null || paramData.length <= 0) {
            return;
        }
        int length = paramData.length;
        int i3 = 0;
        while (true) {
            int i6 = i3 + 2;
            if (i6 > length) {
                return;
            }
            int iByteToInt = CHexConver.byteToInt(paramData[i3]);
            if (iByteToInt <= 0 || iByteToInt >= a(bluetoothDevice)) {
                JL_Log.i(f5888a, "parseADVInfo", CommonUtil.formatString("data length(%d) over mtu(%d), cast away", Integer.valueOf(iByteToInt), Integer.valueOf(a(bluetoothDevice))));
                return;
            }
            int iByteToInt2 = CHexConver.byteToInt(paramData[i3 + 1]);
            int i7 = iByteToInt - 1;
            byte[] bArr = new byte[i7];
            if (i7 > 0 && i7 + i3 + 2 <= length) {
                System.arraycopy(paramData, i6, bArr, 0, i7);
                i3 += iByteToInt + 1;
                String str = f5888a;
                StringBuilder sbP = n.p(iByteToInt2, "type = ", ", value = ");
                sbP.append(CHexConver.byte2HexStr(bArr));
                JL_Log.d(str, "parseADVInfo", sbP.toString());
                if (aDVInfoResponse == null) {
                    aDVInfoResponse = new ADVInfoResponse();
                }
                switch (iByteToInt2) {
                    case 0:
                        byte b3 = bArr[0];
                        int i8 = (b3 >> 7) & 1;
                        int i9 = b3 & 127;
                        aDVInfoResponse.setLeftCharging(i8 == 1);
                        aDVInfoResponse.setLeftDeviceQuantity(i9);
                        if (i7 >= 2) {
                            byte b5 = bArr[1];
                            int i10 = (b5 >> 7) & 1;
                            int i11 = b5 & 127;
                            aDVInfoResponse.setRightCharging(i10 == 1);
                            aDVInfoResponse.setRightDeviceQuantity(i11);
                            if (i7 >= 3) {
                                byte b7 = bArr[2];
                                int i12 = (b7 >> 7) & 1;
                                int i13 = b7 & 127;
                                aDVInfoResponse.setDeviceCharging(i12 == 1);
                                aDVInfoResponse.setChargingBinQuantity(i13);
                            }
                        }
                        break;
                    case 1:
                        try {
                            aDVInfoResponse.setDeviceName(new String(bArr));
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                        break;
                    case 2:
                        aDVInfoResponse.setKeySettingsList(b(bArr));
                        break;
                    case 3:
                        aDVInfoResponse.setLedSettingsList(c(bArr));
                        break;
                    case 4:
                        aDVInfoResponse.setMicChannel(CHexConver.byteToInt(bArr[0]));
                        break;
                    case 5:
                        aDVInfoResponse.setWorkModel(CHexConver.byteToInt(bArr[0]));
                        break;
                    case 6:
                        if (i7 >= 6) {
                            int iBytesToInt = CHexConver.bytesToInt(bArr[0], bArr[1]);
                            int iBytesToInt2 = CHexConver.bytesToInt(bArr[2], bArr[3]);
                            int iBytesToInt3 = CHexConver.bytesToInt(bArr[4], bArr[5]);
                            aDVInfoResponse.setVid(iBytesToInt);
                            aDVInfoResponse.setUid(iBytesToInt2);
                            aDVInfoResponse.setPid(iBytesToInt3);
                        }
                        break;
                    case 7:
                    default:
                        JL_Log.i(str, "parseADVInfo", "unknown type = " + iByteToInt2);
                        break;
                    case 8:
                        aDVInfoResponse.setInEarSettings(CHexConver.byteToInt(paramData[0]));
                        break;
                    case 9:
                        try {
                            aDVInfoResponse.setLanguage(new String(bArr));
                        } catch (Exception e8) {
                            e8.printStackTrace();
                        }
                        break;
                    case 10:
                        if (i7 >= 4) {
                            int iBytesToInt4 = CHexConver.bytesToInt(bArr, 0, 4);
                            ArrayList arrayList = new ArrayList();
                            for (int i14 = 0; i14 < 32; i14++) {
                                if (((iBytesToInt4 >> i14) & 1) == 1) {
                                    arrayList.add(Integer.valueOf(i14));
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                byte[] bArr2 = new byte[arrayList.size()];
                                for (int i15 = 0; i15 < arrayList.size(); i15++) {
                                    Integer num = (Integer) arrayList.get(i15);
                                    if (num != null) {
                                        bArr2[i15] = num.byteValue();
                                    }
                                }
                                aDVInfoResponse.setModes(bArr2);
                            }
                        }
                        break;
                }
            } else if (i7 != 0) {
                JL_Log.d(f5888a, "parseADVInfo", "over limit.");
                return;
            } else {
                JL_Log.d(f5888a, "parseADVInfo", "data is empty.");
                i3 = i6;
            }
        }
    }

    public static void parseNotifyADVInfo(NotifyAdvInfoParam notifyAdvInfoParam, BasePacket basePacket) {
        if (basePacket == null) {
            return;
        }
        int data = notifyAdvInfoParam.parseData(basePacket.getParamData());
        JL_Log.d(f5888a, "parseNotifyADVInfo", "size : " + data);
    }

    public static void parseSysInfo(SysInfoResponse sysInfoResponse, BasePacket basePacket) {
        byte[] paramData = basePacket.getParamData();
        if (paramData == null || sysInfoResponse == null || paramData.length <= 0) {
            return;
        }
        byte b3 = paramData[0];
        if (paramData.length > 1) {
            int length = paramData.length - 1;
            byte[] bArr = new byte[length];
            System.arraycopy(paramData, 1, bArr, 0, length);
            List<AttrBean> listCoverParamDataToAttrBeans = ParseDataUtil.coverParamDataToAttrBeans(bArr);
            sysInfoResponse.setFunction(b3);
            sysInfoResponse.setAttrs(listCoverParamDataToAttrBeans);
        }
    }

    public static void parseTargetInfo(BluetoothDevice bluetoothDevice, TargetInfoResponse targetInfoResponse, BasePacket basePacket) {
        byte[] paramData = basePacket.getParamData();
        if (paramData == null || paramData.length == 0) {
            return;
        }
        targetInfoResponse.parseData(paramData);
        DeviceStatusManager.getInstance().updateDeviceMaxCommunicationMtu(bluetoothDevice, targetInfoResponse.getSendMtu());
        DeviceStatusManager.getInstance().updateDeviceMaxReceiveMtu(bluetoothDevice, targetInfoResponse.getReceiveMtu());
    }

    public static int setDeviceMaxReceiveMtu(BluetoothDevice bluetoothDevice) {
        return DeviceStatusManager.getInstance().getMaxReceiveMtu(bluetoothDevice);
    }

    public static int a(BluetoothDevice bluetoothDevice) {
        return DeviceStatusManager.getInstance().getMaxCommunicationMtu(bluetoothDevice);
    }

    public static int a(byte[] bArr) {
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
