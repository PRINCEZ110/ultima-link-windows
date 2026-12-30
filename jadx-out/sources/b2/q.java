package b2;

import android.graphics.PointF;
import android.view.animation.BaseInterpolator;
import android.view.animation.LinearInterpolator;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f2628a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0.u f2629b = a0.u.w(bc.aO, bc.aH, "e", "o", bc.aI, bc.aM, "to", "ti");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0.u f2630c = a0.u.w("x", "y");

    public static BaseInterpolator a(PointF pointF, PointF pointF2) {
        pointF.x = d2.f.b(pointF.x, -1.0f, 1.0f);
        pointF.y = d2.f.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = d2.f.b(pointF2.x, -1.0f, 1.0f);
        float fB = d2.f.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        com.blankj.utilcode.util.r rVar = d2.g.f8337a;
        try {
            return p0.a.b(pointF.x, pointF.y, pointF2.x, fB);
        } catch (IllegalArgumentException e7) {
            return "The Path cannot loop back on itself.".equals(e7.getMessage()) ? p0.a.b(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0215  */
    public static e2.a b(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.j jVar, float f, f0 f0Var, boolean z4, boolean z6) {
        Object obj;
        BaseInterpolator baseInterpolatorA;
        Object obj2;
        BaseInterpolator baseInterpolatorA2;
        BaseInterpolator baseInterpolatorA3;
        BaseInterpolator baseInterpolatorA4;
        e2.a aVar2;
        a0.u uVar;
        PointF pointF;
        PointF pointF2;
        PointF pointF3;
        a0.u uVar2 = f2629b;
        LinearInterpolator linearInterpolator = f2628a;
        if (!z4 || !z6) {
            a0.u uVar3 = uVar2;
            if (!z4) {
                return new e2.a(f0Var.a(aVar, f));
            }
            aVar.d();
            PointF pointFB = null;
            Object objA = null;
            boolean z7 = false;
            PointF pointFB2 = null;
            float fZ = 0.0f;
            PointF pointFB3 = null;
            PointF pointFB4 = null;
            Object objA2 = null;
            while (aVar.t()) {
                a0.u uVar4 = uVar3;
                switch (aVar.R(uVar4)) {
                    case 0:
                        fZ = (float) aVar.z();
                        break;
                    case 1:
                        objA2 = f0Var.a(aVar, f);
                        break;
                    case 2:
                        objA = f0Var.a(aVar, f);
                        break;
                    case 3:
                        pointFB2 = p.b(aVar, 1.0f);
                        break;
                    case 4:
                        pointFB = p.b(aVar, 1.0f);
                        break;
                    case 5:
                        z7 = aVar.A() == 1;
                        break;
                    case 6:
                        pointFB3 = p.b(aVar, f);
                        break;
                    case 7:
                        pointFB4 = p.b(aVar, f);
                        break;
                    default:
                        aVar.T();
                        break;
                }
                uVar3 = uVar4;
            }
            aVar.n();
            if (!z7) {
                if (pointFB2 == null || pointFB == null) {
                    obj = objA;
                } else {
                    baseInterpolatorA = a(pointFB2, pointFB);
                    obj = objA;
                }
                e2.a aVar3 = new e2.a(jVar, objA2, obj, baseInterpolatorA, fZ, (Float) null);
                aVar3.f8410o = pointFB3;
                aVar3.f8411p = pointFB4;
                return aVar3;
            }
            obj = objA2;
            baseInterpolatorA = linearInterpolator;
            e2.a aVar4 = new e2.a(jVar, objA2, obj, baseInterpolatorA, fZ, (Float) null);
            aVar4.f8410o = pointFB3;
            aVar4.f8411p = pointFB4;
            return aVar4;
        }
        aVar.d();
        PointF pointF4 = null;
        PointF pointFB5 = null;
        PointF pointFB6 = null;
        boolean z8 = false;
        PointF pointFB7 = null;
        PointF pointFB8 = null;
        PointF pointF5 = null;
        Object objA3 = null;
        PointF pointF6 = null;
        PointF pointF7 = null;
        float fZ2 = 0.0f;
        Object objA4 = null;
        while (aVar.t()) {
            int iR = aVar.R(uVar2);
            a0.u uVar5 = f2630c;
            linearInterpolator = linearInterpolator;
            JsonReader$Token jsonReader$Token = JsonReader$Token.f3051c;
            z8 = z8;
            JsonReader$Token jsonReader$Token2 = JsonReader$Token.f3054g;
            switch (iR) {
                case 0:
                    uVar = uVar2;
                    pointF = pointFB5;
                    fZ2 = (float) aVar.z();
                    pointFB6 = pointFB6;
                    pointFB5 = pointF;
                    uVar2 = uVar;
                    break;
                case 1:
                    objA3 = f0Var.a(aVar, f);
                    uVar2 = uVar2;
                    linearInterpolator = linearInterpolator;
                    break;
                case 2:
                    objA4 = f0Var.a(aVar, f);
                    uVar2 = uVar2;
                    linearInterpolator = linearInterpolator;
                    break;
                case 3:
                    a0.u uVar6 = uVar2;
                    pointFB5 = pointFB5;
                    PointF pointF8 = pointFB6;
                    objA3 = objA3;
                    if (aVar.K() == jsonReader$Token) {
                        aVar.d();
                        float fZ3 = 0.0f;
                        float fZ4 = 0.0f;
                        float fZ5 = 0.0f;
                        float fZ6 = 0.0f;
                        while (aVar.t()) {
                            int iR2 = aVar.R(uVar5);
                            if (iR2 != 0) {
                                if (iR2 != 1) {
                                    aVar.T();
                                } else if (aVar.K() == jsonReader$Token2) {
                                    fZ6 = (float) aVar.z();
                                    fZ4 = fZ6;
                                } else {
                                    aVar.b();
                                    fZ4 = (float) aVar.z();
                                    fZ6 = aVar.K() == jsonReader$Token2 ? (float) aVar.z() : fZ4;
                                    aVar.m();
                                }
                            } else if (aVar.K() == jsonReader$Token2) {
                                fZ5 = (float) aVar.z();
                                fZ3 = fZ5;
                            } else {
                                aVar.b();
                                fZ3 = (float) aVar.z();
                                fZ5 = aVar.K() == jsonReader$Token2 ? (float) aVar.z() : fZ3;
                                aVar.m();
                            }
                        }
                        PointF pointF9 = new PointF(fZ3, fZ4);
                        pointF6 = new PointF(fZ5, fZ6);
                        aVar.n();
                        pointF5 = pointF9;
                    } else {
                        pointFB7 = p.b(aVar, f);
                    }
                    uVar2 = uVar6;
                    linearInterpolator = linearInterpolator;
                    pointFB6 = pointF8;
                    break;
                case 4:
                    Object obj3 = objA3;
                    if (aVar.K() != jsonReader$Token) {
                        uVar2 = uVar2;
                        pointFB8 = p.b(aVar, f);
                        objA3 = obj3;
                        uVar2 = uVar2;
                        linearInterpolator = linearInterpolator;
                    } else {
                        aVar.d();
                        float fZ7 = 0.0f;
                        float fZ8 = 0.0f;
                        float fZ9 = 0.0f;
                        float fZ10 = 0.0f;
                        while (aVar.t()) {
                            a0.u uVar7 = uVar2;
                            int iR3 = aVar.R(uVar5);
                            if (iR3 != 0) {
                                pointF3 = pointFB6;
                                if (iR3 != 1) {
                                    aVar.T();
                                } else if (aVar.K() == jsonReader$Token2) {
                                    fZ10 = (float) aVar.z();
                                    pointFB5 = pointFB5;
                                    fZ8 = fZ10;
                                } else {
                                    pointF2 = pointFB5;
                                    aVar.b();
                                    fZ8 = (float) aVar.z();
                                    fZ10 = aVar.K() == jsonReader$Token2 ? (float) aVar.z() : fZ8;
                                    aVar.m();
                                    pointFB5 = pointF2;
                                }
                            } else {
                                pointF2 = pointFB5;
                                pointF3 = pointFB6;
                                if (aVar.K() == jsonReader$Token2) {
                                    fZ9 = (float) aVar.z();
                                    pointFB5 = pointF2;
                                    fZ7 = fZ9;
                                } else {
                                    aVar.b();
                                    fZ7 = (float) aVar.z();
                                    fZ9 = aVar.K() == jsonReader$Token2 ? (float) aVar.z() : fZ7;
                                    aVar.m();
                                    pointFB5 = pointF2;
                                }
                            }
                            uVar2 = uVar7;
                            pointFB6 = pointF3;
                        }
                        uVar = uVar2;
                        pointF = pointFB5;
                        PointF pointF10 = new PointF(fZ7, fZ8);
                        pointF4 = new PointF(fZ9, fZ10);
                        aVar.n();
                        objA3 = obj3;
                        pointF7 = pointF10;
                        pointFB5 = pointF;
                        uVar2 = uVar;
                    }
                    break;
                case 5:
                    z8 = aVar.A() == 1;
                    linearInterpolator = linearInterpolator;
                    break;
                case 6:
                    pointFB5 = p.b(aVar, f);
                    z8 = z8;
                    linearInterpolator = linearInterpolator;
                    break;
                case 7:
                    pointFB6 = p.b(aVar, f);
                    z8 = z8;
                    linearInterpolator = linearInterpolator;
                    break;
                default:
                    aVar.T();
                    z8 = z8;
                    linearInterpolator = linearInterpolator;
                    break;
            }
        }
        PointF pointF11 = pointFB5;
        PointF pointF12 = pointFB6;
        LinearInterpolator linearInterpolator2 = linearInterpolator;
        boolean z9 = z8;
        Object obj4 = objA3;
        aVar.n();
        if (!z9) {
            if (pointFB7 != null && pointFB8 != null) {
                baseInterpolatorA4 = a(pointFB7, pointFB8);
                obj2 = objA4;
                baseInterpolatorA2 = null;
                baseInterpolatorA3 = null;
            } else if (pointF5 == null || pointF6 == null || pointF7 == null || pointF4 == null) {
                obj2 = objA4;
            } else {
                baseInterpolatorA2 = a(pointF5, pointF7);
                baseInterpolatorA3 = a(pointF6, pointF4);
                obj2 = objA4;
                baseInterpolatorA4 = null;
            }
            if (baseInterpolatorA2 != null || baseInterpolatorA3 == null) {
                aVar2 = new e2.a(jVar, obj4, obj2, baseInterpolatorA4, fZ2, (Float) null);
            } else {
                aVar2 = new e2.a(jVar, obj4, obj2, baseInterpolatorA2, baseInterpolatorA3, fZ2);
            }
            aVar2.f8410o = pointF11;
            aVar2.f8411p = pointF12;
            return aVar2;
        }
        obj2 = obj4;
        baseInterpolatorA4 = linearInterpolator2;
        baseInterpolatorA2 = null;
        baseInterpolatorA3 = null;
        if (baseInterpolatorA2 != null) {
            aVar2 = new e2.a(jVar, obj4, obj2, baseInterpolatorA4, fZ2, (Float) null);
        } else {
            aVar2 = new e2.a(jVar, obj4, obj2, baseInterpolatorA4, fZ2, (Float) null);
        }
        aVar2.f8410o = pointF11;
        aVar2.f8411p = pointF12;
        return aVar2;
    }
}
