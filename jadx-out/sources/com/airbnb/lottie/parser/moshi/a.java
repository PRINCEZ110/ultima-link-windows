package com.airbnb.lottie.parser.moshi;

import a0.u;
import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f3059e = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f3061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f3062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f3063d;

    static {
        for (int i3 = 0; i3 <= 31; i3++) {
            f3059e[i3] = String.format("\\u%04x", Integer.valueOf(i3));
        }
        String[] strArr = f3059e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract int A();

    public abstract String H();

    public abstract JsonReader$Token K();

    public final void P(int i3) {
        int i6 = this.f3060a;
        int[] iArr = this.f3061b;
        if (i6 == iArr.length) {
            if (i6 == 256) {
                throw new JsonDataException("Nesting too deep at " + q());
            }
            this.f3061b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f3062c;
            this.f3062c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f3063d;
            this.f3063d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f3061b;
        int i7 = this.f3060a;
        this.f3060a = i7 + 1;
        iArr3[i7] = i3;
    }

    public abstract int R(u uVar);

    public abstract void S();

    public abstract void T();

    public final void U(String str) throws JsonEncodingException {
        throw new JsonEncodingException(str + " at path " + q());
    }

    public abstract void b();

    public abstract void d();

    public abstract void m();

    public abstract void n();

    public final String q() {
        int i3 = this.f3060a;
        int[] iArr = this.f3061b;
        String[] strArr = this.f3062c;
        int[] iArr2 = this.f3063d;
        StringBuilder sb = new StringBuilder("$");
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = iArr[i6];
            if (i7 == 1 || i7 == 2) {
                sb.append('[');
                sb.append(iArr2[i6]);
                sb.append(']');
            } else if (i7 == 3 || i7 == 4 || i7 == 5) {
                sb.append('.');
                String str = strArr[i6];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public abstract boolean t();

    public abstract boolean x();

    public abstract double z();
}
