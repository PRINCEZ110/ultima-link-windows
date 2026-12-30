package androidx.room;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class t implements i1.d, i1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TreeMap f2417i = new TreeMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f2419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f2420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double[] f2421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f2422e;
    public final byte[][] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f2423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2424h;

    public t(int i3) {
        this.f2418a = i3;
        int i6 = i3 + 1;
        this.f2423g = new int[i6];
        this.f2420c = new long[i6];
        this.f2421d = new double[i6];
        this.f2422e = new String[i6];
        this.f = new byte[i6][];
    }

    public static final t b(int i3, String str) {
        TreeMap treeMap = f2417i;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i3));
            if (entryCeilingEntry == null) {
                t tVar = new t(i3);
                tVar.f2419b = str;
                tVar.f2424h = i3;
                return tVar;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            t tVar2 = (t) entryCeilingEntry.getValue();
            tVar2.f2419b = str;
            tVar2.f2424h = i3;
            return tVar2;
        }
    }

    @Override // i1.c
    public final void D(int i3, long j2) {
        this.f2423g[i3] = 2;
        this.f2420c[i3] = j2;
    }

    @Override // i1.c
    public final void G(int i3, byte[] bArr) {
        this.f2423g[i3] = 5;
        this.f[i3] = bArr;
    }

    @Override // i1.c
    public final void c(int i3, String str) {
        this.f2423g[i3] = 4;
        this.f2422e[i3] = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // i1.d
    public final void d(i1.c cVar) {
        int i3 = this.f2424h;
        if (1 > i3) {
            return;
        }
        int i6 = 1;
        while (true) {
            int i7 = this.f2423g[i6];
            if (i7 == 1) {
                cVar.s(i6);
            } else if (i7 == 2) {
                cVar.D(i6, this.f2420c[i6]);
            } else if (i7 == 3) {
                cVar.o(this.f2421d[i6], i6);
            } else if (i7 == 4) {
                String str = this.f2422e[i6];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                cVar.c(i6, str);
            } else if (i7 == 5) {
                byte[] bArr = this.f[i6];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                cVar.G(i6, bArr);
            }
            if (i6 == i3) {
                return;
            } else {
                i6++;
            }
        }
    }

    @Override // i1.d
    public final String m() {
        String str = this.f2419b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void n() {
        TreeMap treeMap = f2417i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f2418a), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                s5.d.d(it, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i3 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i3;
                }
            }
        }
    }

    @Override // i1.c
    public final void o(double d3, int i3) {
        this.f2423g[i3] = 3;
        this.f2421d[i3] = d3;
    }

    @Override // i1.c
    public final void s(int i3) {
        this.f2423g[i3] = 1;
    }
}
