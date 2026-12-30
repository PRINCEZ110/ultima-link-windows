package p;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f9761e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f9763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f9764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9765d;

    public e() {
        this(10);
    }

    public final void a() {
        int i3 = this.f9765d;
        Object[] objArr = this.f9764c;
        for (int i6 = 0; i6 < i3; i6++) {
            objArr[i6] = null;
        }
        this.f9765d = 0;
        this.f9762a = false;
    }

    public final void b() {
        int i3 = this.f9765d;
        long[] jArr = this.f9763b;
        Object[] objArr = this.f9764c;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            Object obj = objArr[i7];
            if (obj != f9761e) {
                if (i7 != i6) {
                    jArr[i6] = jArr[i7];
                    objArr[i6] = obj;
                    objArr[i7] = null;
                }
                i6++;
            }
        }
        this.f9762a = false;
        this.f9765d = i6;
    }

    public final Object c(long j2, Long l6) {
        Object obj;
        int iB = d.b(this.f9763b, this.f9765d, j2);
        return (iB < 0 || (obj = this.f9764c[iB]) == f9761e) ? l6 : obj;
    }

    public final Object clone() {
        try {
            e eVar = (e) super.clone();
            eVar.f9763b = (long[]) this.f9763b.clone();
            eVar.f9764c = (Object[]) this.f9764c.clone();
            return eVar;
        } catch (CloneNotSupportedException e7) {
            throw new AssertionError(e7);
        }
    }

    public final long d(int i3) {
        if (this.f9762a) {
            b();
        }
        return this.f9763b[i3];
    }

    public final void e(long j2, Object obj) {
        int iB = d.b(this.f9763b, this.f9765d, j2);
        if (iB >= 0) {
            this.f9764c[iB] = obj;
            return;
        }
        int i3 = ~iB;
        int i6 = this.f9765d;
        if (i3 < i6) {
            Object[] objArr = this.f9764c;
            if (objArr[i3] == f9761e) {
                this.f9763b[i3] = j2;
                objArr[i3] = obj;
                return;
            }
        }
        if (this.f9762a && i6 >= this.f9763b.length) {
            b();
            i3 = ~d.b(this.f9763b, this.f9765d, j2);
        }
        int i7 = this.f9765d;
        if (i7 >= this.f9763b.length) {
            int i8 = (i7 + 1) * 8;
            for (int i9 = 4; i9 < 32; i9++) {
                int i10 = (1 << i9) - 12;
                if (i8 <= i10) {
                    i8 = i10;
                    break;
                }
            }
            int i11 = i8 / 8;
            long[] jArr = new long[i11];
            Object[] objArr2 = new Object[i11];
            long[] jArr2 = this.f9763b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f9764c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f9763b = jArr;
            this.f9764c = objArr2;
        }
        int i12 = this.f9765d - i3;
        if (i12 != 0) {
            long[] jArr3 = this.f9763b;
            int i13 = i3 + 1;
            System.arraycopy(jArr3, i3, jArr3, i13, i12);
            Object[] objArr4 = this.f9764c;
            System.arraycopy(objArr4, i3, objArr4, i13, this.f9765d - i3);
        }
        this.f9763b[i3] = j2;
        this.f9764c[i3] = obj;
        this.f9765d++;
    }

    public final void f(long j2) {
        int iB = d.b(this.f9763b, this.f9765d, j2);
        if (iB >= 0) {
            Object[] objArr = this.f9764c;
            Object obj = objArr[iB];
            Object obj2 = f9761e;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.f9762a = true;
            }
        }
    }

    public final int g() {
        if (this.f9762a) {
            b();
        }
        return this.f9765d;
    }

    public final Object h(int i3) {
        if (this.f9762a) {
            b();
        }
        return this.f9764c[i3];
    }

    public final String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f9765d * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f9765d; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(d(i3));
            sb.append('=');
            Object objH = h(i3);
            if (objH != this) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public e(int i3) {
        this.f9762a = false;
        if (i3 == 0) {
            this.f9763b = d.f9759b;
            this.f9764c = d.f9760c;
            return;
        }
        int i6 = i3 * 8;
        for (int i7 = 4; i7 < 32; i7++) {
            int i8 = (1 << i7) - 12;
            if (i6 <= i8) {
                i6 = i8;
                break;
            }
        }
        int i9 = i6 / 8;
        this.f9763b = new long[i9];
        this.f9764c = new Object[i9];
    }
}
