package com.jieli.bluetooth.tool.handler;

import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class RcspPacketParse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5986a = "RcspPacketParse";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteArrayOutputStream f5987b = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f5988c = {-2, -36, -70};

    public final byte[] a(byte[] bArr) {
        int length = bArr.length;
        byte[] byteArray = this.f5987b.toByteArray();
        int length2 = byteArray.length;
        if (length2 <= 0) {
            return (byte[]) bArr.clone();
        }
        byte[] bArr2 = new byte[length2 + length];
        System.arraycopy(byteArray, 0, bArr2, 0, length2);
        System.arraycopy(bArr, 0, bArr2, length2, length);
        this.f5987b.reset();
        return bArr2;
    }

    public final BasePacket b(byte[] bArr) {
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
        }
        return basePacket;
    }

    public ArrayList<BasePacket> findPacketData(int i3, byte[] bArr) {
        if (i3 == 0 || bArr == null || bArr.length == 0) {
            return null;
        }
        ArrayList<BasePacket> arrayList = new ArrayList<>();
        byte[] bArrA = a(bArr);
        int length = bArrA.length;
        int i6 = 0;
        while (i6 < length) {
            int iA = a(bArrA, i6, i3);
            if (iA < this.f5988c.length) {
                JL_Log.i(this.f5986a, "findPacketData", "No header data found");
                return arrayList;
            }
            int iBytesToInt = CHexConver.bytesToInt(bArrA, iA + 2, 2);
            int i7 = iBytesToInt + 4;
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArrA, iA, bArr2, 0, i7);
            BasePacket basePacketB = b(bArr2);
            if (basePacketB != null) {
                arrayList.add(basePacketB);
            }
            i6 = iA + 4 + iBytesToInt + 1;
        }
        return arrayList;
    }

    public void release() {
        this.f5987b.reset();
    }

    public final int a(byte[] bArr, int i3, int i6) {
        int length = bArr.length;
        while (i3 < length) {
            if (bArr[i3] == -2) {
                int i7 = length - i3;
                byte[] bArr2 = this.f5988c;
                if (i7 < bArr2.length) {
                    b(bArr, i3, i7);
                    return -1;
                }
                int length2 = bArr2.length;
                byte[] bArr3 = new byte[length2];
                System.arraycopy(bArr, i3, bArr3, 0, length2);
                if (Arrays.equals(bArr3, this.f5988c)) {
                    byte[] bArr4 = this.f5988c;
                    if (i7 <= bArr4.length + 4) {
                        b(bArr, i3, i7);
                        return -1;
                    }
                    int length3 = bArr4.length + i3;
                    byte[] bArr5 = new byte[2];
                    System.arraycopy(bArr, length3 + 2, bArr5, 0, 2);
                    int iBytesToInt = CHexConver.bytesToInt(bArr5[0], bArr5[1]);
                    if (iBytesToInt > i6 - 8) {
                        JL_Log.w(this.f5986a, "findPacketData", CommonUtil.formatString("data length[%d] over mtu[%d], cast away", Integer.valueOf(iBytesToInt), Integer.valueOf(i6)));
                    } else {
                        if (i7 <= this.f5988c.length + 4 + iBytesToInt) {
                            b(bArr, i3, i7);
                            return -1;
                        }
                        if (bArr[length3 + 4 + iBytesToInt] == -17) {
                            return length3;
                        }
                    }
                    i3 = length3 - 1;
                } else {
                    continue;
                }
            }
            i3++;
        }
        return -1;
    }

    public final void b(byte[] bArr, int i3, int i6) {
        int i7;
        if (bArr == null || bArr.length <= 0 || i3 < 0 || i6 <= 0 || (i7 = i6 + i3) > bArr.length) {
            return;
        }
        try {
            this.f5987b.write(Arrays.copyOfRange(bArr, i3, i7));
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }
}
