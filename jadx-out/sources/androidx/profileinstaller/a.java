package androidx.profileinstaller;

import a3.n;
import d1.e;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f1978a = {112, 114, 111, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f1979b = {112, 114, 109, 0};

    public static byte[] a(d1.b[] bVarArr, byte[] bArr) throws IOException {
        int length = 0;
        for (d1.b bVar : bVarArr) {
            length += ((((bVar.f8302g * 2) + 7) & (-8)) / 8) + (bVar.f8301e * 2) + b(bVar.f8297a, bVar.f8298b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + bVar.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, e.f8309d)) {
            for (d1.b bVar2 : bVarArr) {
                j(byteArrayOutputStream, bVar2, b(bVar2.f8297a, bVar2.f8298b, bArr));
                l(byteArrayOutputStream, bVar2);
                int[] iArr = bVar2.f8303h;
                int length2 = iArr.length;
                int i3 = 0;
                int i6 = 0;
                while (i3 < length2) {
                    int i7 = iArr[i3];
                    e.i(byteArrayOutputStream, i7 - i6);
                    i3++;
                    i6 = i7;
                }
                k(byteArrayOutputStream, bVar2);
            }
        } else {
            for (d1.b bVar3 : bVarArr) {
                j(byteArrayOutputStream, bVar3, b(bVar3.f8297a, bVar3.f8298b, bArr));
            }
            for (d1.b bVar4 : bVarArr) {
                l(byteArrayOutputStream, bVar4);
                int[] iArr2 = bVar4.f8303h;
                int length3 = iArr2.length;
                int i8 = 0;
                int i9 = 0;
                while (i8 < length3) {
                    int i10 = iArr2[i8];
                    e.i(byteArrayOutputStream, i10 - i9);
                    i8++;
                    i9 = i10;
                }
                k(byteArrayOutputStream, bVar4);
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static String b(String str, String str2, byte[] bArr) {
        byte[] bArr2 = e.f8310e;
        byte[] bArr3 = e.f;
        Object obj = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return n.m(n.q(str), (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int[] c(ByteArrayInputStream byteArrayInputStream, int i3) {
        int[] iArr = new int[i3];
        int iF = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            iF += (int) e.f(byteArrayInputStream, 2);
            iArr[i6] = iF;
        }
        return iArr;
    }

    public static d1.b[] d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, d1.b[] bVarArr) throws IOException {
        byte[] bArr3 = e.f8311g;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, e.f8312h)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iF = (int) e.f(fileInputStream, 2);
            byte[] bArrE = e.e(fileInputStream, (int) e.f(fileInputStream, 4), (int) e.f(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
            try {
                d1.b[] bVarArrF = f(byteArrayInputStream, bArr2, iF, bVarArr);
                byteArrayInputStream.close();
                return bVarArrF;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(e.f8307b, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iF2 = (int) e.f(fileInputStream, 1);
        byte[] bArrE2 = e.e(fileInputStream, (int) e.f(fileInputStream, 4), (int) e.f(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrE2);
        try {
            d1.b[] bVarArrE = e(byteArrayInputStream2, iF2, bVarArr);
            byteArrayInputStream2.close();
            return bVarArrE;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static d1.b[] e(ByteArrayInputStream byteArrayInputStream, int i3, d1.b[] bVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new d1.b[0];
        }
        if (i3 != bVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i3];
        int[] iArr = new int[i3];
        for (int i6 = 0; i6 < i3; i6++) {
            int iF = (int) e.f(byteArrayInputStream, 2);
            iArr[i6] = (int) e.f(byteArrayInputStream, 2);
            strArr[i6] = new String(e.d(byteArrayInputStream, iF), StandardCharsets.UTF_8);
        }
        for (int i7 = 0; i7 < i3; i7++) {
            d1.b bVar = bVarArr[i7];
            if (!bVar.f8298b.equals(strArr[i7])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i8 = iArr[i7];
            bVar.f8301e = i8;
            bVar.f8303h = c(byteArrayInputStream, i8);
        }
        return bVarArr;
    }

    public static d1.b[] f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i3, d1.b[] bVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new d1.b[0];
        }
        if (i3 != bVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i6 = 0; i6 < i3; i6++) {
            e.f(byteArrayInputStream, 2);
            String str = new String(e.d(byteArrayInputStream, (int) e.f(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jF = e.f(byteArrayInputStream, 4);
            int iF = (int) e.f(byteArrayInputStream, 2);
            d1.b bVar = null;
            if (bVarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i7 = 0; i7 < bVarArr.length; i7++) {
                    if (bVarArr[i7].f8298b.equals(strSubstring)) {
                        bVar = bVarArr[i7];
                        break;
                    }
                }
            }
            if (bVar == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            bVar.f8300d = jF;
            int[] iArrC = c(byteArrayInputStream, iF);
            if (Arrays.equals(bArr, e.f)) {
                bVar.f8301e = iF;
                bVar.f8303h = iArrC;
            }
        }
        return bVarArr;
    }

    public static d1.b[] g(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, e.f8308c)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iF = (int) e.f(fileInputStream, 1);
        byte[] bArrE = e.e(fileInputStream, (int) e.f(fileInputStream, 4), (int) e.f(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            d1.b[] bVarArrH = h(byteArrayInputStream, str, iF);
            byteArrayInputStream.close();
            return bVarArrH;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static d1.b[] h(ByteArrayInputStream byteArrayInputStream, String str, int i3) throws IOException {
        int i6 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new d1.b[0];
        }
        d1.b[] bVarArr = new d1.b[i3];
        for (int i7 = 0; i7 < i3; i7++) {
            int iF = (int) e.f(byteArrayInputStream, 2);
            int iF2 = (int) e.f(byteArrayInputStream, 2);
            bVarArr[i7] = new d1.b(str, new String(e.d(byteArrayInputStream, iF), StandardCharsets.UTF_8), e.f(byteArrayInputStream, 4), iF2, (int) e.f(byteArrayInputStream, 4), (int) e.f(byteArrayInputStream, 4), new int[iF2], new TreeMap());
        }
        int i8 = 0;
        while (i8 < i3) {
            d1.b bVar = bVarArr[i8];
            int iAvailable = byteArrayInputStream.available();
            int i9 = bVar.f;
            int i10 = bVar.f8302g;
            TreeMap treeMap = bVar.f8304i;
            int i11 = iAvailable - i9;
            int iF3 = i6;
            while (byteArrayInputStream.available() > i11) {
                iF3 += (int) e.f(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iF3), 1);
                int iF4 = (int) e.f(byteArrayInputStream, 2);
                while (iF4 > 0) {
                    e.f(byteArrayInputStream, 2);
                    int iF5 = (int) e.f(byteArrayInputStream, 1);
                    if (iF5 != 6 && iF5 != 7) {
                        while (iF5 > 0) {
                            e.f(byteArrayInputStream, 1);
                            int i12 = i6;
                            int i13 = i8;
                            for (int iF6 = (int) e.f(byteArrayInputStream, 1); iF6 > 0; iF6--) {
                                e.f(byteArrayInputStream, 2);
                            }
                            iF5--;
                            i6 = i12;
                            i8 = i13;
                        }
                    }
                    iF4--;
                    i6 = i6;
                    i8 = i8;
                }
            }
            int i14 = i6;
            int i15 = i8;
            if (byteArrayInputStream.available() != i11) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            bVar.f8303h = c(byteArrayInputStream, bVar.f8301e);
            BitSet bitSetValueOf = BitSet.valueOf(e.d(byteArrayInputStream, (((i10 * 2) + 7) & (-8)) / 8));
            for (int i16 = i14; i16 < i10; i16++) {
                int i17 = bitSetValueOf.get(i16) ? 2 : i14;
                if (bitSetValueOf.get(i16 + i10)) {
                    i17 |= 4;
                }
                if (i17 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i16));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i14);
                    }
                    treeMap.put(Integer.valueOf(i16), Integer.valueOf(i17 | numValueOf.intValue()));
                }
            }
            i8 = i15 + 1;
            i6 = i14;
        }
        return bVarArr;
    }

    public static boolean i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, d1.b[] bVarArr) throws IOException {
        int length;
        byte[] bArr2 = e.f;
        byte[] bArr3 = e.f8310e;
        byte[] bArr4 = e.f8307b;
        int i3 = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = e.f8308c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrA = a(bVarArr, bArr5);
                e.h(byteArrayOutputStream, bVarArr.length, 1);
                e.h(byteArrayOutputStream, bArrA.length, 4);
                byte[] bArrA2 = e.a(bArrA);
                e.h(byteArrayOutputStream, bArrA2.length, 4);
                byteArrayOutputStream.write(bArrA2);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                e.h(byteArrayOutputStream, bVarArr.length, 1);
                for (d1.b bVar : bVarArr) {
                    int size = bVar.f8304i.size() * 4;
                    String strB = b(bVar.f8297a, bVar.f8298b, bArr3);
                    Charset charset = StandardCharsets.UTF_8;
                    e.i(byteArrayOutputStream, strB.getBytes(charset).length);
                    e.i(byteArrayOutputStream, bVar.f8303h.length);
                    e.h(byteArrayOutputStream, size, 4);
                    e.h(byteArrayOutputStream, bVar.f8299c, 4);
                    byteArrayOutputStream.write(strB.getBytes(charset));
                    Iterator it = bVar.f8304i.keySet().iterator();
                    while (it.hasNext()) {
                        e.i(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        e.i(byteArrayOutputStream, 0);
                    }
                    for (int i6 : bVar.f8303h) {
                        e.i(byteArrayOutputStream, i6);
                    }
                }
                return true;
            }
            byte[] bArr6 = e.f8309d;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrA3 = a(bVarArr, bArr6);
                e.h(byteArrayOutputStream, bVarArr.length, 1);
                e.h(byteArrayOutputStream, bArrA3.length, 4);
                byte[] bArrA4 = e.a(bArrA3);
                e.h(byteArrayOutputStream, bArrA4.length, 4);
                byteArrayOutputStream.write(bArrA4);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            e.i(byteArrayOutputStream, bVarArr.length);
            for (d1.b bVar2 : bVarArr) {
                String str = bVar2.f8297a;
                TreeMap treeMap = bVar2.f8304i;
                String strB2 = b(str, bVar2.f8298b, bArr2);
                Charset charset2 = StandardCharsets.UTF_8;
                e.i(byteArrayOutputStream, strB2.getBytes(charset2).length);
                e.i(byteArrayOutputStream, treeMap.size());
                e.i(byteArrayOutputStream, bVar2.f8303h.length);
                e.h(byteArrayOutputStream, bVar2.f8299c, 4);
                byteArrayOutputStream.write(strB2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    e.i(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i7 : bVar2.f8303h) {
                    e.i(byteArrayOutputStream, i7);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            e.i(byteArrayOutputStream2, bVarArr.length);
            int i8 = 2;
            int i9 = 2;
            for (d1.b bVar3 : bVarArr) {
                e.h(byteArrayOutputStream2, bVar3.f8299c, 4);
                e.h(byteArrayOutputStream2, bVar3.f8300d, 4);
                e.h(byteArrayOutputStream2, bVar3.f8302g, 4);
                String strB3 = b(bVar3.f8297a, bVar3.f8298b, bArr4);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strB3.getBytes(charset3).length;
                e.i(byteArrayOutputStream2, length2);
                i9 = i9 + 14 + length2;
                byteArrayOutputStream2.write(strB3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i9 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i9 + ", does not match actual size " + byteArray.length);
            }
            b bVar4 = new b(FileSectionType.f1974a, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList.add(bVar4);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i10 = 0;
            for (int i11 = 0; i11 < bVarArr.length; i11++) {
                try {
                    d1.b bVar5 = bVarArr[i11];
                    e.i(byteArrayOutputStream3, i11);
                    e.i(byteArrayOutputStream3, bVar5.f8301e);
                    i10 = i10 + 4 + (bVar5.f8301e * i8);
                    int[] iArr = bVar5.f8303h;
                    int length3 = iArr.length;
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < length3) {
                        int i14 = iArr[i12];
                        e.i(byteArrayOutputStream3, i14 - i13);
                        i12++;
                        i8 = i8;
                        i13 = i14;
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i10 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray2.length);
            }
            b bVar6 = new b(FileSectionType.f1975b, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList.add(bVar6);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i15 = 0;
            int i16 = 0;
            while (i15 < bVarArr.length) {
                try {
                    d1.b bVar7 = bVarArr[i15];
                    Iterator it3 = bVar7.f8304i.entrySet().iterator();
                    int iIntValue = i3;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        k(byteArrayOutputStream5, bVar7);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            l(byteArrayOutputStream6, bVar7);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            e.i(byteArrayOutputStream4, i15);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i17 = i16 + 6;
                            e.h(byteArrayOutputStream4, length4, 4);
                            e.i(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i16 = i17 + length4;
                            i15++;
                            i3 = 0;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i16 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i16 + ", does not match actual size " + byteArray5.length);
            }
            b bVar8 = new b(FileSectionType.f1976c, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList.add(bVar8);
            long j2 = 4;
            long size2 = j2 + j2 + 4 + ((long) (arrayList.size() * 16));
            e.h(byteArrayOutputStream, arrayList.size(), 4);
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                b bVar9 = (b) arrayList.get(i18);
                FileSectionType fileSectionType = bVar9.f1980a;
                byte[] bArr7 = bVar9.f1981b;
                e.h(byteArrayOutputStream, fileSectionType.a(), 4);
                e.h(byteArrayOutputStream, size2, 4);
                if (bVar9.f1982c) {
                    long length5 = bArr7.length;
                    byte[] bArrA5 = e.a(bArr7);
                    arrayList2.add(bArrA5);
                    e.h(byteArrayOutputStream, bArrA5.length, 4);
                    e.h(byteArrayOutputStream, length5, 4);
                    length = bArrA5.length;
                } else {
                    arrayList2.add(bArr7);
                    e.h(byteArrayOutputStream, bArr7.length, 4);
                    e.h(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
            }
            for (int i19 = 0; i19 < arrayList2.size(); i19++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i19));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void j(ByteArrayOutputStream byteArrayOutputStream, d1.b bVar, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        e.i(byteArrayOutputStream, str.getBytes(charset).length);
        e.i(byteArrayOutputStream, bVar.f8301e);
        e.h(byteArrayOutputStream, bVar.f, 4);
        e.h(byteArrayOutputStream, bVar.f8299c, 4);
        e.h(byteArrayOutputStream, bVar.f8302g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, d1.b bVar) throws IOException {
        byte[] bArr = new byte[(((bVar.f8302g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : bVar.f8304i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i3 = iIntValue / 8;
                bArr[i3] = (byte) (bArr[i3] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i6 = iIntValue + bVar.f8302g;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, d1.b bVar) {
        int i3 = 0;
        for (Map.Entry entry : bVar.f8304i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                e.i(byteArrayOutputStream, iIntValue - i3);
                e.i(byteArrayOutputStream, 0);
                i3 = iIntValue;
            }
        }
    }
}
