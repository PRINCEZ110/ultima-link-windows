package b2;

import android.content.Context;
import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class m implements f0, o3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2621a;

    /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
    @Override // b2.f0
    public Object a(com.airbnb.lottie.parser.moshi.a aVar, float f) {
        int i3;
        int iArgb;
        float f3;
        int iArgb2;
        float f7;
        float fD;
        ArrayList arrayList = new ArrayList();
        int i6 = 1;
        int i7 = 0;
        boolean z4 = aVar.K() == JsonReader$Token.f3049a;
        if (z4) {
            aVar.b();
        }
        while (aVar.t()) {
            arrayList.add(Float.valueOf((float) aVar.z()));
        }
        int i8 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f2621a = 2;
        }
        if (z4) {
            aVar.m();
        }
        if (this.f2621a == -1) {
            this.f2621a = arrayList.size() / 4;
        }
        int i9 = this.f2621a;
        float[] fArr = new float[i9];
        int[] iArr = new int[i9];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i3 = this.f2621a * 4;
            if (i10 >= i3) {
                break;
            }
            int i13 = i10 / 4;
            double dFloatValue = ((Float) arrayList.get(i10)).floatValue();
            int i14 = i7;
            int i15 = i10 % 4;
            if (i15 != 0) {
                if (i15 == i6) {
                    i11 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 2) {
                    i12 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 3) {
                    iArr[i13] = Color.argb(255, i11, i12, (int) (dFloatValue * 255.0d));
                }
            } else if (i13 > 0) {
                float f8 = (float) dFloatValue;
                if (fArr[i13 - 1] >= f8) {
                    fArr[i13] = f8 + 0.01f;
                } else {
                    fArr[i13] = (float) dFloatValue;
                }
            } else {
                fArr[i13] = (float) dFloatValue;
            }
            i10++;
            i7 = i14;
            i6 = 1;
        }
        int i16 = i7;
        y1.c cVar = new y1.c(fArr, iArr);
        if (arrayList.size() <= i3) {
            return cVar;
        }
        int size = (arrayList.size() - i3) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i17 = i16;
        while (i3 < arrayList.size()) {
            if (i3 % 2 == 0) {
                fArr2[i17] = ((Float) arrayList.get(i3)).floatValue();
            } else {
                fArr3[i17] = ((Float) arrayList.get(i3)).floatValue();
                i17++;
            }
            i3++;
        }
        float[] fArrCopyOf = cVar.f10827a;
        if (fArrCopyOf.length == 0) {
            fArrCopyOf = fArr2;
        } else if (size != 0) {
            int length = fArrCopyOf.length + size;
            float[] fArr4 = new float[length];
            int i18 = i16;
            int i19 = i18;
            int i20 = i19;
            int i21 = i20;
            while (i18 < length) {
                float f9 = i20 < fArrCopyOf.length ? fArrCopyOf[i20] : Float.NaN;
                float f10 = i21 < size ? fArr2[i21] : Float.NaN;
                if (Float.isNaN(f10) || f9 < f10) {
                    fArr4[i18] = f9;
                    i20++;
                } else if (Float.isNaN(f9) || f10 < f9) {
                    fArr4[i18] = f10;
                    i21++;
                } else {
                    fArr4[i18] = f9;
                    i20++;
                    i21++;
                    i19++;
                }
                i18++;
            }
            fArrCopyOf = i19 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i19);
        }
        int length2 = fArrCopyOf.length;
        int[] iArr2 = new int[length2];
        int i22 = i16;
        while (i22 < length2) {
            float f11 = fArrCopyOf[i22];
            int iBinarySearch = Arrays.binarySearch(fArr, f11);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f11);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f12 = fArr3[iBinarySearch2];
                if (i9 < 2 || f11 == fArr[i16]) {
                    iArgb = iArr[i16];
                } else {
                    int i23 = 1;
                    while (true) {
                        if (i23 >= i9) {
                            throw new IllegalArgumentException("Unreachable code.");
                        }
                        f3 = fArr[i23];
                        if (f3 >= f11 || i23 == i9 - 1) {
                            break;
                        }
                        i23++;
                    }
                    int i24 = i23 - 1;
                    float f13 = fArr[i24];
                    float f14 = (f11 - f13) / (f3 - f13);
                    int i25 = iArr[i23];
                    int i26 = iArr[i24];
                    iArgb = Color.argb((int) (f12 * 255.0f), m2.a.r(Color.red(i26), f14, Color.red(i25)), m2.a.r(Color.green(i26), f14, Color.green(i25)), m2.a.r(Color.blue(i26), f14, Color.blue(i25)));
                }
                iArr2[i22] = iArgb;
            } else {
                int i27 = iArr[iBinarySearch];
                if (size < i8 || f11 <= fArr2[i16]) {
                    iArgb2 = Color.argb((int) (fArr3[i16] * 255.0f), Color.red(i27), Color.green(i27), Color.blue(i27));
                } else {
                    int i28 = 1;
                    while (true) {
                        if (i28 >= size) {
                            throw new IllegalArgumentException("Unreachable code.");
                        }
                        f7 = fArr2[i28];
                        if (f7 >= f11 || i28 == size - 1) {
                            break;
                        }
                        i28++;
                    }
                    if (f7 <= f11) {
                        fD = fArr3[i28];
                    } else {
                        int i29 = i28 - 1;
                        float f15 = fArr2[i29];
                        fD = d2.f.d(fArr3[i29], fArr3[i28], (f11 - f15) / (f7 - f15));
                    }
                    iArgb2 = Color.argb((int) (fD * 255.0f), Color.red(i27), Color.green(i27), Color.blue(i27));
                }
                iArr2[i22] = iArgb2;
                i9 = i9;
            }
            i22++;
            i9 = i9;
            i8 = 2;
        }
        return new y1.c(fArrCopyOf, iArr2);
    }

    @Override // o3.b
    public int c(Context context, String str) {
        return this.f2621a;
    }

    @Override // o3.b
    public int d(Context context, String str, boolean z4) {
        return 0;
    }
}
