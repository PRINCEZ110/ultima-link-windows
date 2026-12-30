package com.tencent.bugly.proguard;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes.dex */
public final class al implements am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6642a = null;

    @Override // com.tencent.bugly.proguard.am
    public final byte[] a(byte[] bArr) throws Exception {
        if (this.f6642a == null || bArr == null) {
            return null;
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(this.f6642a.getBytes("UTF-8"))), new IvParameterSpec(this.f6642a.getBytes("UTF-8")));
        return cipher.doFinal(bArr);
    }

    @Override // com.tencent.bugly.proguard.am
    public final void a(String str) {
        if (str != null) {
            this.f6642a = str;
        }
    }
}
