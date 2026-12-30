package com.google.android.material.internal;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t0;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class l extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4517a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j.m f4518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f4520d;

    public l(t tVar) {
        this.f4520d = tVar;
        a();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a() {
        boolean z4;
        if (this.f4519c) {
            return;
        }
        this.f4519c = true;
        ArrayList arrayList = this.f4517a;
        arrayList.clear();
        arrayList.add(new m());
        t tVar = this.f4520d;
        int size = tVar.f4527c.l().size();
        boolean z6 = false;
        int i3 = -1;
        int i6 = 0;
        boolean z7 = false;
        int size2 = 0;
        while (i6 < size) {
            j.m mVar = (j.m) tVar.f4527c.l().get(i6);
            if (mVar.isChecked()) {
                b(mVar);
            }
            if (mVar.isCheckable()) {
                mVar.f(z6);
            }
            if (mVar.hasSubMenu()) {
                j.d0 d0Var = mVar.f8798o;
                if (d0Var.hasVisibleItems()) {
                    if (i6 != 0) {
                        arrayList.add(new o(tVar.f4548z, z6 ? 1 : 0));
                    }
                    arrayList.add(new p(mVar));
                    int size3 = d0Var.f.size();
                    int i7 = z6 ? 1 : 0;
                    int i8 = i7;
                    while (i7 < size3) {
                        j.m mVar2 = (j.m) d0Var.getItem(i7);
                        if (mVar2.isVisible()) {
                            if (i8 == 0 && mVar2.getIcon() != null) {
                                i8 = 1;
                            }
                            if (mVar2.isCheckable()) {
                                mVar2.f(z6);
                            }
                            if (mVar.isChecked()) {
                                b(mVar);
                            }
                            arrayList.add(new p(mVar2));
                        }
                        i7++;
                        z6 = false;
                    }
                    if (i8 != 0) {
                        int size4 = arrayList.size();
                        for (int size5 = arrayList.size(); size5 < size4; size5++) {
                            ((p) arrayList.get(size5)).f4524b = true;
                        }
                    }
                }
                z4 = true;
            } else {
                int i9 = mVar.f8787b;
                if (i9 != i3) {
                    size2 = arrayList.size();
                    z7 = mVar.getIcon() != null;
                    if (i6 != 0) {
                        size2++;
                        int i10 = tVar.f4548z;
                        arrayList.add(new o(i10, i10));
                    }
                } else {
                    if (!z7 && mVar.getIcon() != null) {
                        int size6 = arrayList.size();
                        for (int i11 = size2; i11 < size6; i11++) {
                            ((p) arrayList.get(i11)).f4524b = true;
                        }
                        z4 = true;
                        z7 = true;
                    }
                    p pVar = new p(mVar);
                    pVar.f4524b = z7;
                    arrayList.add(pVar);
                    i3 = i9;
                }
                z4 = true;
                p pVar2 = new p(mVar);
                pVar2.f4524b = z7;
                arrayList.add(pVar2);
                i3 = i9;
            }
            i6++;
            z6 = false;
        }
        this.f4519c = z6 ? 1 : 0;
    }

    public final void b(j.m mVar) {
        if (this.f4518b == mVar || !mVar.isCheckable()) {
            return;
        }
        j.m mVar2 = this.f4518b;
        if (mVar2 != null) {
            mVar2.setChecked(false);
        }
        this.f4518b = mVar;
        mVar.setChecked(true);
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemCount() {
        return this.f4517a.size();
    }

    @Override // androidx.recyclerview.widget.t0
    public final long getItemId(int i3) {
        return i3;
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemViewType(int i3) {
        n nVar = (n) this.f4517a.get(i3);
        if (nVar instanceof o) {
            return 2;
        }
        if (nVar instanceof m) {
            return 3;
        }
        if (nVar instanceof p) {
            return ((p) nVar).f4523a.hasSubMenu() ? 1 : 0;
        }
        throw new RuntimeException("Unknown item type.");
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onBindViewHolder(s1 s1Var, int i3) {
        s sVar = (s) s1Var;
        int itemViewType = getItemViewType(i3);
        ArrayList arrayList = this.f4517a;
        t tVar = this.f4520d;
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                if (itemViewType == 2) {
                    o oVar = (o) arrayList.get(i3);
                    sVar.itemView.setPadding(tVar.f4540r, oVar.f4521a, tVar.f4541s, oVar.f4522b);
                    return;
                } else {
                    if (itemViewType != 3) {
                        return;
                    }
                    a1.p(sVar.itemView, new k(this, i3, true));
                    return;
                }
            }
            TextView textView = (TextView) sVar.itemView;
            textView.setText(((p) arrayList.get(i3)).f4523a.f8790e);
            int i6 = tVar.f4530g;
            if (i6 != 0) {
                textView.setTextAppearance(i6);
            }
            textView.setPadding(tVar.f4542t, textView.getPaddingTop(), tVar.f4543u, textView.getPaddingBottom());
            ColorStateList colorStateList = tVar.f4531h;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
            a1.p(textView, new k(this, i3, true));
            return;
        }
        NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) sVar.itemView;
        navigationMenuItemView.setIconTintList(tVar.f4534k);
        int i7 = tVar.f4532i;
        if (i7 != 0) {
            navigationMenuItemView.setTextAppearance(i7);
        }
        ColorStateList colorStateList2 = tVar.f4533j;
        if (colorStateList2 != null) {
            navigationMenuItemView.setTextColor(colorStateList2);
        }
        Drawable drawable = tVar.f4535l;
        Drawable drawableNewDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
        WeakHashMap weakHashMap = a1.f9068a;
        i0.q(navigationMenuItemView, drawableNewDrawable);
        RippleDrawable rippleDrawable = tVar.m;
        if (rippleDrawable != null) {
            navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
        }
        p pVar = (p) arrayList.get(i3);
        navigationMenuItemView.setNeedsEmptyIcon(pVar.f4524b);
        int i8 = tVar.f4536n;
        int i9 = tVar.f4537o;
        navigationMenuItemView.setPadding(i8, i9, i8, i9);
        navigationMenuItemView.setIconPadding(tVar.f4538p);
        if (tVar.f4544v) {
            navigationMenuItemView.setIconSize(tVar.f4539q);
        }
        navigationMenuItemView.setMaxLines(tVar.f4546x);
        navigationMenuItemView.b(pVar.f4523a);
        a1.p(navigationMenuItemView, new k(this, i3, false));
    }

    @Override // androidx.recyclerview.widget.t0
    public final s1 onCreateViewHolder(ViewGroup viewGroup, int i3) {
        t tVar = this.f4520d;
        if (i3 == 0) {
            LayoutInflater layoutInflater = tVar.f;
            androidx.appcompat.app.c cVar = tVar.B;
            r rVar = new r(layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false));
            rVar.itemView.setOnClickListener(cVar);
            return rVar;
        }
        if (i3 == 1) {
            return new j(tVar.f.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        }
        if (i3 == 2) {
            return new j(tVar.f.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
        }
        if (i3 != 3) {
            return null;
        }
        return new j(tVar.f4526b);
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onViewRecycled(s1 s1Var) {
        s sVar = (s) s1Var;
        if (sVar instanceof r) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) sVar.itemView;
            FrameLayout frameLayout = navigationMenuItemView.f4436z;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            navigationMenuItemView.f4435y.setCompoundDrawables(null, null, null, null);
        }
    }
}
