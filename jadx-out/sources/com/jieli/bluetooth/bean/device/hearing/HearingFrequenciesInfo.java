package com.jieli.bluetooth.bean.device.hearing;

import com.jieli.bluetooth.utils.JL_Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class HearingFrequenciesInfo {
    private static final byte CMD_HEARING_ASSIST_UPDATE = 82;
    private final int GAINS_TYPE_ONLY_LEFT = 0;
    private final int GAINS_TYPE_ONLY_RIGHT = 1;
    private final int GAINS_TYPE_ALL = 2;
    private int gainsType = 2;
    private float[] leftGains = new float[0];
    private float[] rightGains = new float[0];

    public byte[] getPacketData() {
        float[] fArr = this.leftGains;
        if (fArr.length <= 0 && this.rightGains.length <= 0) {
            JL_Log.e(getClass().getSimpleName(), "No gain data");
            return null;
        }
        int length = 4;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(fArr.length * 4);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        ByteBuffer byteBufferOrder = byteBufferAllocate.order(byteOrder);
        byteBufferOrder.asFloatBuffer().put(this.leftGains);
        byte[] bArrArray = byteBufferOrder.array();
        ByteBuffer byteBufferOrder2 = ByteBuffer.allocate(this.rightGains.length * 4).order(byteOrder);
        byteBufferOrder2.asFloatBuffer().put(this.rightGains);
        byte[] bArrArray2 = byteBufferOrder2.array();
        int length2 = bArrArray.length + bArrArray2.length;
        byte[] bArr = new byte[length2 + 4];
        bArr[0] = CMD_HEARING_ASSIST_UPDATE;
        bArr[1] = (byte) (length2 >> 8);
        bArr[2] = (byte) (length2 & 255);
        int i3 = this.gainsType;
        bArr[3] = (byte) (i3 & 255);
        if (i3 == 0 || i3 == 2) {
            System.arraycopy(bArrArray, 0, bArr, 4, bArrArray.length);
            length = 4 + bArrArray.length;
        }
        int i6 = this.gainsType;
        if (i6 != 1 && i6 != 2) {
            return bArr;
        }
        System.arraycopy(bArrArray2, 0, bArr, length, bArrArray2.length);
        return bArr;
    }

    public void setGainsType(int i3) {
        this.gainsType = i3;
    }

    public void setLeftGains(float[] fArr) {
        this.leftGains = fArr;
    }

    public void setRightGains(float[] fArr) {
        this.rightGains = fArr;
    }

    public String toString() {
        return "HearingFrequenciesInfo{leftGains=" + Arrays.toString(this.leftGains) + ", rightGains=" + Arrays.toString(this.rightGains) + '}';
    }
}
