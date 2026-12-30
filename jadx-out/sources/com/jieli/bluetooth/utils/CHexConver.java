package com.jieli.bluetooth.utils;

import a3.n;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class CHexConver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6008a = "0123456789ABCDEF";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f6009b = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6010c = 17;

    public static String a(char c2) {
        if (c2 == '0') {
            return "0000";
        }
        if (c2 == '1') {
            return "0001";
        }
        if (c2 == '2') {
            return "0010";
        }
        if (c2 == '3') {
            return "0011";
        }
        if (c2 == '4') {
            return "0100";
        }
        if (c2 == '5') {
            return "0101";
        }
        if (c2 == '6') {
            return "0110";
        }
        if (c2 == '7') {
            return "0111";
        }
        if (c2 == '8') {
            return "1000";
        }
        if (c2 == '9') {
            return "1001";
        }
        if (c2 == 'A' || c2 == 'a') {
            return "1010";
        }
        if (c2 == 'B' || c2 == 'b') {
            return "1011";
        }
        if (c2 == 'C' || c2 == 'c') {
            return "1100";
        }
        if (c2 == 'D' || c2 == 'd') {
            return "1101";
        }
        if (c2 == 'E' || c2 == 'e') {
            return "1110";
        }
        return (c2 == 'F' || c2 == 'f') ? "1111" : "";
    }

    public static byte[] addressCovertToByteArray(String str) {
        if (!checkBluetoothAddress(str)) {
            return new byte[0];
        }
        String strReplace = str.replace(":", "");
        int length = strReplace.length() / 2;
        byte[] bArr = new byte[length];
        if (length != 6) {
            return new byte[0];
        }
        for (int i3 = 0; i3 < length; i3++) {
            int i6 = i3 * 2;
            int i7 = i6 + 2;
            if (i7 <= strReplace.length()) {
                try {
                    bArr[i3] = (byte) Integer.valueOf(strReplace.substring(i6, i7), 16).intValue();
                } catch (Exception e7) {
                    e7.printStackTrace();
                    return new byte[0];
                }
            }
        }
        return bArr;
    }

    public static String byte2HexStr(byte[] bArr, int i3) {
        if (bArr == null) {
            return "";
        }
        int iMin = Math.min(bArr.length, i3);
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < iMin; i6++) {
            char[] cArr = f6009b;
            sb.append(cArr[(bArr[i6] & 255) >> 4]);
            sb.append(cArr[bArr[i6] & 15]);
            if (i6 != iMin - 1) {
                sb.append(" ");
            }
        }
        return sb.toString().trim().toUpperCase(Locale.US);
    }

    public static String byteToBit(byte b3) {
        return "" + ((int) ((byte) ((b3 >> 7) & 1))) + ((int) ((byte) ((b3 >> 6) & 1))) + ((int) ((byte) ((b3 >> 5) & 1))) + ((int) ((byte) ((b3 >> 4) & 1))) + ((int) ((byte) ((b3 >> 3) & 1))) + ((int) ((byte) ((b3 >> 2) & 1))) + ((int) ((byte) ((b3 >> 1) & 1))) + ((int) ((byte) (b3 & 1)));
    }

    public static String byteToHexString(byte b3) {
        return intToHexString(b3 & 255);
    }

    public static int byteToInt(byte b3) {
        return b3 & 255;
    }

    public static int bytesLittleToInt(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        return (bArr[0] & 255) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8);
    }

    public static int bytesToInt(byte b3, byte b5) {
        return ((b3 & 255) << 8) + (b5 & 255);
    }

    public static long bytesToLong(byte[] bArr, boolean z4) {
        if (bArr == null || bArr.length < 8) {
            return -1L;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(z4 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
        return byteBufferWrap.getLong();
    }

    public static short bytesToShort(byte b3, byte b5) {
        return (short) bytesToInt(b3, b5);
    }

    public static String bytesToStr(byte[] bArr) {
        return bArr == null ? "" : hexStr2ASCII(byte2HexStr(bArr));
    }

    public static boolean checkBitValue(byte b3, int i3) {
        return ((b3 >> i3) & 1) == 1;
    }

    public static boolean checkBluetoothAddress(String str) {
        if (str == null || str.length() != 17) {
            return false;
        }
        for (int i3 = 0; i3 < 17; i3++) {
            char cCharAt = str.charAt(i3);
            int i6 = i3 % 3;
            if (i6 == 0 || i6 == 1) {
                if ((cCharAt < '0' || cCharAt > '9') && (cCharAt < 'A' || cCharAt > 'F')) {
                    return false;
                }
            } else if (i6 == 2 && cCharAt != ':') {
                return false;
            }
        }
        return true;
    }

    public static boolean checkHexStr(String str) {
        String upperCase;
        int length;
        if (str == null || str.isEmpty() || (length = (upperCase = str.trim().replaceAll("\\s*|\\r|\\n|\\t", "").toUpperCase(Locale.US)).length()) <= 1 || length % 2 != 0) {
            return false;
        }
        int i3 = 0;
        while (i3 < length) {
            int i6 = i3 + 1;
            if (!"0123456789ABCDEF".contains(upperCase.substring(i3, i6))) {
                return false;
            }
            i3 = i6;
        }
        return true;
    }

    public static byte decodeBinaryString(String str) {
        if (str == null) {
            return (byte) 0;
        }
        int length = str.length();
        if (length != 4 && length != 8) {
            return (byte) 0;
        }
        int i3 = (length != 8 || str.charAt(0) == '0') ? Integer.parseInt(str, 2) : Integer.parseInt(str, 2) - 256;
        return (byte) i3;
    }

    public static byte decodeHexChar(char c2, char c7) {
        String strA = a(c2);
        String strA2 = a(c7);
        if (TextUtils.isEmpty(strA)) {
            strA = "";
        }
        if (!TextUtils.isEmpty(strA2)) {
            strA = n.y(strA, strA2);
        }
        if (TextUtils.isEmpty(strA)) {
            return (byte) 0;
        }
        return decodeBinaryString(strA);
    }

    public static int getBitByPosition(int i3, int i6) {
        if (i6 < 0 || i6 >= 32) {
            return 0;
        }
        return (i3 >> i6) & 1;
    }

    public static byte[] getBooleanArray(byte b3) {
        byte[] bArr = new byte[8];
        for (int i3 = 7; i3 >= 0; i3--) {
            bArr[i3] = (byte) (b3 & 1);
            b3 = (byte) (b3 >> 1);
        }
        return bArr;
    }

    public static byte[] getBooleanArrayBig(byte b3) {
        byte[] bArr = new byte[8];
        for (int i3 = 0; i3 < 8; i3++) {
            bArr[i3] = (byte) (b3 & 1);
            b3 = (byte) (b3 >> 1);
        }
        return bArr;
    }

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i3 = 0; i3 < bArr.length; i3++) {
                char[] cArr = f6009b;
                sb.append(cArr[(bArr[i3] & 255) >> 4]);
                sb.append(cArr[bArr[i3] & 15]);
                if (i3 != bArr.length - 1) {
                    sb.append(":");
                }
            }
        }
        return sb.toString();
    }

    public static String hexStr2ASCII(String str) {
        if (str == null) {
            return null;
        }
        String upperCase = str.trim().replaceAll("\\s*|\\r|\\n|\\t", "").toUpperCase(Locale.US);
        char[] charArray = upperCase.toCharArray();
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            int i6 = i3 * 2;
            bArr[i3] = (byte) (("0123456789ABCDEF".indexOf(charArray[i6 + 1]) | ("0123456789ABCDEF".indexOf(charArray[i6]) << 4)) & 255);
        }
        try {
            return new String(bArr, "GBK");
        } catch (UnsupportedEncodingException e7) {
            e7.printStackTrace();
            return "";
        }
    }

    public static byte[] hexStr2Bytes(String str) {
        if (str == null) {
            return null;
        }
        String upperCase = str.trim().replaceAll("\\s*|\\r|\\n|\\t", "").toUpperCase(Locale.US);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            int i6 = i3 * 2;
            int i7 = i6 + 1;
            bArr[i3] = (byte) (Integer.decode("0x" + upperCase.substring(i6, i7) + upperCase.substring(i7, i6 + 2)).intValue() & 255);
        }
        return bArr;
    }

    public static String int2HexStr(int i3, int i6) {
        return i6 == 2 ? String.format(Locale.ENGLISH, "%02x", Integer.valueOf(i3)) : byte2HexStr(intToBigBytes(i3));
    }

    public static byte[] int2byte2(int i3) {
        return new byte[]{(byte) ((i3 >> 8) & 255), (byte) (i3 & 255)};
    }

    public static byte[] intToBigBytes(int i3) {
        return new byte[]{(byte) ((i3 >> 24) & 255), (byte) ((i3 >> 16) & 255), (byte) ((i3 >> 8) & 255), (byte) (i3 & 255)};
    }

    public static byte intToByte(int i3) {
        return (byte) i3;
    }

    public static String intToHexString(int i3) {
        return String.format(Locale.ENGLISH, "%02x", Integer.valueOf(i3));
    }

    public static byte[] intToLittleBytes(int i3) {
        return new byte[]{(byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) ((i3 >> 16) & 255), (byte) ((i3 >> 24) & 255)};
    }

    public static byte[] intToLittleBytes2(int i3) {
        return new byte[]{(byte) (i3 & 255), (byte) ((i3 >> 8) & 255)};
    }

    public static boolean readBitValue(int i3, int i6) {
        return ((i3 >> i6) & 1) == 1;
    }

    public static byte setBitValue(byte b3, int i3, boolean z4) {
        int i6 = 1 << i3;
        return (byte) (z4 ? b3 | i6 : b3 & (~i6));
    }

    public static byte[] shortToBigBytes(short s4) {
        return int2byte2(s4);
    }

    public static byte[] shortToBytes(short s4) {
        return intToLittleBytes2(s4);
    }

    public static String str2HexStr(String str) {
        byte[] bytes = null;
        if (str == null) {
            return null;
        }
        try {
            bytes = str.getBytes("GBK");
        } catch (UnsupportedEncodingException e7) {
            e7.printStackTrace();
        }
        return (bytes == null || bytes.length == 0) ? "" : byte2HexStr(bytes);
    }

    public static String strToUnicode(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            String hexString = Integer.toHexString(cCharAt);
            if (cCharAt > 128) {
                sb.append("\\u");
            } else {
                sb.append("\\u00");
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static String unicodeToString(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length() / 6;
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        while (i3 < length) {
            int i6 = i3 * 6;
            i3++;
            String strSubstring = str.substring(i6, i3 * 6);
            sb.append(new String(Character.toChars(Integer.valueOf(strSubstring.substring(4), 16).intValue() | (Integer.valueOf(strSubstring.substring(2, 4), 16).intValue() << 8))));
        }
        return sb.toString();
    }

    public static int writeBitValue(int i3, int i6, boolean z4) {
        int i7 = 1 << i6;
        return z4 ? i3 | i7 : i3 & (~i7);
    }

    public static int bytesToInt(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    public static short bytesToShort(byte[] bArr, int i3) {
        return (short) bytesToInt(bArr, i3, 2);
    }

    public static int bytesLittleToInt(byte[] bArr, int i3, int i6) {
        if (bArr == null || i3 + i6 > bArr.length) {
            return -1;
        }
        if (i6 == 1) {
            return byteToInt(bArr[i3]);
        }
        if (i6 != 2) {
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, i3, bArr2, 0, i6);
            return bytesLittleToInt(bArr2);
        }
        return bytesToInt(bArr[i3 + 1], bArr[i3]);
    }

    public static int bytesToInt(byte[] bArr, int i3, int i6) {
        if (bArr == null || i3 + i6 > bArr.length) {
            return -1;
        }
        if (i6 == 1) {
            return byteToInt(bArr[i3]);
        }
        if (i6 != 2) {
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, i3, bArr2, 0, i6);
            return bytesToInt(bArr2);
        }
        return bytesToInt(bArr[i3], bArr[i3 + 1]);
    }

    public static long bytesToLong(byte[] bArr) {
        return bytesToLong(bArr, false);
    }

    public static long bytesToLong(byte[] bArr, int i3, int i6) {
        if (bArr == null || i6 < 8 || i6 + i3 > bArr.length) {
            return -1L;
        }
        byte[] bArr2 = new byte[8];
        System.arraycopy(bArr, i3, bArr2, 0, 8);
        return bytesToLong(bArr2);
    }

    public static String byte2HexStr(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            return byte2HexStr(bArr, bArr.length);
        }
        return "";
    }
}
