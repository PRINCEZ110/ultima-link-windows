package com.jieli.bluetooth.utils;

import android.text.TextUtils;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.base.AttrBean;
import com.jieli.bluetooth.tool.ParseHelper;
import com.jieli.bt.decryption.HashDecryption;
import com.jieli.filebrowse.FileBrowseUtil;
import com.jieli.filebrowse.bean.SDCardBean;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ParseDataUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6029a = "ParseDataUtil";

    public static BleScanMessage a(int i3, byte[] bArr, byte[] bArr2) {
        if (i3 == 2) {
            return b(bArr);
        }
        if (i3 != 3) {
            return null;
        }
        return c(bArr2);
    }

    public static BleScanMessage b(byte[] bArr) {
        int iByteToInt;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        int length = bArr.length;
        BleScanMessage bleScanMessage = null;
        int i3 = 0;
        while (true) {
            int i6 = i3 + 2;
            if (i6 > length || (iByteToInt = CHexConver.byteToInt(bArr[i3])) <= 0) {
                break;
            }
            int iByteToInt2 = CHexConver.byteToInt(bArr[i3 + 1]);
            int i7 = iByteToInt - 1;
            byte[] bArr2 = new byte[i7];
            if (i7 <= 0 || i7 + i3 + 2 > length) {
                return null;
            }
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            i3 += iByteToInt + 1;
            if (bleScanMessage == null) {
                bleScanMessage = new BleScanMessage();
            }
            if (iByteToInt2 != 0) {
                if (iByteToInt2 != 3) {
                    if (iByteToInt2 == 4 && i7 >= 6) {
                        byte[] bArr3 = new byte[6];
                        System.arraycopy(bArr2, 0, bArr3, 0, 6);
                        bleScanMessage.setEdrAddr(ParseHelper.hexDataCovetToAddress(bArr3));
                        if (i7 >= 7) {
                            bleScanMessage.setEdrStatus(CHexConver.byteToInt(bArr2[6]));
                            if (i7 >= 8) {
                                byte b3 = bArr2[7];
                                int i8 = (b3 >> 7) & 1;
                                int i9 = b3 & 127;
                                bleScanMessage.setLeftCharging(i8 == 1);
                                bleScanMessage.setLeftDeviceQuantity(i9);
                            }
                        }
                    }
                } else if (i7 >= 3) {
                    bleScanMessage.setPid(CHexConver.bytesToInt(bArr2[1], bArr2[0]));
                    bleScanMessage.setShowDialog(CHexConver.byteToInt(bArr2[2]) == 1);
                }
            } else {
                bleScanMessage.setFlagContent(new String(bArr2));
            }
        }
        return bleScanMessage;
    }

    public static BleScanMessage c(byte[] bArr) {
        if (bArr == null || bArr.length < 7) {
            return null;
        }
        byte[] bArr2 = new byte[2];
        ByteBuffer byteBuffer = ByteBuffer.wrap(bArr).get(bArr2);
        int iBytesToInt = CHexConver.bytesToInt(bArr2[1], bArr2[0]);
        ByteBuffer byteBuffer2 = byteBuffer.get(bArr2);
        int iBytesToInt2 = CHexConver.bytesToInt(bArr2[1], bArr2[0]);
        ByteBuffer byteBuffer3 = byteBuffer2.get(bArr2);
        int iBytesToInt3 = CHexConver.bytesToInt(bArr2[1], bArr2[0]);
        byte b3 = byteBuffer3.get();
        BleScanMessage showDialog = new BleScanMessage().setRawData(bArr).setVid(iBytesToInt).setUid(iBytesToInt2).setPid(iBytesToInt3).setDeviceType((b3 >> 4) & 255).setVersion(b3 & 15).setShowDialog(true);
        if (bArr.length > 7) {
            return a(bArr, showDialog);
        }
        return null;
    }

    public static List<SDCardBean> coverAttrBeanDataToSdCardBean(byte[] bArr) {
        int i3;
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length >= 15) {
            for (int i6 = 0; i6 < 5; i6++) {
                SDCardBean sDCardBean = new SDCardBean();
                sDCardBean.setIndex(i6);
                sDCardBean.setName(FileBrowseUtil.getDevName(i6));
                if (i6 == 0) {
                    i3 = 1;
                } else {
                    i3 = 3;
                    if (i6 == 3) {
                        i3 = 2;
                    } else if (i6 != 4) {
                        i3 = 0;
                    }
                }
                sDCardBean.setType(i3);
                sDCardBean.setOnline(((bArr[0] >> i6) & 1) == 1);
                if (i6 < 4) {
                    byte[] bArr2 = new byte[4];
                    System.arraycopy(bArr, (i6 * 4) + 1, bArr2, 0, 4);
                    sDCardBean.setDevHandler(CHexConver.bytesToInt(bArr2));
                }
                arrayList.add(sDCardBean);
            }
        }
        return arrayList;
    }

    public static List<AttrBean> coverParamDataToAttrBeans(byte[] bArr) {
        AttrBean attrBean;
        int data;
        if (bArr == null || bArr.length == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < bArr.length && (data = (attrBean = new AttrBean()).parseData(Arrays.copyOfRange(bArr, i3, bArr.length))) > 0) {
            arrayList.add(attrBean);
            i3 += data;
        }
        return arrayList;
    }

    public static BleScanMessage d(byte[] bArr, BleScanMessage bleScanMessage) {
        if (bArr.length < 10) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.get(new byte[7]);
        byte b3 = byteBufferWrap.get();
        boolean zCheckBitValue = CHexConver.checkBitValue(b3, 7);
        int i3 = b3 & 127;
        if (i3 > 100) {
            i3 = 100;
        }
        byte b5 = byteBufferWrap.get();
        boolean zCheckBitValue2 = CHexConver.checkBitValue(b5, 7);
        int i6 = b5 & 127;
        int i7 = i6 <= 100 ? i6 : 100;
        byte b7 = byteBufferWrap.get();
        bleScanMessage.setTwsFlag((b7 >> 7) & 1).setMainDevFlag((b7 >> 6) & 1).setEnableConnect(((b7 >> 5) & 1) == 1).setAction(b7 & 15).setLeftCharging(zCheckBitValue).setLeftDeviceQuantity(i3).setRightCharging(zCheckBitValue2).setRightDeviceQuantity(i7);
        return bleScanMessage;
    }

    public static BleScanMessage e(byte[] bArr, BleScanMessage bleScanMessage) {
        if (bArr.length < 14) {
            return null;
        }
        byte[] bArr2 = new byte[6];
        System.arraycopy(bArr, 7, bArr2, 0, 6);
        bleScanMessage.setEdrAddr(ParseHelper.hexDataCovetToAddress(bArr2));
        int i3 = bArr[13];
        bleScanMessage.setConnectWay((i3 >> 7) & 1);
        bleScanMessage.setAction(i3 & 15);
        return bleScanMessage;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a3 A[RETURN] */
    public static BleScanMessage isFilterBleDevice(BluetoothOption bluetoothOption, byte[] bArr) {
        char c2;
        if (bluetoothOption != null && bArr != null && bArr.length > 0) {
            int length = bArr.length;
            int i3 = 0;
            while (true) {
                int i6 = i3 + 2;
                if (i6 > length) {
                    break;
                }
                int iByteToInt = CHexConver.byteToInt(bArr[i3]);
                if (iByteToInt == 0) {
                    i3++;
                } else {
                    if (iByteToInt < 1 || iByteToInt >= length - i3) {
                        break;
                    }
                    int i7 = i3 + 1;
                    if (CHexConver.byteToInt(bArr[i7]) == 255) {
                        if (i7 + iByteToInt <= length) {
                            int i8 = iByteToInt - 1;
                            byte[] bArr2 = new byte[i8];
                            System.arraycopy(bArr, i6, bArr2, 0, i8);
                            if (i8 <= 2) {
                                break;
                            }
                            byte[] bArr3 = new byte[2];
                            System.arraycopy(bArr2, 0, bArr3, 0, 2);
                            int iBytesToInt = CHexConver.bytesToInt(bArr3[1], bArr3[0]);
                            int i9 = iByteToInt - 3;
                            byte[] bArr4 = new byte[i9];
                            System.arraycopy(bArr2, 2, bArr4, 0, i9);
                            BleScanMessage withOTAFlagFilter = parseWithOTAFlagFilter(bArr2, bluetoothOption.getOtaScanFilterData());
                            if (withOTAFlagFilter == null) {
                                int bleScanStrategy = bluetoothOption.getBleScanStrategy();
                                if (bleScanStrategy != 1) {
                                    if (bleScanStrategy == 2) {
                                        withOTAFlagFilter = a(2, bArr4, bArr2);
                                    } else if (bleScanStrategy == 3) {
                                        withOTAFlagFilter = a(3, bArr4, bArr2);
                                        c2 = 3;
                                    }
                                    c2 = 2;
                                } else {
                                    withOTAFlagFilter = a(3, bArr4, bArr2);
                                    if (withOTAFlagFilter == null) {
                                        withOTAFlagFilter = a(2, bArr4, bArr2);
                                        c2 = 2;
                                    } else {
                                        c2 = 3;
                                    }
                                }
                                if (withOTAFlagFilter == null) {
                                    break;
                                }
                                if (c2 != 2) {
                                    if (c2 != 3) {
                                        break;
                                    }
                                    return withOTAFlagFilter;
                                }
                                withOTAFlagFilter.setVid(iBytesToInt);
                                String flagContent = withOTAFlagFilter.getFlagContent();
                                if (TextUtils.isEmpty(flagContent) || !flagContent.equals(bluetoothOption.getScanFilterData())) {
                                    break;
                                }
                                return withOTAFlagFilter;
                            }
                            return withOTAFlagFilter;
                        }
                        JL_Log.e(f6029a, "isFilterBleDevice", "totalLen is error.");
                        return null;
                    }
                    i3 += iByteToInt + 1;
                }
            }
        }
        return null;
    }

    public static byte[] packLTVPacket(int i3, byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i6 = length + 1;
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = CHexConver.intToByte(i6);
        bArr2[1] = CHexConver.intToByte(i3);
        System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
        return bArr2;
    }

    public static BleScanMessage parseOTAFlagFilterWithBroad(byte[] bArr, String str) {
        BleScanMessage withOTAFlagFilter = null;
        if (bArr != null && bArr.length > 2) {
            int i3 = 0;
            while (true) {
                int i6 = i3 + 2;
                if (i6 <= bArr.length) {
                    int iByteToInt = CHexConver.byteToInt(bArr[i3]);
                    if (iByteToInt != 0) {
                        if (iByteToInt < 1) {
                            break;
                        }
                        int i7 = i3 + 1;
                        if (i7 + iByteToInt >= bArr.length) {
                            break;
                        }
                        if (CHexConver.byteToInt(bArr[i7]) == 255) {
                            int i8 = iByteToInt - 1;
                            byte[] bArr2 = new byte[i8];
                            System.arraycopy(bArr, i6, bArr2, 0, i8);
                            withOTAFlagFilter = parseWithOTAFlagFilter(bArr2, str);
                            if (withOTAFlagFilter != null) {
                                return withOTAFlagFilter;
                            }
                        }
                        i3 += iByteToInt + 1;
                    } else {
                        i3++;
                    }
                } else {
                    break;
                }
            }
        }
        return withOTAFlagFilter;
    }

    public static BleScanMessage parseWithOTAFlagFilter(byte[] bArr, String str) {
        if (bArr == null || str == null || str.isEmpty() || bArr.length <= str.getBytes().length + 2) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        short s4 = byteBufferWrap.getShort();
        byte[] bArr2 = new byte[str.getBytes().length];
        ByteBuffer byteBuffer = byteBufferWrap.get(bArr2);
        if (!Arrays.equals(d(bArr2), str.getBytes())) {
            return null;
        }
        int iByteToInt = CHexConver.byteToInt(byteBuffer.get());
        if (iByteToInt == 0) {
            byte[] bArr3 = new byte[6];
            ByteBuffer byteBuffer2 = byteBuffer.get(bArr3);
            String strHexDataCovetToAddress = ParseHelper.hexDataCovetToAddress(d(bArr3));
            byte[] bArr4 = new byte[byteBuffer2.remaining()];
            byteBuffer2.get(bArr4);
            return new BleScanMessage().setOTA(true).setVid(s4).setOtaADVVersion(iByteToInt).setOtaBleAddress(strHexDataCovetToAddress).setOtaADVReserve(bArr4);
        }
        if (iByteToInt != 1) {
            JL_Log.i(f6029a, "parseWithOTAFlagFilter", "Not support version : " + iByteToInt);
            return null;
        }
        byte[] bArr5 = new byte[6];
        ByteBuffer byteBuffer3 = byteBuffer.get(bArr5);
        String strHexDataCovetToAddress2 = ParseHelper.hexDataCovetToAddress(d(bArr5));
        short s6 = byteBuffer3.getShort();
        short s7 = byteBuffer3.getShort();
        byte b3 = byteBuffer3.get();
        int iByteToInt2 = CHexConver.byteToInt(byteBuffer3.get());
        byte[] bArr6 = new byte[byteBuffer3.remaining()];
        byteBuffer3.get(bArr6);
        return new BleScanMessage().setOTA(true).setOtaADVVersion(iByteToInt).setOtaBleAddress(strHexDataCovetToAddress2).setVid(s4).setUid(s6).setPid(s7).setDeviceType((b3 >> 4) & 255).setVersion(b3 & 15).setLeftDeviceQuantity(iByteToInt2).setOtaADVReserve(bArr6);
    }

    public static BleScanMessage a(byte[] bArr, BleScanMessage bleScanMessage) {
        if (bArr == null || bleScanMessage == null) {
            return null;
        }
        switch (bleScanMessage.getDeviceType()) {
            case 0:
            case 2:
            case 4:
            case 6:
                return c(bArr, bleScanMessage);
            case 1:
                return b(bArr, bleScanMessage);
            case 3:
                return d(bArr, bleScanMessage);
            case 5:
                return e(bArr, bleScanMessage);
            default:
                return null;
        }
    }

    public static byte[] a(byte[] bArr) {
        if (bArr != null && bArr.length >= 17) {
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArr, 0, bArr2, 0, 16);
            byte[] bArr3 = new byte[4];
            System.arraycopy(bArr, 13, bArr3, 0, 4);
            return a(bArr2, bArr3);
        }
        return new byte[0];
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[16];
        HashDecryption.decrypt(bArr, bArr.length, bArr2, bArr2.length, bArr3);
        byte[] bArr4 = new byte[8];
        int i3 = 0;
        while (i3 < 8) {
            int i6 = i3 + 1;
            bArr4[i3] = bArr3[i3 + i6];
            i3 = i6;
        }
        return bArr4;
    }

    public static byte[] d(byte[] bArr) {
        if (bArr == null || bArr.length <= 1) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr2[i3] = bArr[(bArr.length - i3) - 1];
        }
        return bArr2;
    }

    public static BleScanMessage b(byte[] bArr, BleScanMessage bleScanMessage) {
        if (bleScanMessage == null || (bleScanMessage.getVersion() == 0 && bArr.length < 29)) {
            return null;
        }
        if ((bleScanMessage.getVersion() == 1 && bArr.length < 18) || bleScanMessage.getVersion() > 1) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.get(new byte[7]);
        byte[] bArr2 = new byte[6];
        ByteBuffer byteBuffer = byteBufferWrap.get(bArr2);
        String strHexDataCovetToAddress = ParseHelper.hexDataCovetToAddress(bArr2);
        byte b3 = byteBuffer.get();
        int i3 = (b3 >> 7) & 1;
        int i6 = (b3 >> 6) & 1;
        int i7 = b3 & 15;
        byte b5 = byteBuffer.get();
        boolean zCheckBitValue = CHexConver.checkBitValue(b5, 7);
        int i8 = b5 & 127;
        if (i8 > 100) {
            i8 = 100;
        }
        byte b7 = byteBuffer.get();
        boolean zCheckBitValue2 = CHexConver.checkBitValue(b7, 7);
        int i9 = b7 & 127;
        if (i9 > 100) {
            i9 = 100;
        }
        byte b8 = byteBuffer.get();
        boolean zCheckBitValue3 = CHexConver.checkBitValue(b8, 7);
        int i10 = b8 & 127;
        int i11 = i10 <= 100 ? i10 : 100;
        int iByteToInt = CHexConver.byteToInt(byteBuffer.get());
        if (bleScanMessage.getVersion() == 0) {
            int i12 = 1 & (byteBuffer.get() >> 7);
            byte[] bArr3 = new byte[8];
            byteBuffer.get(new byte[2]).get(bArr3).rewind();
            if (!Arrays.equals(bArr3, a(bArr))) {
                return null;
            }
            bleScanMessage.setEdrAddr(strHexDataCovetToAddress).setSeq(iByteToInt).setTwsFlag(i3).setChargingBinStatus(i6).setAction(i7).setEdrStatus(i7).setLeftCharging(zCheckBitValue).setLeftDeviceQuantity(i8).setRightCharging(zCheckBitValue2).setRightDeviceQuantity(i9).setDeviceCharging(zCheckBitValue3).setChargingBinQuantity(i11).setChargingBinMode(i12).setHash(bArr3);
            return bleScanMessage;
        }
        byteBuffer.rewind();
        bleScanMessage.setEdrAddr(strHexDataCovetToAddress).setSeq(iByteToInt).setTwsFlag(i3).setChargingBinStatus(i6).setAction(i7).setEdrStatus(i7).setLeftCharging(zCheckBitValue).setLeftDeviceQuantity(i8).setRightCharging(zCheckBitValue2).setRightDeviceQuantity(i9).setDeviceCharging(zCheckBitValue3).setChargingBinQuantity(i11);
        return bleScanMessage;
    }

    public static BleScanMessage c(byte[] bArr, BleScanMessage bleScanMessage) {
        BleScanMessage bleScanMessage2;
        int i3;
        byte[] bArr2;
        int iByteToInt;
        byte[] byteArray;
        String strHexDataCovetToAddress;
        int iByteToInt2;
        byte[] bArr3;
        boolean zEquals;
        int i6;
        boolean zCheckBitValue;
        int i7;
        int i8;
        boolean zCheckBitValue2;
        boolean zCheckBitValue3;
        int i9;
        boolean zCheckBitValue4;
        boolean zCheckBitValue5;
        boolean zCheckBitValue6;
        if (bleScanMessage == null || bArr.length < 16) {
            return null;
        }
        int version = bleScanMessage.getVersion();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.get(new byte[7]);
        if (version < 6) {
            if (bArr.length < 20) {
                return null;
            }
            byte[] bArr4 = new byte[6];
            ByteBuffer byteBuffer = byteBufferWrap.get(bArr4);
            strHexDataCovetToAddress = ParseHelper.hexDataCovetToAddress(bArr4);
            iByteToInt2 = CHexConver.byteToInt(byteBuffer.get());
            bArr2 = new byte[3];
            byteBuffer.get(bArr2);
            iByteToInt = CHexConver.byteToInt(byteBuffer.get());
            byteArray = new byte[1];
            if (version != 0) {
                byteArray[0] = byteBuffer.get();
            }
            bleScanMessage2 = null;
            i3 = 1;
            if (bArr.length < 29) {
                return null;
            }
            int iRemaining = byteBuffer.remaining() - 8;
            ByteBuffer byteBuffer2 = byteBuffer.get(iRemaining >= 0 ? new byte[iRemaining] : new byte[0]);
            bArr3 = new byte[8];
            byteBuffer2.get(bArr3).rewind();
            zEquals = Arrays.equals(bArr3, a(bArr));
        } else {
            bleScanMessage2 = null;
            i3 = 1;
            byte b3 = byteBufferWrap.get();
            int i10 = b3 & 15;
            int i11 = (b3 >> 4) & 15;
            byte[] bArr5 = new byte[6];
            byteBufferWrap.get(bArr5);
            String strHexDataCovetToAddress2 = ParseHelper.hexDataCovetToAddress(bArr5);
            if (byteBufferWrap.remaining() < i11 + 1) {
                return null;
            }
            bArr2 = new byte[i11];
            byteBufferWrap.get(bArr2);
            iByteToInt = CHexConver.byteToInt(byteBufferWrap.get());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (byteBufferWrap.hasRemaining()) {
                byte b5 = byteBufferWrap.get();
                byteArrayOutputStream.write(b5);
                if (!CHexConver.checkBitValue(b5, 7)) {
                    break;
                }
            }
            byteArray = byteArrayOutputStream.toByteArray();
            boolean z4 = byteArray.length > 0 && CHexConver.checkBitValue(byteArray[0], 0);
            boolean z6 = !z4;
            if (z4) {
                byte[] bArr6 = new byte[8];
                if (byteBufferWrap.remaining() < 8) {
                    return null;
                }
                byteBufferWrap.get(bArr6);
                byte[] bArr7 = new byte[16];
                System.arraycopy(bArr, 0, bArr7, 0, 16);
                byte[] bArr8 = new byte[4];
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byteArrayOutputStream2.write(i10);
                    byteArrayOutputStream2.write(bArr2);
                    byteArrayOutputStream2.write(iByteToInt);
                } catch (IOException unused) {
                }
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                System.arraycopy(byteArray2, 0, bArr8, 0, Math.min(byteArray2.length, 4));
                zEquals = Arrays.equals(bArr6, a(bArr7, bArr8));
                bArr3 = bArr6;
                strHexDataCovetToAddress = strHexDataCovetToAddress2;
                iByteToInt2 = i10;
            } else {
                strHexDataCovetToAddress = strHexDataCovetToAddress2;
                iByteToInt2 = i10;
                bArr3 = null;
                zEquals = z6;
            }
        }
        if (!zEquals) {
            return bleScanMessage2;
        }
        int length = bArr2.length;
        if (length >= 3) {
            i6 = 7;
            zCheckBitValue = CHexConver.checkBitValue(bArr2[2], 7);
            i7 = bArr2[2] & 127;
        } else {
            i6 = 7;
            zCheckBitValue = false;
            i7 = 0;
        }
        if (length >= 2) {
            zCheckBitValue2 = CHexConver.checkBitValue(bArr2[i3], i6);
            i8 = bArr2[i3] & 127;
        } else {
            i8 = 0;
            zCheckBitValue2 = false;
        }
        if (length >= i3) {
            zCheckBitValue3 = CHexConver.checkBitValue(bArr2[0], i6);
            i9 = bArr2[0] & 127;
        } else {
            zCheckBitValue3 = false;
            i9 = 0;
        }
        bleScanMessage.setEdrAddr(strHexDataCovetToAddress).setSeq(iByteToInt).setAction(iByteToInt2).setEdrStatus(iByteToInt2).setLeftCharging(zCheckBitValue3).setLeftDeviceQuantity(i9).setRightCharging(zCheckBitValue2).setRightDeviceQuantity(i8).setDeviceCharging(zCheckBitValue).setChargingBinQuantity(i7).setHash(bArr3);
        if (version == 1) {
            byte b7 = byteArray[0];
            bleScanMessage.setEnableConnect(CHexConver.checkBitValue(b7, 0)).setSupportChargingCase(CHexConver.checkBitValue(b7, 1));
        } else if (version == 2 || version == 3 || version == 4) {
            byte b8 = byteArray[0];
            bleScanMessage.setConnectWay(CHexConver.checkBitValue(b8, 0) ? 1 : 0).setSupportChargingCase(CHexConver.checkBitValue(b8, 1)).setSupportLeAudio(CHexConver.checkBitValue(b8, 2)).setLeAudioConnected(CHexConver.checkBitValue(b8, 3)).setReuseLeAudioAddress(CHexConver.checkBitValue(b8, 4));
        } else if (version != 5) {
            int i12 = byteArray.length > 0 ? (byteArray[0] >> 1) & 7 : 0;
            if (byteArray.length > 1) {
                byte b9 = byteArray[1];
                zCheckBitValue6 = CHexConver.checkBitValue(b9, 0);
                zCheckBitValue4 = CHexConver.checkBitValue(b9, 1);
                zCheckBitValue5 = CHexConver.checkBitValue(b9, 2);
            } else {
                zCheckBitValue4 = false;
                zCheckBitValue5 = false;
                zCheckBitValue6 = false;
            }
            bleScanMessage.setConnectWay(i12).setSupportLeAudio(zCheckBitValue6).setLeAudioConnected(zCheckBitValue4).setReuseLeAudioAddress(zCheckBitValue5);
        } else {
            bleScanMessage.setConnectWay((byteArray[0] >> 4) & 15);
        }
        return bleScanMessage;
    }
}
