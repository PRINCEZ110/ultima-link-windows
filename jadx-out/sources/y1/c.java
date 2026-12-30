package y1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f10827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f10828b;

    public c(float[] fArr, int[] iArr) {
        this.f10827a = fArr;
        this.f10828b = iArr;
    }

    public final c a(float[] fArr) {
        int iR;
        int[] iArr = new int[fArr.length];
        for (int i3 = 0; i3 < fArr.length; i3++) {
            float f = fArr[i3];
            float[] fArr2 = this.f10827a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f);
            int[] iArr2 = this.f10828b;
            if (iBinarySearch >= 0) {
                iR = iArr2[iBinarySearch];
            } else {
                int i6 = -(iBinarySearch + 1);
                if (i6 == 0) {
                    iR = iArr2[0];
                } else if (i6 == iArr2.length - 1) {
                    iR = iArr2[iArr2.length - 1];
                } else {
                    int i7 = i6 - 1;
                    float f3 = fArr2[i7];
                    iR = m2.a.r(iArr2[i7], (f - f3) / (fArr2[i6] - f3), iArr2[i6]);
                }
            }
            iArr[i3] = iR;
        }
        return new c(fArr, iArr);
    }
}
