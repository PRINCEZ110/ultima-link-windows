package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.g1;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.viewpager2.adapter.c f2559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewPager2 f2560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f2561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayoutManager f2562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2563e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f2564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2567j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2568k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2569l;

    public f(ViewPager2 viewPager2) {
        this.f2560b = viewPager2;
        n nVar = viewPager2.f2538j;
        this.f2561c = nVar;
        this.f2562d = (LinearLayoutManager) nVar.getLayoutManager();
        this.f2564g = new e();
        d();
    }

    @Override // androidx.recyclerview.widget.g1
    public final void a(RecyclerView recyclerView, int i3) {
        androidx.viewpager2.adapter.c cVar;
        androidx.viewpager2.adapter.c cVar2;
        int i6 = this.f2563e;
        if (!(i6 == 1 && this.f == 1) && i3 == 1) {
            this.f2563e = 1;
            int i7 = this.f2566i;
            if (i7 != -1) {
                this.f2565h = i7;
                this.f2566i = -1;
            } else if (this.f2565h == -1) {
                this.f2565h = this.f2562d.I0();
            }
            c(1);
            return;
        }
        if ((i6 == 1 || i6 == 4) && i3 == 2) {
            if (this.f2568k) {
                c(2);
                this.f2567j = true;
                return;
            }
            return;
        }
        e eVar = this.f2564g;
        if ((i6 == 1 || i6 == 4) && i3 == 0) {
            e();
            if (!this.f2568k) {
                int i8 = eVar.f2556a;
                if (i8 != -1 && (cVar2 = this.f2559a) != null) {
                    cVar2.onPageScrolled(i8, 0.0f, 0);
                }
            } else if (eVar.f2558c == 0) {
                int i9 = this.f2565h;
                int i10 = eVar.f2556a;
                if (i9 != i10 && (cVar = this.f2559a) != null) {
                    cVar.onPageSelected(i10);
                }
            }
            c(0);
            d();
        }
        if (this.f2563e == 2 && i3 == 0 && this.f2569l) {
            e();
            if (eVar.f2558c == 0) {
                int i11 = this.f2566i;
                int i12 = eVar.f2556a;
                if (i11 != i12) {
                    if (i12 == -1) {
                        i12 = 0;
                    }
                    androidx.viewpager2.adapter.c cVar3 = this.f2559a;
                    if (cVar3 != null) {
                        cVar3.onPageSelected(i12);
                    }
                }
                c(0);
                d();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    @Override // androidx.recyclerview.widget.g1
    public final void b(RecyclerView recyclerView, int i3, int i6) {
        int i7;
        androidx.viewpager2.adapter.c cVar;
        this.f2568k = true;
        e();
        boolean z4 = this.f2567j;
        e eVar = this.f2564g;
        if (z4) {
            this.f2567j = false;
            if (i6 <= 0) {
                if (i6 == 0) {
                    if ((i3 < 0) == (this.f2560b.f2535g.z() == 1)) {
                        if (eVar.f2558c != 0) {
                            i7 = eVar.f2556a + 1;
                        }
                    }
                }
                i7 = eVar.f2556a;
            } else if (eVar.f2558c != 0) {
                i7 = eVar.f2556a + 1;
            } else {
                i7 = eVar.f2556a;
            }
            this.f2566i = i7;
            if (this.f2565h != i7 && (cVar = this.f2559a) != null) {
                cVar.onPageSelected(i7);
            }
        } else if (this.f2563e == 0) {
            int i8 = eVar.f2556a;
            if (i8 == -1) {
                i8 = 0;
            }
            androidx.viewpager2.adapter.c cVar2 = this.f2559a;
            if (cVar2 != null) {
                cVar2.onPageSelected(i8);
            }
        }
        int i9 = eVar.f2556a;
        if (i9 == -1) {
            i9 = 0;
        }
        float f = eVar.f2557b;
        int i10 = eVar.f2558c;
        androidx.viewpager2.adapter.c cVar3 = this.f2559a;
        if (cVar3 != null) {
            cVar3.onPageScrolled(i9, f, i10);
        }
        int i11 = eVar.f2556a;
        int i12 = this.f2566i;
        if ((i11 == i12 || i12 == -1) && eVar.f2558c == 0 && this.f != 1) {
            c(0);
            d();
        }
    }

    public final void c(int i3) {
        if ((this.f2563e == 3 && this.f == 0) || this.f == i3) {
            return;
        }
        this.f = i3;
        androidx.viewpager2.adapter.c cVar = this.f2559a;
        if (cVar != null) {
            cVar.onPageScrollStateChanged(i3);
        }
    }

    public final void d() {
        this.f2563e = 0;
        this.f = 0;
        e eVar = this.f2564g;
        eVar.f2556a = -1;
        eVar.f2557b = 0.0f;
        eVar.f2558c = 0;
        this.f2565h = -1;
        this.f2566i = -1;
        this.f2567j = false;
        this.f2568k = false;
        this.f2569l = false;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:65:0x013e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0148 A[LOOP:2: B:64:0x013c->B:67:0x0148, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x014b A[SYNTHETIC] */
    public final void e() {
        int top;
        int iV;
        int top2;
        int i3;
        int bottom;
        int i6;
        LinearLayoutManager linearLayoutManager = this.f2562d;
        int iI0 = linearLayoutManager.I0();
        e eVar = this.f2564g;
        eVar.f2556a = iI0;
        if (iI0 == -1) {
            eVar.f2556a = -1;
            eVar.f2557b = 0.0f;
            eVar.f2558c = 0;
            return;
        }
        View viewQ = linearLayoutManager.q(iI0);
        if (viewQ == null) {
            eVar.f2556a = -1;
            eVar.f2557b = 0.0f;
            eVar.f2558c = 0;
            return;
        }
        int i7 = ((e1) viewQ.getLayoutParams()).f2139b.left;
        int i8 = ((e1) viewQ.getLayoutParams()).f2139b.right;
        int i9 = ((e1) viewQ.getLayoutParams()).f2139b.top;
        int i10 = ((e1) viewQ.getLayoutParams()).f2139b.bottom;
        ViewGroup.LayoutParams layoutParams = viewQ.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i7 += marginLayoutParams.leftMargin;
            i8 += marginLayoutParams.rightMargin;
            i9 += marginLayoutParams.topMargin;
            i10 += marginLayoutParams.bottomMargin;
        }
        int height = viewQ.getHeight() + i9 + i10;
        int width = viewQ.getWidth() + i7 + i8;
        int i11 = linearLayoutManager.f1983p;
        n nVar = this.f2561c;
        if (i11 == 0) {
            top = (viewQ.getLeft() - i7) - nVar.getPaddingLeft();
            if (this.f2560b.f2535g.z() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewQ.getTop() - i9) - nVar.getPaddingTop();
        }
        int i12 = -top;
        eVar.f2558c = i12;
        if (i12 >= 0) {
            eVar.f2557b = height != 0 ? i12 / height : 0.0f;
            return;
        }
        int iV2 = linearLayoutManager.v();
        if (iV2 != 0) {
            boolean z4 = linearLayoutManager.f1983p == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iV2, 2);
            for (int i13 = 0; i13 < iV2; i13++) {
                View viewU = linearLayoutManager.u(i13);
                if (viewU == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = viewU.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : b.f2552a;
                int[] iArr2 = iArr[i13];
                if (z4) {
                    top2 = viewU.getLeft();
                    i3 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewU.getTop();
                    i3 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i3;
                int[] iArr3 = iArr[i13];
                if (z4) {
                    bottom = viewU.getRight();
                    i6 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = viewU.getBottom();
                    i6 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i6;
            }
            Arrays.sort(iArr, new a(0));
            int i14 = 1;
            while (true) {
                if (i14 >= iV2) {
                    int[] iArr4 = iArr[0];
                    int i15 = iArr4[1];
                    int i16 = iArr4[0];
                    int i17 = i15 - i16;
                    if (i16 <= 0 && iArr[iV2 - 1][1] >= i17) {
                        if (linearLayoutManager.v() <= 1) {
                        }
                    }
                } else if (iArr[i14 - 1][1] == iArr[i14][0]) {
                    i14++;
                }
                iV = linearLayoutManager.v();
                for (int i18 = 0; i18 < iV; i18++) {
                    if (!b.a(linearLayoutManager.u(i18))) {
                        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    }
                }
            }
        } else if (linearLayoutManager.v() <= 1) {
            iV = linearLayoutManager.v();
            while (i18 < iV) {
                if (!b.a(linearLayoutManager.u(i18))) {
                    throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                }
            }
        }
        Locale locale = Locale.US;
        throw new IllegalStateException(a3.n.e(eVar.f2558c, "Page can only be offset by a positive amount, not by "));
    }
}
