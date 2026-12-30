package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.yscoco.kanha.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m implements j.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j.k f857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LayoutInflater f858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j.w f859e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j.z f861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f862i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k f863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f865l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f866n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f867o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f868p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f869q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f870r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public g f872t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public g f873u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i f874v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public h f875w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f877y;
    public final int f = R.layout.abc_action_menu_layout;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f860g = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SparseBooleanArray f871s = new SparseBooleanArray();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a2.c f876x = new a2.c(3, this);

    public m(Context context) {
        this.f855a = context;
        this.f858d = LayoutInflater.from(context);
    }

    @Override // j.x
    public final void a(j.k kVar, boolean z4) {
        d();
        g gVar = this.f873u;
        if (gVar != null && gVar.b()) {
            gVar.f8828i.dismiss();
        }
        j.w wVar = this.f859e;
        if (wVar != null) {
            wVar.a(kVar, z4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b(j.m mVar, View view, ViewGroup viewGroup) {
        View actionView = mVar.getActionView();
        if (actionView == null || mVar.e()) {
            j.y yVar = view instanceof j.y ? (j.y) view : (j.y) this.f858d.inflate(this.f860g, viewGroup, false);
            yVar.b(mVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) yVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f861h);
            if (this.f875w == null) {
                this.f875w = new h(this);
            }
            actionMenuItemView.setPopupCallback(this.f875w);
            actionView = (View) yVar;
        }
        actionView.setVisibility(mVar.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof p)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    @Override // j.x
    public final boolean c(j.m mVar) {
        return false;
    }

    public final boolean d() {
        Object obj;
        i iVar = this.f874v;
        if (iVar != null && (obj = this.f861h) != null) {
            ((View) obj).removeCallbacks(iVar);
            this.f874v = null;
            return true;
        }
        g gVar = this.f872t;
        if (gVar == null) {
            return false;
        }
        if (gVar.b()) {
            gVar.f8828i.dismiss();
        }
        return true;
    }

    @Override // j.x
    public final void e(Parcelable parcelable) {
        int i3;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof ActionMenuPresenter$SavedState) && (i3 = ((ActionMenuPresenter$SavedState) parcelable).f539a) > 0 && (menuItemFindItem = this.f857c.findItem(i3)) != null) {
            m((j.d0) menuItemFindItem.getSubMenu());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j.x
    public final void f(boolean z4) {
        int i3;
        ViewGroup viewGroup = (ViewGroup) this.f861h;
        ArrayList arrayList = null;
        boolean z6 = false;
        if (viewGroup != null) {
            j.k kVar = this.f857c;
            if (kVar != null) {
                kVar.i();
                ArrayList arrayListL = this.f857c.l();
                int size = arrayListL.size();
                i3 = 0;
                for (int i6 = 0; i6 < size; i6++) {
                    j.m mVar = (j.m) arrayListL.get(i6);
                    if ((mVar.f8807x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i3);
                        j.m itemData = childAt instanceof j.y ? ((j.y) childAt).getItemData() : null;
                        View viewB = b(mVar, childAt, viewGroup);
                        if (mVar != itemData) {
                            viewB.setPressed(false);
                            viewB.jumpDrawablesToCurrentState();
                        }
                        if (viewB != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewB.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewB);
                            }
                            ((ViewGroup) this.f861h).addView(viewB, i3);
                        }
                        i3++;
                    }
                }
            } else {
                i3 = 0;
            }
            while (i3 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i3) == this.f863j) {
                    i3++;
                } else {
                    viewGroup.removeViewAt(i3);
                }
            }
        }
        ((View) this.f861h).requestLayout();
        j.k kVar2 = this.f857c;
        if (kVar2 != null) {
            kVar2.i();
            ArrayList arrayList2 = kVar2.f8768i;
            int size2 = arrayList2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                n0.d dVar = ((j.m) arrayList2.get(i7)).A;
                if (dVar != null) {
                    dVar.f9082a = this;
                }
            }
        }
        j.k kVar3 = this.f857c;
        if (kVar3 != null) {
            kVar3.i();
            arrayList = kVar3.f8769j;
        }
        if (this.m && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z6 = !((j.m) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z6 = true;
            }
        }
        if (z6) {
            if (this.f863j == null) {
                this.f863j = new k(this, this.f855a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f863j.getParent();
            if (viewGroup3 != this.f861h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f863j);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f861h;
                k kVar4 = this.f863j;
                actionMenuView.getClass();
                p pVarJ = ActionMenuView.j();
                pVarJ.f910a = true;
                actionMenuView.addView(kVar4, pVarJ);
            }
        } else {
            k kVar5 = this.f863j;
            if (kVar5 != null) {
                Object parent = kVar5.getParent();
                Object obj = this.f861h;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f863j);
                }
            }
        }
        ((ActionMenuView) this.f861h).setOverflowReserved(this.m);
    }

    public final boolean g() {
        g gVar = this.f872t;
        return gVar != null && gVar.b();
    }

    @Override // j.x
    public final int getId() {
        return this.f862i;
    }

    @Override // j.x
    public final void h(Context context, j.k kVar) {
        this.f856b = context;
        LayoutInflater.from(context);
        this.f857c = kVar;
        Resources resources = context.getResources();
        com.airbnb.lottie.c cVarA = com.airbnb.lottie.c.a(context);
        if (!this.f866n) {
            this.m = true;
        }
        this.f867o = cVarA.f2969a.getResources().getDisplayMetrics().widthPixels / 2;
        this.f869q = cVarA.b();
        int measuredWidth = this.f867o;
        if (this.m) {
            if (this.f863j == null) {
                k kVar2 = new k(this, this.f855a);
                this.f863j = kVar2;
                if (this.f865l) {
                    kVar2.setImageDrawable(this.f864k);
                    this.f864k = null;
                    this.f865l = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f863j.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f863j.getMeasuredWidth();
        } else {
            this.f863j = null;
        }
        this.f868p = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    @Override // j.x
    public final boolean i() {
        int size;
        ArrayList arrayListL;
        int i3;
        boolean z4;
        m mVar = this;
        j.k kVar = mVar.f857c;
        if (kVar != null) {
            arrayListL = kVar.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i6 = mVar.f869q;
        int i7 = mVar.f868p;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) mVar.f861h;
        int i8 = 0;
        boolean z6 = false;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i3 = 2;
            z4 = true;
            if (i8 >= size) {
                break;
            }
            j.m mVar2 = (j.m) arrayListL.get(i8);
            int i11 = mVar2.f8808y;
            if ((i11 & 2) == 2) {
                i9++;
            } else if ((i11 & 1) == 1) {
                i10++;
            } else {
                z6 = true;
            }
            if (mVar.f870r && mVar2.C) {
                i6 = 0;
            }
            i8++;
        }
        if (mVar.m && (z6 || i10 + i9 > i6)) {
            i6--;
        }
        int i12 = i6 - i9;
        SparseBooleanArray sparseBooleanArray = mVar.f871s;
        sparseBooleanArray.clear();
        int i13 = 0;
        int i14 = 0;
        while (i13 < size) {
            j.m mVar3 = (j.m) arrayListL.get(i13);
            int i15 = mVar3.f8808y;
            boolean z7 = (i15 & 2) == i3 ? z4 : false;
            int i16 = mVar3.f8787b;
            if (z7) {
                View viewB = mVar.b(mVar3, null, viewGroup);
                viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewB.getMeasuredWidth();
                i7 -= measuredWidth;
                if (i14 == 0) {
                    i14 = measuredWidth;
                }
                if (i16 != 0) {
                    sparseBooleanArray.put(i16, z4);
                }
                mVar3.g(z4);
            } else {
                if ((i15 & 1) == z4) {
                    boolean z8 = sparseBooleanArray.get(i16);
                    boolean z9 = ((i12 > 0 || z8) && i7 > 0) ? z4 : false;
                    if (z9) {
                        View viewB2 = mVar.b(mVar3, null, viewGroup);
                        viewB2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewB2.getMeasuredWidth();
                        i7 -= measuredWidth2;
                        if (i14 == 0) {
                            i14 = measuredWidth2;
                        }
                        z9 &= i7 + i14 > 0;
                    }
                    if (z9 && i16 != 0) {
                        sparseBooleanArray.put(i16, true);
                    } else if (z8) {
                        sparseBooleanArray.put(i16, false);
                        for (int i17 = 0; i17 < i13; i17++) {
                            j.m mVar4 = (j.m) arrayListL.get(i17);
                            if (mVar4.f8787b == i16) {
                                if ((mVar4.f8807x & 32) == 32) {
                                    i12++;
                                }
                                mVar4.g(false);
                            }
                        }
                    }
                    if (z9) {
                        i12--;
                    }
                    mVar3.g(z9);
                } else {
                    mVar3.g(false);
                }
                i13++;
                i3 = 2;
                mVar = this;
                z4 = true;
            }
            i13++;
            i3 = 2;
            mVar = this;
            z4 = true;
        }
        return z4;
    }

    @Override // j.x
    public final Parcelable j() {
        ActionMenuPresenter$SavedState actionMenuPresenter$SavedState = new ActionMenuPresenter$SavedState();
        actionMenuPresenter$SavedState.f539a = this.f877y;
        return actionMenuPresenter$SavedState;
    }

    @Override // j.x
    public final boolean k(j.m mVar) {
        return false;
    }

    @Override // j.x
    public final void l(j.w wVar) {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j.x
    public final boolean m(j.d0 d0Var) {
        boolean z4;
        if (d0Var.hasVisibleItems()) {
            j.d0 d0Var2 = d0Var;
            while (true) {
                j.k kVar = d0Var2.f8724z;
                if (kVar == this.f857c) {
                    break;
                }
                d0Var2 = (j.d0) kVar;
            }
            j.m mVar = d0Var2.A;
            ViewGroup viewGroup = (ViewGroup) this.f861h;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    if ((childAt instanceof j.y) && ((j.y) childAt).getItemData() == mVar) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                this.f877y = d0Var.A.f8786a;
                int size = d0Var.f.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        z4 = false;
                        break;
                    }
                    MenuItem item = d0Var.getItem(i6);
                    if (item.isVisible() && item.getIcon() != null) {
                        z4 = true;
                        break;
                    }
                    i6++;
                }
                g gVar = new g(this, this.f856b, d0Var, view);
                this.f873u = gVar;
                gVar.f8826g = z4;
                j.s sVar = gVar.f8828i;
                if (sVar != null) {
                    sVar.q(z4);
                }
                g gVar2 = this.f873u;
                if (!gVar2.b()) {
                    if (gVar2.f8825e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    gVar2.d(0, 0, false, false);
                }
                j.w wVar = this.f859e;
                if (wVar != null) {
                    wVar.e(d0Var);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean n() {
        j.k kVar;
        if (!this.m || g() || (kVar = this.f857c) == null || this.f861h == null || this.f874v != null) {
            return false;
        }
        kVar.i();
        if (kVar.f8769j.isEmpty()) {
            return false;
        }
        i iVar = new i(0, this, new g(this, this.f856b, this.f857c, this.f863j));
        this.f874v = iVar;
        ((View) this.f861h).post(iVar);
        return true;
    }
}
