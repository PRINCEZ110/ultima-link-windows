package s;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintAttribute$AttributeType;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9996c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9994a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9995b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9997d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9998e = 0.0f;
    public float f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9999g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10000h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10001i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10002j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f10003k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10004l = 0.0f;
    public float m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f10005n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10006o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f10007p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LinkedHashMap f10008q = new LinkedHashMap();

    public static boolean b(float f, float f3) {
        if (Float.isNaN(f) || Float.isNaN(f3)) {
            return Float.isNaN(f) != Float.isNaN(f3);
        }
        return Math.abs(f - f3) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(HashMap map, int i3) {
        for (String str : map.keySet()) {
            d0 d0Var = (d0) map.get(str);
            str.getClass();
            byte b3 = -1;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        b3 = 0;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        b3 = 1;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        b3 = 2;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        b3 = 3;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        b3 = 4;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        b3 = 5;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        b3 = 6;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        b3 = 7;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        b3 = 8;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        b3 = 9;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        b3 = 10;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        b3 = 11;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        b3 = 12;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        b3 = 13;
                    }
                    break;
            }
            switch (b3) {
                case 0:
                    d0Var.b(i3, Float.isNaN(this.f) ? 0.0f : this.f);
                    break;
                case 1:
                    d0Var.b(i3, Float.isNaN(this.f9999g) ? 0.0f : this.f9999g);
                    break;
                case 2:
                    d0Var.b(i3, Float.isNaN(this.f10004l) ? 0.0f : this.f10004l);
                    break;
                case 3:
                    d0Var.b(i3, Float.isNaN(this.m) ? 0.0f : this.m);
                    break;
                case 4:
                    d0Var.b(i3, Float.isNaN(this.f10005n) ? 0.0f : this.f10005n);
                    break;
                case 5:
                    d0Var.b(i3, Float.isNaN(this.f10007p) ? 0.0f : this.f10007p);
                    break;
                case 6:
                    d0Var.b(i3, Float.isNaN(this.f10000h) ? 1.0f : this.f10000h);
                    break;
                case 7:
                    d0Var.b(i3, Float.isNaN(this.f10001i) ? 1.0f : this.f10001i);
                    break;
                case 8:
                    d0Var.b(i3, Float.isNaN(this.f10002j) ? 0.0f : this.f10002j);
                    break;
                case 9:
                    d0Var.b(i3, Float.isNaN(this.f10003k) ? 0.0f : this.f10003k);
                    break;
                case 10:
                    d0Var.b(i3, Float.isNaN(this.f9998e) ? 0.0f : this.f9998e);
                    break;
                case 11:
                    d0Var.b(i3, Float.isNaN(this.f9997d) ? 0.0f : this.f9997d);
                    break;
                case 12:
                    d0Var.b(i3, Float.isNaN(this.f10006o) ? 0.0f : this.f10006o);
                    break;
                case 13:
                    d0Var.b(i3, Float.isNaN(this.f9994a) ? 1.0f : this.f9994a);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        LinkedHashMap linkedHashMap = this.f10008q;
                        if (linkedHashMap.containsKey(str2)) {
                            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) linkedHashMap.get(str2);
                            if (d0Var instanceof a0) {
                                ((a0) d0Var).f.append(i3, aVar);
                            } else {
                                Log.e("MotionPaths", str + " splineSet not a CustomSet frame = " + i3 + ", value" + aVar.b() + d0Var);
                            }
                        } else {
                            Log.e("MotionPaths", "UNKNOWN customName " + str2);
                        }
                    } else {
                        Log.e("MotionPaths", "UNKNOWN spline ".concat(str));
                    }
                    break;
            }
        }
    }

    public final void c(u.d dVar, androidx.constraintlayout.widget.m mVar, int i3) {
        dVar.n();
        dVar.o();
        androidx.constraintlayout.widget.h hVarI = mVar.i(i3);
        androidx.constraintlayout.widget.k kVar = hVarI.f1312b;
        androidx.constraintlayout.widget.j jVar = hVarI.f1313c;
        int i6 = kVar.f1359c;
        this.f9995b = i6;
        int i7 = kVar.f1358b;
        this.f9996c = i7;
        this.f9994a = (i7 == 0 || i6 != 0) ? kVar.f1360d : 0.0f;
        androidx.constraintlayout.widget.l lVar = hVarI.f1315e;
        boolean z4 = lVar.f1373l;
        this.f9997d = lVar.m;
        this.f9998e = lVar.f1364b;
        this.f = lVar.f1365c;
        this.f9999g = lVar.f1366d;
        this.f10000h = lVar.f1367e;
        this.f10001i = lVar.f;
        this.f10002j = lVar.f1368g;
        this.f10003k = lVar.f1369h;
        this.f10004l = lVar.f1370i;
        this.m = lVar.f1371j;
        this.f10005n = lVar.f1372k;
        r.e.c(jVar.f1353c);
        this.f10006o = jVar.f1356g;
        this.f10007p = hVarI.f1312b.f1361e;
        for (String str : hVarI.f.keySet()) {
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) hVarI.f.get(str);
            if (aVar.f1250b != ConstraintAttribute$AttributeType.f1234e) {
                this.f10008q.put(str, aVar);
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((m) obj).getClass();
        return Float.compare(0.0f, 0.0f);
    }
}
