package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f9529a;

    public o(a2.c cVar) {
        ArrayList arrayList = (ArrayList) cVar.f68b;
        this.f9529a = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static void a(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt <= ' ' || cCharAt >= 127) {
                Object[] objArr = {Integer.valueOf(cCharAt), Integer.valueOf(i3), str};
                byte[] bArr = w5.c.f10743a;
                throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", objArr));
            }
        }
    }

    public static void b(String str, String str2) {
        if (str == null) {
            throw new NullPointerException(a3.n.i("value for name ", str2, " == null"));
        }
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                Object[] objArr = {Integer.valueOf(cCharAt), Integer.valueOf(i3), str2, str};
                byte[] bArr = w5.c.f10743a;
                throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in %s value: %s", objArr));
            }
        }
    }

    public final String c(String str) {
        String[] strArr = this.f9529a;
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public final String d(int i3) {
        return this.f9529a[i3 * 2];
    }

    public final a2.c e() {
        a2.c cVar = new a2.c(22);
        Collections.addAll((ArrayList) cVar.f68b, this.f9529a);
        return cVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof o) && Arrays.equals(((o) obj).f9529a, this.f9529a);
    }

    public final int f() {
        return this.f9529a.length / 2;
    }

    public final String g(int i3) {
        return this.f9529a[(i3 * 2) + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f9529a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int iF = f();
        for (int i3 = 0; i3 < iF; i3++) {
            sb.append(d(i3));
            sb.append(": ");
            sb.append(g(i3));
            sb.append("\n");
        }
        return sb.toString();
    }

    public o(String[] strArr) {
        this.f9529a = strArr;
    }
}
