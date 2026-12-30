package com.google.android.material.carousel;

import a0.u;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.j1;
import androidx.recyclerview.widget.o0;
import androidx.recyclerview.widget.p1;
import androidx.recyclerview.widget.t0;
import com.yscoco.kanha.R;
import h4.a;
import h4.b;
import h4.c;
import h4.d;
import h4.e;
import h4.f;
import h4.g;
import h4.m;
import h4.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;

/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends d1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4166p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4167q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4168r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public e f4172v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b f4169s = new b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4173w = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final n f4170t = new n();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public f f4171u = null;

    public CarouselLayoutManager() {
        j0();
    }

    public static u F0(List list, float f, boolean z4) {
        float f3 = Float.MAX_VALUE;
        int i3 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        float f7 = -3.4028235E38f;
        float f8 = Float.MAX_VALUE;
        float f9 = Float.MAX_VALUE;
        for (int i9 = 0; i9 < list.size(); i9++) {
            d dVar = (d) list.get(i9);
            float f10 = z4 ? dVar.f8555b : dVar.f8554a;
            float fAbs = Math.abs(f10 - f);
            if (f10 <= f && fAbs <= f3) {
                i3 = i9;
                f3 = fAbs;
            }
            if (f10 > f && fAbs <= f8) {
                i7 = i9;
                f8 = fAbs;
            }
            if (f10 <= f9) {
                i6 = i9;
                f9 = f10;
            }
            if (f10 > f7) {
                i8 = i9;
                f7 = f10;
            }
        }
        if (i3 == -1) {
            i3 = i6;
        }
        if (i7 == -1) {
            i7 = i8;
        }
        return new u((d) list.get(i3), (d) list.get(i7));
    }

    public final void A0(j1 j1Var, int i3) {
        int iC0 = C0(i3);
        while (i3 >= 0) {
            a aVarJ0 = J0(j1Var, iC0, i3);
            u uVar = aVarJ0.f8545c;
            float f = aVarJ0.f8544b;
            if (I0(f, uVar)) {
                return;
            }
            int i6 = (int) this.f4172v.f8558a;
            iC0 = G0() ? iC0 + i6 : iC0 - i6;
            if (!H0(f, uVar)) {
                View view = aVarJ0.f8543a;
                float f3 = this.f4172v.f8558a / 2.0f;
                b(view, 0, false);
                d1.K(view, (int) (f - f3), D(), (int) (f + f3), this.f2125o - A());
            }
            i3--;
        }
    }

    public final float B0(View view, float f, u uVar) {
        d dVar = (d) uVar.f38b;
        float f3 = dVar.f8555b;
        d dVar2 = (d) uVar.f39c;
        float f7 = dVar2.f8555b;
        float f8 = dVar.f8554a;
        float f9 = dVar2.f8554a;
        float fB = a4.a.b(f3, f7, f8, f9, f);
        if (dVar2 != this.f4172v.b() && dVar != this.f4172v.d()) {
            return fB;
        }
        e1 e1Var = (e1) view.getLayoutParams();
        return (((1.0f - dVar2.f8556c) + ((((ViewGroup.MarginLayoutParams) e1Var).rightMargin + ((ViewGroup.MarginLayoutParams) e1Var).leftMargin) / this.f4172v.f8558a)) * (f - f9)) + fB;
    }

    public final int C0(int i3) {
        return y0((G0() ? this.f2124n : 0) - this.f4166p, (int) (this.f4172v.f8558a * i3));
    }

    public final void D0(j1 j1Var, p1 p1Var) {
        while (v() > 0) {
            View viewU = u(0);
            Rect rect = new Rect();
            super.y(viewU, rect);
            float fCenterX = rect.centerX();
            if (!I0(fCenterX, F0(this.f4172v.f8559b, fCenterX, true))) {
                break;
            } else {
                g0(viewU, j1Var);
            }
        }
        while (v() - 1 >= 0) {
            View viewU2 = u(v() - 1);
            Rect rect2 = new Rect();
            super.y(viewU2, rect2);
            float fCenterX2 = rect2.centerX();
            if (!H0(fCenterX2, F0(this.f4172v.f8559b, fCenterX2, true))) {
                break;
            } else {
                g0(viewU2, j1Var);
            }
        }
        if (v() == 0) {
            A0(j1Var, this.f4173w - 1);
            z0(this.f4173w, j1Var, p1Var);
        } else {
            int iE = d1.E(u(0));
            int iE2 = d1.E(u(v() - 1));
            A0(j1Var, iE - 1);
            z0(iE2 + 1, j1Var, p1Var);
        }
    }

    public final int E0(e eVar, int i3) {
        float f = eVar.f8558a;
        if (G0()) {
            return (int) (((this.f2124n - eVar.c().f8554a) - (i3 * f)) - (f / 2.0f));
        }
        return (int) ((f / 2.0f) + ((i3 * f) - eVar.a().f8554a));
    }

    public final boolean G0() {
        return z() == 1;
    }

    public final boolean H0(float f, u uVar) {
        d dVar = (d) uVar.f38b;
        float f3 = dVar.f8557d;
        d dVar2 = (d) uVar.f39c;
        float fB = a4.a.b(f3, dVar2.f8557d, dVar.f8555b, dVar2.f8555b, f);
        int i3 = (int) f;
        int i6 = (int) (fB / 2.0f);
        int i7 = G0() ? i3 + i6 : i3 - i6;
        if (G0()) {
            return i7 < 0;
        }
        return i7 > this.f2124n;
    }

    public final boolean I0(float f, u uVar) {
        d dVar = (d) uVar.f38b;
        float f3 = dVar.f8557d;
        d dVar2 = (d) uVar.f39c;
        int iY0 = y0((int) f, (int) (a4.a.b(f3, dVar2.f8557d, dVar.f8555b, dVar2.f8555b, f) / 2.0f));
        if (G0()) {
            return iY0 > this.f2124n;
        }
        return iY0 < 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final a J0(j1 j1Var, float f, int i3) {
        float f3 = this.f4172v.f8558a / 2.0f;
        View view = j1Var.i(i3, Long.MAX_VALUE).itemView;
        K0(view);
        float fY0 = y0((int) f, (int) f3);
        u uVarF0 = F0(this.f4172v.f8559b, fY0, false);
        float fB0 = B0(view, fY0, uVarF0);
        if (view instanceof g) {
            d dVar = (d) uVarF0.f38b;
            float f7 = dVar.f8556c;
            d dVar2 = (d) uVarF0.f39c;
            ((g) view).setMaskXPercentage(a4.a.b(f7, dVar2.f8556c, dVar.f8554a, dVar2.f8554a, fY0));
        }
        a aVar = new a();
        aVar.f8543a = view;
        aVar.f8544b = fB0;
        aVar.f8545c = uVarF0;
        return aVar;
    }

    public final void K0(View view) {
        if (!(view instanceof g)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        e1 e1Var = (e1) view.getLayoutParams();
        Rect rect = new Rect();
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.K(view));
        }
        int i3 = rect.left + rect.right;
        int i6 = rect.top + rect.bottom;
        f fVar = this.f4171u;
        view.measure(d1.w(this.f2124n, this.f2123l, C() + B() + ((ViewGroup.MarginLayoutParams) e1Var).leftMargin + ((ViewGroup.MarginLayoutParams) e1Var).rightMargin + i3, (int) (fVar != null ? fVar.f8562a.f8558a : ((ViewGroup.MarginLayoutParams) e1Var).width), true), d1.w(this.f2125o, this.m, A() + D() + ((ViewGroup.MarginLayoutParams) e1Var).topMargin + ((ViewGroup.MarginLayoutParams) e1Var).bottomMargin + i6, ((ViewGroup.MarginLayoutParams) e1Var).height, false));
    }

    public final void L0() {
        e eVarB;
        e eVar;
        int i3 = this.f4168r;
        int i6 = this.f4167q;
        if (i3 <= i6) {
            if (G0()) {
                List list = this.f4171u.f8564c;
                eVar = (e) list.get(list.size() - 1);
            } else {
                List list2 = this.f4171u.f8563b;
                eVar = (e) list2.get(list2.size() - 1);
            }
            this.f4172v = eVar;
        } else {
            f fVar = this.f4171u;
            float f = this.f4166p;
            float f3 = i6;
            float f7 = i3;
            float f8 = fVar.f + f3;
            float f9 = f7 - fVar.f8567g;
            if (f < f8) {
                eVarB = f.b(fVar.f8563b, a4.a.b(1.0f, 0.0f, f3, f8, f), fVar.f8565d);
            } else if (f > f9) {
                eVarB = f.b(fVar.f8564c, a4.a.b(0.0f, 1.0f, f9, f7, f), fVar.f8566e);
            } else {
                eVarB = fVar.f8562a;
            }
            this.f4172v = eVarB;
        }
        List list3 = this.f4172v.f8559b;
        b bVar = this.f4169s;
        bVar.getClass();
        bVar.f8547b = Collections.unmodifiableList(list3);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void P(AccessibilityEvent accessibilityEvent) {
        super.P(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(d1.E(u(0)));
            accessibilityEvent.setToIndex(d1.E(u(v() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void Y(j1 j1Var, p1 p1Var) {
        boolean z4;
        float f;
        float f3;
        e eVar;
        int iF;
        int i3;
        e eVar2;
        int iE;
        int i6;
        int[] iArr;
        float f7;
        float f8;
        int i7;
        int i8;
        int i9;
        int i10;
        List list;
        int i11;
        int i12;
        int i13;
        if (p1Var.b() <= 0) {
            e0(j1Var);
            this.f4173w = 0;
            return;
        }
        boolean zG0 = G0();
        boolean z6 = this.f4171u == null;
        if (z6) {
            View view = j1Var.i(0, Long.MAX_VALUE).itemView;
            K0(view);
            this.f4170t.getClass();
            float f9 = this.f2124n;
            e1 e1Var = (e1) view.getLayoutParams();
            float f10 = ((ViewGroup.MarginLayoutParams) e1Var).leftMargin + ((ViewGroup.MarginLayoutParams) e1Var).rightMargin;
            float dimension = view.getContext().getResources().getDimension(R.dimen.m3_carousel_small_item_size_min) + f10;
            float dimension2 = view.getContext().getResources().getDimension(R.dimen.m3_carousel_small_item_size_max) + f10;
            f = 1.0f;
            float measuredWidth = view.getMeasuredWidth();
            f3 = 2.0f;
            float fMin = Math.min(measuredWidth + f10, f9);
            float fC = m2.a.c((measuredWidth / 3.0f) + f10, view.getContext().getResources().getDimension(R.dimen.m3_carousel_small_item_size_min) + f10, view.getContext().getResources().getDimension(R.dimen.m3_carousel_small_item_size_max) + f10);
            float f11 = (fMin + fC) / 2.0f;
            int i14 = 0;
            int i15 = Integer.MIN_VALUE;
            while (true) {
                i6 = 2;
                iArr = n.f8584b;
                if (i14 >= 2) {
                    break;
                }
                int i16 = iArr[i14];
                if (i16 > i15) {
                    i15 = i16;
                }
                i14++;
            }
            float f12 = f9 - (i15 * f11);
            int[] iArr2 = n.f8583a;
            int i17 = iArr2[0];
            int iMax = (int) Math.max(1.0d, Math.floor((f12 - ((i17 > Integer.MIN_VALUE ? i17 : Integer.MIN_VALUE) * dimension2)) / fMin));
            int iCeil = (int) Math.ceil(f9 / fMin);
            int i18 = (iCeil - iMax) + 1;
            int[] iArr3 = new int[i18];
            for (int i19 = 0; i19 < i18; i19++) {
                iArr3[i19] = iCeil - i19;
            }
            m mVar = null;
            int i20 = 1;
            int i21 = 0;
            loop2: while (true) {
                if (i21 >= i18) {
                    z4 = zG0;
                    f7 = f10;
                    f8 = 0.0f;
                    break;
                }
                int i22 = iArr3[i21];
                int i23 = i20;
                int i24 = 0;
                while (i24 < i6) {
                    int i25 = i23;
                    int i26 = iArr[i24];
                    int i27 = i24;
                    int i28 = 0;
                    f8 = 0.0f;
                    float f13 = dimension2;
                    int i29 = i25;
                    while (i28 < 1) {
                        int i30 = i27;
                        f7 = f10;
                        float f14 = f9;
                        m mVar2 = new m(i29, fC, dimension, f13, iArr2[i28], f11, i26, fMin, i22, f14);
                        float f15 = fC;
                        float f16 = mVar2.f8582h;
                        z4 = zG0;
                        if (mVar == null || f16 < mVar.f8582h) {
                            mVar = mVar2;
                            if (f16 == 0.0f) {
                                break loop2;
                            }
                        }
                        i29++;
                        i28++;
                        i27 = i30;
                        f9 = f14;
                        fC = f15;
                        f10 = f7;
                        zG0 = z4;
                    }
                    i23 = i29;
                    f9 = f9;
                    dimension2 = f13;
                    fC = fC;
                    i6 = 2;
                    i24 = i27 + 1;
                    zG0 = zG0;
                }
                i21++;
                fC = fC;
                i20 = i23;
                i6 = 2;
            }
            float dimension3 = view.getContext().getResources().getDimension(R.dimen.m3_carousel_gone_size) + f7;
            float f17 = dimension3 / 2.0f;
            float f18 = f8 - f17;
            float f19 = mVar.f;
            int i31 = mVar.f8578c;
            int i32 = mVar.f8581g;
            int i33 = mVar.f8579d;
            float f20 = (f19 / 2.0f) + f8;
            float fMax = Math.max(0, i32 - 1);
            float f21 = mVar.f;
            float f22 = (fMax * f21) + f20;
            float f23 = (f21 / 2.0f) + f22;
            if (i33 > 0) {
                f22 = (mVar.f8580e / 2.0f) + f23;
            }
            if (i33 > 0) {
                f23 = (mVar.f8580e / 2.0f) + f22;
            }
            float f24 = i31 > 0 ? (mVar.f8577b / 2.0f) + f23 : f22;
            float f25 = this.f2124n + f17;
            float f26 = 1.0f - ((dimension3 - f7) / (f21 - f7));
            float f27 = 1.0f - ((mVar.f8577b - f7) / (f21 - f7));
            float f28 = 1.0f - ((mVar.f8580e - f7) / (f21 - f7));
            c cVar = new c(f21);
            cVar.a(f18, f26, dimension3, false);
            float f29 = mVar.f;
            if (i32 > 0 && f29 > f8) {
                int i34 = 0;
                while (i34 < i32) {
                    cVar.a((i34 * f29) + f20, f8, f29, true);
                    i34++;
                    i32 = i32;
                    i33 = i33;
                    f8 = 0.0f;
                }
            }
            if (i33 > 0) {
                cVar.a(f22, f28, mVar.f8580e, false);
            }
            if (i31 > 0) {
                float f30 = mVar.f8577b;
                if (i31 > 0 && f30 > 0.0f) {
                    for (int i35 = 0; i35 < i31; i35++) {
                        cVar.a((i35 * f30) + f24, f27, f30, false);
                    }
                }
            }
            cVar.a(f25, f26, dimension3, false);
            e eVarB = cVar.b();
            if (z4) {
                c cVar2 = new c(eVarB.f8558a);
                float f31 = eVarB.b().f8555b - (eVarB.b().f8557d / 2.0f);
                List list2 = eVarB.f8559b;
                int size = list2.size() - 1;
                while (size >= 0) {
                    d dVar = (d) list2.get(size);
                    float f32 = dVar.f8557d;
                    cVar2.a((f32 / 2.0f) + f31, dVar.f8556c, f32, size >= eVarB.f8560c && size <= eVarB.f8561d);
                    f31 += dVar.f8557d;
                    size--;
                }
                eVarB = cVar2.b();
            }
            List list3 = eVarB.f8559b;
            ArrayList arrayList = new ArrayList();
            arrayList.add(eVarB);
            int i36 = 0;
            while (true) {
                i7 = eVarB.f8561d;
                i8 = eVarB.f8560c;
                if (i36 >= list3.size()) {
                    i9 = -1;
                    break;
                } else {
                    if (((d) list3.get(i36)).f8555b >= 0.0f) {
                        i9 = i36;
                        break;
                    }
                    i36++;
                }
            }
            if (eVarB.a().f8555b - (eVarB.a().f8557d / 2.0f) > 0.0f && eVarB.a() != eVarB.b() && i9 != -1) {
                float f33 = eVarB.b().f8555b - (eVarB.b().f8557d / 2.0f);
                int i37 = 0;
                for (int i38 = (i8 - 1) - i9; i37 <= i38; i38 = i38) {
                    e eVar3 = (e) arrayList.get(arrayList.size() - 1);
                    int size2 = list3.size() - 1;
                    int i39 = (i9 + i37) - 1;
                    if (i39 >= 0) {
                        float f34 = ((d) list3.get(i39)).f8556c;
                        int i40 = eVar3.f8561d;
                        List list4 = eVar3.f8559b;
                        while (true) {
                            if (i40 >= list4.size()) {
                                int size3 = list4.size();
                                i13 = 1;
                                i40 = size3 - 1;
                                break;
                            } else {
                                if (f34 == ((d) list4.get(i40)).f8556c) {
                                    i13 = 1;
                                    break;
                                }
                                i40++;
                            }
                        }
                        size2 = i40 - 1;
                    } else {
                        i13 = 1;
                    }
                    arrayList.add(f.c(eVar3, i9, size2, f33, (i8 - i37) - 1, (i7 - i37) - i13));
                    i37++;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(eVarB);
            int size4 = list3.size() - 1;
            while (true) {
                if (size4 < 0) {
                    i10 = -1;
                    break;
                } else {
                    if (((d) list3.get(size4)).f8555b <= this.f2124n) {
                        i10 = size4;
                        break;
                    }
                    size4--;
                }
            }
            if ((eVarB.c().f8557d / 2.0f) + eVarB.c().f8555b < this.f2124n && eVarB.c() != eVarB.d() && i10 != -1) {
                int i41 = i10 - i7;
                float f35 = eVarB.b().f8555b - (eVarB.b().f8557d / 2.0f);
                int i42 = 0;
                while (i42 < i41) {
                    e eVar4 = (e) arrayList2.get(arrayList2.size() - 1);
                    int i43 = (i10 - i42) + 1;
                    if (i43 < list3.size()) {
                        float f36 = ((d) list3.get(i43)).f8556c;
                        int i44 = eVar4.f8560c - 1;
                        while (true) {
                            if (i44 < 0) {
                                list = list3;
                                i44 = 0;
                                break;
                            } else {
                                list = list3;
                                if (f36 == ((d) eVar4.f8559b.get(i44)).f8556c) {
                                    break;
                                }
                                i44--;
                                list3 = list;
                            }
                        }
                        int i45 = i42;
                        i12 = i44 + 1;
                        i11 = i45;
                    } else {
                        list = list3;
                        i11 = i42;
                        i12 = 0;
                    }
                    arrayList2.add(f.c(eVar4, i10, i12, f35, i8 + i11 + 1, i7 + i11 + 1));
                    i42 = i11 + 1;
                    i41 = i41;
                    list3 = list;
                }
            }
            this.f4171u = new f(eVarB, arrayList, arrayList2);
        } else {
            z4 = zG0;
            f = 1.0f;
            f3 = 2.0f;
        }
        f fVar = this.f4171u;
        boolean zG1 = G0();
        if (zG1) {
            List list5 = fVar.f8564c;
            eVar = (e) list5.get(list5.size() - 1);
        } else {
            List list6 = fVar.f8563b;
            eVar = (e) list6.get(list6.size() - 1);
        }
        d dVarC = zG1 ? eVar.c() : eVar.a();
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView != null) {
            WeakHashMap weakHashMap = a1.f9068a;
            iF = j0.f(recyclerView);
        } else {
            iF = 0;
        }
        float f37 = iF * (zG1 ? 1 : -1);
        int i46 = (int) dVarC.f8554a;
        int i47 = (int) (eVar.f8558a / f3);
        int i48 = (int) ((f37 + (G0() ? this.f2124n : 0)) - (G0() ? i46 + i47 : i46 - i47));
        f fVar2 = this.f4171u;
        boolean zG2 = G0();
        if (zG2) {
            List list7 = fVar2.f8563b;
            i3 = 1;
            eVar2 = (e) list7.get(list7.size() - 1);
        } else {
            i3 = 1;
            List list8 = fVar2.f8564c;
            eVar2 = (e) list8.get(list8.size() - 1);
        }
        d dVarA = zG2 ? eVar2.a() : eVar2.c();
        float fB = (p1Var.b() - i3) * eVar2.f8558a;
        RecyclerView recyclerView2 = this.f2114b;
        if (recyclerView2 != null) {
            WeakHashMap weakHashMap2 = a1.f9068a;
            iE = j0.e(recyclerView2);
        } else {
            iE = 0;
        }
        float f38 = (fB + iE) * (zG2 ? -1.0f : f);
        float f39 = dVarA.f8554a - (G0() ? this.f2124n : 0);
        int i49 = Math.abs(f39) > Math.abs(f38) ? 0 : (int) ((f38 - f39) + ((G0() ? 0 : this.f2124n) - dVarA.f8554a));
        int i50 = z4 ? i49 : i48;
        this.f4167q = i50;
        if (z4) {
            i49 = i48;
        }
        this.f4168r = i49;
        if (z6) {
            this.f4166p = i48;
        } else {
            int i51 = this.f4166p;
            this.f4166p = (i51 < i50 ? i50 - i51 : i51 > i49 ? i49 - i51 : 0) + i51;
        }
        this.f4173w = m2.a.d(this.f4173w, 0, p1Var.b());
        L0();
        p(j1Var);
        D0(j1Var, p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void Z(p1 p1Var) {
        if (v() == 0) {
            this.f4173w = 0;
        } else {
            this.f4173w = d1.E(u(0));
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean d() {
        return true;
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean i0(RecyclerView recyclerView, View view, Rect rect, boolean z4, boolean z6) {
        f fVar = this.f4171u;
        if (fVar != null) {
            int iE0 = E0(fVar.f8562a, d1.E(view)) - this.f4166p;
            if (!z6 && iE0 != 0) {
                recyclerView.scrollBy(iE0, 0);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.d1
    public final int j(p1 p1Var) {
        return (int) this.f4171u.f8562a.f8558a;
    }

    @Override // androidx.recyclerview.widget.d1
    public final int k(p1 p1Var) {
        return this.f4166p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.d1
    public final int k0(int i3, j1 j1Var, p1 p1Var) {
        if (v() == 0 || i3 == 0) {
            return 0;
        }
        int i6 = this.f4166p;
        int i7 = this.f4167q;
        int i8 = this.f4168r;
        int i9 = i6 + i3;
        if (i9 < i7) {
            i3 = i7 - i6;
        } else if (i9 > i8) {
            i3 = i8 - i6;
        }
        this.f4166p = i6 + i3;
        L0();
        float f = this.f4172v.f8558a / 2.0f;
        int iC0 = C0(d1.E(u(0)));
        Rect rect = new Rect();
        for (int i10 = 0; i10 < v(); i10++) {
            View viewU = u(i10);
            float fY0 = y0(iC0, (int) f);
            u uVarF0 = F0(this.f4172v.f8559b, fY0, false);
            float fB0 = B0(viewU, fY0, uVarF0);
            if (viewU instanceof g) {
                d dVar = (d) uVarF0.f38b;
                float f3 = dVar.f8556c;
                d dVar2 = (d) uVarF0.f39c;
                ((g) viewU).setMaskXPercentage(a4.a.b(f3, dVar2.f8556c, dVar.f8554a, dVar2.f8554a, fY0));
            }
            super.y(viewU, rect);
            viewU.offsetLeftAndRight((int) (fB0 - (rect.left + f)));
            iC0 = y0(iC0, (int) this.f4172v.f8558a);
        }
        D0(j1Var, p1Var);
        return i3;
    }

    @Override // androidx.recyclerview.widget.d1
    public final int l(p1 p1Var) {
        return this.f4168r - this.f4167q;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void l0(int i3) {
        f fVar = this.f4171u;
        if (fVar == null) {
            return;
        }
        this.f4166p = E0(fVar.f8562a, i3);
        RecyclerView recyclerView = this.f2114b;
        t0 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        this.f4173w = m2.a.d(i3, 0, Math.max(0, (adapter != null ? adapter.getItemCount() : 0) - 1));
        L0();
        j0();
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 r() {
        return new e1(-2, -2);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void v0(RecyclerView recyclerView, int i3) {
        o0 o0Var = new o0(this, recyclerView.getContext(), 1);
        o0Var.f2186a = i3;
        w0(o0Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void y(View view, Rect rect) {
        super.y(view, rect);
        float fCenterX = rect.centerX();
        u uVarF0 = F0(this.f4172v.f8559b, fCenterX, true);
        d dVar = (d) uVarF0.f38b;
        float f = dVar.f8557d;
        d dVar2 = (d) uVarF0.f39c;
        float fWidth = (rect.width() - a4.a.b(f, dVar2.f8557d, dVar.f8555b, dVar2.f8555b, fCenterX)) / 2.0f;
        rect.set((int) (rect.left + fWidth), rect.top, (int) (rect.right - fWidth), rect.bottom);
    }

    public final int y0(int i3, int i6) {
        return G0() ? i3 - i6 : i3 + i6;
    }

    public final void z0(int i3, j1 j1Var, p1 p1Var) {
        int iC0 = C0(i3);
        while (i3 < p1Var.b()) {
            a aVarJ0 = J0(j1Var, iC0, i3);
            u uVar = aVarJ0.f8545c;
            float f = aVarJ0.f8544b;
            if (H0(f, uVar)) {
                return;
            }
            iC0 = y0(iC0, (int) this.f4172v.f8558a);
            if (!I0(f, uVar)) {
                View view = aVarJ0.f8543a;
                float f3 = this.f4172v.f8558a / 2.0f;
                b(view, -1, false);
                d1.K(view, (int) (f - f3), D(), (int) (f + f3), this.f2125o - A());
            }
            i3++;
        }
    }
}
