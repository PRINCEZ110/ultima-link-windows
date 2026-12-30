package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.ay;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.bd;
import com.umeng.analytics.pro.bz;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import org.chickenhook.restrictionbypass.BuildConfig;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Envelope {
    private static final String dummyID1 = "1234567890987654321";
    private static final String dummyID2 = "02:00:00:00:00:00";
    private byte[] identity;
    private String mAddress;
    private byte[] mEntity;
    private int mLength;
    private int mTimestamp;
    private final byte[] SEED = {0, 0, 0, 0, 0, 0, 0, 0};
    private final int CODEX_ENCRYPT = 1;
    private final int CODEX_NORMAL = 0;
    private String mVersion = BuildConfig.VERSION_NAME;
    private byte[] mSignature = null;
    private byte[] mGuid = null;
    private byte[] mChecksum = null;
    private int mSerialNo = 0;
    private boolean encrypt = false;

    private Envelope(byte[] bArr, String str, byte[] bArr2) throws Exception {
        this.mAddress = null;
        this.mTimestamp = 0;
        this.mLength = 0;
        this.mEntity = null;
        this.identity = null;
        if (bArr == null || bArr.length == 0) {
            throw new Exception("entity is null or empty");
        }
        this.mAddress = str;
        this.mLength = bArr.length;
        this.mEntity = com.umeng.commonsdk.statistics.common.a.a(bArr);
        this.mTimestamp = (int) (System.currentTimeMillis() / 1000);
        this.identity = bArr2;
    }

    private byte[] genCheckSum() {
        return DataHelper.hash((DataHelper.toHexString(this.mSignature) + this.mSerialNo + this.mTimestamp + this.mLength + DataHelper.toHexString(this.mGuid)).getBytes());
    }

    public static Envelope genEncryptEnvelope(Context context, String str, byte[] bArr) {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            String string = sharedPreferences.getString(com.umeng.ccg.a.f7641x, null);
            int i3 = sharedPreferences.getInt("serial", 1);
            Envelope envelope = new Envelope(bArr, str, "123456789098765432102:00:00:00:00:00".getBytes());
            envelope.setEncrypt(true);
            envelope.setSignature(string);
            envelope.setSerialNumber(i3);
            envelope.seal();
            sharedPreferences.edit().putInt("serial", i3 + 1).putString(com.umeng.ccg.a.f7641x, envelope.getSignature()).commit();
            envelope.export(context);
            return envelope;
        } catch (Exception e7) {
            UMCrashManager.reportCrash(context, e7);
            return null;
        }
    }

    public static Envelope genEnvelope(Context context, String str, byte[] bArr) {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            String string = sharedPreferences.getString(com.umeng.ccg.a.f7641x, null);
            int i3 = sharedPreferences.getInt("serial", 1);
            Envelope envelope = new Envelope(bArr, str, "123456789098765432102:00:00:00:00:00".getBytes());
            envelope.setSignature(string);
            envelope.setSerialNumber(i3);
            envelope.seal();
            sharedPreferences.edit().putInt("serial", i3 + 1).putString(com.umeng.ccg.a.f7641x, envelope.getSignature()).commit();
            envelope.export(context);
            return envelope;
        } catch (Exception e7) {
            UMCrashManager.reportCrash(context, e7);
            return null;
        }
    }

    private byte[] genGuid(byte[] bArr, int i3) {
        byte[] bArrHash = DataHelper.hash(this.identity);
        byte[] bArrHash2 = DataHelper.hash(this.mEntity);
        int length = bArrHash.length;
        int i6 = length * 2;
        byte[] bArr2 = new byte[i6];
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 * 2;
            bArr2[i8] = bArrHash2[i7];
            bArr2[i8 + 1] = bArrHash[i7];
        }
        for (int i9 = 0; i9 < 2; i9++) {
            bArr2[i9] = bArr[i9];
            bArr2[(i6 - i9) - 1] = bArr[(bArr.length - i9) - 1];
        }
        byte[] bArr3 = {(byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) ((i3 >> 16) & 255), (byte) (i3 >>> 24)};
        for (int i10 = 0; i10 < i6; i10++) {
            bArr2[i10] = (byte) (bArr2[i10] ^ bArr3[i10 % 4]);
        }
        return bArr2;
    }

    private byte[] genSignature() {
        return genGuid(this.SEED, (int) (System.currentTimeMillis() / 1000));
    }

    public static String getSignature(Context context) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
        if (sharedPreferences == null) {
            return null;
        }
        return sharedPreferences.getString(com.umeng.ccg.a.f7641x, null);
    }

    public void export(Context context) {
        String str = this.mAddress;
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, bc.f7078g, null);
        String hexString = DataHelper.toHexString(this.mSignature);
        byte[] bArr = new byte[16];
        System.arraycopy(this.mSignature, 2, bArr, 0, 16);
        String hexString2 = DataHelper.toHexString(DataHelper.hash(bArr));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", str);
            if (strImprintProperty != null) {
                jSONObject.put(bc.f7078g, strImprintProperty);
            }
            jSONObject.put(com.umeng.ccg.a.f7641x, hexString);
            jSONObject.put("checksum", hexString2);
            File file = new File(context.getFilesDir(), ay.b().b(ay.f7040b));
            if (!file.exists()) {
                file.mkdir();
            }
            HelperUtils.writeFile(new File(file, "exchangeIdentity.json"), jSONObject.toString());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("appkey", str);
            jSONObject2.put("channel", UMUtils.getChannel(context));
            if (strImprintProperty != null) {
                jSONObject2.put(bc.f7078g, HelperUtils.getUmengMD5(strImprintProperty));
            }
            HelperUtils.writeFile(new File(context.getFilesDir(), ay.b().b(ay.f7045h)), jSONObject2.toString());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void seal() {
        if (this.mSignature == null) {
            this.mSignature = genSignature();
        }
        if (this.encrypt) {
            byte[] bArr = new byte[16];
            try {
                System.arraycopy(this.mSignature, 1, bArr, 0, 16);
                this.mEntity = DataHelper.encrypt(this.mEntity, bArr);
            } catch (Exception unused) {
            }
        }
        this.mGuid = genGuid(this.mSignature, this.mTimestamp);
        this.mChecksum = genCheckSum();
    }

    public void setEncrypt(boolean z4) {
        this.encrypt = z4;
    }

    public void setSerialNumber(int i3) {
        this.mSerialNo = i3;
    }

    public void setSignature(String str) {
        this.mSignature = DataHelper.reverseHexString(str);
    }

    public byte[] toBinary() {
        bd bdVar = new bd();
        bdVar.a(this.mVersion);
        bdVar.b(this.mAddress);
        bdVar.c(DataHelper.toHexString(this.mSignature));
        bdVar.a(this.mSerialNo);
        bdVar.b(this.mTimestamp);
        bdVar.c(this.mLength);
        bdVar.a(this.mEntity);
        bdVar.d(this.encrypt ? 1 : 0);
        bdVar.d(DataHelper.toHexString(this.mGuid));
        bdVar.e(DataHelper.toHexString(this.mChecksum));
        try {
            return new bz().a(bdVar);
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("version : " + this.mVersion + "\n");
        sb.append("address : " + this.mAddress + "\n");
        sb.append("signature : " + DataHelper.toHexString(this.mSignature) + "\n");
        sb.append("serial : " + this.mSerialNo + "\n");
        sb.append(String.format("timestamp : %d\n", Integer.valueOf(this.mTimestamp)));
        sb.append(String.format("length : %d\n", Integer.valueOf(this.mLength)));
        sb.append("guid : " + DataHelper.toHexString(this.mGuid) + "\n");
        sb.append("checksum : " + DataHelper.toHexString(this.mChecksum) + " ");
        sb.append(String.format("codex : %d", Integer.valueOf(this.encrypt ? 1 : 0)));
        return sb.toString();
    }

    public String getSignature() {
        return DataHelper.toHexString(this.mSignature);
    }
}
