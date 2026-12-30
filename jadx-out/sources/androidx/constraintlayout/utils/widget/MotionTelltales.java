package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.q;
import d0.a;
import java.util.HashMap;
import r.b;
import s.d0;
import s.h;
import s.n;
import s.o;
import s.v;

/* JADX INFO: loaded from: classes.dex */
public class MotionTelltales extends MockView {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f1221l;
    public MotionLayout m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float[] f1222n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Matrix f1223o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1224p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1225q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f1226r;

    public MotionTelltales(Context context) {
        super(context);
        this.f1221l = new Paint();
        this.f1222n = new float[2];
        this.f1223o = new Matrix();
        this.f1224p = 0;
        this.f1225q = -65281;
        this.f1226r = 0.25f;
        b(context, null);
    }

    public final void b(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.m);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 0) {
                    this.f1225q = typedArrayObtainStyledAttributes.getColor(index, this.f1225q);
                } else if (index == 2) {
                    this.f1224p = typedArrayObtainStyledAttributes.getInt(index, this.f1224p);
                } else if (index == 1) {
                    this.f1226r = typedArrayObtainStyledAttributes.getFloat(index, this.f1226r);
                }
            }
        }
        int i6 = this.f1225q;
        Paint paint = this.f1221l;
        paint.setColor(i6);
        paint.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0212  */
    /* JADX WARN: Code duplicated, block: B:102:0x0220  */
    /* JADX WARN: Code duplicated, block: B:105:0x0240 A[LOOP:2: B:103:0x023b->B:105:0x0240, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:107:0x0266  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:114:0x02da  */
    /* JADX WARN: Code duplicated, block: B:116:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:118:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:120:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:122:0x0306  */
    /* JADX WARN: Code duplicated, block: B:124:0x030e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0322 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0324  */
    /* JADX WARN: Code duplicated, block: B:131:0x032e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0249 A[EDGE_INSN: B:144:0x0249->B:106:0x0249 BREAK  A[LOOP:2: B:103:0x023b->B:105:0x0240], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:96:0x01de  */
    /* JADX WARN: Code duplicated, block: B:98:0x0205  */
    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i3;
        Matrix matrix;
        int i6;
        float f;
        float[] fArr;
        int i7;
        int i8;
        int i9;
        char c2;
        h hVar;
        h hVar2;
        b bVar;
        float f3;
        int i10;
        double[] dArr;
        double[] dArr2;
        a aVar;
        MotionTelltales motionTelltales = this;
        super.onDraw(canvas);
        Matrix matrix2 = motionTelltales.getMatrix();
        Matrix matrix3 = motionTelltales.f1223o;
        matrix2.invert(matrix3);
        if (motionTelltales.m == null) {
            ViewParent parent = motionTelltales.getParent();
            if (parent instanceof MotionLayout) {
                motionTelltales.m = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = motionTelltales.getWidth();
        int height = motionTelltales.getHeight();
        int i11 = 5;
        float[] fArr2 = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        int i12 = 0;
        while (i12 < i11) {
            float f7 = fArr2[i12];
            int i13 = 0;
            while (i13 < i11) {
                float f8 = fArr2[i13];
                MotionLayout motionLayout = motionTelltales.m;
                int i14 = motionTelltales.f1224p;
                float fA = motionLayout.f1068c;
                float f9 = motionLayout.f1084n;
                if (motionLayout.f1066b != null) {
                    float fSignum = Math.signum(motionLayout.f1086p - f9);
                    float interpolation = motionLayout.f1066b.getInterpolation(motionLayout.f1084n + 1.0E-5f);
                    float interpolation2 = motionLayout.f1066b.getInterpolation(motionLayout.f1084n);
                    fA = (((interpolation - interpolation2) / 1.0E-5f) * fSignum) / motionLayout.f1083l;
                    f9 = interpolation2;
                }
                Interpolator interpolator = motionLayout.f1066b;
                if (interpolator instanceof o) {
                    fA = ((o) interpolator).a();
                }
                float f10 = fA;
                n nVar = (n) motionLayout.f1080j.get(motionTelltales);
                int i15 = i14 & 1;
                float[] fArr3 = motionTelltales.f1222n;
                if (i15 == 0) {
                    int width2 = motionTelltales.getWidth();
                    int height2 = motionTelltales.getHeight();
                    float[] fArr4 = nVar.f10026t;
                    c2 = 0;
                    v vVar = nVar.f10012d;
                    float fA2 = nVar.a(f9, fArr4);
                    f = f10;
                    HashMap map = nVar.f10029w;
                    fArr = fArr2;
                    d0 d0Var = map == null ? null : (d0) map.get("translationX");
                    i7 = i12;
                    HashMap map2 = nVar.f10029w;
                    d0 d0Var2 = map2 == null ? null : (d0) map2.get("translationY");
                    float f11 = f7;
                    HashMap map3 = nVar.f10029w;
                    d0 d0Var3 = map3 == null ? null : (d0) map3.get("rotation");
                    i8 = i13;
                    HashMap map4 = nVar.f10029w;
                    i6 = height;
                    d0 d0Var4 = map4 == null ? null : (d0) map4.get("scaleX");
                    i3 = width;
                    HashMap map5 = nVar.f10029w;
                    matrix = matrix3;
                    d0 d0Var5 = map5 == null ? null : (d0) map5.get("scaleY");
                    HashMap map6 = nVar.f10030x;
                    h hVar3 = map6 == null ? null : (h) map6.get("translationX");
                    HashMap map7 = nVar.f10030x;
                    h hVar4 = map7 == null ? null : (h) map7.get("translationY");
                    HashMap map8 = nVar.f10030x;
                    h hVar5 = map8 == null ? null : (h) map8.get("rotation");
                    HashMap map9 = nVar.f10030x;
                    h hVar6 = map9 == null ? null : (h) map9.get("scaleX");
                    HashMap map10 = nVar.f10030x;
                    h hVar7 = map10 != null ? (h) map10.get("scaleY") : null;
                    a aVar2 = new a();
                    i9 = i14;
                    aVar2.f8254e = 0.0f;
                    aVar2.f8253d = 0.0f;
                    aVar2.f8252c = 0.0f;
                    aVar2.f8251b = 0.0f;
                    aVar2.f8250a = 0.0f;
                    if (d0Var3 != null) {
                        aVar2.f8254e = (float) d0Var3.f9971a.z(fA2);
                        aVar2.f = d0Var3.a(fA2);
                    }
                    if (d0Var != null) {
                        aVar2.f8252c = (float) d0Var.f9971a.z(fA2);
                    }
                    if (d0Var2 != null) {
                        aVar2.f8253d = (float) d0Var2.f9971a.z(fA2);
                    }
                    if (d0Var4 != null) {
                        aVar2.f8250a = (float) d0Var4.f9971a.z(fA2);
                    }
                    if (d0Var5 != null) {
                        aVar2.f8251b = (float) d0Var5.f9971a.z(fA2);
                    }
                    if (hVar5 != null) {
                        aVar2.f8254e = hVar5.b(fA2);
                    }
                    if (hVar3 != null) {
                        aVar2.f8252c = hVar3.b(fA2);
                    }
                    if (hVar4 != null) {
                        aVar2.f8253d = hVar4.b(fA2);
                    }
                    if (hVar6 == 0 && hVar7 == null) {
                        hVar = hVar6;
                    } else {
                        hVar = hVar6;
                        if (hVar6 == 0) {
                            aVar2.f8250a = hVar.b(fA2);
                        }
                        if (hVar7 == 0) {
                            hVar2 = hVar7;
                            aVar2.f8251b = hVar2.b(fA2);
                        }
                        bVar = nVar.f10016i;
                        if (bVar != null) {
                            dArr2 = nVar.f10020n;
                            if (dArr2.length > 0) {
                                double d3 = fA2;
                                bVar.x(d3, dArr2);
                                nVar.f10016i.A(d3, nVar.f10021o);
                                int[] iArr = nVar.m;
                                double[] dArr3 = nVar.f10021o;
                                double[] dArr4 = nVar.f10020n;
                                vVar.getClass();
                                v.d(f8, f11, fArr3, iArr, dArr3, dArr4);
                                fArr3 = fArr3;
                                f7 = f11;
                                f8 = f8;
                                aVar = aVar2;
                            } else {
                                aVar = aVar2;
                                f8 = f8;
                                f7 = f11;
                                fArr3 = fArr3;
                            }
                            aVar.a(f8, f7, width2, height2, fArr3);
                        } else {
                            fArr3 = fArr3;
                            if (nVar.f10015h != null) {
                                double dA = nVar.a(fA2, fArr4);
                                nVar.f10015h[0].A(dA, nVar.f10021o);
                                nVar.f10015h[0].x(dA, nVar.f10020n);
                                f3 = fArr4[0];
                                i10 = 0;
                                while (true) {
                                    dArr = nVar.f10021o;
                                    if (i10 < dArr.length) {
                                        break;
                                    }
                                    dArr[i10] = dArr[i10] * ((double) f3);
                                    i10++;
                                }
                                int[] iArr2 = nVar.m;
                                double[] dArr5 = nVar.f10020n;
                                vVar.getClass();
                                v.d(f8, f11, fArr3, iArr2, dArr, dArr5);
                                fArr3 = fArr3;
                                f7 = f11;
                                f8 = f8;
                                aVar2.a(f8, f7, width2, height2, fArr3);
                            } else {
                                v vVar2 = nVar.f10013e;
                                float f12 = vVar2.f10062e - vVar.f10062e;
                                float f13 = vVar2.f - vVar.f;
                                float f14 = vVar2.f10063g - vVar.f10063g;
                                float f15 = f13 + (vVar2.f10064h - vVar.f10064h);
                                fArr3[0] = ((f12 + f14) * f8) + ((1.0f - f8) * f12);
                                fArr3[1] = (f15 * f11) + ((1.0f - f11) * f13);
                                aVar2.f8254e = 0.0f;
                                aVar2.f8253d = 0.0f;
                                aVar2.f8252c = 0.0f;
                                aVar2.f8251b = 0.0f;
                                aVar2.f8250a = 0.0f;
                                if (d0Var3 != null) {
                                    aVar2.f8254e = (float) d0Var3.f9971a.z(fA2);
                                    aVar2.f = d0Var3.a(fA2);
                                }
                                if (d0Var != 0) {
                                    aVar2.f8252c = (float) d0Var.f9971a.z(fA2);
                                }
                                if (d0Var2 != null) {
                                    aVar2.f8253d = (float) d0Var2.f9971a.z(fA2);
                                }
                                if (d0Var4 != null) {
                                    aVar2.f8250a = (float) d0Var4.f9971a.z(fA2);
                                }
                                if (d0Var5 != null) {
                                    aVar2.f8251b = (float) d0Var5.f9971a.z(fA2);
                                }
                                if (hVar5 != null) {
                                    aVar2.f8254e = hVar5.b(fA2);
                                }
                                if (hVar3 != null) {
                                    aVar2.f8252c = hVar3.b(fA2);
                                }
                                if (hVar4 != null) {
                                    aVar2.f8253d = hVar4.b(fA2);
                                }
                                if (hVar == 0 || hVar2 != null) {
                                    if (hVar == 0) {
                                        aVar2.f8250a = hVar.b(fA2);
                                    }
                                    if (hVar2 == 0) {
                                        aVar2.f8251b = hVar2.b(fA2);
                                    }
                                }
                                f8 = f8;
                                f7 = f11;
                                aVar2.a(f8, f7, width2, height2, fArr3);
                            }
                        }
                    }
                    hVar2 = hVar7;
                    bVar = nVar.f10016i;
                    if (bVar != null) {
                        dArr2 = nVar.f10020n;
                        if (dArr2.length > 0) {
                            double d7 = fA2;
                            bVar.x(d7, dArr2);
                            nVar.f10016i.A(d7, nVar.f10021o);
                            int[] iArr3 = nVar.m;
                            double[] dArr6 = nVar.f10021o;
                            double[] dArr7 = nVar.f10020n;
                            vVar.getClass();
                            v.d(f8, f11, fArr3, iArr3, dArr6, dArr7);
                            fArr3 = fArr3;
                            f7 = f11;
                            f8 = f8;
                            aVar = aVar2;
                        } else {
                            aVar = aVar2;
                            f8 = f8;
                            f7 = f11;
                            fArr3 = fArr3;
                        }
                        aVar.a(f8, f7, width2, height2, fArr3);
                    } else {
                        fArr3 = fArr3;
                        if (nVar.f10015h != null) {
                            double dA2 = nVar.a(fA2, fArr4);
                            nVar.f10015h[0].A(dA2, nVar.f10021o);
                            nVar.f10015h[0].x(dA2, nVar.f10020n);
                            f3 = fArr4[0];
                            i10 = 0;
                            while (true) {
                                dArr = nVar.f10021o;
                                if (i10 < dArr.length) {
                                    break;
                                    break;
                                } else {
                                    dArr[i10] = dArr[i10] * ((double) f3);
                                    i10++;
                                }
                            }
                            int[] iArr4 = nVar.m;
                            double[] dArr8 = nVar.f10020n;
                            vVar.getClass();
                            v.d(f8, f11, fArr3, iArr4, dArr, dArr8);
                            fArr3 = fArr3;
                            f7 = f11;
                            f8 = f8;
                            aVar2.a(f8, f7, width2, height2, fArr3);
                        } else {
                            v vVar3 = nVar.f10013e;
                            float f16 = vVar3.f10062e - vVar.f10062e;
                            float f17 = vVar3.f - vVar.f;
                            float f18 = vVar3.f10063g - vVar.f10063g;
                            float f19 = f17 + (vVar3.f10064h - vVar.f10064h);
                            fArr3[0] = ((f16 + f18) * f8) + ((1.0f - f8) * f16);
                            fArr3[1] = (f19 * f11) + ((1.0f - f11) * f17);
                            aVar2.f8254e = 0.0f;
                            aVar2.f8253d = 0.0f;
                            aVar2.f8252c = 0.0f;
                            aVar2.f8251b = 0.0f;
                            aVar2.f8250a = 0.0f;
                            if (d0Var3 != null) {
                                aVar2.f8254e = (float) d0Var3.f9971a.z(fA2);
                                aVar2.f = d0Var3.a(fA2);
                            }
                            if (d0Var != 0) {
                                aVar2.f8252c = (float) d0Var.f9971a.z(fA2);
                            }
                            if (d0Var2 != null) {
                                aVar2.f8253d = (float) d0Var2.f9971a.z(fA2);
                            }
                            if (d0Var4 != null) {
                                aVar2.f8250a = (float) d0Var4.f9971a.z(fA2);
                            }
                            if (d0Var5 != null) {
                                aVar2.f8251b = (float) d0Var5.f9971a.z(fA2);
                            }
                            if (hVar5 != null) {
                                aVar2.f8254e = hVar5.b(fA2);
                            }
                            if (hVar3 != null) {
                                aVar2.f8252c = hVar3.b(fA2);
                            }
                            if (hVar4 != null) {
                                aVar2.f8253d = hVar4.b(fA2);
                            }
                            if (hVar == 0) {
                                if (hVar == 0) {
                                    aVar2.f8250a = hVar.b(fA2);
                                }
                                if (hVar2 == 0) {
                                    aVar2.f8251b = hVar2.b(fA2);
                                }
                            } else {
                                if (hVar == 0) {
                                    aVar2.f8250a = hVar.b(fA2);
                                }
                                if (hVar2 == 0) {
                                    aVar2.f8251b = hVar2.b(fA2);
                                }
                            }
                            f8 = f8;
                            f7 = f11;
                            aVar2.a(f8, f7, width2, height2, fArr3);
                        }
                    }
                } else {
                    i3 = width;
                    matrix = matrix3;
                    i6 = height;
                    f = f10;
                    fArr = fArr2;
                    i7 = i12;
                    i8 = i13;
                    i9 = i14;
                    c2 = 0;
                    nVar.b(f9, f8, f7, fArr3);
                }
                if (i9 < 2) {
                    fArr3[c2] = fArr3[c2] * f;
                    fArr3[1] = fArr3[1] * f;
                }
                motionTelltales = this;
                float[] fArr5 = motionTelltales.f1222n;
                matrix3 = matrix;
                matrix3.mapVectors(fArr5);
                int i16 = i3;
                float f20 = i16 * f8;
                int i17 = i6;
                float f21 = i17 * f7;
                float f22 = fArr5[c2];
                float f23 = motionTelltales.f1226r;
                float f24 = f21 - (fArr5[1] * f23);
                matrix3.mapVectors(fArr5);
                canvas.drawLine(f20, f21, f20 - (f22 * f23), f24, motionTelltales.f1221l);
                i13 = i8 + 1;
                width = i16;
                height = i17;
                fArr2 = fArr;
                i12 = i7;
                i11 = 5;
            }
            i12++;
            height = height;
            i11 = 5;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f = charSequence.toString();
        requestLayout();
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1221l = new Paint();
        this.f1222n = new float[2];
        this.f1223o = new Matrix();
        this.f1224p = 0;
        this.f1225q = -65281;
        this.f1226r = 0.25f;
        b(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f1221l = new Paint();
        this.f1222n = new float[2];
        this.f1223o = new Matrix();
        this.f1224p = 0;
        this.f1225q = -65281;
        this.f1226r = 0.25f;
        b(context, attributeSet);
    }
}
