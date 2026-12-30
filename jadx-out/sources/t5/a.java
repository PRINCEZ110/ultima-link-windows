package t5;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10358c;

    public a(int i3, int i6, int i7) {
        if (i7 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i7 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f10356a = i3;
        if (i7 > 0) {
            if (i3 < i6) {
                int i8 = i6 % i7;
                int i9 = i3 % i7;
                int i10 = ((i8 < 0 ? i8 + i7 : i8) - (i9 < 0 ? i9 + i7 : i9)) % i7;
                i6 -= i10 < 0 ? i10 + i7 : i10;
            }
        } else {
            if (i7 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i3 > i6) {
                int i11 = -i7;
                int i12 = i3 % i11;
                int i13 = i6 % i11;
                int i14 = ((i12 < 0 ? i12 + i11 : i12) - (i13 < 0 ? i13 + i11 : i13)) % i11;
                i6 += i14 < 0 ? i14 + i11 : i14;
            }
        }
        this.f10357b = i6;
        this.f10358c = i7;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f10356a, this.f10357b, this.f10358c);
    }
}
