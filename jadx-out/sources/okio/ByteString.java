package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ByteString implements Serializable, Comparable<ByteString> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f9617c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ByteString f9618d = i(new byte[0]);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient int f9619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient String f9620b;
    final byte[] data;

    public ByteString(byte[] bArr) {
        this.data = bArr;
    }

    public static ByteString b(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str));
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            int i6 = i3 * 2;
            bArr[i3] = (byte) (c(str.charAt(i6 + 1)) + (c(str.charAt(i6)) << 4));
        }
        return i(bArr);
    }

    public static int c(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        if (c2 >= 'a' && c2 <= 'f') {
            return c2 - 'W';
        }
        if (c2 >= 'A' && c2 <= 'F') {
            return c2 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c2);
    }

    public static ByteString e(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        ByteString byteString = new ByteString(str.getBytes(v.f9674a));
        byteString.f9620b = str;
        return byteString;
    }

    public static ByteString i(byte... bArr) {
        if (bArr != null) {
            return new ByteString((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        int i3 = objectInputStream.readInt();
        if (i3 < 0) {
            throw new IllegalArgumentException(a3.n.e(i3, "byteCount < 0: "));
        }
        byte[] bArr = new byte[i3];
        int i6 = 0;
        while (i6 < i3) {
            int i7 = objectInputStream.read(bArr, i6, i3 - i6);
            if (i7 == -1) {
                throw new EOFException();
            }
            i6 += i7;
        }
        ByteString byteString = new ByteString(bArr);
        try {
            Field declaredField = ByteString.class.getDeclaredField("data");
            declaredField.setAccessible(true);
            declaredField.set(this, byteString.data);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.write(this.data);
    }

    public String a() {
        byte[] bArr;
        byte[] bArr2 = this.data;
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
        int length = bArr2.length - (bArr2.length % 3);
        int i3 = 0;
        int i6 = 0;
        while (true) {
            bArr = q.f9669c;
            if (i3 >= length) {
                break;
            }
            bArr3[i6] = bArr[(bArr2[i3] & 255) >> 2];
            int i7 = i3 + 1;
            bArr3[i6 + 1] = bArr[((bArr2[i3] & 3) << 4) | ((bArr2[i7] & 255) >> 4)];
            int i8 = i6 + 3;
            int i9 = (bArr2[i7] & 15) << 2;
            int i10 = i3 + 2;
            bArr3[i6 + 2] = bArr[i9 | ((bArr2[i10] & 255) >> 6)];
            i6 += 4;
            bArr3[i8] = bArr[bArr2[i10] & 63];
            i3 += 3;
        }
        int length2 = bArr2.length % 3;
        if (length2 == 1) {
            bArr3[i6] = bArr[(bArr2[length] & 255) >> 2];
            bArr3[i6 + 1] = bArr[(bArr2[length] & 3) << 4];
            bArr3[i6 + 2] = 61;
            bArr3[i6 + 3] = 61;
        } else if (length2 == 2) {
            bArr3[i6] = bArr[(bArr2[length] & 255) >> 2];
            int i11 = (bArr2[length] & 3) << 4;
            int i12 = length + 1;
            bArr3[i6 + 1] = bArr[((bArr2[i12] & 255) >> 4) | i11];
            bArr3[i6 + 2] = bArr[(bArr2[i12] & 15) << 2];
            bArr3[i6 + 3] = 61;
        }
        try {
            return new String(bArr3, "US-ASCII");
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(ByteString byteString) {
        ByteString byteString2 = byteString;
        int iL = l();
        int iL2 = byteString2.l();
        int iMin = Math.min(iL, iL2);
        for (int i3 = 0; i3 < iMin; i3++) {
            int iF = f(i3) & 255;
            int iF2 = byteString2.f(i3) & 255;
            if (iF != iF2) {
                return iF < iF2 ? -1 : 1;
            }
        }
        if (iL == iL2) {
            return 0;
        }
        return iL < iL2 ? -1 : 1;
    }

    public final ByteString d(String str) {
        try {
            return i(MessageDigest.getInstance(str).digest(this.data));
        } catch (NoSuchAlgorithmException e7) {
            throw new AssertionError(e7);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            int iL = byteString.l();
            byte[] bArr = this.data;
            if (iL == bArr.length && byteString.j(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    public byte f(int i3) {
        return this.data[i3];
    }

    public String g() {
        byte[] bArr = this.data;
        char[] cArr = new char[bArr.length * 2];
        int i3 = 0;
        for (byte b3 : bArr) {
            int i6 = i3 + 1;
            char[] cArr2 = f9617c;
            cArr[i3] = cArr2[(b3 >> 4) & 15];
            i3 += 2;
            cArr[i6] = cArr2[b3 & 15];
        }
        return new String(cArr);
    }

    public byte[] h() {
        return this.data;
    }

    public int hashCode() {
        int i3 = this.f9619a;
        if (i3 != 0) {
            return i3;
        }
        int iHashCode = Arrays.hashCode(this.data);
        this.f9619a = iHashCode;
        return iHashCode;
    }

    public boolean j(int i3, int i6, int i7, byte[] bArr) {
        if (i3 >= 0) {
            byte[] bArr2 = this.data;
            if (i3 <= bArr2.length - i7 && i6 >= 0 && i6 <= bArr.length - i7) {
                Charset charset = v.f9674a;
                for (int i8 = 0; i8 < i7; i8++) {
                    if (bArr2[i8 + i3] == bArr[i8 + i6]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public boolean k(ByteString byteString, int i3) {
        return byteString.j(0, 0, i3, this.data);
    }

    public int l() {
        return this.data.length;
    }

    public ByteString m() {
        byte[] bArr = this.data;
        if (64 > bArr.length) {
            throw new IllegalArgumentException(a3.n.l(new StringBuilder("endIndex > length("), this.data.length, ")"));
        }
        if (64 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[64];
        System.arraycopy(bArr, 0, bArr2, 0, 64);
        return new ByteString(bArr2);
    }

    public ByteString n() {
        int i3 = 0;
        while (true) {
            byte[] bArr = this.data;
            if (i3 >= bArr.length) {
                return this;
            }
            byte b3 = bArr[i3];
            if (b3 >= 65 && b3 <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i3] = (byte) (b3 + 32);
                for (int i6 = i3 + 1; i6 < bArr2.length; i6++) {
                    byte b5 = bArr2[i6];
                    if (b5 >= 65 && b5 <= 90) {
                        bArr2[i6] = (byte) (b5 + 32);
                    }
                }
                return new ByteString(bArr2);
            }
            i3++;
        }
    }

    public byte[] o() {
        return (byte[]) this.data.clone();
    }

    public String p() {
        String str = this.f9620b;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.data, v.f9674a);
        this.f9620b = str2;
        return str2;
    }

    public void q(d dVar) {
        byte[] bArr = this.data;
        dVar.P(bArr.length, bArr);
    }

    public String toString() {
        if (this.data.length == 0) {
            return "[size=0]";
        }
        String strP = p();
        int length = strP.length();
        int length2 = 0;
        int i3 = 0;
        while (true) {
            if (length2 >= length) {
                length2 = strP.length();
                break;
            }
            if (i3 != 64) {
                int iCodePointAt = strP.codePointAt(length2);
                if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                    length2 = -1;
                    break;
                }
                i3++;
                length2 += Character.charCount(iCodePointAt);
            } else {
                break;
            }
        }
        if (length2 != -1) {
            String strReplace = strP.substring(0, length2).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
            if (length2 >= strP.length()) {
                return a3.n.i("[text=", strReplace, "]");
            }
            return "[size=" + this.data.length + " text=" + strReplace + "…]";
        }
        if (this.data.length <= 64) {
            return "[hex=" + g() + "]";
        }
        return "[size=" + this.data.length + " hex=" + m().g() + "…]";
    }
}
