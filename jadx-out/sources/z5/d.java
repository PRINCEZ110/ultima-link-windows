package z5;

import c6.i;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.a0;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okhttp3.k;
import okhttp3.l;
import okhttp3.o;
import okhttp3.q;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    static {
        ByteString.e("\"\\");
        ByteString.e("\t ,=");
    }

    public static long a(a0 a0Var) {
        String strC = a0Var.f.c("Content-Length");
        if (strC == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strC);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static boolean b(a0 a0Var) {
        if (a0Var.f9437a.f9599b.equals("HEAD")) {
            return false;
        }
        int i3 = a0Var.f9439c;
        return (((i3 >= 100 && i3 < 200) || i3 == 204 || i3 == 304) && a(a0Var) == -1 && !"chunked".equalsIgnoreCase(a0Var.b("Transfer-Encoding"))) ? false : true;
    }

    public static int c(int i3, String str) {
        try {
            long j2 = Long.parseLong(str);
            if (j2 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j2 < 0) {
                return 0;
            }
            return (int) j2;
        } catch (NumberFormatException unused) {
            return i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:152:0x027a A[Catch: all -> 0x035f, DONT_GENERATE, TRY_LEAVE, TryCatch #6 {, blocks: (B:150:0x0276, B:152:0x027a, B:217:0x0361, B:218:0x0368), top: B:258:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0282 A[LOOP:6: B:154:0x027f->B:156:0x0282, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:159:0x0292  */
    /* JADX WARN: Code duplicated, block: B:162:0x029c A[LOOP:7: B:158:0x0290->B:162:0x029c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:165:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:168:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:171:0x02be A[LOOP:8: B:166:0x02ac->B:171:0x02be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x02c3 A[EDGE_INSN: B:172:0x02c3->B:173:0x02c4 BREAK  A[LOOP:8: B:166:0x02ac->B:171:0x02be]] */
    /* JADX WARN: Code duplicated, block: B:174:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:177:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:180:0x02d4 A[LOOP:9: B:175:0x02c7->B:180:0x02d4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:181:0x02d7 A[EDGE_INSN: B:181:0x02d7->B:182:0x02d8 BREAK  A[LOOP:9: B:175:0x02c7->B:180:0x02d4]] */
    /* JADX WARN: Code duplicated, block: B:183:0x02da  */
    /* JADX WARN: Code duplicated, block: B:184:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:189:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:191:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:192:0x0302  */
    /* JADX WARN: Code duplicated, block: B:196:0x0309  */
    /* JADX WARN: Code duplicated, block: B:199:0x0310  */
    /* JADX WARN: Code duplicated, block: B:201:0x0319  */
    /* JADX WARN: Code duplicated, block: B:202:0x031b  */
    /* JADX WARN: Code duplicated, block: B:205:0x0324  */
    /* JADX WARN: Code duplicated, block: B:207:0x0328  */
    /* JADX WARN: Code duplicated, block: B:211:0x033d A[LOOP:10: B:209:0x033a->B:211:0x033d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:214:0x035b  */
    /* JADX WARN: Code duplicated, block: B:221:0x036b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x036d  */
    /* JADX WARN: Code duplicated, block: B:227:0x037a  */
    /* JADX WARN: Code duplicated, block: B:229:0x039f  */
    /* JADX WARN: Code duplicated, block: B:231:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:238:0x03be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:239:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:258:0x0276 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0361 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x03c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x029a A[EDGE_INSN: B:285:0x029a->B:161:0x029a BREAK  A[LOOP:7: B:158:0x0290->B:162:0x029c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x029f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x02c4 A[EDGE_INSN: B:288:0x02c4->B:173:0x02c4 BREAK  A[LOOP:8: B:166:0x02ac->B:171:0x02be], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x02d8 A[EDGE_INSN: B:290:0x02d8->B:182:0x02d8 BREAK  A[LOOP:9: B:175:0x02c7->B:180:0x02d4], SYNTHETIC] */
    public static void d(l lVar, q qVar, o oVar) {
        List list;
        int i3;
        long j2;
        k kVar;
        k kVar2;
        String strSubstring;
        int iLastIndexOf;
        String strSubstring2;
        int length;
        byte[][] bArr;
        int i6;
        int i7;
        String strA;
        String strA2;
        String strA3;
        String[] strArrSplit;
        String[] strArrSplit2;
        int i8;
        int length2;
        int length3;
        int i9;
        StringBuilder sb;
        String[] strArrSplit3;
        String string;
        int i10;
        byte[][] bArr2;
        int i11;
        String strSubstring3;
        if (lVar == l.f9519a) {
            return;
        }
        Pattern pattern = k.f9508j;
        int iF = oVar.f();
        int i12 = 0;
        ArrayList arrayList = null;
        for (int i13 = 0; i13 < iF; i13++) {
            if ("Set-Cookie".equalsIgnoreCase(oVar.d(i13))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(oVar.g(i13));
            }
        }
        List listUnmodifiableList = arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.EMPTY_LIST;
        int size = listUnmodifiableList.size();
        int i14 = 0;
        ArrayList arrayList2 = null;
        while (i14 < size) {
            String str = (String) listUnmodifiableList.get(i14);
            long jCurrentTimeMillis = System.currentTimeMillis();
            int length4 = str.length();
            int iH = w5.c.h(str, i12, length4, ';');
            int iH2 = w5.c.h(str, i12, iH, '=');
            if (iH2 == iH) {
                list = listUnmodifiableList;
                i3 = i12;
            } else {
                int iQ = w5.c.q(i12, iH2, str);
                String strSubstring4 = str.substring(iQ, w5.c.r(iQ, iH2, str));
                if (strSubstring4.isEmpty()) {
                    list = listUnmodifiableList;
                } else {
                    int length5 = strSubstring4.length();
                    int i15 = 0;
                    while (true) {
                        if (i15 >= length5) {
                            list = listUnmodifiableList;
                            i15 = -1;
                            break;
                        }
                        char cCharAt = strSubstring4.charAt(i15);
                        list = listUnmodifiableList;
                        if (cCharAt <= 31 || cCharAt >= 127) {
                            break;
                        }
                        i15++;
                        listUnmodifiableList = list;
                    }
                    if (i15 == -1) {
                        int iQ2 = w5.c.q(iH2 + 1, iH, str);
                        String strSubstring5 = str.substring(iQ2, w5.c.r(iQ2, iH, str));
                        int length6 = strSubstring5.length();
                        int i16 = 0;
                        while (true) {
                            if (i16 >= length6) {
                                i16 = -1;
                                break;
                            }
                            char cCharAt2 = strSubstring5.charAt(i16);
                            if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                                break;
                            } else {
                                i16++;
                            }
                        }
                        if (i16 == -1) {
                            int i17 = iH + 1;
                            long jB = 253402300799999L;
                            String str2 = null;
                            String str3 = null;
                            long j5 = -1;
                            boolean z4 = false;
                            boolean z6 = false;
                            boolean z7 = true;
                            boolean z8 = false;
                            while (true) {
                                if (i17 >= length4) {
                                    String str4 = strSubstring5;
                                    if (j5 == Long.MIN_VALUE) {
                                        j2 = Long.MIN_VALUE;
                                    } else if (j5 != -1) {
                                        long j6 = jCurrentTimeMillis + (j5 <= 9223372036854775L ? j5 * 1000 : Long.MAX_VALUE);
                                        j2 = (j6 < jCurrentTimeMillis || j6 > 253402300799999L) ? 253402300799999L : j6;
                                    } else {
                                        j2 = jB;
                                    }
                                    String str5 = qVar.f9541d;
                                    if (str3 != null) {
                                        if (!str5.equals(str3) && (!str5.endsWith(str3) || str5.charAt((str5.length() - str3.length()) - 1) != '.' || w5.c.f10752k.matcher(str5).matches())) {
                                            i3 = 0;
                                            kVar = null;
                                        }
                                        kVar2 = kVar;
                                        break;
                                    }
                                    str3 = str5;
                                    if (str5.length() != str3.length()) {
                                        PublicSuffixDatabase publicSuffixDatabase = PublicSuffixDatabase.f9498h;
                                        publicSuffixDatabase.getClass();
                                        String[] strArrSplit4 = IDN.toUnicode(str3).split("\\.");
                                        if (publicSuffixDatabase.f9499a.get() || !publicSuffixDatabase.f9499a.compareAndSet(false, true)) {
                                            try {
                                                publicSuffixDatabase.f9500b.await();
                                            } catch (InterruptedException unused) {
                                                Thread.currentThread().interrupt();
                                            }
                                        } else {
                                            boolean z9 = false;
                                            while (true) {
                                                try {
                                                    try {
                                                        try {
                                                            publicSuffixDatabase.b();
                                                            break;
                                                        } catch (InterruptedIOException unused2) {
                                                            Thread.interrupted();
                                                            z9 = true;
                                                        }
                                                    } catch (IOException e7) {
                                                        i.f2931a.m(5, "Failed to read public suffix list", e7);
                                                        if (z9) {
                                                        }
                                                        synchronized (publicSuffixDatabase) {
                                                            if (publicSuffixDatabase.f9501c != null) {
                                                                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
                                                            }
                                                            length = strArrSplit4.length;
                                                            bArr = new byte[length][];
                                                            for (i6 = 0; i6 < strArrSplit4.length; i6++) {
                                                                bArr[i6] = strArrSplit4[i6].getBytes(StandardCharsets.UTF_8);
                                                            }
                                                            i7 = 0;
                                                            while (true) {
                                                                if (i7 >= length) {
                                                                    strA = null;
                                                                    break;
                                                                }
                                                                strA = PublicSuffixDatabase.a(publicSuffixDatabase.f9501c, bArr, i7);
                                                                if (strA != null) {
                                                                    break;
                                                                } else {
                                                                    i7++;
                                                                }
                                                            }
                                                            if (length > 1) {
                                                                strA2 = null;
                                                                break;
                                                            }
                                                            bArr2 = (byte[][]) bArr.clone();
                                                            i11 = 0;
                                                            while (true) {
                                                                if (i11 < bArr2.length - 1) {
                                                                    strA2 = null;
                                                                    break;
                                                                }
                                                                bArr2[i11] = PublicSuffixDatabase.f9496e;
                                                                strA2 = PublicSuffixDatabase.a(publicSuffixDatabase.f9501c, bArr2, i11);
                                                                if (strA2 != null) {
                                                                    break;
                                                                } else {
                                                                    i11++;
                                                                }
                                                            }
                                                            if (strA2 != null) {
                                                                strA3 = null;
                                                                break;
                                                            }
                                                            i10 = 0;
                                                            while (true) {
                                                                if (i10 < length - 1) {
                                                                    strA3 = null;
                                                                    break;
                                                                }
                                                                strA3 = PublicSuffixDatabase.a(publicSuffixDatabase.f9502d, bArr, i10);
                                                                if (strA3 != null) {
                                                                    break;
                                                                } else {
                                                                    i10++;
                                                                }
                                                            }
                                                            if (strA3 != null) {
                                                                strArrSplit = "!".concat(strA3).split("\\.");
                                                            } else if (strA == null) {
                                                                if (strA != null) {
                                                                    strArrSplit = strA.split("\\.");
                                                                } else {
                                                                    strArrSplit = PublicSuffixDatabase.f;
                                                                }
                                                                if (strA2 != null) {
                                                                    strArrSplit2 = strA2.split("\\.");
                                                                } else {
                                                                    strArrSplit2 = PublicSuffixDatabase.f;
                                                                }
                                                                if (strArrSplit.length <= strArrSplit2.length) {
                                                                    strArrSplit = strArrSplit2;
                                                                }
                                                            } else {
                                                                if (strA != null) {
                                                                    strArrSplit = strA.split("\\.");
                                                                } else {
                                                                    strArrSplit = PublicSuffixDatabase.f;
                                                                }
                                                                if (strA2 != null) {
                                                                    strArrSplit2 = strA2.split("\\.");
                                                                } else {
                                                                    strArrSplit2 = PublicSuffixDatabase.f;
                                                                }
                                                                if (strArrSplit.length <= strArrSplit2.length) {
                                                                    strArrSplit = strArrSplit2;
                                                                }
                                                            }
                                                            if (strArrSplit4.length == strArrSplit.length) {
                                                                i8 = 0;
                                                                if (strArrSplit[0].charAt(0) != '!') {
                                                                    string = null;
                                                                }
                                                                if (string == null) {
                                                                    i3 = 0;
                                                                    kVar = null;
                                                                } else {
                                                                    if (str2 == null) {
                                                                        String str6 = qVar.f9544h;
                                                                        int iIndexOf = str6.indexOf(47, qVar.f9538a.length() + 3);
                                                                        strSubstring = str6.substring(iIndexOf, w5.c.g(iIndexOf, str6, str6.length(), "?#"));
                                                                        iLastIndexOf = strSubstring.lastIndexOf(47);
                                                                        i3 = 0;
                                                                        if (iLastIndexOf != 0) {
                                                                            strSubstring2 = strSubstring.substring(0, iLastIndexOf);
                                                                        } else {
                                                                            strSubstring2 = "/";
                                                                        }
                                                                        str2 = strSubstring2;
                                                                    } else {
                                                                        String str7 = qVar.f9544h;
                                                                        int iIndexOf2 = str7.indexOf(47, qVar.f9538a.length() + 3);
                                                                        strSubstring = str7.substring(iIndexOf2, w5.c.g(iIndexOf2, str7, str7.length(), "?#"));
                                                                        iLastIndexOf = strSubstring.lastIndexOf(47);
                                                                        i3 = 0;
                                                                        if (iLastIndexOf != 0) {
                                                                            strSubstring2 = strSubstring.substring(0, iLastIndexOf);
                                                                        } else {
                                                                            strSubstring2 = "/";
                                                                        }
                                                                        str2 = strSubstring2;
                                                                    }
                                                                    kVar = new k(strSubstring4, str4, j2, str3, str2, z4, z6, z7, z8);
                                                                }
                                                                kVar2 = kVar;
                                                                break;
                                                            }
                                                            i8 = 0;
                                                            if (strArrSplit[i8].charAt(i8) == '!') {
                                                                length2 = strArrSplit4.length;
                                                                length3 = strArrSplit.length;
                                                            } else {
                                                                length2 = strArrSplit4.length;
                                                                length3 = strArrSplit.length + 1;
                                                            }
                                                            sb = new StringBuilder();
                                                            strArrSplit3 = str3.split("\\.");
                                                            for (i9 = length2 - length3; i9 < strArrSplit3.length; i9++) {
                                                                sb.append(strArrSplit3[i9]);
                                                                sb.append('.');
                                                            }
                                                            sb.deleteCharAt(sb.length() - 1);
                                                            string = sb.toString();
                                                            if (string == null) {
                                                                i3 = 0;
                                                                kVar = null;
                                                            } else {
                                                                if (str2 == null) {
                                                                    String str8 = qVar.f9544h;
                                                                    int iIndexOf3 = str8.indexOf(47, qVar.f9538a.length() + 3);
                                                                    strSubstring = str8.substring(iIndexOf3, w5.c.g(iIndexOf3, str8, str8.length(), "?#"));
                                                                    iLastIndexOf = strSubstring.lastIndexOf(47);
                                                                    i3 = 0;
                                                                    if (iLastIndexOf != 0) {
                                                                        strSubstring2 = strSubstring.substring(0, iLastIndexOf);
                                                                    } else {
                                                                        strSubstring2 = "/";
                                                                    }
                                                                    str2 = strSubstring2;
                                                                } else {
                                                                    String str9 = qVar.f9544h;
                                                                    int iIndexOf4 = str9.indexOf(47, qVar.f9538a.length() + 3);
                                                                    strSubstring = str9.substring(iIndexOf4, w5.c.g(iIndexOf4, str9, str9.length(), "?#"));
                                                                    iLastIndexOf = strSubstring.lastIndexOf(47);
                                                                    i3 = 0;
                                                                    if (iLastIndexOf != 0) {
                                                                        strSubstring2 = strSubstring.substring(0, iLastIndexOf);
                                                                    } else {
                                                                        strSubstring2 = "/";
                                                                    }
                                                                    str2 = strSubstring2;
                                                                }
                                                                kVar = new k(strSubstring4, str4, j2, str3, str2, z4, z6, z7, z8);
                                                            }
                                                            kVar2 = kVar;
                                                            break;
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    if (z9) {
                                                        Thread.currentThread().interrupt();
                                                    }
                                                    throw th;
                                                }
                                            }
                                            if (z9) {
                                                Thread.currentThread().interrupt();
                                            }
                                        }
                                        synchronized (publicSuffixDatabase) {
                                            if (publicSuffixDatabase.f9501c != null) {
                                                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
                                            }
                                        }
                                        length = strArrSplit4.length;
                                        bArr = new byte[length][];
                                        while (i6 < strArrSplit4.length) {
                                            bArr[i6] = strArrSplit4[i6].getBytes(StandardCharsets.UTF_8);
                                        }
                                        i7 = 0;
                                        while (true) {
                                            if (i7 >= length) {
                                                strA = null;
                                                break;
                                            }
                                            strA = PublicSuffixDatabase.a(publicSuffixDatabase.f9501c, bArr, i7);
                                            if (strA != null) {
                                                break;
                                                break;
                                            }
                                            i7++;
                                        }
                                        if (length > 1) {
                                            strA2 = null;
                                            break;
                                        }
                                        bArr2 = (byte[][]) bArr.clone();
                                        i11 = 0;
                                        while (true) {
                                            if (i11 < bArr2.length - 1) {
                                                strA2 = null;
                                                break;
                                            }
                                            bArr2[i11] = PublicSuffixDatabase.f9496e;
                                            strA2 = PublicSuffixDatabase.a(publicSuffixDatabase.f9501c, bArr2, i11);
                                            if (strA2 != null) {
                                                break;
                                                break;
                                            }
                                            i11++;
                                        }
                                        if (strA2 != null) {
                                            strA3 = null;
                                            break;
                                        }
                                        i10 = 0;
                                        while (true) {
                                            if (i10 < length - 1) {
                                                strA3 = null;
                                                break;
                                            }
                                            strA3 = PublicSuffixDatabase.a(publicSuffixDatabase.f9502d, bArr, i10);
                                            if (strA3 != null) {
                                                break;
                                                break;
                                            }
                                            i10++;
                                        }
                                        if (strA3 != null) {
                                            strArrSplit = "!".concat(strA3).split("\\.");
                                        } else if (strA == null || strA2 != null) {
                                            if (strA != null) {
                                                strArrSplit = strA.split("\\.");
                                            } else {
                                                strArrSplit = PublicSuffixDatabase.f;
                                            }
                                            if (strA2 != null) {
                                                strArrSplit2 = strA2.split("\\.");
                                            } else {
                                                strArrSplit2 = PublicSuffixDatabase.f;
                                            }
                                            if (strArrSplit.length <= strArrSplit2.length) {
                                                strArrSplit = strArrSplit2;
                                            }
                                        } else {
                                            strArrSplit = PublicSuffixDatabase.f9497g;
                                        }
                                        if (strArrSplit4.length == strArrSplit.length) {
                                            i8 = 0;
                                            if (strArrSplit[0].charAt(0) != '!') {
                                                string = null;
                                            }
                                            if (string == null) {
                                                i3 = 0;
                                                kVar = null;
                                            }
                                            kVar2 = kVar;
                                            break;
                                        }
                                        i8 = 0;
                                        if (strArrSplit[i8].charAt(i8) == '!') {
                                            length2 = strArrSplit4.length;
                                            length3 = strArrSplit.length;
                                        } else {
                                            length2 = strArrSplit4.length;
                                            length3 = strArrSplit.length + 1;
                                        }
                                        sb = new StringBuilder();
                                        strArrSplit3 = str3.split("\\.");
                                        while (i9 < strArrSplit3.length) {
                                            sb.append(strArrSplit3[i9]);
                                            sb.append('.');
                                        }
                                        sb.deleteCharAt(sb.length() - 1);
                                        string = sb.toString();
                                        if (string == null) {
                                            i3 = 0;
                                            kVar = null;
                                        }
                                        kVar2 = kVar;
                                        break;
                                    }
                                    if (str2 == null && str2.startsWith("/")) {
                                        i3 = 0;
                                    } else {
                                        String str10 = qVar.f9544h;
                                        int iIndexOf5 = str10.indexOf(47, qVar.f9538a.length() + 3);
                                        strSubstring = str10.substring(iIndexOf5, w5.c.g(iIndexOf5, str10, str10.length(), "?#"));
                                        iLastIndexOf = strSubstring.lastIndexOf(47);
                                        i3 = 0;
                                        if (iLastIndexOf != 0) {
                                            strSubstring2 = strSubstring.substring(0, iLastIndexOf);
                                        } else {
                                            strSubstring2 = "/";
                                        }
                                        str2 = strSubstring2;
                                    }
                                    kVar = new k(strSubstring4, str4, j2, str3, str2, z4, z6, z7, z8);
                                    kVar2 = kVar;
                                    break;
                                }
                                int iH3 = w5.c.h(str, i17, length4, ';');
                                String str11 = strSubstring5;
                                int iH4 = w5.c.h(str, i17, iH3, '=');
                                int iQ3 = w5.c.q(i17, iH4, str);
                                String strSubstring6 = str.substring(iQ3, w5.c.r(iQ3, iH4, str));
                                if (iH4 < iH3) {
                                    int iQ4 = w5.c.q(iH4 + 1, iH3, str);
                                    strSubstring3 = str.substring(iQ4, w5.c.r(iQ4, iH3, str));
                                } else {
                                    strSubstring3 = "";
                                }
                                if (strSubstring6.equalsIgnoreCase("expires")) {
                                    try {
                                        jB = k.b(strSubstring3.length(), strSubstring3);
                                        z8 = true;
                                    } catch (NumberFormatException | IllegalArgumentException unused3) {
                                    }
                                } else if (strSubstring6.equalsIgnoreCase("max-age")) {
                                    try {
                                        j5 = Long.parseLong(strSubstring3);
                                        if (j5 <= 0) {
                                            j5 = Long.MIN_VALUE;
                                        }
                                    } catch (NumberFormatException e8) {
                                        if (!strSubstring3.matches("-?\\d+")) {
                                            throw e8;
                                        }
                                        j5 = strSubstring3.startsWith("-") ? Long.MIN_VALUE : Long.MAX_VALUE;
                                    }
                                    z8 = true;
                                } else if (strSubstring6.equalsIgnoreCase("domain")) {
                                    if (strSubstring3.endsWith(".")) {
                                        throw new IllegalArgumentException();
                                    }
                                    if (strSubstring3.startsWith(".")) {
                                        strSubstring3 = strSubstring3.substring(1);
                                    }
                                    String strA4 = w5.c.a(strSubstring3);
                                    if (strA4 == null) {
                                        throw new IllegalArgumentException();
                                    }
                                    str3 = strA4;
                                    z7 = false;
                                } else if (strSubstring6.equalsIgnoreCase("path")) {
                                    str2 = strSubstring3;
                                } else if (strSubstring6.equalsIgnoreCase("secure")) {
                                    z4 = true;
                                } else if (strSubstring6.equalsIgnoreCase("httponly")) {
                                    z6 = true;
                                }
                                i17 = iH3 + 1;
                                strSubstring5 = str11;
                            }
                        }
                        if (kVar2 != null) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(kVar2);
                        }
                        i14++;
                        i12 = i3;
                        listUnmodifiableList = list;
                    }
                }
                i3 = 0;
            }
            kVar2 = null;
            if (kVar2 != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(kVar2);
            }
            i14++;
            i12 = i3;
            listUnmodifiableList = list;
        }
        if ((arrayList2 != null ? Collections.unmodifiableList(arrayList2) : Collections.EMPTY_LIST).isEmpty()) {
            return;
        }
        lVar.getClass();
    }

    public static int e(int i3, String str, String str2) {
        while (i3 < str.length() && str2.indexOf(str.charAt(i3)) == -1) {
            i3++;
        }
        return i3;
    }
}
