package com.tencent.bugly.proguard;

import com.bluetrum.devicemanager.cmd.Command;
import com.jieli.bluetooth.constant.GattError;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    static {
        byte[] bArr = {48, 49, 50, Command.COMMAND_ONE_DRAG_TWO, 52, 53, 54, 55, 56, 57, 65, Command.COMMAND_LDAC_MODE, 67, 68, 69, 70};
        byte[] bArr2 = new byte[GattError.GATT_CONN_CANCEL];
        byte[] bArr3 = new byte[GattError.GATT_CONN_CANCEL];
        for (int i3 = 0; i3 < 256; i3++) {
            bArr2[i3] = bArr[i3 >>> 4];
            bArr3[i3] = bArr[i3 & 15];
        }
    }

    public static boolean a(int i3, int i6) {
        return i3 == i6;
    }

    public static boolean a(long j2, long j5) {
        return j2 == j5;
    }

    public static boolean a(boolean z4, boolean z6) {
        return z4 == z6;
    }

    public static boolean a(Object obj, Object obj2) {
        return obj.equals(obj2);
    }

    public static byte[] a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        byte[] bArr = new byte[iPosition];
        System.arraycopy(byteBuffer.array(), 0, bArr, 0, iPosition);
        return bArr;
    }
}
