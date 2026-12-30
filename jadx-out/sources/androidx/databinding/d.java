package androidx.databinding;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f1533a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1534b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f1535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f1537e;

    public d(c cVar) {
        this.f1537e = cVar;
    }

    public final synchronized void a(Object obj) {
        try {
            if (obj == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int iLastIndexOf = this.f1533a.lastIndexOf(obj);
            if (iLastIndexOf < 0 || b(iLastIndexOf)) {
                this.f1533a.add(obj);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean b(int i3) {
        int i6;
        if (i3 < 64) {
            return ((1 << i3) & this.f1534b) != 0;
        }
        long[] jArr = this.f1535c;
        if (jArr != null && (i6 = (i3 / 64) - 1) < jArr.length) {
            return ((1 << (i3 % 64)) & jArr[i6]) != 0;
        }
        return false;
    }

    public final synchronized void c(a aVar, int i3) {
        try {
            try {
                this.f1536d++;
                int size = this.f1533a.size();
                long[] jArr = this.f1535c;
                int length = jArr == null ? -1 : jArr.length - 1;
                e(aVar, i3, length);
                d(aVar, i3, (length + 2) * 64, size, 0L);
                int i6 = this.f1536d - 1;
                this.f1536d = i6;
                if (i6 == 0) {
                    long[] jArr2 = this.f1535c;
                    if (jArr2 != null) {
                        for (int length2 = jArr2.length - 1; length2 >= 0; length2--) {
                            long j2 = this.f1535c[length2];
                            if (j2 != 0) {
                                g((length2 + 1) * 64, j2);
                                this.f1535c[length2] = 0;
                            }
                        }
                    }
                    long j5 = this.f1534b;
                    if (j5 != 0) {
                        g(0, j5);
                        this.f1534b = 0L;
                    }
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final Object clone() {
        d dVar;
        CloneNotSupportedException e7;
        synchronized (this) {
            try {
                dVar = (d) super.clone();
                try {
                    dVar.f1534b = 0L;
                    dVar.f1535c = null;
                    dVar.f1536d = 0;
                    dVar.f1533a = new ArrayList();
                    int size = this.f1533a.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        if (!b(i3)) {
                            dVar.f1533a.add(this.f1533a.get(i3));
                        }
                    }
                } catch (CloneNotSupportedException e8) {
                    e7 = e8;
                    e7.printStackTrace();
                }
            } catch (CloneNotSupportedException e9) {
                dVar = null;
                e7 = e9;
            }
        }
        return dVar;
    }

    public final void d(a aVar, int i3, int i6, int i7, long j2) {
        long j5 = 1;
        while (i6 < i7) {
            if ((j2 & j5) == 0) {
                this.f1537e.a(this.f1533a.get(i6), aVar, i3);
            }
            j5 <<= 1;
            i6++;
        }
    }

    public final void e(a aVar, int i3, int i6) {
        if (i6 < 0) {
            d(aVar, i3, 0, Math.min(64, this.f1533a.size()), this.f1534b);
            return;
        }
        long j2 = this.f1535c[i6];
        int i7 = (i6 + 1) * 64;
        int iMin = Math.min(this.f1533a.size(), i7 + 64);
        e(aVar, i3, i6 - 1);
        d(aVar, i3, i7, iMin, j2);
    }

    public final synchronized void f(Object obj) {
        try {
            if (this.f1536d == 0) {
                this.f1533a.remove(obj);
            } else {
                int iLastIndexOf = this.f1533a.lastIndexOf(obj);
                if (iLastIndexOf >= 0) {
                    h(iLastIndexOf);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void g(int i3, long j2) {
        long j5 = Long.MIN_VALUE;
        for (int i6 = i3 + 63; i6 >= i3; i6--) {
            if ((j2 & j5) != 0) {
                this.f1533a.remove(i6);
            }
            j5 >>>= 1;
        }
    }

    public final void h(int i3) {
        if (i3 < 64) {
            this.f1534b = (1 << i3) | this.f1534b;
            return;
        }
        int i6 = (i3 / 64) - 1;
        long[] jArr = this.f1535c;
        if (jArr == null) {
            this.f1535c = new long[this.f1533a.size() / 64];
        } else if (jArr.length <= i6) {
            long[] jArr2 = new long[this.f1533a.size() / 64];
            long[] jArr3 = this.f1535c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f1535c = jArr2;
        }
        long j2 = 1 << (i3 % 64);
        long[] jArr4 = this.f1535c;
        jArr4[i6] = j2 | jArr4[i6];
    }
}
