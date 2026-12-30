package com.tencent.bugly.proguard;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f6763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6764b;

    public i(int i3) {
        this.f6764b = "GBK";
        this.f6763a = ByteBuffer.allocate(i3);
    }

    public final ByteBuffer a() {
        return this.f6763a;
    }

    public final byte[] b() {
        byte[] bArr = new byte[this.f6763a.position()];
        System.arraycopy(this.f6763a.array(), 0, bArr, 0, this.f6763a.position());
        return bArr;
    }

    private void a(int i3) {
        if (this.f6763a.remaining() < i3) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((this.f6763a.capacity() + i3) << 1);
            byteBufferAllocate.put(this.f6763a.array(), 0, this.f6763a.position());
            this.f6763a = byteBufferAllocate;
        }
    }

    private void b(byte b3, int i3) {
        if (i3 < 15) {
            this.f6763a.put((byte) (b3 | (i3 << 4)));
        } else {
            if (i3 < 256) {
                this.f6763a.put((byte) (b3 | 240));
                this.f6763a.put((byte) i3);
                return;
            }
            throw new b(a3.n.e(i3, "tag is too large: "));
        }
    }

    public i() {
        this(128);
    }

    public final void a(boolean z4, int i3) {
        a(z4 ? (byte) 1 : (byte) 0, i3);
    }

    public final void a(byte b3, int i3) {
        a(3);
        if (b3 == 0) {
            b((byte) 12, i3);
        } else {
            b((byte) 0, i3);
            this.f6763a.put(b3);
        }
    }

    public final void a(short s4, int i3) {
        a(4);
        if (s4 >= -128 && s4 <= 127) {
            a((byte) s4, i3);
        } else {
            b((byte) 1, i3);
            this.f6763a.putShort(s4);
        }
    }

    public final void a(int i3, int i6) {
        a(6);
        if (i3 >= -32768 && i3 <= 32767) {
            a((short) i3, i6);
        } else {
            b((byte) 2, i6);
            this.f6763a.putInt(i3);
        }
    }

    public final void a(long j2, int i3) {
        a(10);
        if (j2 >= -2147483648L && j2 <= 2147483647L) {
            a((int) j2, i3);
        } else {
            b((byte) 3, i3);
            this.f6763a.putLong(j2);
        }
    }

    public final void a(String str, int i3) {
        byte[] bytes;
        try {
            bytes = str.getBytes(this.f6764b);
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        a(bytes.length + 10);
        if (bytes.length > 255) {
            b((byte) 7, i3);
            this.f6763a.putInt(bytes.length);
            this.f6763a.put(bytes);
        } else {
            b((byte) 6, i3);
            this.f6763a.put((byte) bytes.length);
            this.f6763a.put(bytes);
        }
    }

    public final <K, V> void a(Map<K, V> map, int i3) {
        a(8);
        b((byte) 8, i3);
        a(map == null ? 0 : map.size(), 0);
        if (map != null) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                a(entry.getKey(), 0);
                a(entry.getValue(), 1);
            }
        }
    }

    public final void a(byte[] bArr, int i3) {
        a(bArr.length + 8);
        b((byte) 13, i3);
        b((byte) 0, 0);
        a(bArr.length, 0);
        this.f6763a.put(bArr);
    }

    public final <T> void a(Collection<T> collection, int i3) {
        a(8);
        b((byte) 9, i3);
        a(collection == null ? 0 : collection.size(), 0);
        if (collection != null) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                a(it.next(), 0);
            }
        }
    }

    public final void a(j jVar, int i3) {
        a(2);
        b((byte) 10, i3);
        jVar.a(this);
        a(2);
        b((byte) 11, 0);
    }

    public final void a(Object obj, int i3) {
        if (obj instanceof Byte) {
            a(((Byte) obj).byteValue(), i3);
            return;
        }
        if (obj instanceof Boolean) {
            a(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0, i3);
            return;
        }
        if (obj instanceof Short) {
            a(((Short) obj).shortValue(), i3);
            return;
        }
        if (obj instanceof Integer) {
            a(((Integer) obj).intValue(), i3);
            return;
        }
        if (obj instanceof Long) {
            a(((Long) obj).longValue(), i3);
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            a(6);
            b((byte) 4, i3);
            this.f6763a.putFloat(fFloatValue);
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            a(10);
            b((byte) 5, i3);
            this.f6763a.putDouble(dDoubleValue);
            return;
        }
        if (obj instanceof String) {
            a((String) obj, i3);
            return;
        }
        if (obj instanceof Map) {
            a((Map) obj, i3);
            return;
        }
        if (obj instanceof List) {
            a((Collection) obj, i3);
            return;
        }
        if (obj instanceof j) {
            a(2);
            b((byte) 10, i3);
            ((j) obj).a(this);
            a(2);
            b((byte) 11, 0);
            return;
        }
        if (obj instanceof byte[]) {
            a((byte[]) obj, i3);
            return;
        }
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            a(8);
            b((byte) 9, i3);
            a(zArr.length, 0);
            for (boolean z4 : zArr) {
                a(z4 ? (byte) 1 : (byte) 0, 0);
            }
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            a(8);
            b((byte) 9, i3);
            a(sArr.length, 0);
            for (short s4 : sArr) {
                a(s4, 0);
            }
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            a(8);
            b((byte) 9, i3);
            a(iArr.length, 0);
            for (int i6 : iArr) {
                a(i6, 0);
            }
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            a(8);
            b((byte) 9, i3);
            a(jArr.length, 0);
            for (long j2 : jArr) {
                a(j2, 0);
            }
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            a(8);
            b((byte) 9, i3);
            a(fArr.length, 0);
            for (float f : fArr) {
                a(6);
                b((byte) 4, 0);
                this.f6763a.putFloat(f);
            }
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            a(8);
            b((byte) 9, i3);
            a(dArr.length, 0);
            for (double d3 : dArr) {
                a(10);
                b((byte) 5, 0);
                this.f6763a.putDouble(d3);
            }
            return;
        }
        if (obj.getClass().isArray()) {
            Object[] objArr = (Object[]) obj;
            a(8);
            b((byte) 9, i3);
            a(objArr.length, 0);
            for (Object obj2 : objArr) {
                a(obj2, 0);
            }
            return;
        }
        if (obj instanceof Collection) {
            a((Collection) obj, i3);
        } else {
            throw new b("write object error: unsupport type. " + obj.getClass());
        }
    }

    public final int a(String str) {
        this.f6764b = str;
        return 0;
    }
}
