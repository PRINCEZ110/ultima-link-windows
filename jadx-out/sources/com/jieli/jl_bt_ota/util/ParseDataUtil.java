package com.jieli.jl_bt_ota.util;

import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ParseDataUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f6325a = "ParseDataUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f6326b = "0123456789ABCDEF".toCharArray();

    static {
        System.loadLibrary(BluetoothConstant.JL_AUTH);
    }

    private static byte[] a(byte[] bArr) {
        if (bArr == null || bArr.length <= 1) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr2[i3] = bArr[(bArr.length - i3) - 1];
        }
        return bArr2;
    }

    public static int filterFile(byte[] bArr, int i3, int i6) {
        return nativeFilterFile(bArr, i3, i6, 0);
    }

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i3 = 0; i3 < bArr.length; i3++) {
                char[] cArr = f6326b;
                sb.append(cArr[(bArr[i3] & 255) >> 4]);
                sb.append(cArr[bArr[i3] & 15]);
                if (i3 != bArr.length - 1) {
                    sb.append(":");
                }
            }
        }
        return sb.toString();
    }

    private static native int nativeFilterFile(byte[] bArr, int i3, int i6, int i7);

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
        if (bArr == null || str == null || str.length() == 0 || bArr.length <= str.getBytes().length + 2) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        short s4 = byteBufferWrap.getShort();
        byte[] bArr2 = new byte[str.getBytes().length];
        ByteBuffer byteBuffer = byteBufferWrap.get(bArr2);
        byte[] bArrA = a(bArr2);
        if (!Arrays.equals(bArrA, str.getBytes())) {
            JL_Log.i(f6325a, CommonUtil.formatString("parseWithOTAFlagFilter :: flag not match. adv flag : %s, flag : %s", CHexConver.byte2HexStr(bArrA), CHexConver.byte2HexStr(str.getBytes())));
            return null;
        }
        int iByteToInt = CHexConver.byteToInt(byteBuffer.get());
        if (iByteToInt != 1) {
            byte[] bArr3 = new byte[6];
            ByteBuffer byteBuffer2 = byteBuffer.get(bArr3);
            String strHexDataCovetToAddress = hexDataCovetToAddress(a(bArr3));
            byteBuffer2.get(new byte[byteBuffer2.remaining()]);
            return new BleScanMessage().setVid(s4).setOTA(true).setIdentify(str).setVersion(iByteToInt).setOldBleAddress(strHexDataCovetToAddress);
        }
        byte[] bArr4 = new byte[6];
        ByteBuffer byteBuffer3 = byteBuffer.get(bArr4);
        String strHexDataCovetToAddress2 = hexDataCovetToAddress(a(bArr4));
        short s6 = byteBuffer3.getShort();
        short s7 = byteBuffer3.getShort();
        byte b3 = byteBuffer3.get();
        int iByteToInt2 = CHexConver.byteToInt(byteBuffer3.get());
        byteBuffer3.get(new byte[byteBuffer3.remaining()]);
        return new BleScanMessage().setOTA(true).setIdentify(str).setVersion(iByteToInt).setOldBleAddress(strHexDataCovetToAddress2).setVid(s4).setUid(s6).setPid(s7).setDeviceType((b3 >> 4) & 255).setDeviceVersion(b3 & 15).setBattery(iByteToInt2);
    }
}
