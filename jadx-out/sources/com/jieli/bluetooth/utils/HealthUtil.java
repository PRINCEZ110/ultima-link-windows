package com.jieli.bluetooth.utils;

import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class HealthUtil {
    public static byte[] getData(String str, int i3) {
        if (str == null || i3 <= 0) {
            return null;
        }
        return getData(str.getBytes(), i3);
    }

    public static long intToTime(int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, ((i3 >> 26) & 63) + 2010);
        calendar.set(2, ((i3 >> 22) & 15) - 1);
        calendar.set(5, (i3 >> 17) & 31);
        calendar.set(11, (i3 >> 12) & 31);
        calendar.set(12, (i3 >> 6) & 63);
        calendar.set(13, i3 & 63);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static byte[] packLTVPacket2(int i3, byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i6 = length + 1;
        byte[] bArr2 = new byte[length + 3];
        byte[] bArrInt2byte2 = CHexConver.int2byte2(i6);
        System.arraycopy(bArrInt2byte2, 0, bArr2, 0, bArrInt2byte2.length);
        bArr2[2] = CHexConver.intToByte(i3);
        System.arraycopy(bArr, 0, bArr2, 3, bArr.length);
        return bArr2;
    }

    public static int time2Int(long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j2);
        int i3 = calendar.get(1) - 2010;
        int i6 = calendar.get(2) + 1;
        return (calendar.get(5) << 17) | (i3 << 26) | (i6 << 22) | (calendar.get(11) << 12) | (calendar.get(12) << 6) | calendar.get(13);
    }

    public static byte[] getData(byte[] bArr, int i3) {
        if (bArr == null || i3 <= 0) {
            return null;
        }
        if (bArr.length <= i3) {
            return bArr;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, 0, bArr2, 0, i3);
        return bArr2;
    }
}
