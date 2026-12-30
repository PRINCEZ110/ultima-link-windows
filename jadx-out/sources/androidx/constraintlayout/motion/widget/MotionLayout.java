package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.appcompat.app.i;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.m;
import androidx.core.widget.NestedScrollView;
import com.yscoco.lib.util.LicenseUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import n0.x;
import r.e;
import r.g;
import s.d0;
import s.h;
import s.n;
import s.o;
import s.p;
import s.q;
import s.r;
import s.s;
import s.t;
import s.u;
import s.v;
import s.y;

/* JADX INFO: loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements x {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ int f1063k0 = 0;
    public int A;
    public boolean B;
    public float C;
    public float D;
    public long E;
    public float F;
    public boolean G;
    public ArrayList H;
    public ArrayList I;
    public ArrayList J;
    public int K;
    public long L;
    public float M;
    public int N;
    public float O;
    public boolean P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f1064a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f1065a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Interpolator f1066b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final t f1067b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1068c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f1069c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1070d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public a f1071d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1072e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public TransitionState f1073e0;
    public int f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final s f1074f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1075g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f1076g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1077h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final RectF f1078h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1079i;
    public View i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f1080j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final ArrayList f1081j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f1082k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1083l;
    public float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1084n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f1085o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1086p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1087q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1088r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u f1089s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1090t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public r f1091u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1092v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final g f1093w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final q f1094x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public s.a f1095y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f1096z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TransitionState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final TransitionState f1097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TransitionState f1098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final TransitionState f1099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final TransitionState f1100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ TransitionState[] f1101e;

        static {
            TransitionState transitionState = new TransitionState("UNDEFINED", 0);
            f1097a = transitionState;
            TransitionState transitionState2 = new TransitionState("SETUP", 1);
            f1098b = transitionState2;
            TransitionState transitionState3 = new TransitionState("MOVING", 2);
            f1099c = transitionState3;
            TransitionState transitionState4 = new TransitionState("FINISHED", 3);
            f1100d = transitionState4;
            f1101e = new TransitionState[]{transitionState, transitionState2, transitionState3, transitionState4};
        }

        public static TransitionState valueOf(String str) {
            return (TransitionState) Enum.valueOf(TransitionState.class, str);
        }

        public static TransitionState[] values() {
            return (TransitionState[]) f1101e.clone();
        }
    }

    public MotionLayout(Context context) {
        super(context);
        this.f1068c = 0.0f;
        this.f1070d = -1;
        this.f1072e = -1;
        this.f = -1;
        this.f1075g = 0;
        this.f1077h = 0;
        this.f1079i = true;
        this.f1080j = new HashMap();
        this.f1082k = 0L;
        this.f1083l = 1.0f;
        this.m = 0.0f;
        this.f1084n = 0.0f;
        this.f1086p = 0.0f;
        this.f1088r = false;
        this.f1090t = 0;
        this.f1092v = false;
        this.f1093w = new g();
        this.f1094x = new q(this);
        this.B = false;
        this.G = false;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = 0;
        this.L = -1L;
        this.M = 0.0f;
        this.N = 0;
        this.O = 0.0f;
        this.P = false;
        this.f1067b0 = new t();
        this.f1069c0 = false;
        this.f1073e0 = TransitionState.f1097a;
        this.f1074f0 = new s(this);
        this.f1076g0 = false;
        this.f1078h0 = new RectF();
        this.i0 = null;
        this.f1081j0 = new ArrayList();
        r(null);
    }

    @Override // n0.w
    public final void a(View view, View view2, int i3, int i6) {
    }

    @Override // n0.w
    public final void b(View view, int i3) {
        c cVar;
        b bVar = this.f1064a;
        if (bVar == null) {
            return;
        }
        float f = this.C;
        float f3 = this.F;
        float f7 = f / f3;
        float f8 = this.D / f3;
        y yVar = bVar.f1109c;
        if (yVar == null || (cVar = yVar.f10083l) == null) {
            return;
        }
        float[] fArr = cVar.f1134l;
        cVar.f1133k = false;
        MotionLayout motionLayout = cVar.f1136o;
        float progress = motionLayout.getProgress();
        cVar.f1136o.p(cVar.f1127d, progress, cVar.f1130h, cVar.f1129g, fArr);
        float f9 = cVar.f1131i;
        float f10 = f9 != 0.0f ? (f7 * f9) / fArr[0] : (f8 * cVar.f1132j) / fArr[1];
        if (!Float.isNaN(f10)) {
            progress += f10 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z4 = progress != 1.0f;
            int i6 = cVar.f1126c;
            if ((i6 != 3) && z4) {
                motionLayout.x(((double) progress) >= 0.5d ? 1.0f : 0.0f, f10, i6);
            }
        }
    }

    @Override // n0.w
    public final void c(View view, int i3, int i6, int[] iArr, int i7) {
        y yVar;
        boolean z4;
        c cVar;
        float f;
        c cVar2;
        c cVar3;
        int i8;
        b bVar = this.f1064a;
        if (bVar == null || (yVar = bVar.f1109c) == null || (z4 = yVar.f10085o)) {
            return;
        }
        if (z4 || (cVar3 = yVar.f10083l) == null || (i8 = cVar3.f1128e) == -1 || view.getId() == i8) {
            b bVar2 = this.f1064a;
            if (bVar2 != null) {
                y yVar2 = bVar2.f1109c;
                if ((yVar2 == null || (cVar2 = yVar2.f10083l) == null) ? false : cVar2.f1139r) {
                    float f3 = this.m;
                    if ((f3 == 1.0f || f3 == 0.0f) && view.canScrollVertically(-1)) {
                        return;
                    }
                }
            }
            if (yVar.f10083l != null) {
                c cVar4 = this.f1064a.f1109c.f10083l;
                int i9 = cVar4.f1141t;
                float[] fArr = cVar4.f1134l;
                if ((i9 & 1) != 0) {
                    float f7 = i3;
                    float f8 = i6;
                    cVar4.f1136o.p(cVar4.f1127d, cVar4.f1136o.getProgress(), cVar4.f1130h, cVar4.f1129g, fArr);
                    float f9 = cVar4.f1131i;
                    if (f9 != 0.0f) {
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f = (f7 * f9) / fArr[0];
                    } else {
                        if (fArr[1] == 0.0f) {
                            fArr[1] = 1.0E-7f;
                        }
                        f = (f8 * cVar4.f1132j) / fArr[1];
                    }
                    float f10 = this.f1084n;
                    if ((f10 <= 0.0f && f < 0.0f) || (f10 >= 1.0f && f > 0.0f)) {
                        view.setNestedScrollingEnabled(false);
                        view.post(new p((ViewGroup) view));
                        return;
                    }
                }
            }
            float f11 = this.m;
            long nanoTime = getNanoTime();
            float f12 = i3;
            this.C = f12;
            float f13 = i6;
            this.D = f13;
            this.F = (float) ((nanoTime - this.E) * 1.0E-9d);
            this.E = nanoTime;
            y yVar3 = this.f1064a.f1109c;
            if (yVar3 != null && (cVar = yVar3.f10083l) != null) {
                float[] fArr2 = cVar.f1134l;
                MotionLayout motionLayout = cVar.f1136o;
                float progress = motionLayout.getProgress();
                if (!cVar.f1133k) {
                    cVar.f1133k = true;
                    motionLayout.setProgress(progress);
                }
                cVar.f1136o.p(cVar.f1127d, progress, cVar.f1130h, cVar.f1129g, fArr2);
                if (Math.abs((cVar.f1132j * fArr2[1]) + (cVar.f1131i * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f14 = cVar.f1131i;
                float fMax = Math.max(Math.min(progress + (f14 != 0.0f ? (f12 * f14) / fArr2[0] : (f13 * cVar.f1132j) / fArr2[1]), 1.0f), 0.0f);
                if (fMax != motionLayout.getProgress()) {
                    motionLayout.setProgress(fMax);
                }
            }
            if (f11 != this.m) {
                iArr[0] = i3;
                iArr[1] = i6;
            }
            m(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.B = true;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i3;
        Paint paint;
        Paint paint2;
        int i6;
        Paint paint3;
        Paint paint4;
        n nVar;
        Paint paint5;
        int i7;
        float f;
        double dA;
        Paint paint6;
        m(false);
        super.dispatchDraw(canvas);
        if (this.f1064a == null) {
            return;
        }
        if ((this.f1090t & 1) == 1 && !isInEditMode()) {
            this.K++;
            long nanoTime = getNanoTime();
            long j2 = this.L;
            if (j2 != -1) {
                long j5 = nanoTime - j2;
                if (j5 > 200000000) {
                    this.M = ((int) ((this.K / (j5 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.K = 0;
                    this.L = nanoTime;
                }
            } else {
                this.L = nanoTime;
            }
            Paint paint7 = new Paint();
            paint7.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(this.M);
            sb.append(" fps ");
            int i8 = this.f1070d;
            StringBuilder sbQ = a3.n.q(a3.n.m(sb, i8 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i8), " -> "));
            int i9 = this.f;
            sbQ.append(i9 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i9));
            sbQ.append(" (progress: ");
            sbQ.append(progress);
            sbQ.append(" ) state=");
            int i10 = this.f1072e;
            sbQ.append(i10 == -1 ? "undefined" : i10 != -1 ? getContext().getResources().getResourceEntryName(i10) : "UNDEFINED");
            String string = sbQ.toString();
            paint7.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint7);
            paint7.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint7);
        }
        if (this.f1090t > 1) {
            if (this.f1091u == null) {
                this.f1091u = new r(this);
            }
            r rVar = this.f1091u;
            b bVar = this.f1064a;
            y yVar = bVar.f1109c;
            int i11 = yVar != null ? yVar.f10079h : bVar.f1115j;
            int i12 = this.f1090t;
            Paint paint8 = rVar.f10042g;
            Paint paint9 = rVar.f;
            Paint paint10 = rVar.f10044i;
            int i13 = rVar.m;
            Paint paint11 = rVar.f10041e;
            MotionLayout motionLayout = rVar.f10048n;
            HashMap map = this.f1080j;
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!motionLayout.isInEditMode() && (i12 & 1) == 2) {
                String str = motionLayout.getContext().getResources().getResourceName(motionLayout.f) + ":" + motionLayout.getProgress();
                canvas.drawText(str, 10.0f, motionLayout.getHeight() - 30, rVar.f10043h);
                canvas.drawText(str, 11.0f, motionLayout.getHeight() - 29, paint11);
            }
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                n nVar2 = (n) it.next();
                v vVar = nVar2.f10012d;
                ArrayList arrayList2 = nVar2.f10025s;
                int iMax = vVar.f10059b;
                int size = arrayList2.size();
                for (int i14 = 0; i14 < size; i14++) {
                    iMax = Math.max(iMax, ((v) arrayList2.get(i14)).f10059b);
                }
                int iMax2 = Math.max(iMax, nVar2.f10013e.f10059b);
                if (i12 > 0 && iMax2 == 0) {
                    iMax2 = 1;
                }
                if (iMax2 != 0) {
                    float[] fArr = rVar.f10039c;
                    int[] iArr = rVar.f10038b;
                    if (fArr != null) {
                        if (iArr != null) {
                            int size2 = arrayList2.size();
                            int i15 = 0;
                            int i16 = 0;
                            while (i15 < size2) {
                                Object obj = arrayList2.get(i15);
                                i15++;
                                ((v) obj).getClass();
                                iArr[i16] = 0;
                                i16++;
                            }
                        }
                        int i17 = 0;
                        int i18 = 0;
                        for (double[] dArrC = nVar2.f10015h[0].C(); i17 < dArrC.length; dArrC = dArrC) {
                            int i19 = i17;
                            nVar2.f10015h[0].x(dArrC[i19], nVar2.f10020n);
                            vVar.c(nVar2.m, nVar2.f10020n, fArr, i18);
                            i18 += 2;
                            i17 = i19 + 1;
                            arrayList2 = arrayList2;
                        }
                        arrayList = arrayList2;
                        i3 = i18 / 2;
                    } else {
                        arrayList = arrayList2;
                        i12 = i12;
                        i3 = 0;
                    }
                    rVar.f10046k = i3;
                    if (iMax2 >= 1) {
                        int i20 = i11 / 16;
                        float[] fArr2 = rVar.f10037a;
                        if (fArr2 == null || fArr2.length != i20 * 2) {
                            rVar.f10037a = new float[i20 * 2];
                            rVar.f10040d = new Path();
                        }
                        float f3 = i13;
                        canvas.translate(f3, f3);
                        paint11.setColor(1996488704);
                        paint10.setColor(1996488704);
                        paint9.setColor(1996488704);
                        paint8.setColor(1996488704);
                        float[] fArr3 = rVar.f10037a;
                        float f7 = 1.0f / (i20 - 1);
                        HashMap map2 = nVar2.f10029w;
                        d0 d0Var = map2 == null ? null : (d0) map2.get("translationX");
                        HashMap map3 = nVar2.f10029w;
                        d0 d0Var2 = map3 == null ? null : (d0) map3.get("translationY");
                        int i21 = i13;
                        HashMap map4 = nVar2.f10030x;
                        h hVar = map4 == null ? null : (h) map4.get("translationX");
                        HashMap map5 = nVar2.f10030x;
                        h hVar2 = map5 == null ? null : (h) map5.get("translationY");
                        int i22 = 0;
                        while (true) {
                            float f8 = Float.NaN;
                            float f9 = 0.0f;
                            if (i22 >= i20) {
                                break;
                            }
                            int i23 = i20;
                            float f10 = i22 * f7;
                            float f11 = nVar2.f10019l;
                            if (f11 != 1.0f) {
                                float f12 = nVar2.f10018k;
                                f = f10 < f12 ? 0.0f : f10;
                                paint5 = paint10;
                                i7 = i22;
                                if (f > f12 && f < 1.0d) {
                                    f = (f - f12) * f11;
                                }
                            } else {
                                paint5 = paint10;
                                i7 = i22;
                                f = f10;
                            }
                            double d3 = f;
                            e eVar = vVar.f10058a;
                            int size3 = arrayList.size();
                            Paint paint12 = paint8;
                            int i24 = 0;
                            while (i24 < size3) {
                                int i25 = size3;
                                ArrayList arrayList3 = arrayList;
                                Object obj2 = arrayList3.get(i24);
                                int i26 = i24 + 1;
                                v vVar2 = (v) obj2;
                                arrayList = arrayList3;
                                e eVar2 = vVar2.f10058a;
                                if (eVar2 != null) {
                                    float f13 = vVar2.f10060c;
                                    if (f13 < f) {
                                        f9 = f13;
                                        eVar = eVar2;
                                    } else if (Float.isNaN(f8)) {
                                        f8 = vVar2.f10060c;
                                    }
                                }
                                size3 = i25;
                                i24 = i26;
                            }
                            if (eVar != null) {
                                if (Float.isNaN(f8)) {
                                    f8 = 1.0f;
                                }
                                float f14 = f8 - f9;
                                dA = (((float) eVar.a((f - f9) / f14)) * f14) + f9;
                            } else {
                                dA = d3;
                            }
                            Paint paint13 = paint9;
                            nVar2.f10015h[0].x(dA, nVar2.f10020n);
                            r.b bVar2 = nVar2.f10016i;
                            if (bVar2 != null) {
                                double[] dArr = nVar2.f10020n;
                                paint6 = paint11;
                                if (dArr.length > 0) {
                                    bVar2.x(dA, dArr);
                                }
                            } else {
                                paint6 = paint11;
                            }
                            int i27 = i7 * 2;
                            vVar.c(nVar2.m, nVar2.f10020n, fArr3, i27);
                            if (hVar != null) {
                                fArr3[i27] = hVar.a(f) + fArr3[i27];
                            } else if (d0Var != null) {
                                fArr3[i27] = d0Var.a(f) + fArr3[i27];
                            }
                            if (hVar2 != null) {
                                int i28 = i27 + 1;
                                fArr3[i28] = hVar2.a(f) + fArr3[i28];
                            } else if (d0Var2 != null) {
                                int i29 = i27 + 1;
                                fArr3[i29] = d0Var2.a(f) + fArr3[i29];
                            }
                            i22 = i7 + 1;
                            i20 = i23;
                            paint9 = paint13;
                            paint11 = paint6;
                            paint8 = paint12;
                            paint10 = paint5;
                        }
                        rVar.a(canvas, iMax2, rVar.f10046k, nVar2);
                        paint3 = paint11;
                        paint3.setColor(-21965);
                        paint4 = paint9;
                        paint4.setColor(-2067046);
                        paint2 = paint10;
                        paint2.setColor(-2067046);
                        paint = paint8;
                        paint.setColor(-13391360);
                        int i30 = i21;
                        float f15 = -i30;
                        canvas.translate(f15, f15);
                        rVar.a(canvas, iMax2, rVar.f10046k, nVar2);
                        char c2 = 5;
                        if (iMax2 == 5) {
                            float[] fArr4 = rVar.f10045j;
                            rVar.f10040d.reset();
                            int i31 = 0;
                            while (i31 <= 50) {
                                char c7 = c2;
                                int i32 = i31;
                                nVar2.f10015h[0].x(nVar2.a(i31 / 50, null), nVar2.f10020n);
                                int[] iArr2 = nVar2.m;
                                double[] dArr2 = nVar2.f10020n;
                                float f16 = vVar.f10062e;
                                float f17 = vVar.f;
                                float f18 = vVar.f10063g;
                                float f19 = vVar.f10064h;
                                float[] fArr5 = fArr4;
                                int i33 = i30;
                                int i34 = 0;
                                while (true) {
                                    nVar = nVar2;
                                    if (i34 < iArr2.length) {
                                        v vVar3 = vVar;
                                        float f20 = (float) dArr2[i34];
                                        int i35 = iArr2[i34];
                                        int i36 = i34;
                                        if (i35 == 1) {
                                            f16 = f20;
                                        } else if (i35 == 2) {
                                            f17 = f20;
                                        } else if (i35 == 3) {
                                            f18 = f20;
                                        } else if (i35 == 4) {
                                            f19 = f20;
                                        }
                                        i34 = i36 + 1;
                                        vVar = vVar3;
                                        nVar2 = nVar;
                                    }
                                }
                                float f21 = f18 + f16;
                                float f22 = f19 + f17;
                                Float.isNaN(Float.NaN);
                                Float.isNaN(Float.NaN);
                                float f23 = f16 + 0.0f;
                                float f24 = f17 + 0.0f;
                                float f25 = f21 + 0.0f;
                                float f26 = f22 + 0.0f;
                                fArr5[0] = f23;
                                fArr5[1] = f24;
                                fArr5[2] = f25;
                                fArr5[3] = f24;
                                fArr5[4] = f25;
                                fArr5[c7] = f26;
                                fArr5[6] = f23;
                                fArr5[7] = f26;
                                rVar.f10040d.moveTo(f23, f24);
                                rVar.f10040d.lineTo(fArr5[2], fArr5[3]);
                                rVar.f10040d.lineTo(fArr5[4], fArr5[c7]);
                                rVar.f10040d.lineTo(fArr5[6], fArr5[7]);
                                rVar.f10040d.close();
                                i31 = i32 + 1;
                                vVar = vVar;
                                c2 = c7;
                                fArr4 = fArr5;
                                i30 = i33;
                                nVar2 = nVar;
                            }
                            i6 = i30;
                            paint3.setColor(1140850688);
                            canvas.translate(2.0f, 2.0f);
                            canvas.drawPath(rVar.f10040d, paint3);
                            canvas.translate(-2.0f, -2.0f);
                            paint3.setColor(-65536);
                            canvas.drawPath(rVar.f10040d, paint3);
                        } else {
                            i6 = i30;
                        }
                    } else {
                        paint = paint8;
                        paint2 = paint10;
                        i6 = i13;
                        paint3 = paint11;
                        paint4 = paint9;
                    }
                    paint11 = paint3;
                    paint10 = paint2;
                    paint8 = paint;
                    paint9 = paint4;
                    it = it;
                    i11 = i11;
                    i12 = i12;
                    i13 = i6;
                }
            }
            canvas.restore();
        }
    }

    @Override // n0.x
    public final void g(View view, int i3, int i6, int i7, int i8, int i9, int[] iArr) {
        if (this.B || i3 != 0 || i6 != 0) {
            iArr[0] = iArr[0] + i7;
            iArr[1] = iArr[1] + i8;
        }
        this.B = false;
    }

    public int[] getConstraintSetIds() {
        b bVar = this.f1064a;
        if (bVar == null) {
            return null;
        }
        SparseArray sparseArray = bVar.f1112g;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = sparseArray.keyAt(i3);
        }
        return iArr;
    }

    public int getCurrentState() {
        return this.f1072e;
    }

    public ArrayList<y> getDefinedTransitions() {
        b bVar = this.f1064a;
        if (bVar == null) {
            return null;
        }
        return bVar.f1110d;
    }

    public s.a getDesignTool() {
        if (this.f1095y == null) {
            this.f1095y = new s.a();
        }
        return this.f1095y;
    }

    public int getEndState() {
        return this.f;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f1084n;
    }

    public int getStartState() {
        return this.f1070d;
    }

    public float getTargetPosition() {
        return this.f1086p;
    }

    public Bundle getTransitionState() {
        if (this.f1071d0 == null) {
            this.f1071d0 = new a(this);
        }
        a aVar = this.f1071d0;
        MotionLayout motionLayout = aVar.f1106e;
        aVar.f1105d = motionLayout.f;
        aVar.f1104c = motionLayout.f1070d;
        aVar.f1103b = motionLayout.getVelocity();
        aVar.f1102a = motionLayout.getProgress();
        a aVar2 = this.f1071d0;
        aVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", aVar2.f1102a);
        bundle.putFloat("motion.velocity", aVar2.f1103b);
        bundle.putInt("motion.StartState", aVar2.f1104c);
        bundle.putInt("motion.EndState", aVar2.f1105d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        b bVar = this.f1064a;
        if (bVar != null) {
            y yVar = bVar.f1109c;
            this.f1083l = (yVar != null ? yVar.f10079h : bVar.f1115j) / 1000.0f;
        }
        return (long) (this.f1083l * 1000.0f);
    }

    public float getVelocity() {
        return this.f1068c;
    }

    @Override // n0.w
    public final void i(View view, int i3, int i6, int i7, int i8, int i9) {
    }

    @Override // n0.w
    public final boolean j(View view, View view2, int i3, int i6) {
        y yVar;
        c cVar;
        b bVar = this.f1064a;
        return (bVar == null || (yVar = bVar.f1109c) == null || (cVar = yVar.f10083l) == null || (cVar.f1141t & 2) != 0) ? false : true;
    }

    public final void l(float f) {
        b bVar = this.f1064a;
        if (bVar == null) {
            return;
        }
        float f3 = this.f1084n;
        float f7 = this.m;
        if (f3 != f7 && this.f1087q) {
            this.f1084n = f7;
        }
        float f8 = this.f1084n;
        if (f8 == f) {
            return;
        }
        this.f1092v = false;
        this.f1086p = f;
        y yVar = bVar.f1109c;
        this.f1083l = (yVar != null ? yVar.f10079h : bVar.f1115j) / 1000.0f;
        setProgress(f);
        this.f1066b = this.f1064a.d();
        this.f1087q = false;
        this.f1082k = getNanoTime();
        this.f1088r = true;
        this.m = f8;
        this.f1084n = f8;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void loadLayoutDescription(int i3) {
        c cVar;
        if (i3 == 0) {
            this.f1064a = null;
            return;
        }
        try {
            this.f1064a = new b(getContext(), this, i3);
            if (super.isAttachedToWindow()) {
                this.f1064a.k(this);
                this.f1074f0.d(this.f1064a.b(this.f1070d), this.f1064a.b(this.f));
                u();
                b bVar = this.f1064a;
                boolean zIsRtl = isRtl();
                bVar.f1119o = zIsRtl;
                y yVar = bVar.f1109c;
                if (yVar == null || (cVar = yVar.f10083l) == null) {
                    return;
                }
                cVar.b(zIsRtl);
            }
        } catch (Exception e7) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e7);
        }
    }

    public final void m(boolean z4) {
        float f;
        boolean z6;
        float f3;
        int i3;
        float interpolation;
        boolean z7;
        if (this.f1085o == -1) {
            this.f1085o = getNanoTime();
        }
        float f7 = this.f1084n;
        float f8 = 0.0f;
        if (f7 > 0.0f && f7 < 1.0f) {
            this.f1072e = -1;
        }
        boolean z8 = false;
        if (this.G || (this.f1088r && (z4 || this.f1086p != f7))) {
            float fSignum = Math.signum(this.f1086p - f7);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.f1066b;
            if (interpolator instanceof o) {
                f = 0.0f;
            } else {
                f = (((nanoTime - this.f1085o) * fSignum) * 1.0E-9f) / this.f1083l;
                this.f1068c = f;
            }
            float f9 = this.f1084n + f;
            if (this.f1087q) {
                f9 = this.f1086p;
            }
            if ((fSignum <= 0.0f || f9 < this.f1086p) && (fSignum > 0.0f || f9 > this.f1086p)) {
                z6 = false;
            } else {
                f9 = this.f1086p;
                this.f1088r = false;
                z6 = true;
            }
            this.f1084n = f9;
            this.m = f9;
            this.f1085o = nanoTime;
            if (interpolator != null && !z6) {
                if (this.f1092v) {
                    interpolation = interpolator.getInterpolation((nanoTime - this.f1082k) * 1.0E-9f);
                    this.f1084n = interpolation;
                    this.f1085o = nanoTime;
                    Interpolator interpolator2 = this.f1066b;
                    if (interpolator2 instanceof o) {
                        float fA = ((o) interpolator2).a();
                        this.f1068c = fA;
                        if (Math.abs(fA) * this.f1083l <= 1.0E-5f) {
                            this.f1088r = false;
                        }
                        if (fA > 0.0f && interpolation >= 1.0f) {
                            this.f1084n = 1.0f;
                            this.f1088r = false;
                            interpolation = 1.0f;
                        }
                        if (fA < 0.0f && interpolation <= 0.0f) {
                            this.f1084n = 0.0f;
                            this.f1088r = false;
                            f9 = 0.0f;
                        }
                    }
                } else {
                    interpolation = interpolator.getInterpolation(f9);
                    Interpolator interpolator3 = this.f1066b;
                    if (interpolator3 instanceof o) {
                        this.f1068c = ((o) interpolator3).a();
                    } else {
                        this.f1068c = ((interpolator3.getInterpolation(f9 + f) - interpolation) * fSignum) / f;
                    }
                }
                f9 = interpolation;
            }
            if (Math.abs(this.f1068c) > 1.0E-5f) {
                setState(TransitionState.f1099c);
            }
            if ((fSignum > 0.0f && f9 >= this.f1086p) || (fSignum <= 0.0f && f9 <= this.f1086p)) {
                f9 = this.f1086p;
                this.f1088r = false;
            }
            float f10 = f9;
            TransitionState transitionState = TransitionState.f1100d;
            if (f10 >= 1.0f || f10 <= 0.0f) {
                this.f1088r = false;
                setState(transitionState);
            }
            int childCount = getChildCount();
            this.G = false;
            long nanoTime2 = getNanoTime();
            this.f1065a0 = f10;
            int i6 = 0;
            while (i6 < childCount) {
                View childAt = getChildAt(i6);
                n nVar = (n) this.f1080j.get(childAt);
                if (nVar != null) {
                    this.G = nVar.c(f10, nanoTime2, childAt, this.f1067b0) | this.G;
                }
                i6++;
                f8 = f8;
            }
            f3 = f8;
            boolean z9 = (fSignum > 0.0f && f10 >= this.f1086p) || (fSignum <= f3 && f10 <= this.f1086p);
            if (!this.G && !this.f1088r && z9) {
                setState(transitionState);
            }
            if (this.P) {
                requestLayout();
            }
            this.G = (!z9) | this.G;
            if (f10 <= f3 && (i3 = this.f1070d) != -1 && this.f1072e != i3) {
                this.f1072e = i3;
                this.f1064a.b(i3).a(this);
                setState(transitionState);
                z8 = true;
            }
            if (f10 >= 1.0d) {
                int i7 = this.f1072e;
                int i8 = this.f;
                if (i7 != i8) {
                    this.f1072e = i8;
                    this.f1064a.b(i8).a(this);
                    setState(transitionState);
                    z8 = true;
                }
            }
            if (this.G || this.f1088r) {
                invalidate();
            } else if ((fSignum > 0.0f && f10 == 1.0f) || (fSignum < f3 && f10 == f3)) {
                setState(transitionState);
            }
            if ((!this.G && this.f1088r && fSignum > 0.0f && f10 == 1.0f) || (fSignum < f3 && f10 == f3)) {
                s();
            }
        } else {
            f3 = 0.0f;
        }
        float f11 = this.f1084n;
        if (f11 < 1.0f) {
            if (f11 <= f3) {
                int i9 = this.f1072e;
                int i10 = this.f1070d;
                z7 = i9 == i10 ? z8 : true;
                this.f1072e = i10;
            }
            this.f1076g0 |= z8;
            if (z8 && !this.f1069c0) {
                requestLayout();
            }
            this.m = this.f1084n;
        }
        int i11 = this.f1072e;
        int i12 = this.f;
        z7 = i11 == i12 ? z8 : true;
        this.f1072e = i12;
        z8 = z7;
        this.f1076g0 |= z8;
        if (z8) {
            requestLayout();
        }
        this.m = this.f1084n;
    }

    public final void n() {
        ArrayList arrayList;
        if ((this.f1089s == null && ((arrayList = this.J) == null || arrayList.isEmpty())) || this.O == this.m) {
            return;
        }
        int i3 = 0;
        if (this.N != -1) {
            u uVar = this.f1089s;
            if (uVar != null) {
                uVar.getClass();
            }
            ArrayList arrayList2 = this.J;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    ((u) obj).getClass();
                }
            }
        }
        this.N = -1;
        this.O = this.m;
        u uVar2 = this.f1089s;
        if (uVar2 != null) {
            uVar2.getClass();
        }
        ArrayList arrayList3 = this.J;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                ((u) obj2).getClass();
            }
        }
    }

    public final void o() {
        ArrayList arrayList;
        if ((this.f1089s != null || ((arrayList = this.J) != null && !arrayList.isEmpty())) && this.N == -1) {
            this.N = this.f1072e;
            ArrayList arrayList2 = this.f1081j0;
            int iIntValue = !arrayList2.isEmpty() ? ((Integer) arrayList2.get(arrayList2.size() - 1)).intValue() : -1;
            int i3 = this.f1072e;
            if (iIntValue != i3 && i3 != -1) {
                arrayList2.add(Integer.valueOf(i3));
            }
        }
        t();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i3;
        super.onAttachedToWindow();
        b bVar = this.f1064a;
        if (bVar != null && (i3 = this.f1072e) != -1) {
            m mVarB = bVar.b(i3);
            this.f1064a.k(this);
            if (mVarB != null) {
                mVarB.b(this);
            }
            this.f1070d = this.f1072e;
        }
        s();
        a aVar = this.f1071d0;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        y yVar;
        c cVar;
        int i3;
        RectF rectFA;
        b bVar = this.f1064a;
        if (bVar == null || !this.f1079i || (yVar = bVar.f1109c) == null || yVar.f10085o || (cVar = yVar.f10083l) == null) {
            return false;
        }
        if ((motionEvent.getAction() == 0 && (rectFA = cVar.a(this, new RectF())) != null && !rectFA.contains(motionEvent.getX(), motionEvent.getY())) || (i3 = cVar.f1128e) == -1) {
            return false;
        }
        View view = this.i0;
        if (view == null || view.getId() != i3) {
            this.i0 = findViewById(i3);
        }
        View view2 = this.i0;
        if (view2 == null) {
            return false;
        }
        float left = view2.getLeft();
        float top = this.i0.getTop();
        float right = this.i0.getRight();
        float bottom = this.i0.getBottom();
        RectF rectF = this.f1078h0;
        rectF.set(left, top, right, bottom);
        if (!rectF.contains(motionEvent.getX(), motionEvent.getY()) || q(0.0f, 0.0f, this.i0, motionEvent)) {
            return false;
        }
        return onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) throws Throwable {
        MotionLayout motionLayout;
        this.f1069c0 = true;
        try {
            if (this.f1064a == null) {
                super.onLayout(z4, i3, i6, i7, i8);
                this.f1069c0 = false;
                return;
            }
            motionLayout = this;
            int i9 = i7 - i3;
            int i10 = i8 - i6;
            try {
                if (motionLayout.f1096z != i9 || motionLayout.A != i10) {
                    u();
                    m(true);
                }
                motionLayout.f1096z = i9;
                motionLayout.A = i10;
                motionLayout.f1069c0 = false;
                return;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            motionLayout = this;
        }
        Throwable th3 = th;
        motionLayout.f1069c0 = false;
        throw th3;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        boolean z4;
        if (this.f1064a == null) {
            super.onMeasure(i3, i6);
            return;
        }
        boolean z6 = true;
        boolean z7 = (this.f1075g == i3 && this.f1077h == i6) ? false : true;
        if (this.f1076g0) {
            this.f1076g0 = false;
            s();
            t();
            z7 = true;
        }
        if (this.mDirtyHierarchy) {
            z7 = true;
        }
        this.f1075g = i3;
        this.f1077h = i6;
        int iG = this.f1064a.g();
        y yVar = this.f1064a.f1109c;
        int i7 = yVar == null ? -1 : yVar.f10075c;
        s sVar = this.f1074f0;
        if ((!z7 && iG == sVar.f10053e && i7 == sVar.f) || this.f1070d == -1) {
            z4 = true;
        } else {
            super.onMeasure(i3, i6);
            sVar.d(this.f1064a.b(iG), this.f1064a.b(i7));
            sVar.e();
            sVar.f10053e = iG;
            sVar.f = i7;
            z4 = false;
        }
        if (this.P || z4) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int iM = this.mLayoutWidget.m() + getPaddingRight() + getPaddingLeft();
            int iJ = this.mLayoutWidget.j() + paddingBottom;
            int i8 = this.U;
            if (i8 == Integer.MIN_VALUE || i8 == 0) {
                int i9 = this.Q;
                iM = (int) ((this.f1065a0 * (this.S - i9)) + i9);
                requestLayout();
            }
            int i10 = this.V;
            if (i10 == Integer.MIN_VALUE || i10 == 0) {
                int i11 = this.R;
                iJ = (int) ((this.f1065a0 * (this.T - i11)) + i11);
                requestLayout();
            }
            setMeasuredDimension(iM, iJ);
        }
        float fSignum = Math.signum(this.f1086p - this.f1084n);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f1066b;
        float interpolation = this.f1084n + (!(interpolator instanceof g) ? (((nanoTime - this.f1085o) * fSignum) * 1.0E-9f) / this.f1083l : 0.0f);
        if (this.f1087q) {
            interpolation = this.f1086p;
        }
        if ((fSignum <= 0.0f || interpolation < this.f1086p) && (fSignum > 0.0f || interpolation > this.f1086p)) {
            z6 = false;
        } else {
            interpolation = this.f1086p;
        }
        if (interpolator != null && !z6) {
            interpolation = this.f1092v ? interpolator.getInterpolation((nanoTime - this.f1082k) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.f1086p) || (fSignum <= 0.0f && interpolation <= this.f1086p)) {
            interpolation = this.f1086p;
        }
        float f = interpolation;
        this.f1065a0 = f;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            n nVar = (n) this.f1080j.get(childAt);
            if (nVar != null) {
                nVar.c(f, nanoTime2, childAt, this.f1067b0);
            }
        }
        if (this.P) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f3, boolean z4) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f3) {
        return false;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        c cVar;
        b bVar = this.f1064a;
        if (bVar != null) {
            boolean zIsRtl = isRtl();
            bVar.f1119o = zIsRtl;
            y yVar = bVar.f1109c;
            if (yVar == null || (cVar = yVar.f10083l) == null) {
                return;
            }
            cVar.b(zIsRtl);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        t tVar;
        c cVar;
        char c2;
        char c7;
        int i3;
        char c8;
        char c9;
        char c10;
        char c11;
        View viewFindViewById;
        RectF rectF;
        MotionEvent motionEvent2;
        boolean z4;
        y yVar;
        int iE;
        int i6;
        float f3;
        b bVar = this.f1064a;
        if (bVar == null || !this.f1079i || !bVar.m()) {
            return super.onTouchEvent(motionEvent);
        }
        b bVar2 = this.f1064a;
        y yVar2 = bVar2.f1109c;
        if (yVar2 != null && yVar2.f10085o) {
            return super.onTouchEvent(motionEvent);
        }
        int currentState = getCurrentState();
        MotionLayout motionLayout = bVar2.f1107a;
        RectF rectF2 = new RectF();
        if (bVar2.f1118n == null) {
            motionLayout.getClass();
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            t tVar2 = t.f10055b;
            tVar2.f10056a = velocityTrackerObtain;
            bVar2.f1118n = tVar2;
        }
        VelocityTracker velocityTracker = (VelocityTracker) bVar2.f1118n.f10056a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (currentState != -1) {
            int action = motionEvent.getAction();
            if (action == 0) {
                bVar2.f1120p = motionEvent.getRawX();
                bVar2.f1121q = motionEvent.getRawY();
                bVar2.f1117l = motionEvent;
                c cVar2 = bVar2.f1109c.f10083l;
                if (cVar2 != null) {
                    int i7 = cVar2.f;
                    if (i7 == -1 || (viewFindViewById = motionLayout.findViewById(i7)) == null) {
                        rectF = null;
                    } else {
                        rectF2.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
                        rectF = rectF2;
                    }
                    if (rectF != null && !rectF.contains(bVar2.f1117l.getX(), bVar2.f1117l.getY())) {
                        bVar2.f1117l = null;
                        return true;
                    }
                    RectF rectFA = bVar2.f1109c.f10083l.a(motionLayout, rectF2);
                    if (rectFA == null || rectFA.contains(bVar2.f1117l.getX(), bVar2.f1117l.getY())) {
                        bVar2.m = false;
                    } else {
                        bVar2.m = true;
                    }
                    c cVar3 = bVar2.f1109c.f10083l;
                    float f7 = bVar2.f1120p;
                    float f8 = bVar2.f1121q;
                    cVar3.m = f7;
                    cVar3.f1135n = f8;
                    return true;
                }
            } else if (action != 2) {
                f = 0.0f;
            } else {
                float rawY = motionEvent.getRawY() - bVar2.f1121q;
                float rawX = motionEvent.getRawX() - bVar2.f1120p;
                if ((rawX != 0.0d || rawY != 0.0d) && (motionEvent2 = bVar2.f1117l) != null) {
                    if (currentState != -1) {
                        i iVar = bVar2.f1108b;
                        if (iVar == null || (iE = iVar.e(currentState)) == -1) {
                            iE = currentState;
                        }
                        f = 0.0f;
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = bVar2.f1110d;
                        z4 = true;
                        int size = arrayList2.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj = arrayList2.get(i8);
                            i8++;
                            y yVar3 = (y) obj;
                            if (yVar3.f10076d == iE || yVar3.f10075c == iE) {
                                arrayList.add(yVar3);
                            }
                        }
                        RectF rectF3 = new RectF();
                        int size2 = arrayList.size();
                        float f9 = 0.0f;
                        yVar = null;
                        int i9 = 0;
                        while (i9 < size2) {
                            Object obj2 = arrayList.get(i9);
                            i9++;
                            y yVar4 = (y) obj2;
                            arrayList = arrayList;
                            if (yVar4.f10085o) {
                                i6 = size2;
                                f3 = f9;
                            } else {
                                c cVar4 = yVar4.f10083l;
                                i6 = size2;
                                if (cVar4 != null) {
                                    cVar4.b(bVar2.f1119o);
                                    RectF rectFA2 = yVar4.f10083l.a(motionLayout, rectF3);
                                    if (rectFA2 != null) {
                                        f3 = f9;
                                        if (!rectFA2.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                        }
                                    } else {
                                        f3 = f9;
                                    }
                                    RectF rectFA3 = yVar4.f10083l.a(motionLayout, rectF3);
                                    if (rectFA3 == null || rectFA3.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                        c cVar5 = yVar4.f10083l;
                                        float f10 = ((cVar5.f1132j * rawY) + (cVar5.f1131i * rawX)) * (yVar4.f10075c == currentState ? -1.0f : 1.1f);
                                        if (f10 > f3) {
                                            f9 = f10;
                                            yVar = yVar4;
                                        }
                                        size2 = i6;
                                    }
                                } else {
                                    f3 = f9;
                                }
                                f9 = f3;
                                size2 = i6;
                            }
                            size2 = i6;
                            f9 = f3;
                        }
                    } else {
                        f = 0.0f;
                        z4 = true;
                        yVar = bVar2.f1109c;
                    }
                    if (yVar != null) {
                        setTransition(yVar);
                        RectF rectFA4 = bVar2.f1109c.f10083l.a(motionLayout, rectF2);
                        bVar2.m = (rectFA4 == null || rectFA4.contains(bVar2.f1117l.getX(), bVar2.f1117l.getY())) ? false : z4;
                        c cVar6 = bVar2.f1109c.f10083l;
                        float f11 = bVar2.f1120p;
                        float f12 = bVar2.f1121q;
                        cVar6.m = f11;
                        cVar6.f1135n = f12;
                        cVar6.f1133k = false;
                    }
                }
            }
            return true;
        }
        f = 0.0f;
        y yVar5 = bVar2.f1109c;
        if (yVar5 != null && (cVar = yVar5.f10083l) != null) {
            float[] fArr = cVar.f1134l;
            if (!bVar2.m) {
                t tVar3 = bVar2.f1118n;
                MotionLayout motionLayout2 = cVar.f1136o;
                VelocityTracker velocityTracker2 = (VelocityTracker) tVar3.f10056a;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
                int action2 = motionEvent.getAction();
                if (action2 == 0) {
                    cVar.m = motionEvent.getRawX();
                    cVar.f1135n = motionEvent.getRawY();
                    cVar.f1133k = false;
                } else if (action2 == 1) {
                    cVar.f1133k = false;
                    ((VelocityTracker) tVar3.f10056a).computeCurrentVelocity(LicenseUtil.VALIDATE_LINE);
                    float xVelocity = ((VelocityTracker) tVar3.f10056a).getXVelocity();
                    float yVelocity = ((VelocityTracker) tVar3.f10056a).getYVelocity();
                    float progress = motionLayout2.getProgress();
                    int i10 = cVar.f1127d;
                    if (i10 != -1) {
                        cVar.f1136o.p(i10, progress, cVar.f1130h, cVar.f1129g, fArr);
                        c2 = 1;
                        c7 = 0;
                    } else {
                        float fMin = Math.min(motionLayout2.getWidth(), motionLayout2.getHeight());
                        c2 = 1;
                        fArr[1] = cVar.f1132j * fMin;
                        c7 = 0;
                        fArr[0] = fMin * cVar.f1131i;
                    }
                    float f13 = cVar.f1131i != 0.0f ? xVelocity / fArr[c7] : yVelocity / fArr[c2];
                    float f14 = !Float.isNaN(f13) ? (f13 / 3.0f) + progress : progress;
                    TransitionState transitionState = TransitionState.f1100d;
                    if (f14 != 0.0f && f14 != 1.0f && (i3 = cVar.f1126c) != 3) {
                        motionLayout2.x(((double) f14) < 0.5d ? 0.0f : 1.0f, f13, i3);
                        if (0.0f >= progress || 1.0f <= progress) {
                            motionLayout2.setState(transitionState);
                        }
                    } else if (0.0f >= f14 || 1.0f <= f14) {
                        motionLayout2.setState(transitionState);
                    }
                } else if (action2 == 2) {
                    float rawY2 = motionEvent.getRawY() - cVar.f1135n;
                    float rawX2 = motionEvent.getRawX() - cVar.m;
                    if (Math.abs((cVar.f1132j * rawY2) + (cVar.f1131i * rawX2)) > cVar.f1142u || cVar.f1133k) {
                        float progress2 = motionLayout2.getProgress();
                        if (!cVar.f1133k) {
                            cVar.f1133k = true;
                            motionLayout2.setProgress(progress2);
                        }
                        int i11 = cVar.f1127d;
                        if (i11 != -1) {
                            cVar.f1136o.p(i11, progress2, cVar.f1130h, cVar.f1129g, fArr);
                            c8 = 1;
                            c9 = 0;
                        } else {
                            float fMin2 = Math.min(motionLayout2.getWidth(), motionLayout2.getHeight());
                            c8 = 1;
                            fArr[1] = cVar.f1132j * fMin2;
                            c9 = 0;
                            fArr[0] = fMin2 * cVar.f1131i;
                        }
                        if (Math.abs(((cVar.f1132j * fArr[c8]) + (cVar.f1131i * fArr[c9])) * cVar.f1140s) < 0.01d) {
                            c11 = 0;
                            fArr[0] = 0.01f;
                            c10 = 1;
                            fArr[1] = 0.01f;
                        } else {
                            c10 = 1;
                            c11 = 0;
                        }
                        float fMax = Math.max(Math.min(progress2 + (cVar.f1131i != f ? rawX2 / fArr[c11] : rawY2 / fArr[c10]), 1.0f), f);
                        if (fMax != motionLayout2.getProgress()) {
                            motionLayout2.setProgress(fMax);
                            ((VelocityTracker) tVar3.f10056a).computeCurrentVelocity(LicenseUtil.VALIDATE_LINE);
                            motionLayout2.f1068c = cVar.f1131i != 0.0f ? ((VelocityTracker) tVar3.f10056a).getXVelocity() / fArr[0] : ((VelocityTracker) tVar3.f10056a).getYVelocity() / fArr[1];
                        } else {
                            motionLayout2.f1068c = 0.0f;
                        }
                        cVar.m = motionEvent.getRawX();
                        cVar.f1135n = motionEvent.getRawY();
                    }
                }
            }
        }
        bVar2.f1120p = motionEvent.getRawX();
        bVar2.f1121q = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (tVar = bVar2.f1118n) == null) {
            return true;
        }
        ((VelocityTracker) tVar.f10056a).recycle();
        tVar.f10056a = null;
        bVar2.f1118n = null;
        int i12 = this.f1072e;
        if (i12 == -1) {
            return true;
        }
        bVar2.a(this, i12);
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.J == null) {
                this.J = new ArrayList();
            }
            this.J.add(motionHelper);
            if (motionHelper.f1059h) {
                if (this.H == null) {
                    this.H = new ArrayList();
                }
                this.H.add(motionHelper);
            }
            if (motionHelper.f1060i) {
                if (this.I == null) {
                    this.I = new ArrayList();
                }
                this.I.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.H;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.I;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public final void p(int i3, float f, float f3, float f7, float[] fArr) {
        View viewById = getViewById(i3);
        n nVar = (n) this.f1080j.get(viewById);
        if (nVar != null) {
            nVar.b(f, f3, f7, fArr);
            viewById.getY();
        } else {
            Log.w("MotionLayout", "WARNING could not find view id " + (viewById == null ? a3.n.e(i3, "") : viewById.getContext().getResources().getResourceName(i3)));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void parseLayoutDescription(int i3) {
        this.mConstraintLayoutSpec = null;
    }

    public final boolean q(float f, float f3, View view, MotionEvent motionEvent) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (q(view.getLeft() + f, view.getTop() + f3, viewGroup.getChildAt(i3), motionEvent)) {
                    return true;
                }
            }
        }
        float left = view.getLeft() + f;
        float top = view.getTop() + f3;
        float right = f + view.getRight();
        float bottom = f3 + view.getBottom();
        RectF rectF = this.f1078h0;
        rectF.set(left, top, right, bottom);
        if (motionEvent.getAction() == 0) {
            if (rectF.contains(motionEvent.getX(), motionEvent.getY()) && view.onTouchEvent(motionEvent)) {
                return true;
            }
        } else if (view.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final void r(AttributeSet attributeSet) {
        b bVar;
        isInEditMode();
        int i3 = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.q.f1400k);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z4 = true;
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == 2) {
                    this.f1064a = new b(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == 1) {
                    this.f1072e = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == 4) {
                    this.f1086p = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.f1088r = true;
                } else if (index == 0) {
                    z4 = typedArrayObtainStyledAttributes.getBoolean(index, z4);
                } else if (index == 5) {
                    if (this.f1090t == 0) {
                        this.f1090t = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == 3) {
                    this.f1090t = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.f1064a == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z4) {
                this.f1064a = null;
            }
        }
        if (this.f1090t != 0) {
            b bVar2 = this.f1064a;
            if (bVar2 == null) {
                Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            } else {
                int iG = bVar2.g();
                b bVar3 = this.f1064a;
                m mVarB = bVar3.b(bVar3.g());
                String strF = no.nordicsemi.android.support.v18.scanner.b.F(getContext(), iG);
                int childCount = getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = getChildAt(i7);
                    int id = childAt.getId();
                    if (id == -1) {
                        StringBuilder sbR = a3.n.r("CHECK: ", strF, " ALL VIEWS SHOULD HAVE ID's ");
                        sbR.append(childAt.getClass().getName());
                        sbR.append(" does not!");
                        Log.w("MotionLayout", sbR.toString());
                    }
                    HashMap map = mVarB.f1378c;
                    if ((map.containsKey(Integer.valueOf(id)) ? (androidx.constraintlayout.widget.h) map.get(Integer.valueOf(id)) : null) == null) {
                        StringBuilder sbR2 = a3.n.r("CHECK: ", strF, " NO CONSTRAINTS for ");
                        sbR2.append(no.nordicsemi.android.support.v18.scanner.b.G(childAt));
                        Log.w("MotionLayout", sbR2.toString());
                    }
                }
                Integer[] numArr = (Integer[]) mVarB.f1378c.keySet().toArray(new Integer[0]);
                int length = numArr.length;
                int[] iArr = new int[length];
                for (int i8 = 0; i8 < length; i8++) {
                    iArr[i8] = numArr[i8].intValue();
                }
                for (int i9 = 0; i9 < length; i9++) {
                    int i10 = iArr[i9];
                    String strF2 = no.nordicsemi.android.support.v18.scanner.b.F(getContext(), i10);
                    if (findViewById(iArr[i9]) == null) {
                        Log.w("MotionLayout", "CHECK: " + strF + " NO View matches id " + strF2);
                    }
                    if (mVarB.i(i10).f1314d.f1323d == -1) {
                        Log.w("MotionLayout", "CHECK: " + strF + "(" + strF2 + ") no LAYOUT_HEIGHT");
                    }
                    if (mVarB.i(i10).f1314d.f1321c == -1) {
                        Log.w("MotionLayout", "CHECK: " + strF + "(" + strF2 + ") no LAYOUT_HEIGHT");
                    }
                }
                SparseIntArray sparseIntArray = new SparseIntArray();
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                ArrayList arrayList = this.f1064a.f1110d;
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    y yVar = (y) obj;
                    if (yVar == this.f1064a.f1109c) {
                        Log.v("MotionLayout", "CHECK: CURRENT");
                    }
                    StringBuilder sb = new StringBuilder("CHECK: transition = ");
                    Context context = getContext();
                    String resourceEntryName = yVar.f10076d == -1 ? "null" : context.getResources().getResourceEntryName(yVar.f10076d);
                    sb.append(yVar.f10075c == -1 ? a3.n.y(resourceEntryName, " -> null") : resourceEntryName + " -> " + context.getResources().getResourceEntryName(yVar.f10075c));
                    Log.v("MotionLayout", sb.toString());
                    Log.v("MotionLayout", "CHECK: transition.setDuration = " + yVar.f10079h);
                    if (yVar.f10076d == yVar.f10075c) {
                        Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
                    }
                    int i11 = yVar.f10076d;
                    int i12 = yVar.f10075c;
                    String strF3 = no.nordicsemi.android.support.v18.scanner.b.F(getContext(), i11);
                    String strF4 = no.nordicsemi.android.support.v18.scanner.b.F(getContext(), i12);
                    if (sparseIntArray.get(i11) == i12) {
                        Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + strF3 + "->" + strF4);
                    }
                    if (sparseIntArray2.get(i12) == i11) {
                        Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + strF3 + "->" + strF4);
                    }
                    sparseIntArray.put(i11, i12);
                    sparseIntArray2.put(i12, i11);
                    if (this.f1064a.b(i11) == null) {
                        Log.e("MotionLayout", " no such constraintSetStart " + strF3);
                    }
                    if (this.f1064a.b(i12) == null) {
                        Log.e("MotionLayout", " no such constraintSetEnd " + strF3);
                    }
                }
            }
        }
        if (this.f1072e != -1 || (bVar = this.f1064a) == null) {
            return;
        }
        this.f1072e = bVar.g();
        this.f1070d = this.f1064a.g();
        y yVar2 = this.f1064a.f1109c;
        this.f = yVar2 != null ? yVar2.f10075c : -1;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        b bVar;
        y yVar;
        if (this.P || this.f1072e != -1 || (bVar = this.f1064a) == null || (yVar = bVar.f1109c) == null || yVar.f10087q != 0) {
            super.requestLayout();
        }
    }

    public final void s() {
        y yVar;
        c cVar;
        View viewFindViewById;
        b bVar = this.f1064a;
        if (bVar == null) {
            return;
        }
        if (bVar.a(this, this.f1072e)) {
            requestLayout();
            return;
        }
        int i3 = this.f1072e;
        if (i3 != -1) {
            b bVar2 = this.f1064a;
            ArrayList arrayList = bVar2.f;
            ArrayList arrayList2 = bVar2.f1110d;
            int size = arrayList2.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList2.get(i6);
                i6++;
                y yVar2 = (y) obj;
                if (yVar2.m.size() > 0) {
                    ArrayList arrayList3 = yVar2.m;
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        ((s.x) obj2).b(this);
                    }
                }
            }
            int size3 = arrayList.size();
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList.get(i8);
                i8++;
                y yVar3 = (y) obj3;
                if (yVar3.m.size() > 0) {
                    ArrayList arrayList4 = yVar3.m;
                    int size4 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size4) {
                        Object obj4 = arrayList4.get(i9);
                        i9++;
                        ((s.x) obj4).b(this);
                    }
                }
            }
            int size5 = arrayList2.size();
            int i10 = 0;
            while (i10 < size5) {
                Object obj5 = arrayList2.get(i10);
                i10++;
                y yVar4 = (y) obj5;
                if (yVar4.m.size() > 0) {
                    ArrayList arrayList5 = yVar4.m;
                    int size6 = arrayList5.size();
                    int i11 = 0;
                    while (i11 < size6) {
                        Object obj6 = arrayList5.get(i11);
                        i11++;
                        ((s.x) obj6).a(this, i3, yVar4);
                    }
                }
            }
            int size7 = arrayList.size();
            int i12 = 0;
            while (i12 < size7) {
                Object obj7 = arrayList.get(i12);
                i12++;
                y yVar5 = (y) obj7;
                if (yVar5.m.size() > 0) {
                    ArrayList arrayList6 = yVar5.m;
                    int size8 = arrayList6.size();
                    int i13 = 0;
                    while (i13 < size8) {
                        Object obj8 = arrayList6.get(i13);
                        i13++;
                        ((s.x) obj8).a(this, i3, yVar5);
                    }
                }
            }
        }
        if (!this.f1064a.m() || (yVar = this.f1064a.f1109c) == null || (cVar = yVar.f10083l) == null) {
            return;
        }
        MotionLayout motionLayout = cVar.f1136o;
        int i14 = cVar.f1127d;
        if (i14 != -1) {
            viewFindViewById = motionLayout.findViewById(i14);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + no.nordicsemi.android.support.v18.scanner.b.F(motionLayout.getContext(), cVar.f1127d));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new a5.b(1));
            nestedScrollView.setOnScrollChangeListener(new z2.e(20));
        }
    }

    public void setDebugMode(int i3) {
        this.f1090t = i3;
        invalidate();
    }

    public void setInteractionEnabled(boolean z4) {
        this.f1079i = z4;
    }

    public void setInterpolatedProgress(float f) {
        if (this.f1064a != null) {
            setState(TransitionState.f1099c);
            Interpolator interpolatorD = this.f1064a.d();
            if (interpolatorD != null) {
                setProgress(interpolatorD.getInterpolation(f));
                return;
            }
        }
        setProgress(f);
    }

    public void setOnHide(float f) {
        ArrayList arrayList = this.I;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((MotionHelper) this.I.get(i3)).setProgress(f);
            }
        }
    }

    public void setOnShow(float f) {
        ArrayList arrayList = this.H;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((MotionHelper) this.H.get(i3)).setProgress(f);
            }
        }
    }

    public void setProgress(float f) {
        if (!super.isAttachedToWindow()) {
            if (this.f1071d0 == null) {
                this.f1071d0 = new a(this);
            }
            this.f1071d0.f1102a = f;
            return;
        }
        TransitionState transitionState = TransitionState.f1100d;
        if (f <= 0.0f) {
            this.f1072e = this.f1070d;
            if (this.f1084n == 0.0f) {
                setState(transitionState);
            }
        } else if (f >= 1.0f) {
            this.f1072e = this.f;
            if (this.f1084n == 1.0f) {
                setState(transitionState);
            }
        } else {
            this.f1072e = -1;
            setState(TransitionState.f1099c);
        }
        if (this.f1064a == null) {
            return;
        }
        this.f1087q = true;
        this.f1086p = f;
        this.m = f;
        this.f1085o = -1L;
        this.f1082k = -1L;
        this.f1066b = null;
        this.f1088r = true;
        invalidate();
    }

    public void setScene(b bVar) {
        c cVar;
        this.f1064a = bVar;
        boolean zIsRtl = isRtl();
        bVar.f1119o = zIsRtl;
        y yVar = bVar.f1109c;
        if (yVar != null && (cVar = yVar.f10083l) != null) {
            cVar.b(zIsRtl);
        }
        u();
    }

    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.f1100d;
        if (transitionState == transitionState2 && this.f1072e == -1) {
            return;
        }
        TransitionState transitionState3 = this.f1073e0;
        this.f1073e0 = transitionState;
        TransitionState transitionState4 = TransitionState.f1099c;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            n();
        }
        int iOrdinal = transitionState3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && transitionState == transitionState2) {
                o();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            n();
        }
        if (transitionState == transitionState2) {
            o();
        }
    }

    public void setTransition(int i3) {
        y yVar;
        float f;
        b bVar = this.f1064a;
        if (bVar != null) {
            ArrayList arrayList = bVar.f1110d;
            int size = arrayList.size();
            int i6 = 0;
            do {
                if (i6 >= size) {
                    yVar = null;
                    break;
                } else {
                    Object obj = arrayList.get(i6);
                    i6++;
                    yVar = (y) obj;
                }
            } while (yVar.f10073a != i3);
            this.f1070d = yVar.f10076d;
            this.f = yVar.f10075c;
            if (!super.isAttachedToWindow()) {
                if (this.f1071d0 == null) {
                    this.f1071d0 = new a(this);
                }
                a aVar = this.f1071d0;
                aVar.f1104c = this.f1070d;
                aVar.f1105d = this.f;
                return;
            }
            int i7 = this.f1072e;
            if (i7 == this.f1070d) {
                f = 0.0f;
            } else {
                f = i7 == this.f ? 1.0f : Float.NaN;
            }
            b bVar2 = this.f1064a;
            bVar2.f1109c = yVar;
            c cVar = yVar.f10083l;
            if (cVar != null) {
                cVar.b(bVar2.f1119o);
            }
            this.f1074f0.d(this.f1064a.b(this.f1070d), this.f1064a.b(this.f));
            u();
            this.f1084n = Float.isNaN(f) ? 0.0f : f;
            if (!Float.isNaN(f)) {
                setProgress(f);
                return;
            }
            Log.v("MotionLayout", no.nordicsemi.android.support.v18.scanner.b.E() + " transitionToStart ");
            l(0.0f);
        }
    }

    public void setTransitionDuration(int i3) {
        b bVar = this.f1064a;
        if (bVar == null) {
            Log.e("MotionLayout", "MotionScene not defined");
            return;
        }
        y yVar = bVar.f1109c;
        if (yVar != null) {
            yVar.f10079h = i3;
        } else {
            bVar.f1115j = i3;
        }
    }

    public void setTransitionListener(u uVar) {
        this.f1089s = uVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f1071d0 == null) {
            this.f1071d0 = new a(this);
        }
        a aVar = this.f1071d0;
        aVar.getClass();
        aVar.f1102a = bundle.getFloat("motion.progress");
        aVar.f1103b = bundle.getFloat("motion.velocity");
        aVar.f1104c = bundle.getInt("motion.StartState");
        aVar.f1105d = bundle.getInt("motion.EndState");
        if (super.isAttachedToWindow()) {
            this.f1071d0.a();
        }
    }

    public final void t() {
        ArrayList arrayList;
        if (this.f1089s == null && ((arrayList = this.J) == null || arrayList.isEmpty())) {
            return;
        }
        ArrayList arrayList2 = this.f1081j0;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            Integer num = (Integer) obj;
            u uVar = this.f1089s;
            if (uVar != null) {
                num.intValue();
                uVar.getClass();
            }
            ArrayList arrayList3 = this.J;
            if (arrayList3 != null) {
                int size2 = arrayList3.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList3.get(i6);
                    i6++;
                    num.intValue();
                    ((u) obj2).getClass();
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return no.nordicsemi.android.support.v18.scanner.b.F(context, this.f1070d) + "->" + no.nordicsemi.android.support.v18.scanner.b.F(context, this.f) + " (pos:" + this.f1084n + " Dpos/Dt:" + this.f1068c;
    }

    public final void u() {
        this.f1074f0.e();
        invalidate();
    }

    public final void v(float f, float f3) {
        if (super.isAttachedToWindow()) {
            setProgress(f);
            setState(TransitionState.f1099c);
            this.f1068c = f3;
            l(1.0f);
            return;
        }
        if (this.f1071d0 == null) {
            this.f1071d0 = new a(this);
        }
        a aVar = this.f1071d0;
        aVar.f1102a = f;
        aVar.f1103b = f3;
    }

    public final void w(int i3, int i6) {
        if (!super.isAttachedToWindow()) {
            if (this.f1071d0 == null) {
                this.f1071d0 = new a(this);
            }
            a aVar = this.f1071d0;
            aVar.f1104c = i3;
            aVar.f1105d = i6;
            return;
        }
        b bVar = this.f1064a;
        if (bVar != null) {
            this.f1070d = i3;
            this.f = i6;
            bVar.l(i3, i6);
            this.f1074f0.d(this.f1064a.b(i3), this.f1064a.b(i6));
            u();
            this.f1084n = 0.0f;
            l(0.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x009b  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    public final void x(float f, float f3, int i3) {
        boolean z4;
        c cVar;
        float f7;
        float f8;
        float f9;
        y yVar;
        float f10;
        c cVar2;
        if (this.f1064a == null || this.f1084n == f) {
            return;
        }
        this.f1092v = true;
        this.f1082k = getNanoTime();
        b bVar = this.f1064a;
        y yVar2 = bVar.f1109c;
        float f11 = (yVar2 != null ? yVar2.f10079h : bVar.f1115j) / 1000.0f;
        this.f1083l = f11;
        this.f1086p = f;
        this.f1088r = true;
        g gVar = this.f1093w;
        float f12 = 0.0f;
        if (i3 == 0 || i3 == 1 || i3 == 2) {
            if (i3 == 1) {
                f = 0.0f;
            } else if (i3 == 2) {
                f = 1.0f;
            }
            float f13 = this.f1084n;
            float f14 = bVar.f();
            y yVar3 = this.f1064a.f1109c;
            if (yVar3 != null && (cVar = yVar3.f10083l) != null) {
                f12 = cVar.f1137p;
            }
            float f15 = f12;
            gVar.f9959l = f13;
            z4 = f13 > f;
            gVar.f9958k = z4;
            if (z4) {
                gVar.c(-f3, f13 - f, f14, f15, f11);
            } else {
                gVar.c(f3, f - f13, f14, f15, f11);
            }
            int i6 = this.f1072e;
            this.f1086p = f;
            this.f1072e = i6;
            this.f1066b = gVar;
        } else {
            q qVar = this.f1094x;
            if (i3 == 4) {
                float f16 = this.f1084n;
                float f17 = bVar.f();
                qVar.f10033a = f3;
                qVar.f10034b = f16;
                qVar.f10035c = f17;
                this.f1066b = qVar;
            } else if (i3 == 5) {
                float f18 = this.f1084n;
                float f19 = bVar.f();
                if (f3 > 0.0f) {
                    float f20 = f3 / f19;
                    if (((f3 * f20) - (((f19 * f20) * f20) / 2.0f)) + f18 > 1.0f) {
                        float f21 = this.f1084n;
                        float f22 = this.f1064a.f();
                        qVar.f10033a = f3;
                        qVar.f10034b = f21;
                        qVar.f10035c = f22;
                        this.f1066b = qVar;
                    } else {
                        f7 = this.f1084n;
                        f8 = this.f1083l;
                        f9 = this.f1064a.f();
                        yVar = this.f1064a.f1109c;
                        if (yVar != null || (cVar2 = yVar.f10083l) == null) {
                            f10 = 0.0f;
                        } else {
                            f10 = cVar2.f1137p;
                        }
                        gVar.f9959l = f7;
                        z4 = f7 > f;
                        gVar.f9958k = z4;
                        if (z4) {
                            gVar.c(-f3, f7 - f, f9, f10, f8);
                        } else {
                            gVar.c(f3, f - f7, f9, f10, f8);
                        }
                        this.f1068c = 0.0f;
                        int i7 = this.f1072e;
                        this.f1086p = f;
                        this.f1072e = i7;
                        this.f1066b = gVar;
                    }
                } else {
                    float f23 = (-f3) / f19;
                    if ((((f19 * f23) * f23) / 2.0f) + (f3 * f23) + f18 < 0.0f) {
                        float f24 = this.f1084n;
                        float f25 = this.f1064a.f();
                        qVar.f10033a = f3;
                        qVar.f10034b = f24;
                        qVar.f10035c = f25;
                        this.f1066b = qVar;
                    } else {
                        f7 = this.f1084n;
                        f8 = this.f1083l;
                        f9 = this.f1064a.f();
                        yVar = this.f1064a.f1109c;
                        if (yVar != null) {
                            f10 = 0.0f;
                        } else {
                            f10 = 0.0f;
                        }
                        gVar.f9959l = f7;
                        if (f7 > f) {
                        }
                        gVar.f9958k = z4;
                        if (z4) {
                            gVar.c(-f3, f7 - f, f9, f10, f8);
                        } else {
                            gVar.c(f3, f - f7, f9, f10, f8);
                        }
                        this.f1068c = 0.0f;
                        int i8 = this.f1072e;
                        this.f1086p = f;
                        this.f1072e = i8;
                        this.f1066b = gVar;
                    }
                }
            }
        }
        this.f1087q = false;
        this.f1082k = getNanoTime();
        invalidate();
    }

    public final void y(int i3) {
        i iVar;
        Object obj;
        if (!super.isAttachedToWindow()) {
            if (this.f1071d0 == null) {
                this.f1071d0 = new a(this);
            }
            this.f1071d0.f1105d = i3;
            return;
        }
        b bVar = this.f1064a;
        if (bVar != null && (iVar = bVar.f1108b) != null) {
            int i6 = this.f1072e;
            float f = -1;
            androidx.constraintlayout.widget.r rVar = (androidx.constraintlayout.widget.r) ((SparseArray) iVar.f362b).get(i3);
            if (rVar != null) {
                ArrayList arrayList = rVar.f1411b;
                int i7 = rVar.f1412c;
                if (f != -1.0f && f != -1.0f) {
                    int size = arrayList.size();
                    androidx.constraintlayout.widget.s sVar = null;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size) {
                            if (sVar != null) {
                                i6 = sVar.f1417e;
                                break;
                            } else {
                                i6 = i7;
                                break;
                            }
                        }
                        Object obj2 = arrayList.get(i8);
                        i8++;
                        androidx.constraintlayout.widget.s sVar2 = (androidx.constraintlayout.widget.s) obj2;
                        if (sVar2.a(f, f)) {
                            if (i6 == sVar2.f1417e) {
                                break;
                            } else {
                                sVar = sVar2;
                            }
                        }
                    }
                } else if (i7 != i6) {
                    int size2 = arrayList.size();
                    int i9 = 0;
                    do {
                        if (i9 >= size2) {
                            i6 = i7;
                            break;
                        } else {
                            obj = arrayList.get(i9);
                            i9++;
                        }
                    } while (i6 != ((androidx.constraintlayout.widget.s) obj).f1417e);
                }
            } else {
                i6 = i3;
            }
            if (i6 != -1) {
                i3 = i6;
            }
        }
        int i10 = this.f1072e;
        if (i10 == i3) {
            return;
        }
        if (this.f1070d == i3) {
            l(0.0f);
            return;
        }
        if (this.f == i3) {
            l(1.0f);
            return;
        }
        this.f = i3;
        if (i10 != -1) {
            w(i10, i3);
            l(1.0f);
            this.f1084n = 0.0f;
            l(1.0f);
            return;
        }
        this.f1092v = false;
        this.f1086p = 1.0f;
        this.m = 0.0f;
        this.f1084n = 0.0f;
        this.f1085o = getNanoTime();
        this.f1082k = getNanoTime();
        this.f1087q = false;
        this.f1066b = null;
        b bVar2 = this.f1064a;
        y yVar = bVar2.f1109c;
        this.f1083l = (yVar != null ? yVar.f10079h : bVar2.f1115j) / 1000.0f;
        this.f1070d = -1;
        bVar2.l(-1, this.f);
        this.f1064a.g();
        int childCount = getChildCount();
        HashMap map = this.f1080j;
        map.clear();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            map.put(childAt, new n(childAt));
        }
        this.f1088r = true;
        m mVarB = this.f1064a.b(i3);
        s sVar3 = this.f1074f0;
        sVar3.d(null, mVarB);
        u();
        sVar3.a();
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            n nVar = (n) map.get(childAt2);
            if (nVar != null) {
                v vVar = nVar.f10012d;
                vVar.f10060c = 0.0f;
                vVar.f10061d = 0.0f;
                float x6 = childAt2.getX();
                float y6 = childAt2.getY();
                float width = childAt2.getWidth();
                float height = childAt2.getHeight();
                vVar.f10062e = x6;
                vVar.f = y6;
                vVar.f10063g = width;
                vVar.f10064h = height;
                s.m mVar = nVar.f;
                mVar.getClass();
                childAt2.getX();
                childAt2.getY();
                childAt2.getWidth();
                childAt2.getHeight();
                mVar.f9996c = childAt2.getVisibility();
                mVar.f9994a = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                mVar.f9997d = childAt2.getElevation();
                mVar.f9998e = childAt2.getRotation();
                mVar.f = childAt2.getRotationX();
                mVar.f9999g = childAt2.getRotationY();
                mVar.f10000h = childAt2.getScaleX();
                mVar.f10001i = childAt2.getScaleY();
                mVar.f10002j = childAt2.getPivotX();
                mVar.f10003k = childAt2.getPivotY();
                mVar.f10004l = childAt2.getTranslationX();
                mVar.m = childAt2.getTranslationY();
                mVar.f10005n = childAt2.getTranslationZ();
            }
        }
        getWidth();
        getHeight();
        for (int i13 = 0; i13 < childCount; i13++) {
            n nVar2 = (n) map.get(getChildAt(i13));
            this.f1064a.e(nVar2);
            nVar2.e(getNanoTime());
        }
        y yVar2 = this.f1064a.f1109c;
        float f3 = yVar2 != null ? yVar2.f10080i : 0.0f;
        if (f3 != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i14 = 0; i14 < childCount; i14++) {
                v vVar2 = ((n) map.get(getChildAt(i14))).f10013e;
                float f7 = vVar2.f + vVar2.f10062e;
                fMin = Math.min(fMin, f7);
                fMax = Math.max(fMax, f7);
            }
            for (int i15 = 0; i15 < childCount; i15++) {
                n nVar3 = (n) map.get(getChildAt(i15));
                v vVar3 = nVar3.f10013e;
                float f8 = vVar3.f10062e;
                float f9 = vVar3.f;
                nVar3.f10019l = 1.0f / (1.0f - f3);
                nVar3.f10018k = f3 - ((((f8 + f9) - fMin) * f3) / (fMax - fMin));
            }
        }
        this.m = 0.0f;
        this.f1084n = 0.0f;
        this.f1088r = true;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void setState(int i3, int i6, int i7) {
        setState(TransitionState.f1098b);
        this.f1072e = i3;
        this.f1070d = -1;
        this.f = -1;
        androidx.constraintlayout.widget.g gVar = this.mConstraintLayoutSpec;
        if (gVar != null) {
            gVar.b(i6, i7, i3);
            return;
        }
        b bVar = this.f1064a;
        if (bVar != null) {
            bVar.b(i3).b(this);
        }
    }

    public void setTransition(y yVar) {
        c cVar;
        b bVar = this.f1064a;
        bVar.f1109c = yVar;
        if (yVar != null && (cVar = yVar.f10083l) != null) {
            cVar.b(bVar.f1119o);
        }
        setState(TransitionState.f1098b);
        int i3 = this.f1072e;
        y yVar2 = this.f1064a.f1109c;
        if (i3 == (yVar2 == null ? -1 : yVar2.f10075c)) {
            this.f1084n = 1.0f;
            this.m = 1.0f;
            this.f1086p = 1.0f;
        } else {
            this.f1084n = 0.0f;
            this.m = 0.0f;
            this.f1086p = 0.0f;
        }
        this.f1085o = (yVar.f10088r & 1) != 0 ? -1L : getNanoTime();
        int iG = this.f1064a.g();
        b bVar2 = this.f1064a;
        y yVar3 = bVar2.f1109c;
        int i6 = yVar3 != null ? yVar3.f10075c : -1;
        if (iG == this.f1070d && i6 == this.f) {
            return;
        }
        this.f1070d = iG;
        this.f = i6;
        bVar2.l(iG, i6);
        m mVarB = this.f1064a.b(this.f1070d);
        m mVarB2 = this.f1064a.b(this.f);
        s sVar = this.f1074f0;
        sVar.d(mVarB, mVarB2);
        int i7 = this.f1070d;
        int i8 = this.f;
        sVar.f10053e = i7;
        sVar.f = i8;
        sVar.e();
        u();
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1068c = 0.0f;
        this.f1070d = -1;
        this.f1072e = -1;
        this.f = -1;
        this.f1075g = 0;
        this.f1077h = 0;
        this.f1079i = true;
        this.f1080j = new HashMap();
        this.f1082k = 0L;
        this.f1083l = 1.0f;
        this.m = 0.0f;
        this.f1084n = 0.0f;
        this.f1086p = 0.0f;
        this.f1088r = false;
        this.f1090t = 0;
        this.f1092v = false;
        this.f1093w = new g();
        this.f1094x = new q(this);
        this.B = false;
        this.G = false;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = 0;
        this.L = -1L;
        this.M = 0.0f;
        this.N = 0;
        this.O = 0.0f;
        this.P = false;
        this.f1067b0 = new t();
        this.f1069c0 = false;
        this.f1073e0 = TransitionState.f1097a;
        this.f1074f0 = new s(this);
        this.f1076g0 = false;
        this.f1078h0 = new RectF();
        this.i0 = null;
        this.f1081j0 = new ArrayList();
        r(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f1068c = 0.0f;
        this.f1070d = -1;
        this.f1072e = -1;
        this.f = -1;
        this.f1075g = 0;
        this.f1077h = 0;
        this.f1079i = true;
        this.f1080j = new HashMap();
        this.f1082k = 0L;
        this.f1083l = 1.0f;
        this.m = 0.0f;
        this.f1084n = 0.0f;
        this.f1086p = 0.0f;
        this.f1088r = false;
        this.f1090t = 0;
        this.f1092v = false;
        this.f1093w = new g();
        this.f1094x = new q(this);
        this.B = false;
        this.G = false;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = 0;
        this.L = -1L;
        this.M = 0.0f;
        this.N = 0;
        this.O = 0.0f;
        this.P = false;
        this.f1067b0 = new t();
        this.f1069c0 = false;
        this.f1073e0 = TransitionState.f1097a;
        this.f1074f0 = new s(this);
        this.f1076g0 = false;
        this.f1078h0 = new RectF();
        this.i0 = null;
        this.f1081j0 = new ArrayList();
        r(attributeSet);
    }
}
