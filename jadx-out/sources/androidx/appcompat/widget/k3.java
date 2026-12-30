package androidx.appcompat.widget;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k3 extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f854a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k3(Class cls, String str, int i3) {
        super(cls, str);
        this.f854a = i3;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f854a) {
            case 0:
                return Float.valueOf(((SwitchCompat) obj).f692z);
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return null;
            case 6:
                return Float.valueOf(m1.v.f9032a.f0((View) obj));
            case 7:
                WeakHashMap weakHashMap = n0.a1.f9068a;
                return n0.k0.a((View) obj);
            case 8:
                return Float.valueOf(((View) obj).getLayoutParams().width);
            case 9:
                return Float.valueOf(((View) obj).getLayoutParams().height);
            case 10:
                WeakHashMap weakHashMap2 = n0.a1.f9068a;
                return Float.valueOf(n0.j0.f((View) obj));
            case 11:
                WeakHashMap weakHashMap3 = n0.a1.f9068a;
                return Float.valueOf(n0.j0.e((View) obj));
            case 12:
                return Float.valueOf(((u4.g) obj).f10556i);
            case 13:
                return Float.valueOf(((u4.g) obj).f10557j);
            case 14:
                return Float.valueOf(((u4.l) obj).b());
            case 15:
                return Float.valueOf(((u4.p) obj).f10590i);
            default:
                return Float.valueOf(((u4.r) obj).f10600j);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f854a) {
            case 0:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 1:
                m1.d dVar = (m1.d) obj;
                PointF pointF = (PointF) obj2;
                dVar.getClass();
                dVar.f8969a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                dVar.f8970b = iRound;
                int i3 = dVar.f + 1;
                dVar.f = i3;
                if (i3 == dVar.f8974g) {
                    m1.v.a(dVar.f8973e, dVar.f8969a, iRound, dVar.f8971c, dVar.f8972d);
                    dVar.f = 0;
                    dVar.f8974g = 0;
                }
                break;
            case 2:
                m1.d dVar2 = (m1.d) obj;
                PointF pointF2 = (PointF) obj2;
                dVar2.getClass();
                dVar2.f8971c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                dVar2.f8972d = iRound2;
                int i6 = dVar2.f8974g + 1;
                dVar2.f8974g = i6;
                if (dVar2.f == i6) {
                    m1.v.a(dVar2.f8973e, dVar2.f8969a, dVar2.f8970b, dVar2.f8971c, iRound2);
                    dVar2.f = 0;
                    dVar2.f8974g = 0;
                }
                break;
            case 3:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                m1.v.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 4:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                m1.v.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 5:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                m1.v.a(view3, iRound3, iRound4, view3.getWidth() + iRound3, view3.getHeight() + iRound4);
                break;
            case 6:
                m1.v.f9032a.g0((View) obj, ((Float) obj2).floatValue());
                break;
            case 7:
                WeakHashMap weakHashMap = n0.a1.f9068a;
                n0.k0.c((View) obj, (Rect) obj2);
                break;
            case 8:
                View view4 = (View) obj;
                view4.getLayoutParams().width = ((Float) obj2).intValue();
                view4.requestLayout();
                break;
            case 9:
                View view5 = (View) obj;
                view5.getLayoutParams().height = ((Float) obj2).intValue();
                view5.requestLayout();
                break;
            case 10:
                View view6 = (View) obj;
                int iIntValue = ((Float) obj2).intValue();
                int paddingTop = view6.getPaddingTop();
                WeakHashMap weakHashMap2 = n0.a1.f9068a;
                n0.j0.k(view6, iIntValue, paddingTop, n0.j0.e(view6), view6.getPaddingBottom());
                break;
            case 11:
                View view7 = (View) obj;
                WeakHashMap weakHashMap3 = n0.a1.f9068a;
                n0.j0.k(view7, n0.j0.f(view7), view7.getPaddingTop(), ((Float) obj2).intValue(), view7.getPaddingBottom());
                break;
            case 12:
                u4.g gVar = (u4.g) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                gVar.f10556i = fFloatValue;
                int i7 = (int) (5400.0f * fFloatValue);
                a1.a aVar = gVar.f;
                float[] fArr = (float[]) gVar.f9783b;
                float f = fFloatValue * 1520.0f;
                fArr[0] = (-20.0f) + f;
                fArr[1] = f;
                for (int i8 = 0; i8 < 4; i8++) {
                    float f3 = 667;
                    fArr[1] = (aVar.getInterpolation((i7 - u4.g.f10548l[i8]) / f3) * 250.0f) + fArr[1];
                    fArr[0] = (aVar.getInterpolation((i7 - u4.g.m[i8]) / f3) * 250.0f) + fArr[0];
                }
                float f7 = fArr[0];
                float f8 = fArr[1];
                float f9 = ((f8 - f7) * gVar.f10557j) + f7;
                fArr[0] = f9;
                fArr[0] = f9 / 360.0f;
                fArr[1] = f8 / 360.0f;
                u4.h hVar = gVar.f10554g;
                for (int i9 = 0; i9 < 4; i9++) {
                    float f10 = (i7 - u4.g.f10549n[i9]) / 333;
                    if (f10 >= 0.0f && f10 <= 1.0f) {
                        int i10 = i9 + gVar.f10555h;
                        int[] iArr = hVar.f10540c;
                        int length = i10 % iArr.length;
                        int length2 = (length + 1) % iArr.length;
                        ((int[]) gVar.f9784c)[0] = a4.b.a(aVar.getInterpolation(f10), Integer.valueOf(u3.f.g(iArr[length], ((u4.n) gVar.f9782a).f10578j)), Integer.valueOf(u3.f.g(hVar.f10540c[length2], ((u4.n) gVar.f9782a).f10578j))).intValue();
                        ((u4.n) gVar.f9782a).invalidateSelf();
                    }
                    break;
                }
                ((u4.n) gVar.f9782a).invalidateSelf();
                break;
            case 13:
                ((u4.g) obj).f10557j = ((Float) obj2).floatValue();
                break;
            case 14:
                u4.l lVar = (u4.l) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                if (lVar.f10576h != fFloatValue2) {
                    lVar.f10576h = fFloatValue2;
                    lVar.invalidateSelf();
                }
                break;
            case 15:
                u4.p pVar = (u4.p) obj;
                float fFloatValue3 = ((Float) obj2).floatValue();
                pVar.f10590i = fFloatValue3;
                float[] fArr2 = (float[]) pVar.f9783b;
                fArr2[0] = 0.0f;
                float f11 = ((int) (fFloatValue3 * 333.0f)) / 667;
                a1.a aVar2 = pVar.f10587e;
                float interpolation = aVar2.getInterpolation(f11);
                fArr2[2] = interpolation;
                fArr2[1] = interpolation;
                float interpolation2 = aVar2.getInterpolation(f11 + 0.49925038f);
                fArr2[4] = interpolation2;
                fArr2[3] = interpolation2;
                fArr2[5] = 1.0f;
                if (pVar.f10589h && interpolation2 < 1.0f) {
                    int[] iArr2 = (int[]) pVar.f9784c;
                    iArr2[2] = iArr2[1];
                    iArr2[1] = iArr2[0];
                    iArr2[0] = u3.f.g(pVar.f.f10540c[pVar.f10588g], ((u4.n) pVar.f9782a).f10578j);
                    pVar.f10589h = false;
                }
                ((u4.n) pVar.f9782a).invalidateSelf();
                break;
            default:
                u4.r rVar = (u4.r) obj;
                float fFloatValue4 = ((Float) obj2).floatValue();
                rVar.f10600j = fFloatValue4;
                int i11 = (int) (fFloatValue4 * 1800.0f);
                for (int i12 = 0; i12 < 4; i12++) {
                    ((float[]) rVar.f9783b)[i12] = Math.max(0.0f, Math.min(1.0f, rVar.f[i12].getInterpolation((i11 - u4.r.m[i12]) / u4.r.f10593l[i12])));
                }
                if (rVar.f10599i) {
                    Arrays.fill((int[]) rVar.f9784c, u3.f.g(rVar.f10597g.f10540c[rVar.f10598h], ((u4.n) rVar.f9782a).f10578j));
                    rVar.f10599i = false;
                }
                ((u4.n) rVar.f9782a).invalidateSelf();
                break;
        }
    }
}
