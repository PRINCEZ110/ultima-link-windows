package com.yscoco.lib.util;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class SecretUtil {
    private static final String HMAC_SHA1_ALGORITHM = "HmacSHA1";

    public static String genHmacSha1(String str, String str2) {
        String lowerCase;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), HMAC_SHA1_ALGORITHM);
            Mac mac = Mac.getInstance(HMAC_SHA1_ALGORITHM);
            mac.init(secretKeySpec);
            lowerCase = ByteUtil.bytesToClearHexString(mac.doFinal(str.getBytes())).toLowerCase();
        } catch (InvalidKeyException | NoSuchAlgorithmException e7) {
            e7.printStackTrace();
            lowerCase = null;
        }
        return lowerCase != null ? lowerCase : "";
    }
}
