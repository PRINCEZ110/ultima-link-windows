package com.tencent.bugly.proguard;

import com.jieli.bluetooth.constant.GattError;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f6759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6760b = "GBK";

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f6761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6762b;
    }

    public h() {
    }

    private boolean[] d(int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        if (aVar.f6761a != 9) {
            throw new g("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new g(a3.n.e(iA, "size invalid: "));
        }
        boolean[] zArr = new boolean[iA];
        for (int i6 = 0; i6 < iA; i6++) {
            zArr[i6] = a((byte) 0, 0, true) != 0;
        }
        return zArr;
    }

    private short[] e(int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        if (aVar.f6761a != 9) {
            throw new g("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new g(a3.n.e(iA, "size invalid: "));
        }
        short[] sArr = new short[iA];
        for (int i6 = 0; i6 < iA; i6++) {
            sArr[i6] = a(sArr[0], 0, true);
        }
        return sArr;
    }

    private int[] f(int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        if (aVar.f6761a != 9) {
            throw new g("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new g(a3.n.e(iA, "size invalid: "));
        }
        int[] iArr = new int[iA];
        for (int i6 = 0; i6 < iA; i6++) {
            iArr[i6] = a(iArr[0], 0, true);
        }
        return iArr;
    }

    private long[] g(int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        if (aVar.f6761a != 9) {
            throw new g("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new g(a3.n.e(iA, "size invalid: "));
        }
        long[] jArr = new long[iA];
        for (int i6 = 0; i6 < iA; i6++) {
            jArr[i6] = a(jArr[0], 0, true);
        }
        return jArr;
    }

    private float[] h(int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        if (aVar.f6761a != 9) {
            throw new g("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new g(a3.n.e(iA, "size invalid: "));
        }
        float[] fArr = new float[iA];
        for (int i6 = 0; i6 < iA; i6++) {
            fArr[i6] = a(fArr[0], 0, true);
        }
        return fArr;
    }

    private double[] i(int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        if (aVar.f6761a != 9) {
            throw new g("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new g(a3.n.e(iA, "size invalid: "));
        }
        double[] dArr = new double[iA];
        for (int i6 = 0; i6 < iA; i6++) {
            dArr[i6] = a(dArr[0], 0, true);
        }
        return dArr;
    }

    public final void a(byte[] bArr) {
        ByteBuffer byteBuffer = this.f6759a;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        this.f6759a = ByteBuffer.wrap(bArr);
    }

    public final String b(int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        byte b3 = aVar.f6761a;
        if (b3 == 6) {
            int i6 = this.f6759a.get();
            if (i6 < 0) {
                i6 += GattError.GATT_CONN_CANCEL;
            }
            byte[] bArr = new byte[i6];
            this.f6759a.get(bArr);
            try {
                return new String(bArr, this.f6760b);
            } catch (UnsupportedEncodingException unused) {
                return new String(bArr);
            }
        }
        if (b3 != 7) {
            throw new g("type mismatch.");
        }
        int i7 = this.f6759a.getInt();
        if (i7 > 104857600 || i7 < 0) {
            throw new g(a3.n.e(i7, "String too long: "));
        }
        byte[] bArr2 = new byte[i7];
        this.f6759a.get(bArr2);
        try {
            return new String(bArr2, this.f6760b);
        } catch (UnsupportedEncodingException unused2) {
            return new String(bArr2);
        }
    }

    public final byte[] c(int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        byte b3 = aVar.f6761a;
        if (b3 == 9) {
            int iA = a(0, 0, true);
            if (iA < 0) {
                throw new g(a3.n.e(iA, "size invalid: "));
            }
            byte[] bArr = new byte[iA];
            for (int i6 = 0; i6 < iA; i6++) {
                bArr[i6] = a(bArr[0], 0, true);
            }
            return bArr;
        }
        if (b3 != 13) {
            throw new g("type mismatch.");
        }
        a aVar2 = new a();
        a(aVar2, this.f6759a);
        if (aVar2.f6761a != 0) {
            StringBuilder sbP = a3.n.p(i3, "type mismatch, tag: ", ", type: ");
            sbP.append((int) aVar.f6761a);
            sbP.append(", ");
            sbP.append((int) aVar2.f6761a);
            throw new g(sbP.toString());
        }
        int iA2 = a(0, 0, true);
        if (iA2 >= 0) {
            byte[] bArr2 = new byte[iA2];
            this.f6759a.get(bArr2);
            return bArr2;
        }
        StringBuilder sbP2 = a3.n.p(i3, "invalid size, tag: ", ", type: ");
        sbP2.append((int) aVar.f6761a);
        sbP2.append(", ");
        sbP2.append((int) aVar2.f6761a);
        sbP2.append(", size: ");
        sbP2.append(iA2);
        throw new g(sbP2.toString());
    }

    public h(byte[] bArr) {
        this.f6759a = ByteBuffer.wrap(bArr);
    }

    private static int a(a aVar, ByteBuffer byteBuffer) {
        byte b3 = byteBuffer.get();
        aVar.f6761a = (byte) (b3 & 15);
        int i3 = (b3 & 240) >> 4;
        aVar.f6762b = i3;
        if (i3 != 15) {
            return 1;
        }
        aVar.f6762b = byteBuffer.get();
        return 2;
    }

    public h(byte[] bArr, int i3) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.f6759a = byteBufferWrap;
        byteBufferWrap.position(4);
    }

    private boolean a(int i3) {
        int i6;
        try {
            a aVar = new a();
            while (true) {
                int iA = a(aVar, this.f6759a.duplicate());
                i6 = aVar.f6762b;
                if (i3 <= i6 || aVar.f6761a == 11) {
                    break;
                    break;
                }
                ByteBuffer byteBuffer = this.f6759a;
                byteBuffer.position(byteBuffer.position() + iA);
                a(aVar.f6761a);
            }
            return i3 == i6;
        } catch (g | BufferUnderflowException unused) {
        }
    }

    private void a() {
        a aVar = new a();
        do {
            a(aVar, this.f6759a);
            a(aVar.f6761a);
        } while (aVar.f6761a != 11);
    }

    private void a(byte b3) {
        int i3 = 0;
        switch (b3) {
            case 0:
                ByteBuffer byteBuffer = this.f6759a;
                byteBuffer.position(byteBuffer.position() + 1);
                return;
            case 1:
                ByteBuffer byteBuffer2 = this.f6759a;
                byteBuffer2.position(byteBuffer2.position() + 2);
                return;
            case 2:
                ByteBuffer byteBuffer3 = this.f6759a;
                byteBuffer3.position(byteBuffer3.position() + 4);
                return;
            case 3:
                ByteBuffer byteBuffer4 = this.f6759a;
                byteBuffer4.position(byteBuffer4.position() + 8);
                return;
            case 4:
                ByteBuffer byteBuffer5 = this.f6759a;
                byteBuffer5.position(byteBuffer5.position() + 4);
                return;
            case 5:
                ByteBuffer byteBuffer6 = this.f6759a;
                byteBuffer6.position(byteBuffer6.position() + 8);
                return;
            case 6:
                int i6 = this.f6759a.get();
                if (i6 < 0) {
                    i6 += GattError.GATT_CONN_CANCEL;
                }
                ByteBuffer byteBuffer7 = this.f6759a;
                byteBuffer7.position(byteBuffer7.position() + i6);
                return;
            case 7:
                int i7 = this.f6759a.getInt();
                ByteBuffer byteBuffer8 = this.f6759a;
                byteBuffer8.position(byteBuffer8.position() + i7);
                return;
            case 8:
                int iA = a(0, 0, true);
                while (i3 < (iA << 1)) {
                    a aVar = new a();
                    a(aVar, this.f6759a);
                    a(aVar.f6761a);
                    i3++;
                }
                return;
            case 9:
                int iA2 = a(0, 0, true);
                while (i3 < iA2) {
                    a aVar2 = new a();
                    a(aVar2, this.f6759a);
                    a(aVar2.f6761a);
                    i3++;
                }
                return;
            case 10:
                a();
                return;
            case 11:
            case 12:
                return;
            case 13:
                a aVar3 = new a();
                a(aVar3, this.f6759a);
                if (aVar3.f6761a == 0) {
                    int iA3 = a(0, 0, true);
                    ByteBuffer byteBuffer9 = this.f6759a;
                    byteBuffer9.position(byteBuffer9.position() + iA3);
                    return;
                } else {
                    StringBuilder sbP = a3.n.p(b3, "skipField with invalid type, type value: ", ", ");
                    sbP.append((int) aVar3.f6761a);
                    throw new g(sbP.toString());
                }
            default:
                throw new g("invalid type.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T[] b(T t6, int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        if (aVar.f6761a == 9) {
            int iA = a(0, 0, true);
            if (iA >= 0) {
                T[] tArr = (T[]) ((Object[]) Array.newInstance(t6.getClass(), iA));
                for (int i6 = 0; i6 < iA; i6++) {
                    tArr[i6] = a((Object) t6, 0, true);
                }
                return tArr;
            }
            throw new g(a3.n.e(iA, "size invalid: "));
        }
        throw new g("type mismatch.");
    }

    public final boolean a(int i3, boolean z4) {
        return a((byte) 0, i3, z4) != 0;
    }

    public final byte a(byte b3, int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return b3;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        byte b5 = aVar.f6761a;
        if (b5 == 0) {
            return this.f6759a.get();
        }
        if (b5 == 12) {
            return (byte) 0;
        }
        throw new g("type mismatch.");
    }

    public final short a(short s4, int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return s4;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        byte b3 = aVar.f6761a;
        if (b3 == 0) {
            return this.f6759a.get();
        }
        if (b3 == 1) {
            return this.f6759a.getShort();
        }
        if (b3 == 12) {
            return (short) 0;
        }
        throw new g("type mismatch.");
    }

    public final int a(int i3, int i6, boolean z4) {
        if (!a(i6)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return i3;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        byte b3 = aVar.f6761a;
        if (b3 == 0) {
            return this.f6759a.get();
        }
        if (b3 == 1) {
            return this.f6759a.getShort();
        }
        if (b3 == 2) {
            return this.f6759a.getInt();
        }
        if (b3 == 12) {
            return 0;
        }
        throw new g("type mismatch.");
    }

    public final long a(long j2, int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return j2;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        byte b3 = aVar.f6761a;
        if (b3 == 0) {
            return this.f6759a.get();
        }
        if (b3 == 1) {
            return this.f6759a.getShort();
        }
        if (b3 == 2) {
            return this.f6759a.getInt();
        }
        if (b3 == 3) {
            return this.f6759a.getLong();
        }
        if (b3 == 12) {
            return 0L;
        }
        throw new g("type mismatch.");
    }

    private float a(float f, int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return f;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        byte b3 = aVar.f6761a;
        if (b3 == 4) {
            return this.f6759a.getFloat();
        }
        if (b3 == 12) {
            return 0.0f;
        }
        throw new g("type mismatch.");
    }

    private double a(double d3, int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return d3;
        }
        a aVar = new a();
        a(aVar, this.f6759a);
        byte b3 = aVar.f6761a;
        if (b3 == 4) {
            return this.f6759a.getFloat();
        }
        if (b3 == 5) {
            return this.f6759a.getDouble();
        }
        if (b3 == 12) {
            return 0.0d;
        }
        throw new g("type mismatch.");
    }

    public final <K, V> HashMap<K, V> a(Map<K, V> map, int i3, boolean z4) {
        return (HashMap) a(new HashMap(), map, i3, z4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> Map<K, V> a(Map<K, V> map, Map<K, V> map2, int i3, boolean z4) {
        if (map2 != null && !map2.isEmpty()) {
            Map.Entry<K, V> next = map2.entrySet().iterator().next();
            K key = next.getKey();
            V value = next.getValue();
            if (a(i3)) {
                a aVar = new a();
                a(aVar, this.f6759a);
                if (aVar.f6761a == 8) {
                    int iA = a(0, 0, true);
                    if (iA < 0) {
                        throw new g(a3.n.e(iA, "size invalid: "));
                    }
                    for (int i6 = 0; i6 < iA; i6++) {
                        map.put(a(key, 0, true), a(value, 1, true));
                    }
                } else {
                    throw new g("type mismatch.");
                }
            } else if (z4) {
                throw new g("require field not exist.");
            }
            return map;
        }
        return new HashMap();
    }

    private <T> T[] a(T[] tArr, int i3, boolean z4) {
        if (tArr != null && tArr.length != 0) {
            return (T[]) b(tArr[0], i3, z4);
        }
        throw new g("unable to get type of key and value.");
    }

    public final j a(j jVar, int i3, boolean z4) {
        if (!a(i3)) {
            if (z4) {
                throw new g("require field not exist.");
            }
            return null;
        }
        try {
            j jVar2 = (j) jVar.getClass().newInstance();
            a aVar = new a();
            a(aVar, this.f6759a);
            if (aVar.f6761a == 10) {
                jVar2.a(this);
                a();
                return jVar2;
            }
            throw new g("type mismatch.");
        } catch (Exception e7) {
            throw new g(e7.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Object a(T t6, int i3, boolean z4) {
        if (t6 instanceof Byte) {
            return Byte.valueOf(a((byte) 0, i3, z4));
        }
        if (t6 instanceof Boolean) {
            return Boolean.valueOf(a((byte) 0, i3, z4) != 0);
        }
        if (t6 instanceof Short) {
            return Short.valueOf(a((short) 0, i3, z4));
        }
        if (t6 instanceof Integer) {
            return Integer.valueOf(a(0, i3, z4));
        }
        if (t6 instanceof Long) {
            return Long.valueOf(a(0L, i3, z4));
        }
        if (t6 instanceof Float) {
            return Float.valueOf(a(0.0f, i3, z4));
        }
        if (t6 instanceof Double) {
            return Double.valueOf(a(0.0d, i3, z4));
        }
        if (t6 instanceof String) {
            return String.valueOf(b(i3, z4));
        }
        if (t6 instanceof Map) {
            return (HashMap) a(new HashMap(), (Map) t6, i3, z4);
        }
        if (t6 instanceof List) {
            List list = (List) t6;
            if (list.isEmpty()) {
                return new ArrayList();
            }
            Object[] objArrB = b(list.get(0), i3, z4);
            if (objArrB == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : objArrB) {
                arrayList.add(obj);
            }
            return arrayList;
        }
        if (t6 instanceof j) {
            return a((j) t6, i3, z4);
        }
        if (t6.getClass().isArray()) {
            if (!(t6 instanceof byte[]) && !(t6 instanceof Byte[])) {
                if (t6 instanceof boolean[]) {
                    return d(i3, z4);
                }
                if (t6 instanceof short[]) {
                    return e(i3, z4);
                }
                if (t6 instanceof int[]) {
                    return f(i3, z4);
                }
                if (t6 instanceof long[]) {
                    return g(i3, z4);
                }
                if (t6 instanceof float[]) {
                    return h(i3, z4);
                }
                if (t6 instanceof double[]) {
                    return i(i3, z4);
                }
                return a((Object[]) t6, i3, z4);
            }
            return c(i3, z4);
        }
        throw new g("read object error: unsupport type.");
    }

    public final int a(String str) {
        this.f6760b = str;
        return 0;
    }
}
