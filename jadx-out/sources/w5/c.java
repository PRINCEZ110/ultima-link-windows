package w5;

import a3.n;
import com.jieli.bluetooth.impl.rcsp.auracast.g;
import j$.util.DesugarTimeZone;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okhttp3.b0;
import okhttp3.l;
import okhttp3.o;
import okhttp3.q;
import okio.ByteString;
import okio.d;
import okio.k;
import okio.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f10743a = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f10744b = new String[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f10745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b0 f10746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f10747e;
    public static final Charset f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Charset f10748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final TimeZone f10749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g f10750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Method f10751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f10752k;

    static {
        Method declaredMethod;
        String[] strArr = (String[]) new String[0].clone();
        for (int i3 = 0; i3 < strArr.length; i3++) {
            String str = strArr[i3];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr[i3] = str.trim();
        }
        for (int i6 = 0; i6 < strArr.length; i6 += 2) {
            String str2 = strArr[i6];
            String str3 = strArr[i6 + 1];
            o.a(str2);
            o.b(str3, str2);
        }
        f10745c = new o(strArr);
        byte[] bArr = f10743a;
        d dVar = new d();
        dVar.P(0, bArr);
        long j2 = 0;
        f10746d = new b0(j2, dVar);
        if (j2 < 0 || j2 > j2 || 0 < j2) {
            throw new ArrayIndexOutOfBoundsException();
        }
        f10747e = k.b(ByteString.b("efbbbf"), ByteString.b("feff"), ByteString.b("fffe"), ByteString.b("0000ffff"), ByteString.b("ffff0000"));
        f = Charset.forName("UTF-32BE");
        f10748g = Charset.forName("UTF-32LE");
        f10749h = DesugarTimeZone.getTimeZone("GMT");
        f10750i = new g(3);
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
            declaredMethod = null;
        }
        f10751j = declaredMethod;
        f10752k = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    public static String a(String str) {
        int i3 = -1;
        int i6 = 0;
        if (!str.contains(":")) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.isEmpty()) {
                    return null;
                }
                while (i6 < lowerCase.length()) {
                    char cCharAt = lowerCase.charAt(i6);
                    if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                        return null;
                    }
                    i6++;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressF = (str.startsWith("[") && str.endsWith("]")) ? f(1, str.length() - 1, str) : f(0, str.length(), str);
        if (inetAddressF == null) {
            return null;
        }
        byte[] address = inetAddressF.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressF.getHostAddress();
            }
            throw new AssertionError(n.i("Invalid IPv6 address: '", str, "'"));
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < address.length) {
            int i9 = i7;
            while (i9 < 16 && address[i9] == 0 && address[i9 + 1] == 0) {
                i9 += 2;
            }
            int i10 = i9 - i7;
            if (i10 > i8 && i10 >= 4) {
                i3 = i7;
                i8 = i10;
            }
            i7 = i9 + 2;
        }
        d dVar = new d();
        while (i6 < address.length) {
            if (i6 == i3) {
                dVar.R(58);
                i6 += i8;
                if (i6 == 16) {
                    dVar.R(58);
                }
            } else {
                if (i6 > 0) {
                    dVar.R(58);
                }
                dVar.S(((address[i6] & 255) << 8) | (address[i6 + 1] & 255));
                i6 += 2;
            }
        }
        return dVar.z();
    }

    public static int b(long j2) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (j2 < 0) {
            throw new IllegalArgumentException("timeout < 0");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        long millis = timeUnit.toMillis(j2);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("timeout too large.");
        }
        if (millis != 0 || j2 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException("timeout too small.");
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e7) {
                throw e7;
            } catch (Exception unused) {
            }
        }
    }

    public static void d(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e7) {
                if (!m(e7)) {
                    throw e7;
                }
            } catch (RuntimeException e8) {
                throw e8;
            } catch (Exception unused) {
            }
        }
    }

    public static int e(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        if (c2 >= 'a' && c2 <= 'f') {
            return c2 - 'W';
        }
        if (c2 < 'A' || c2 > 'F') {
            return -1;
        }
        return c2 - '7';
    }

    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8 A[LOOP:1: B:55:0x009b->B:59:0x00a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x00ae A[EDGE_INSN: B:85:0x00ae->B:60:0x00ae BREAK  A[LOOP:1: B:55:0x009b->B:59:0x00a8], SYNTHETIC] */
    public static InetAddress f(int i3, int i6, String str) {
        int i7;
        int i8;
        int iE;
        byte[] bArr = new byte[16];
        int i9 = i3;
        int i10 = 0;
        int i11 = -1;
        int i12 = -1;
        while (i9 < i6) {
            if (i10 == 16) {
                return null;
            }
            int i13 = i9 + 2;
            if (i13 <= i6 && str.regionMatches(i9, "::", 0, 2)) {
                if (i11 != -1) {
                    return null;
                }
                i10 += 2;
                i11 = i10;
                if (i13 == i6) {
                    break;
                }
                i12 = i13;
                i7 = 0;
                i9 = i12;
                while (i9 < i6) {
                    iE = e(str.charAt(i9));
                    if (iE == -1) {
                        break;
                        break;
                    }
                    i7 = (i7 << 4) + iE;
                    i9++;
                }
                i8 = i9 - i12;
                return i8 == 0 ? null : null;
            }
            if (i10 != 0) {
                if (!str.regionMatches(i9, ":", 0, 1)) {
                    if (!str.regionMatches(i9, ".", 0, 1)) {
                        return null;
                    }
                    int i14 = i10 - 2;
                    int i15 = i14;
                    while (i12 < i6) {
                        if (i15 == 16) {
                            return null;
                        }
                        if (i15 != i14) {
                            if (str.charAt(i12) != '.') {
                                return null;
                            }
                            i12++;
                        }
                        int i16 = 0;
                        int i17 = i12;
                        while (i17 < i6) {
                            char cCharAt = str.charAt(i17);
                            if (cCharAt < '0' || cCharAt > '9') {
                                break;
                            }
                            if ((i16 == 0 && i12 != i17) || (i16 = ((i16 * 10) + cCharAt) - 48) > 255) {
                                return null;
                            }
                            i17++;
                        }
                        if (i17 - i12 == 0) {
                            return null;
                        }
                        bArr[i15] = (byte) i16;
                        i15++;
                        i12 = i17;
                    }
                    if (i15 == i10 + 2) {
                        i10 += 2;
                        break;
                    }
                    return null;
                }
                i9++;
            }
            i12 = i9;
            i7 = 0;
            i9 = i12;
            while (i9 < i6) {
                iE = e(str.charAt(i9));
                if (iE == -1) {
                    break;
                }
                i7 = (i7 << 4) + iE;
                i9++;
            }
            i8 = i9 - i12;
            if (i8 == 0 && i8 <= 4) {
                int i18 = i10 + 1;
                bArr[i10] = (byte) (255 & (i7 >>> 8));
                i10 += 2;
                bArr[i18] = (byte) (i7 & 255);
            }
        }
        if (i10 != 16) {
            if (i11 == -1) {
                return null;
            }
            int i19 = i10 - i11;
            System.arraycopy(bArr, i11, bArr, 16 - i19, i19);
            Arrays.fill(bArr, i11, (16 - i10) + i11, (byte) 0);
        }
        try {
            return InetAddress.getByAddress(bArr);
        } catch (UnknownHostException unused) {
            throw new AssertionError();
        }
    }

    public static int g(int i3, String str, int i6, String str2) {
        while (i3 < i6) {
            if (str2.indexOf(str.charAt(i3)) != -1) {
                return i3;
            }
            i3++;
        }
        return i6;
    }

    public static int h(String str, int i3, int i6, char c2) {
        while (i3 < i6) {
            if (str.charAt(i3) == c2) {
                return i3;
            }
            i3++;
        }
        return i6;
    }

    public static String i(q qVar, boolean z4) {
        String strI = qVar.f9541d;
        int i3 = qVar.f9542e;
        if (strI.contains(":")) {
            strI = n.i("[", strI, "]");
        }
        if (!z4 && i3 == q.b(qVar.f9538a)) {
            return strI;
        }
        return strI + ":" + i3;
    }

    public static List j(List list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static List k(Object... objArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) objArr.clone()));
    }

    public static String[] l(Comparator comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean m(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static boolean n(Comparator comparator, String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean o(q qVar, q qVar2) {
        return qVar.f9541d.equals(qVar2.f9541d) && qVar.f9542e == qVar2.f9542e && qVar.f9538a.equals(qVar2.f9538a);
    }

    public static boolean p(s sVar, int i3) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jNanoTime = System.nanoTime();
        long jC = sVar.e().e() ? sVar.e().c() - jNanoTime : Long.MAX_VALUE;
        sVar.e().d(Math.min(jC, timeUnit.toNanos(i3)) + jNanoTime);
        try {
            d dVar = new d();
            while (sVar.y(8192L, dVar) != -1) {
                dVar.b();
            }
            if (jC == Long.MAX_VALUE) {
                sVar.e().a();
                return true;
            }
            sVar.e().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                sVar.e().a();
                return false;
            }
            sVar.e().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                sVar.e().a();
            } else {
                sVar.e().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static int q(int i3, int i6, String str) {
        while (i3 < i6) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i3;
            }
            i3++;
        }
        return i6;
    }

    public static int r(int i3, int i6, String str) {
        for (int i7 = i6 - 1; i7 >= i3; i7--) {
            char cCharAt = str.charAt(i7);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i7 + 1;
            }
        }
        return i3;
    }

    public static o s(ArrayList arrayList) {
        a2.c cVar = new a2.c(22);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            b6.a aVar = (b6.a) obj;
            l lVar = l.f9521c;
            String strP = aVar.f2682a.p();
            String strP2 = aVar.f2683b.p();
            lVar.getClass();
            cVar.q(strP, strP2);
        }
        return new o(cVar);
    }
}
