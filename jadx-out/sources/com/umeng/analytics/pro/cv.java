package com.umeng.analytics.pro;

import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public final class cv extends cj {

    public static class a implements cr {
        @Override // com.umeng.analytics.pro.cr
        public cp a(dd ddVar) {
            return new cv(ddVar);
        }
    }

    public cv(dd ddVar) {
        super(ddVar);
    }

    @Override // com.umeng.analytics.pro.cp
    public Class<? extends cx> D() {
        return da.class;
    }

    public void a(BitSet bitSet, int i3) throws bw {
        for (byte b3 : b(bitSet, i3)) {
            a(b3);
        }
    }

    public BitSet b(int i3) throws bw {
        int iCeil = (int) Math.ceil(((double) i3) / 8.0d);
        byte[] bArr = new byte[iCeil];
        for (int i6 = 0; i6 < iCeil; i6++) {
            bArr[i6] = u();
        }
        return a(bArr);
    }

    public static BitSet a(byte[] bArr) {
        BitSet bitSet = new BitSet();
        for (int i3 = 0; i3 < bArr.length * 8; i3++) {
            if ((bArr[(bArr.length - (i3 / 8)) - 1] & (1 << (i3 % 8))) > 0) {
                bitSet.set(i3);
            }
        }
        return bitSet;
    }

    public static byte[] b(BitSet bitSet, int i3) {
        int iCeil = (int) Math.ceil(((double) i3) / 8.0d);
        byte[] bArr = new byte[iCeil];
        for (int i6 = 0; i6 < bitSet.length(); i6++) {
            if (bitSet.get(i6)) {
                int i7 = (iCeil - (i6 / 8)) - 1;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        return bArr;
    }
}
