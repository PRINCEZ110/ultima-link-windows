package com.bluetrum.utils;

import android.text.TextUtils;
import com.bluetrum.devicemanager.cmd.Command;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class ParserUtils {
    private static final String PATTERN_KEY = "[0-9a-fA-F]{32}";
    private static final String PATTERN_UUID_HEX = "[0-9a-fA-F]{32}";
    private static final String TAG = "ParserUtils";
    private static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US);
    private static final char[] HEX_ARRAY = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final byte[] ALPHANUMERIC = {48, 49, 50, Command.COMMAND_ONE_DRAG_TWO, 52, 53, 54, 55, 56, 57, 65, Command.COMMAND_LDAC_MODE, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90};

    public static String bytesToHex(byte[] bArr, boolean z4) {
        return bArr == null ? "" : bytesToHex(bArr, 0, bArr.length, z4);
    }

    public static int bytesToInt(byte[] bArr) {
        int length = bArr.length;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        return length == 4 ? byteBufferWrap.order(ByteOrder.BIG_ENDIAN).getInt() : byteBufferWrap.order(ByteOrder.BIG_ENDIAN).getShort();
    }

    public static String formatTimeStamp(long j2) {
        return SDF.format(new Date(j2));
    }

    public static String formatUuid(String str) {
        if (isUuidPattern(str)) {
            return new StringBuffer(str).insert(8, "-").insert(13, "-").insert(18, "-").insert(23, "-").toString();
        }
        return null;
    }

    public static int getBitValue(int i3, int i6) {
        return (i3 >> i6) & 1;
    }

    public static UUID getUuid(String str) {
        if (str.matches("[0-9a-fA-F]{32}")) {
            return UUID.fromString(new StringBuffer(str).insert(8, "-").insert(4, "-").insert(4, "-").insert(4, "-").toString());
        }
        return null;
    }

    public static int getValue(byte[] bArr) {
        if (bArr == null || bArr.length != 2) {
            return 0;
        }
        return unsignedToSigned(unsignedBytesToInt(bArr[0], bArr[1]), 16);
    }

    public static int hexToInt(String str) {
        return bytesToInt(toByteArray(str));
    }

    public static byte[] intToBytes(int i3) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i3);
        return byteBufferAllocate.array();
    }

    public static boolean isUuidPattern(String str) {
        return str.matches("[0-9a-fA-F]{32}");
    }

    public static Long parseTimeStamp(String str) throws ParseException {
        return Long.valueOf(SDF.parse(str).getTime());
    }

    public static byte[] toByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i3 = 0; i3 < length; i3 += 2) {
            bArr[i3 / 2] = (byte) (Character.digit(str.charAt(i3 + 1), 16) + (Character.digit(str.charAt(i3), 16) << 4));
        }
        return bArr;
    }

    public static int unsignedByteToInt(byte b3) {
        return b3 & 255;
    }

    public static int unsignedBytesToInt(byte b3, byte b5) {
        return unsignedByteToInt(b3) + (unsignedByteToInt(b5) << 8);
    }

    private static int unsignedToSigned(int i3, int i6) {
        int i7 = 1 << (i6 - 1);
        return (i3 & i7) != 0 ? (i7 - (i3 & (i7 - 1))) * (-1) : i3;
    }

    public static byte[] uuidToBytes(UUID uuid) {
        return toByteArray(uuid.toString().replace("-", ""));
    }

    public static String uuidToHex(UUID uuid) {
        return uuid.toString().replace("-", "").toUpperCase(Locale.US);
    }

    public static boolean validateKeyInput(String str) throws IllegalArgumentException {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Key cannot be empty!");
        }
        if (str.matches("[0-9a-fA-F]{32}")) {
            return true;
        }
        throw new IllegalArgumentException("key must be a 32-character hexadecimal string!");
    }

    public static String uuidToHex(String str) {
        return str.replace("-", "").toUpperCase(Locale.US);
    }

    public static String bytesToHex(byte[] bArr, int i3, int i6, boolean z4) {
        if (bArr != null && bArr.length > i3 && i6 > 0) {
            int iMin = Math.min(i6, bArr.length - i3);
            char[] cArr = new char[iMin * 2];
            for (int i7 = 0; i7 < iMin; i7++) {
                byte b3 = bArr[i3 + i7];
                int i8 = i7 * 2;
                char[] cArr2 = HEX_ARRAY;
                cArr[i8] = cArr2[(b3 & 255) >>> 4];
                cArr[i8 + 1] = cArr2[b3 & 15];
            }
            if (!z4) {
                return new String(cArr);
            }
            return "0x".concat(new String(cArr));
        }
        return "";
    }
}
