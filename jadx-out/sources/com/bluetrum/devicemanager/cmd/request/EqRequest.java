package com.bluetrum.devicemanager.cmd.request;

import android.util.SparseArray;
import com.bluetrum.devicemanager.cmd.Request;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class EqRequest extends Request {
    private final byte eqMode;
    private final SparseArray<Byte> gains;
    private final byte segmentNum;

    public EqRequest(byte b3, byte b5, byte... bArr) {
        super((byte) 32);
        this.segmentNum = b3;
        this.eqMode = b5;
        this.gains = new SparseArray<>(b3);
        if (b3 <= bArr.length) {
            for (int i3 = 0; i3 < b3; i3++) {
                this.gains.put(i3, Byte.valueOf(bArr[i3]));
            }
            return;
        }
        int i6 = 0;
        while (i6 < bArr.length) {
            this.gains.put(i6, Byte.valueOf(bArr[i6]));
            i6++;
        }
        while (i6 < b3) {
            this.gains.put(i6, (byte) 0);
            i6++;
        }
    }

    public static EqRequest CustomEqRequest(byte b3, byte... bArr) {
        return new EqRequest((byte) 10, (byte) (b3 + 32), bArr);
    }

    public static EqRequest PresetEqRequest(byte b3, byte... bArr) {
        return new EqRequest((byte) 10, b3, bArr);
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.segmentNum + 2);
        byteBufferAllocate.put(this.segmentNum);
        byteBufferAllocate.put(this.eqMode);
        for (int i3 = 0; i3 < this.segmentNum; i3++) {
            byteBufferAllocate.put(this.gains.get(i3, (byte) 0).byteValue());
        }
        return byteBufferAllocate.array();
    }

    public EqRequest(byte b3, byte... bArr) {
        this((byte) 10, b3, bArr);
    }
}
