package s;

import android.util.SparseArray;
import android.view.View;
import androidx.appcompat.app.u0;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f10009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10010b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u3.f[] f10015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r.b f10016i;
    public int[] m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double[] f10020n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public double[] f10021o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String[] f10022p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int[] f10023q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public HashMap f10028v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public HashMap f10029w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public HashMap f10030x;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10011c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f10012d = new v();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f10013e = new v();
    public final m f = new m();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f10014g = new m();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10017j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f10018k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10019l = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float[] f10024r = new float[4];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f10025s = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float[] f10026t = new float[1];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f10027u = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f10031y = -1;

    public n(View view) {
        this.f10009a = view;
        this.f10010b = view.getId();
        view.getLayoutParams();
    }

    public final float a(float f, float[] fArr) {
        float f3 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f7 = this.f10019l;
            if (f7 != 1.0d) {
                float f8 = this.f10018k;
                if (f < f8) {
                    f = 0.0f;
                }
                if (f > f8 && f < 1.0d) {
                    f = (f - f8) * f7;
                }
            }
        }
        r.e eVar = this.f10012d.f10058a;
        ArrayList arrayList = this.f10025s;
        int size = arrayList.size();
        float f9 = Float.NaN;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            v vVar = (v) obj;
            r.e eVar2 = vVar.f10058a;
            if (eVar2 != null) {
                float f10 = vVar.f10060c;
                if (f10 < f) {
                    eVar = eVar2;
                    f3 = f10;
                } else if (Float.isNaN(f9)) {
                    f9 = vVar.f10060c;
                }
            }
        }
        if (eVar != null) {
            float f11 = (Float.isNaN(f9) ? 1.0f : f9) - f3;
            double d3 = (f - f3) / f11;
            f = (((float) eVar.a(d3)) * f11) + f3;
            if (fArr != null) {
                fArr[0] = (float) eVar.b(d3);
            }
        }
        return f;
    }

    public final void b(float f, float f3, float f7, float[] fArr) {
        double[] dArr;
        float[] fArr2 = this.f10026t;
        float fA = a(f, fArr2);
        u3.f[] fVarArr = this.f10015h;
        v vVar = this.f10012d;
        int i3 = 0;
        if (fVarArr == null) {
            v vVar2 = this.f10013e;
            float f8 = vVar2.f10062e - vVar.f10062e;
            float f9 = vVar2.f - vVar.f;
            float f10 = vVar2.f10063g - vVar.f10063g;
            float f11 = (vVar2.f10064h - vVar.f10064h) + f9;
            fArr[0] = ((f10 + f8) * f3) + ((1.0f - f3) * f8);
            fArr[1] = (f11 * f7) + ((1.0f - f7) * f9);
            return;
        }
        double d3 = fA;
        fVarArr[0].A(d3, this.f10021o);
        this.f10015h[0].x(d3, this.f10020n);
        float f12 = fArr2[0];
        while (true) {
            dArr = this.f10021o;
            if (i3 >= dArr.length) {
                break;
            }
            dArr[i3] = dArr[i3] * ((double) f12);
            i3++;
        }
        r.b bVar = this.f10016i;
        if (bVar == null) {
            int[] iArr = this.m;
            double[] dArr2 = this.f10020n;
            vVar.getClass();
            v.d(f3, f7, fArr, iArr, dArr, dArr2);
            return;
        }
        double[] dArr3 = this.f10020n;
        if (dArr3.length > 0) {
            bVar.x(d3, dArr3);
            this.f10016i.A(d3, this.f10021o);
            int[] iArr2 = this.m;
            double[] dArr4 = this.f10021o;
            double[] dArr5 = this.f10020n;
            vVar.getClass();
            v.d(f3, f7, fArr, iArr2, dArr4, dArr5);
        }
    }

    public final boolean c(float f, long j2, View view, t tVar) {
        boolean zB;
        g0 g0Var;
        float f3;
        g0 g0Var2 = null;
        float fA = a(f, null);
        HashMap map = this.f10029w;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((d0) it.next()).c(view, fA);
            }
        }
        HashMap map2 = this.f10028v;
        if (map2 != null) {
            g0 g0Var3 = null;
            zB = false;
            for (i0 i0Var : map2.values()) {
                if (i0Var instanceof g0) {
                    g0Var3 = (g0) i0Var;
                } else {
                    zB |= i0Var.b(fA, j2, view, tVar);
                }
            }
            g0Var2 = g0Var3;
        } else {
            zB = false;
        }
        u3.f[] fVarArr = this.f10015h;
        v vVar = this.f10012d;
        if (fVarArr != null) {
            double d3 = fA;
            fVarArr[0].x(d3, this.f10020n);
            this.f10015h[0].A(d3, this.f10021o);
            r.b bVar = this.f10016i;
            if (bVar != null) {
                double[] dArr = this.f10020n;
                if (dArr.length > 0) {
                    bVar.x(d3, dArr);
                    this.f10016i.A(d3, this.f10021o);
                }
            }
            int[] iArr = this.m;
            double[] dArr2 = this.f10020n;
            double[] dArr3 = this.f10021o;
            float f7 = vVar.f10062e;
            float f8 = vVar.f;
            float f9 = vVar.f10063g;
            float f10 = vVar.f10064h;
            int i3 = 1;
            if (iArr.length != 0) {
                g0Var = g0Var2;
                if (vVar.f10068l.length <= iArr[iArr.length - 1]) {
                    int i6 = iArr[iArr.length - 1] + 1;
                    vVar.f10068l = new double[i6];
                    vVar.m = new double[i6];
                }
            } else {
                g0Var = g0Var2;
            }
            float f11 = f9;
            Arrays.fill(vVar.f10068l, Double.NaN);
            for (int i7 = 0; i7 < iArr.length; i7++) {
                double[] dArr4 = vVar.f10068l;
                int i8 = iArr[i7];
                dArr4[i8] = dArr2[i7];
                vVar.m[i8] = dArr3[i7];
            }
            int i9 = 0;
            float f12 = f10;
            float f13 = Float.NaN;
            float f14 = 0.0f;
            float f15 = 0.0f;
            float f16 = 0.0f;
            float f17 = 0.0f;
            while (true) {
                double[] dArr5 = vVar.f10068l;
                if (i9 >= dArr5.length) {
                    break;
                }
                if (Double.isNaN(dArr5[i9])) {
                    f3 = f12;
                } else {
                    f3 = f12;
                    float f18 = (float) (Double.isNaN(vVar.f10068l[i9]) ? 0.0d : vVar.f10068l[i9] + 0.0d);
                    float f19 = (float) vVar.m[i9];
                    if (i9 == i3) {
                        f14 = f19;
                        f7 = f18;
                    } else if (i9 == 2) {
                        f16 = f19;
                        f8 = f18;
                    } else if (i9 != 3) {
                        if (i9 == 4) {
                            f17 = f19;
                            f12 = f18;
                        } else if (i9 == 5) {
                            f12 = f3;
                            f13 = f18;
                        }
                        i9++;
                        i3 = 1;
                    } else {
                        f15 = f19;
                        f11 = f18;
                    }
                }
                f12 = f3;
                i9++;
                i3 = 1;
            }
            float f20 = f12;
            if (!Float.isNaN(f13)) {
                view.setRotation((float) (Math.toDegrees(Math.atan2((f17 / 2.0f) + f16, (f15 / 2.0f) + f14)) + ((double) f13) + ((double) (Float.isNaN(Float.NaN) ? 0.0f : Float.NaN))));
            } else if (!Float.isNaN(Float.NaN)) {
                view.setRotation(Float.NaN);
            }
            float f21 = f7 + 0.5f;
            int i10 = (int) f21;
            float f22 = f8 + 0.5f;
            int i11 = (int) f22;
            int i12 = (int) (f21 + f11);
            int i13 = (int) (f22 + f20);
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            if (i14 != view.getMeasuredWidth() || i15 != view.getMeasuredHeight()) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i14, 1073741824), View.MeasureSpec.makeMeasureSpec(i15, 1073741824));
            }
            view.layout(i10, i11, i12, i13);
            HashMap map3 = this.f10029w;
            if (map3 != null) {
                for (d0 d0Var : map3.values()) {
                    if (d0Var instanceof b0) {
                        double[] dArr6 = this.f10021o;
                        view.setRotation(((b0) d0Var).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                    }
                }
            }
            if (g0Var != null) {
                double[] dArr7 = this.f10021o;
                double d7 = dArr7[0];
                double d8 = dArr7[1];
                g0 g0Var4 = g0Var;
                view.setRotation(g0Var4.a(fA, j2, view, tVar) + ((float) Math.toDegrees(Math.atan2(d8, d7))));
                zB |= g0Var4.f9992d;
            }
            int i16 = 1;
            while (true) {
                u3.f[] fVarArr2 = this.f10015h;
                if (i16 >= fVarArr2.length) {
                    break;
                }
                u3.f fVar = fVarArr2[i16];
                float[] fArr = this.f10024r;
                fVar.y(d3, fArr);
                ((androidx.constraintlayout.widget.a) vVar.f10067k.get(this.f10022p[i16 - 1])).g(view, fArr);
                i16++;
            }
            m mVar = this.f;
            if (mVar.f9995b == 0) {
                if (fA <= 0.0f) {
                    view.setVisibility(mVar.f9996c);
                } else {
                    m mVar2 = this.f10014g;
                    if (fA >= 1.0f) {
                        view.setVisibility(mVar2.f9996c);
                    } else if (mVar2.f9996c != mVar.f9996c) {
                        view.setVisibility(0);
                    }
                }
            }
        } else {
            boolean z4 = zB;
            float f23 = vVar.f10062e;
            v vVar2 = this.f10013e;
            float fA2 = a3.n.a(vVar2.f10062e, f23, fA, f23);
            float f24 = vVar.f;
            float fA3 = a3.n.a(vVar2.f, f24, fA, f24);
            float f25 = vVar.f10063g;
            float f26 = vVar2.f10063g;
            float fA4 = a3.n.a(f26, f25, fA, f25);
            float f27 = vVar.f10064h;
            float f28 = vVar2.f10064h;
            float f29 = fA2 + 0.5f;
            int i17 = (int) f29;
            float f30 = fA3 + 0.5f;
            int i18 = (int) f30;
            int i19 = (int) (f29 + fA4);
            int iA = (int) (f30 + a3.n.a(f28, f27, fA, f27));
            int i20 = i19 - i17;
            int i21 = iA - i18;
            if (f26 != f25 || f28 != f27) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i20, 1073741824), View.MeasureSpec.makeMeasureSpec(i21, 1073741824));
            }
            view.layout(i17, i18, i19, iA);
            zB = z4;
        }
        HashMap map4 = this.f10030x;
        if (map4 != null) {
            for (h hVar : map4.values()) {
                if (hVar instanceof f) {
                    double[] dArr8 = this.f10021o;
                    view.setRotation(((f) hVar).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr8[1], dArr8[0]))));
                } else {
                    hVar.c(view, fA);
                }
            }
        }
        return zB;
    }

    public final void d(v vVar) {
        float x6 = (int) this.f10009a.getX();
        float y6 = (int) this.f10009a.getY();
        float width = this.f10009a.getWidth();
        float height = this.f10009a.getHeight();
        vVar.f10062e = x6;
        vVar.f = y6;
        vVar.f10063g = width;
        vVar.f10064h = height;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:206:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:272:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:274:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:397:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:439:0x09aa A[PHI: r5 r6
  0x09aa: PHI (r5v25 java.lang.String) = (r5v22 java.lang.String), (r5v26 java.lang.String) binds: [B:438:0x09a8, B:434:0x0990] A[DONT_GENERATE, DONT_INLINE]
  0x09aa: PHI (r6v22 java.lang.String) = (r6v19 java.lang.String), (r6v23 java.lang.String) binds: [B:438:0x09a8, B:434:0x0990] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x01a0  */
    /* JADX WARN: Failed to find 'out' block for switch in B:255:0x0453. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void e(long j2) {
        ArrayList arrayList;
        String str;
        n nVar;
        ArrayList arrayList2;
        Object obj;
        Class cls;
        int i3;
        Object obj2;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        byte b3;
        byte b5;
        d dVar;
        h dVar2;
        HashSet hashSet;
        Iterator it;
        i0 e0Var;
        f0 f0Var;
        i0 i0Var;
        ArrayList arrayList3;
        String str7;
        int i6;
        d0 zVar;
        n nVar2 = this;
        new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashMap map = new HashMap();
        int i7 = nVar2.f10031y;
        v vVar = nVar2.f10012d;
        if (i7 != -1) {
            vVar.f10066j = i7;
        }
        m mVar = nVar2.f;
        float f = mVar.f9994a;
        m mVar2 = nVar2.f10014g;
        if (m.b(f, mVar2.f9994a)) {
            hashSet3.add("alpha");
        }
        if (m.b(mVar.f9997d, mVar2.f9997d)) {
            hashSet3.add("elevation");
        }
        int i8 = mVar.f9996c;
        int i9 = mVar2.f9996c;
        if (i8 != i9 && mVar.f9995b == 0 && (i8 == 0 || i9 == 0)) {
            hashSet3.add("alpha");
        }
        if (m.b(mVar.f9998e, mVar2.f9998e)) {
            hashSet3.add("rotation");
        }
        if (!Float.isNaN(mVar.f10006o) || !Float.isNaN(mVar2.f10006o)) {
            hashSet3.add("transitionPathRotate");
        }
        String str8 = "progress";
        if (!Float.isNaN(mVar.f10007p) || !Float.isNaN(mVar2.f10007p)) {
            hashSet3.add("progress");
        }
        if (m.b(mVar.f, mVar2.f)) {
            hashSet3.add("rotationX");
        }
        String str9 = "rotationY";
        if (m.b(mVar.f9999g, mVar2.f9999g)) {
            hashSet3.add("rotationY");
        }
        if (m.b(mVar.f10002j, mVar2.f10002j)) {
            hashSet3.add("transformPivotX");
        }
        if (m.b(mVar.f10003k, mVar2.f10003k)) {
            hashSet3.add("transformPivotY");
        }
        String str10 = "scaleX";
        if (m.b(mVar.f10000h, mVar2.f10000h)) {
            hashSet3.add("scaleX");
        }
        if (m.b(mVar.f10001i, mVar2.f10001i)) {
            hashSet3.add("scaleY");
        }
        v vVar2 = vVar;
        String str11 = "translationX";
        if (m.b(mVar.f10004l, mVar2.f10004l)) {
            hashSet3.add("translationX");
        }
        HashMap map2 = map;
        String str12 = "translationY";
        if (m.b(mVar.m, mVar2.m)) {
            hashSet3.add("translationY");
        }
        if (m.b(mVar.f10005n, mVar2.f10005n)) {
            hashSet3.add("translationZ");
        }
        ArrayList arrayList4 = nVar2.f10027u;
        if (arrayList4 != null) {
            Iterator it2 = arrayList4.iterator();
            if (it2.hasNext()) {
                throw a3.n.d(it2);
            }
        }
        boolean zIsEmpty = hashSet3.isEmpty();
        String str13 = "CUSTOM,";
        HashSet hashSet5 = hashSet3;
        String str14 = ",";
        if (zIsEmpty) {
            arrayList = arrayList4;
            str = "CUSTOM,";
        } else {
            int i10 = 1;
            nVar2.f10029w = new HashMap();
            Iterator it3 = hashSet5.iterator();
            while (it3.hasNext()) {
                Iterator it4 = it3;
                String str15 = (String) it3.next();
                if (!str15.startsWith(str13)) {
                    arrayList3 = arrayList4;
                    str7 = str13;
                    switch (str15.hashCode()) {
                        case -1249320806:
                            if (str15.equals("rotationX")) {
                                i6 = 0;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case -1249320805:
                            if (str15.equals("rotationY")) {
                                i6 = i10;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case -1225497657:
                            if (str15.equals("translationX")) {
                                i6 = 2;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case -1225497656:
                            if (str15.equals("translationY")) {
                                i6 = 3;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case -1225497655:
                            if (str15.equals("translationZ")) {
                                i6 = 4;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case -1001078227:
                            if (str15.equals("progress")) {
                                i6 = 5;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case -908189618:
                            if (str15.equals("scaleX")) {
                                i6 = 6;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case -908189617:
                            if (str15.equals("scaleY")) {
                                i6 = 7;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case -797520672:
                            if (str15.equals("waveVariesBy")) {
                                i6 = 8;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case -760884510:
                            if (str15.equals("transformPivotX")) {
                                i6 = 9;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case -760884509:
                            if (str15.equals("transformPivotY")) {
                                i6 = 10;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case -40300674:
                            if (str15.equals("rotation")) {
                                i6 = 11;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case -4379043:
                            if (str15.equals("elevation")) {
                                i6 = 12;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case 37232917:
                            if (str15.equals("transitionPathRotate")) {
                                i6 = 13;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case 92909918:
                            if (str15.equals("alpha")) {
                                i6 = 14;
                            } else {
                                i6 = -1;
                            }
                            break;
                        case 156108012:
                            if (str15.equals("waveOffset")) {
                                i6 = 15;
                            } else {
                                i6 = -1;
                            }
                            break;
                        default:
                            i6 = -1;
                            break;
                    }
                    switch (i6) {
                        case 0:
                            zVar = new z(5);
                            break;
                        case 1:
                            zVar = new z(6);
                            break;
                        case 2:
                            zVar = new z(9);
                            break;
                        case 3:
                            zVar = new z(10);
                            break;
                        case 4:
                            zVar = new z(11);
                            break;
                        case 5:
                            c0 c0Var = new c0();
                            c0Var.f = false;
                            zVar = c0Var;
                            break;
                        case 6:
                            zVar = new z(7);
                            break;
                        case 7:
                            zVar = new z(8);
                            break;
                        case 8:
                            zVar = new z(0);
                            break;
                        case 9:
                            zVar = new z(2);
                            break;
                        case 10:
                            zVar = new z(3);
                            break;
                        case 11:
                            zVar = new z(4);
                            break;
                        case 12:
                            zVar = new z(i10);
                            break;
                        case 13:
                            zVar = new b0();
                            break;
                        case 14:
                            zVar = new z(0);
                            break;
                        case 15:
                            zVar = new z(0);
                            break;
                        default:
                            zVar = null;
                            break;
                    }
                } else {
                    str7 = str13;
                    SparseArray sparseArray = new SparseArray();
                    String str16 = str15.split(",")[i10];
                    Iterator it5 = arrayList4.iterator();
                    if (it5.hasNext()) {
                        throw a3.n.d(it5);
                    }
                    arrayList3 = arrayList4;
                    a0 a0Var = new a0();
                    String str17 = str15.split(",")[i10];
                    a0Var.f = sparseArray;
                    zVar = a0Var;
                }
                if (zVar != null) {
                    zVar.f9975e = str15;
                    nVar2.f10029w.put(str15, zVar);
                }
                str13 = str7;
                it3 = it4;
                arrayList4 = arrayList3;
                i10 = 1;
            }
            ArrayList arrayList5 = arrayList4;
            str = str13;
            if (arrayList5 != null) {
                int size = arrayList5.size();
                int i11 = 0;
                while (i11 < size) {
                    ArrayList arrayList6 = arrayList5;
                    Object obj3 = arrayList6.get(i11);
                    i11++;
                    if (obj3 != null) {
                        throw new ClassCastException();
                    }
                    arrayList5 = arrayList6;
                }
            }
            arrayList = arrayList5;
            mVar.a(nVar2.f10029w, 0);
            mVar2.a(nVar2.f10029w, 100);
            Iterator it6 = nVar2.f10029w.keySet().iterator();
            while (it6.hasNext()) {
                String str18 = (String) it6.next();
                HashMap map3 = map2;
                ((d0) nVar2.f10029w.get(str18)).d(map3.containsKey(str18) ? ((Integer) map3.get(str18)).intValue() : 0);
                it6 = it6;
                map2 = map3;
            }
        }
        HashMap map4 = map2;
        if (hashSet2.isEmpty()) {
            nVar = nVar2;
            arrayList2 = arrayList;
        } else {
            if (nVar2.f10028v == null) {
                nVar2.f10028v = new HashMap();
            }
            Iterator it7 = hashSet2.iterator();
            while (it7.hasNext()) {
                String str19 = (String) it7.next();
                if (!nVar2.f10028v.containsKey(str19)) {
                    String str20 = str;
                    if (str19.startsWith(str20)) {
                        it = it7;
                        SparseArray sparseArray2 = new SparseArray();
                        String str21 = str19.split(str14)[1];
                        Iterator it8 = arrayList.iterator();
                        if (it8.hasNext()) {
                            throw a3.n.d(it8);
                        }
                        str = str20;
                        f0 f0Var2 = new f0();
                        f0Var2.f9979h = new SparseArray();
                        String str22 = str19.split(str14)[1];
                        f0Var2.f9978g = sparseArray2;
                        f0Var = f0Var2;
                    } else {
                        it = it7;
                        str = str20;
                        switch (str19) {
                            case "rotationX":
                                e0Var = new e0(3);
                                str14 = str14;
                                e0Var.f9993e = j2;
                                i0Var = e0Var;
                                break;
                            case "rotationY":
                                e0Var = new e0(4);
                                str14 = str14;
                                e0Var.f9993e = j2;
                                i0Var = e0Var;
                                break;
                            case "translationX":
                                e0Var = new e0(7);
                                str14 = str14;
                                e0Var.f9993e = j2;
                                i0Var = e0Var;
                                break;
                            case "translationY":
                                e0Var = new e0(8);
                                str14 = str14;
                                e0Var.f9993e = j2;
                                i0Var = e0Var;
                                break;
                            case "translationZ":
                                e0Var = new e0(9);
                                str14 = str14;
                                e0Var.f9993e = j2;
                                i0Var = e0Var;
                                break;
                            case "progress":
                                h0 h0Var = new h0();
                                h0Var.f9986g = false;
                                e0Var = h0Var;
                                str14 = str14;
                                e0Var.f9993e = j2;
                                i0Var = e0Var;
                                break;
                            case "scaleX":
                                e0Var = new e0(5);
                                str14 = str14;
                                e0Var.f9993e = j2;
                                i0Var = e0Var;
                                break;
                            case "scaleY":
                                e0Var = new e0(6);
                                str14 = str14;
                                e0Var.f9993e = j2;
                                i0Var = e0Var;
                                break;
                            case "rotation":
                                e0Var = new e0(2);
                                str14 = str14;
                                e0Var.f9993e = j2;
                                i0Var = e0Var;
                                break;
                            case "elevation":
                                e0Var = new e0(1);
                                str14 = str14;
                                e0Var.f9993e = j2;
                                i0Var = e0Var;
                                break;
                            case "transitionPathRotate":
                                e0Var = new g0();
                                str14 = str14;
                                e0Var.f9993e = j2;
                                i0Var = e0Var;
                                break;
                            case "alpha":
                                e0Var = new e0(0);
                                str14 = str14;
                                e0Var.f9993e = j2;
                                i0Var = e0Var;
                                break;
                            default:
                                f0Var = null;
                                break;
                        }
                        if (i0Var == null) {
                            nVar2 = this;
                        } else {
                            i0Var.f9990b = str19;
                            this.f10028v.put(str19, i0Var);
                            nVar2 = this;
                        }
                        str14 = str14;
                        it7 = it;
                    }
                    i0Var = f0Var;
                    if (i0Var == null) {
                        nVar2 = this;
                    } else {
                        i0Var.f9990b = str19;
                        this.f10028v.put(str19, i0Var);
                        nVar2 = this;
                    }
                    str14 = str14;
                    it7 = it;
                }
            }
            nVar = nVar2;
            if (arrayList != null) {
                int size2 = arrayList.size();
                int i12 = 0;
                while (i12 < size2) {
                    ArrayList arrayList7 = arrayList;
                    Object obj4 = arrayList7.get(i12);
                    i12++;
                    if (obj4 != null) {
                        throw new ClassCastException();
                    }
                    arrayList = arrayList7;
                }
            }
            arrayList2 = arrayList;
            Iterator it9 = nVar.f10028v.keySet().iterator();
            while (it9.hasNext()) {
                String str23 = (String) it9.next();
                HashMap map5 = map4;
                ((i0) nVar.f10028v.get(str23)).c(map5.containsKey(str23) ? ((Integer) map5.get(str23)).intValue() : 0);
                it9 = it9;
                map4 = map5;
            }
        }
        ArrayList arrayList8 = nVar.f10025s;
        int size3 = arrayList8.size();
        int i13 = size3 + 2;
        v[] vVarArr = new v[i13];
        vVarArr[0] = vVar2;
        int i14 = size3 + 1;
        v vVar3 = nVar.f10013e;
        vVarArr[i14] = vVar3;
        ArrayList arrayList9 = arrayList2;
        if (arrayList8.size() > 0) {
            obj = "rotationX";
            if (nVar.f10011c == -1) {
                nVar.f10011c = 0;
            }
        } else {
            obj = "rotationX";
        }
        int size4 = arrayList8.size();
        int i15 = 1;
        int i16 = 0;
        while (i16 < size4) {
            Object obj5 = arrayList8.get(i16);
            i16++;
            vVarArr[i15] = (v) obj5;
            i15++;
        }
        HashSet hashSet6 = new HashSet();
        Iterator it10 = vVar3.f10067k.keySet().iterator();
        while (it10.hasNext()) {
            String str24 = (String) it10.next();
            Iterator it11 = it10;
            v vVar4 = vVar2;
            if (vVar4.f10067k.containsKey(str24)) {
                vVar2 = vVar4;
                hashSet = hashSet5;
                if (!hashSet.contains(str + str24)) {
                    hashSet6.add(str24);
                }
            } else {
                vVar2 = vVar4;
                hashSet = hashSet5;
            }
            it10 = it11;
            hashSet5 = hashSet;
        }
        String[] strArr = (String[]) hashSet6.toArray(new String[0]);
        nVar.f10022p = strArr;
        nVar.f10023q = new int[strArr.length];
        int i17 = 0;
        while (true) {
            String[] strArr2 = nVar.f10022p;
            if (i17 < strArr2.length) {
                String str25 = strArr2[i17];
                nVar.f10023q[i17] = 0;
                for (int i18 = 0; i18 < i13; i18++) {
                    if (vVarArr[i18].f10067k.containsKey(str25)) {
                        int[] iArr = nVar.f10023q;
                        iArr[i17] = ((androidx.constraintlayout.widget.a) vVarArr[i18].f10067k.get(str25)).d() + iArr[i17];
                        break;
                    }
                }
                i17++;
            } else {
                boolean z4 = vVarArr[0].f10066j != -1;
                int length = 18 + strArr2.length;
                boolean[] zArr = new boolean[length];
                int i19 = 1;
                while (i19 < i13) {
                    boolean z6 = z4;
                    v vVar5 = vVarArr[i19];
                    boolean[] zArr2 = zArr;
                    v vVar6 = vVarArr[i19 - 1];
                    vVar5.getClass();
                    zArr2[0] = zArr2[0] | v.b(vVar5.f10061d, vVar6.f10061d);
                    zArr2[1] = zArr2[1] | v.b(vVar5.f10062e, vVar6.f10062e) | z6;
                    zArr2[2] = zArr2[2] | v.b(vVar5.f, vVar6.f) | z6;
                    zArr2[3] = zArr2[3] | v.b(vVar5.f10063g, vVar6.f10063g);
                    zArr2[4] = v.b(vVar5.f10064h, vVar6.f10064h) | zArr2[4];
                    i19++;
                    z4 = z6;
                    zArr = zArr2;
                    str9 = str9;
                }
                boolean[] zArr3 = zArr;
                String str26 = str9;
                int i20 = 0;
                for (int i21 = 1; i21 < length; i21++) {
                    if (zArr3[i21]) {
                        i20++;
                    }
                }
                nVar.m = new int[i20];
                nVar.f10020n = new double[i20];
                nVar.f10021o = new double[i20];
                int i22 = 0;
                for (int i23 = 1; i23 < length; i23++) {
                    if (zArr3[i23]) {
                        nVar.m[i22] = i23;
                        i22++;
                    }
                }
                int[] iArr2 = {i13, nVar.m.length};
                Class cls2 = Double.TYPE;
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls2, iArr2);
                double[] dArr2 = new double[i13];
                int i24 = 0;
                while (i24 < i13) {
                    v vVar7 = vVarArr[i24];
                    double[] dArr3 = dArr[i24];
                    int i25 = i24;
                    int[] iArr3 = nVar.m;
                    String str27 = str11;
                    float[] fArr = {vVar7.f10061d, vVar7.f10062e, vVar7.f, vVar7.f10063g, vVar7.f10064h, vVar7.f10065i};
                    int i26 = 0;
                    int i27 = 0;
                    while (i26 < iArr3.length) {
                        int i28 = iArr3[i26];
                        int i29 = i26;
                        if (i28 < 6) {
                            dArr3[i27] = fArr[i28];
                            i27++;
                        }
                        i26 = i29 + 1;
                        str8 = str8;
                    }
                    dArr2[i25] = vVarArr[i25].f10060c;
                    i24 = i25 + 1;
                    str11 = str27;
                    str8 = str8;
                }
                String str28 = str11;
                String str29 = str8;
                int i30 = 0;
                while (true) {
                    int[] iArr4 = nVar.m;
                    if (i30 < iArr4.length) {
                        if (iArr4[i30] < 6) {
                            String strM = a3.n.m(new StringBuilder(), v.f10057n[nVar.m[i30]], " [");
                            for (int i31 = 0; i31 < i13; i31++) {
                                StringBuilder sbQ = a3.n.q(strM);
                                sbQ.append(dArr[i31][i30]);
                                strM = sbQ.toString();
                            }
                        }
                        i30++;
                    } else {
                        nVar.f10015h = new u3.f[nVar.f10022p.length + 1];
                        int i32 = 0;
                        while (true) {
                            String[] strArr3 = nVar.f10022p;
                            if (i32 >= strArr3.length) {
                                String str30 = str12;
                                String str31 = str10;
                                nVar.f10015h[0] = u3.f.n(nVar.f10011c, dArr2, dArr);
                                if (vVarArr[0].f10066j != -1) {
                                    int[] iArr5 = new int[i13];
                                    double[] dArr4 = new double[i13];
                                    double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls2, i13, 2);
                                    for (int i33 = 0; i33 < i13; i33++) {
                                        v vVar8 = vVarArr[i33];
                                        iArr5[i33] = vVar8.f10066j;
                                        dArr4[i33] = vVar8.f10060c;
                                        double[] dArr6 = dArr5[i33];
                                        dArr6[0] = vVar8.f10062e;
                                        dArr6[1] = vVar8.f;
                                    }
                                    nVar.f10016i = new r.b(iArr5, dArr4, dArr5);
                                }
                                nVar.f10030x = new HashMap();
                                if (arrayList9 != null) {
                                    Iterator it12 = hashSet4.iterator();
                                    while (it12.hasNext()) {
                                        String str32 = (String) it12.next();
                                        if (!str32.startsWith("CUSTOM")) {
                                            switch (str32.hashCode()) {
                                                case -1249320806:
                                                    obj2 = obj;
                                                    str2 = str30;
                                                    str3 = str28;
                                                    str4 = str26;
                                                    str5 = str31;
                                                    str6 = str29;
                                                    b3 = str32.equals(obj2) ? (byte) 0 : (byte) -1;
                                                    break;
                                                case -1249320805:
                                                    str2 = str30;
                                                    str3 = str28;
                                                    str4 = str26;
                                                    str5 = str31;
                                                    str6 = str29;
                                                    if (str32.equals(str4)) {
                                                        obj2 = obj;
                                                        b3 = 1;
                                                    } else {
                                                        obj2 = obj;
                                                    }
                                                    break;
                                                case -1225497657:
                                                    str2 = str30;
                                                    str3 = str28;
                                                    str5 = str31;
                                                    str6 = str29;
                                                    obj2 = obj;
                                                    if (str32.equals(str3)) {
                                                        str4 = str26;
                                                        b3 = 2;
                                                    } else {
                                                        str4 = str26;
                                                    }
                                                    break;
                                                case -1225497656:
                                                    str2 = str30;
                                                    str5 = str31;
                                                    str6 = str29;
                                                    obj2 = obj;
                                                    if (str32.equals(str2)) {
                                                        str3 = str28;
                                                        str4 = str26;
                                                        b3 = 3;
                                                    } else {
                                                        str3 = str28;
                                                        str4 = str26;
                                                    }
                                                    break;
                                                case -1225497655:
                                                    str5 = str31;
                                                    str6 = str29;
                                                    if (str32.equals("translationZ")) {
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                        b3 = 4;
                                                    } else {
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                    }
                                                    break;
                                                case -1001078227:
                                                    str5 = str31;
                                                    str6 = str29;
                                                    if (str32.equals(str6)) {
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                        b3 = 5;
                                                    } else {
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                    }
                                                    break;
                                                case -908189618:
                                                    str5 = str31;
                                                    obj2 = obj;
                                                    str2 = str30;
                                                    str3 = str28;
                                                    str4 = str26;
                                                    if (str32.equals(str5)) {
                                                        str6 = str29;
                                                        b3 = 6;
                                                    } else {
                                                        str6 = str29;
                                                    }
                                                    break;
                                                case -908189617:
                                                    if (str32.equals("scaleY")) {
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                        str5 = str31;
                                                        str6 = str29;
                                                        b3 = 7;
                                                    } else {
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                        str5 = str31;
                                                        str6 = str29;
                                                    }
                                                    break;
                                                case -797520672:
                                                    if (str32.equals("waveVariesBy")) {
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                        str5 = str31;
                                                        str6 = str29;
                                                        b3 = 8;
                                                    } else {
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                        str5 = str31;
                                                        str6 = str29;
                                                    }
                                                    break;
                                                case -40300674:
                                                    if (str32.equals("rotation")) {
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                        str5 = str31;
                                                        str6 = str29;
                                                        b3 = 9;
                                                    } else {
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                        str5 = str31;
                                                        str6 = str29;
                                                    }
                                                    break;
                                                case -4379043:
                                                    if (str32.equals("elevation")) {
                                                        b5 = 10;
                                                        b3 = b5;
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                        str5 = str31;
                                                        str6 = str29;
                                                    }
                                                    obj2 = obj;
                                                    str2 = str30;
                                                    str3 = str28;
                                                    str4 = str26;
                                                    str5 = str31;
                                                    str6 = str29;
                                                    break;
                                                case 37232917:
                                                    if (str32.equals("transitionPathRotate")) {
                                                        b5 = 11;
                                                        b3 = b5;
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                        str5 = str31;
                                                        str6 = str29;
                                                    }
                                                    obj2 = obj;
                                                    str2 = str30;
                                                    str3 = str28;
                                                    str4 = str26;
                                                    str5 = str31;
                                                    str6 = str29;
                                                    break;
                                                case 92909918:
                                                    if (str32.equals("alpha")) {
                                                        b5 = 12;
                                                        b3 = b5;
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                        str5 = str31;
                                                        str6 = str29;
                                                    }
                                                    obj2 = obj;
                                                    str2 = str30;
                                                    str3 = str28;
                                                    str4 = str26;
                                                    str5 = str31;
                                                    str6 = str29;
                                                    break;
                                                case 156108012:
                                                    if (str32.equals("waveOffset")) {
                                                        b5 = 13;
                                                        b3 = b5;
                                                        obj2 = obj;
                                                        str2 = str30;
                                                        str3 = str28;
                                                        str4 = str26;
                                                        str5 = str31;
                                                        str6 = str29;
                                                    }
                                                    obj2 = obj;
                                                    str2 = str30;
                                                    str3 = str28;
                                                    str4 = str26;
                                                    str5 = str31;
                                                    str6 = str29;
                                                    break;
                                                default:
                                                    obj2 = obj;
                                                    str2 = str30;
                                                    str3 = str28;
                                                    str4 = str26;
                                                    str5 = str31;
                                                    str6 = str29;
                                                    break;
                                            }
                                            switch (b3) {
                                                case 0:
                                                    it12 = it12;
                                                    dVar2 = new d(3);
                                                    break;
                                                case 1:
                                                    it12 = it12;
                                                    dVar2 = new d(4);
                                                    break;
                                                case 2:
                                                    it12 = it12;
                                                    dVar2 = new d(7);
                                                    break;
                                                case 3:
                                                    it12 = it12;
                                                    dVar2 = new d(8);
                                                    break;
                                                case 4:
                                                    it12 = it12;
                                                    dVar2 = new d(9);
                                                    break;
                                                case 5:
                                                    it12 = it12;
                                                    g gVar = new g();
                                                    gVar.f9982d = false;
                                                    dVar2 = gVar;
                                                    break;
                                                case 6:
                                                    it12 = it12;
                                                    dVar2 = new d(5);
                                                    break;
                                                case 7:
                                                    it12 = it12;
                                                    dVar2 = new d(6);
                                                    break;
                                                case 8:
                                                    it12 = it12;
                                                    dVar2 = new d(0);
                                                    break;
                                                case 9:
                                                    it12 = it12;
                                                    dVar2 = new d(2);
                                                    break;
                                                case 10:
                                                    it12 = it12;
                                                    dVar2 = new d(1);
                                                    break;
                                                case 11:
                                                    it12 = it12;
                                                    dVar2 = new f();
                                                    break;
                                                case 12:
                                                    dVar = new d(0);
                                                    dVar2 = dVar;
                                                    break;
                                                case 13:
                                                    dVar = new d(0);
                                                    dVar2 = dVar;
                                                    break;
                                                default:
                                                    it12 = it12;
                                                    dVar2 = null;
                                                    break;
                                            }
                                        } else {
                                            e eVar = new e();
                                            eVar.f9976d = new float[1];
                                            it12 = it12;
                                            dVar2 = eVar;
                                            obj2 = obj;
                                            str2 = str30;
                                            str3 = str28;
                                            str4 = str26;
                                            str5 = str31;
                                            str6 = str29;
                                        }
                                        if (dVar2 != null) {
                                            dVar2.f9984b = str32;
                                            nVar.f10030x.put(str32, dVar2);
                                        }
                                        it12 = it12;
                                        str31 = str5;
                                        str29 = str6;
                                        str30 = str2;
                                        str28 = str3;
                                        str26 = str4;
                                        obj = obj2;
                                    }
                                    int size5 = arrayList9.size();
                                    int i34 = 0;
                                    while (i34 < size5) {
                                        ArrayList arrayList10 = arrayList9;
                                        Object obj6 = arrayList10.get(i34);
                                        i34++;
                                        if (obj6 != null) {
                                            throw new ClassCastException();
                                        }
                                        arrayList9 = arrayList10;
                                    }
                                    for (h hVar : nVar.f10030x.values()) {
                                        ArrayList arrayList11 = hVar.f9985c;
                                        int size6 = arrayList11.size();
                                        if (size6 == 0) {
                                            cls = cls2;
                                        } else {
                                            Collections.sort(arrayList11, new androidx.viewpager2.widget.a(3));
                                            double[] dArr7 = new double[size6];
                                            double[][] dArr8 = (double[][]) Array.newInstance((Class<?>) cls2, size6, 2);
                                            com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c();
                                            u0 u0Var = new u0(14, false);
                                            u0Var.f422b = new float[0];
                                            u0Var.f423c = new double[0];
                                            cVar.f4283a = u0Var;
                                            new HashMap();
                                            cVar.f4284b = new float[size6];
                                            cVar.f4285c = new double[size6];
                                            cVar.f4286d = new float[size6];
                                            cVar.f4287e = new float[size6];
                                            float[] fArr2 = new float[size6];
                                            hVar.f9983a = cVar;
                                            Iterator it13 = arrayList11.iterator();
                                            if (it13.hasNext()) {
                                                throw a3.n.d(it13);
                                            }
                                            com.google.android.material.datepicker.c cVar2 = hVar.f9983a;
                                            float[] fArr3 = (float[]) cVar2.f4286d;
                                            u0 u0Var2 = (u0) cVar2.f4283a;
                                            double[] dArr9 = (double[]) cVar2.f4285c;
                                            double[][] dArr10 = (double[][]) Array.newInstance((Class<?>) cls2, dArr9.length, 2);
                                            float[] fArr4 = (float[]) cVar2.f4284b;
                                            cVar2.f4288g = new double[fArr4.length + 1];
                                            cVar2.f4289h = new double[fArr4.length + 1];
                                            if (dArr9[0] > 0.0d) {
                                                u0Var2.j(0.0d, fArr3[0]);
                                            }
                                            int length2 = dArr9.length - 1;
                                            if (dArr9[length2] < 1.0d) {
                                                u0Var2.j(1.0d, fArr3[length2]);
                                            }
                                            for (int i35 = 0; i35 < dArr10.length; i35++) {
                                                dArr10[i35][0] = ((float[]) cVar2.f4287e)[i35];
                                                for (int i36 = 0; i36 < fArr4.length; i36++) {
                                                    dArr10[i36][1] = fArr4[i36];
                                                }
                                                u0Var2.j(dArr9[i35], fArr3[i35]);
                                            }
                                            double d3 = 0.0d;
                                            int i37 = 0;
                                            while (true) {
                                                float[] fArr5 = (float[]) u0Var2.f422b;
                                                if (i37 < fArr5.length) {
                                                    d3 += (double) fArr5[i37];
                                                    i37++;
                                                } else {
                                                    double d7 = 0.0d;
                                                    int i38 = 1;
                                                    while (true) {
                                                        float[] fArr6 = (float[]) u0Var2.f422b;
                                                        if (i38 < fArr6.length) {
                                                            int i39 = i38 - 1;
                                                            float f3 = (fArr6[i39] + fArr6[i38]) / 2.0f;
                                                            Class cls3 = cls2;
                                                            double[] dArr11 = (double[]) u0Var2.f423c;
                                                            d7 = ((dArr11[i38] - dArr11[i39]) * ((double) f3)) + d7;
                                                            i38++;
                                                            cls2 = cls3;
                                                        } else {
                                                            cls = cls2;
                                                            int i40 = 0;
                                                            while (true) {
                                                                float[] fArr7 = (float[]) u0Var2.f422b;
                                                                if (i40 < fArr7.length) {
                                                                    fArr7[i40] = (float) (((double) fArr7[i40]) * (d3 / d7));
                                                                    i40++;
                                                                } else {
                                                                    ((double[]) u0Var2.f424d)[0] = 0.0d;
                                                                    int i41 = 1;
                                                                    while (true) {
                                                                        float[] fArr8 = (float[]) u0Var2.f422b;
                                                                        if (i41 < fArr8.length) {
                                                                            int i42 = i41 - 1;
                                                                            float f7 = (fArr8[i42] + fArr8[i41]) / 2.0f;
                                                                            double[] dArr12 = (double[]) u0Var2.f423c;
                                                                            double d8 = dArr12[i41] - dArr12[i42];
                                                                            double[] dArr13 = (double[]) u0Var2.f424d;
                                                                            dArr13[i41] = (d8 * ((double) f7)) + dArr13[i42];
                                                                            i41++;
                                                                        } else {
                                                                            if (dArr9.length > 1) {
                                                                                i3 = 0;
                                                                                cVar2.f = u3.f.n(0, dArr9, dArr10);
                                                                            } else {
                                                                                i3 = 0;
                                                                                cVar2.f = null;
                                                                            }
                                                                            u3.f.n(i3, dArr7, dArr8);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        cls2 = cls;
                                    }
                                    return;
                                }
                                return;
                            }
                            String str33 = strArr3[i32];
                            String str34 = str12;
                            int i43 = i32;
                            double[][] dArr14 = null;
                            double[] dArr15 = null;
                            int i44 = 0;
                            int i45 = 0;
                            while (i44 < i13) {
                                int i46 = i44;
                                if (vVarArr[i46].f10067k.containsKey(str33)) {
                                    if (dArr14 == null) {
                                        dArr15 = new double[i13];
                                        dArr14 = (double[][]) Array.newInstance((Class<?>) cls2, i13, ((androidx.constraintlayout.widget.a) vVarArr[i46].f10067k.get(str33)).d());
                                    }
                                    v vVar9 = vVarArr[i46];
                                    double[][] dArr16 = dArr14;
                                    double[] dArr17 = dArr15;
                                    dArr17[i45] = vVar9.f10060c;
                                    double[] dArr18 = dArr16[i45];
                                    androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) vVar9.f10067k.get(str33);
                                    if (aVar.d() == 1) {
                                        dArr18[0] = aVar.b();
                                    } else {
                                        int iD = aVar.d();
                                        float[] fArr9 = new float[iD];
                                        aVar.c(fArr9);
                                        int i47 = 0;
                                        int i48 = 0;
                                        while (i47 < iD) {
                                            double[] dArr19 = dArr18;
                                            dArr19[i48] = fArr9[i47];
                                            i47++;
                                            i48++;
                                            dArr18 = dArr19;
                                            iD = iD;
                                        }
                                    }
                                    i45++;
                                    dArr14 = dArr16;
                                    dArr15 = dArr17;
                                }
                                i44 = i46 + 1;
                                str10 = str10;
                            }
                            int i49 = i43 + 1;
                            nVar.f10015h[i49] = u3.f.n(nVar.f10011c, Arrays.copyOf(dArr15, i45), (double[][]) Arrays.copyOf(dArr14, i45));
                            i32 = i49;
                            str12 = str34;
                            str10 = str10;
                        }
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(" start: x: ");
        v vVar = this.f10012d;
        sb.append(vVar.f10062e);
        sb.append(" y: ");
        sb.append(vVar.f);
        sb.append(" end: x: ");
        v vVar2 = this.f10013e;
        sb.append(vVar2.f10062e);
        sb.append(" y: ");
        sb.append(vVar2.f);
        return sb.toString();
    }
}
