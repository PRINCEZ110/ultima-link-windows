package b6;

import com.jieli.bluetooth.constant.GattError;
import java.io.IOException;
import java.util.Locale;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteString f2701a = ByteString.e("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f2702b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f2703c = new String[64];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f2704d = new String[GattError.GATT_CONN_CANCEL];

    static {
        int i3 = 0;
        int i6 = 0;
        while (true) {
            String[] strArr = f2704d;
            if (i6 >= strArr.length) {
                break;
            }
            Object[] objArr = {Integer.toBinaryString(i6)};
            byte[] bArr = w5.c.f10743a;
            strArr[i6] = String.format(Locale.US, "%8s", objArr).replace(' ', '0');
            i6++;
        }
        String[] strArr2 = f2703c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i7 = iArr[0];
        strArr2[i7 | 8] = a3.n.m(new StringBuilder(), strArr2[i7], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i8 = 0; i8 < 3; i8++) {
            int i9 = iArr2[i8];
            int i10 = iArr[0];
            String[] strArr3 = f2703c;
            int i11 = i10 | i9;
            strArr3[i11] = strArr3[i10] + '|' + strArr3[i9];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i10]);
            sb.append('|');
            strArr3[i11 | 8] = a3.n.m(sb, strArr3[i9], "|PADDED");
        }
        while (true) {
            String[] strArr4 = f2703c;
            if (i3 >= strArr4.length) {
                return;
            }
            if (strArr4[i3] == null) {
                strArr4[i3] = f2704d[i3];
            }
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    public static String a(boolean z4, int i3, int i6, byte b3, byte b5) {
        String str;
        String strReplace;
        String[] strArr = f2702b;
        if (b3 < strArr.length) {
            str = strArr[b3];
        } else {
            Object[] objArr = {Byte.valueOf(b3)};
            byte[] bArr = w5.c.f10743a;
            str = String.format(Locale.US, "0x%02x", objArr);
        }
        if (b5 == 0) {
            strReplace = "";
        } else {
            String[] strArr2 = f2704d;
            if (b3 == 2 || b3 == 3) {
                strReplace = strArr2[b5];
            } else if (b3 == 4 || b3 == 6) {
                strReplace = b5 == 1 ? "ACK" : strArr2[b5];
            } else if (b3 == 7 || b3 == 8) {
                strReplace = strArr2[b5];
            } else {
                String[] strArr3 = f2703c;
                String str2 = b5 < strArr3.length ? strArr3[b5] : strArr2[b5];
                if (b3 != 5 || (b5 & 4) == 0) {
                    strReplace = (b3 != 0 || (b5 & 32) == 0) ? str2 : str2.replace("PRIORITY", "COMPRESSED");
                } else {
                    strReplace = str2.replace("HEADERS", "PUSH_PROMISE");
                }
            }
        }
        Object[] objArr2 = {z4 ? "<<" : ">>", Integer.valueOf(i3), Integer.valueOf(i6), str, strReplace};
        byte[] bArr2 = w5.c.f10743a;
        return String.format(Locale.US, "%s 0x%08x %5d %-13s %s", objArr2);
    }

    public static void b(String str, Object... objArr) {
        byte[] bArr = w5.c.f10743a;
        throw new IllegalArgumentException(String.format(Locale.US, str, objArr));
    }

    public static void c(String str, Object... objArr) throws IOException {
        byte[] bArr = w5.c.f10743a;
        throw new IOException(String.format(Locale.US, str, objArr));
    }
}
