package com.tencent.bugly.proguard;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class ak implements am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6641a = null;

    @Override // com.tencent.bugly.proguard.am
    public final byte[] a(byte[] bArr) throws Exception {
        if (this.f6641a == null || bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b3 : bArr) {
            stringBuffer.append(((int) b3) + " ");
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f6641a.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(this.f6641a.getBytes()));
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        StringBuffer stringBuffer2 = new StringBuffer();
        for (byte b5 : bArrDoFinal) {
            stringBuffer2.append(((int) b5) + " ");
        }
        return bArrDoFinal;
    }

    @Override // com.tencent.bugly.proguard.am
    public final void a(String str) {
        if (str != null) {
            for (int length = str.length(); length < 16; length++) {
                str = a3.n.y(str, "0");
            }
            this.f6641a = str.substring(0, 16);
        }
    }
}
