package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.u0;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.d0;
import com.google.android.material.internal.l;
import com.google.android.material.internal.t;
import j.m;
import java.util.WeakHashMap;
import n0.a1;
import n0.g2;
import n0.i0;
import n0.j0;
import y4.n;
import y4.p;
import y4.q;
import y4.r;

/* JADX INFO: loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f4630t = {R.attr.state_checked};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f4631u = {-16842910};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.material.internal.i f4632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t f4633i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4634j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f4635k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i.j f4636l;
    public final androidx.appcompat.widget.t m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4637n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4638o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4639p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4640q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Path f4641r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RectF f4642s;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new k();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bundle f4643c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4643c = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeBundle(this.f4643c);
        }
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        if (this.f4636l == null) {
            this.f4636l = new i.j(getContext());
        }
        return this.f4636l;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    public final void a(g2 g2Var) {
        t tVar = this.f4633i;
        tVar.getClass();
        int iD = g2Var.d();
        if (tVar.f4547y != iD) {
            tVar.f4547y = iD;
            int i3 = (tVar.f4526b.getChildCount() == 0 && tVar.f4545w) ? tVar.f4547y : 0;
            NavigationMenuView navigationMenuView = tVar.f4525a;
            navigationMenuView.setPadding(0, i3, 0, navigationMenuView.getPaddingBottom());
        }
        NavigationMenuView navigationMenuView2 = tVar.f4525a;
        navigationMenuView2.setPadding(0, navigationMenuView2.getPaddingTop(), 0, g2Var.a());
        a1.b(tVar.f4526b, g2Var);
    }

    public final ColorStateList b(int i3) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i3, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListC = c0.e.c(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.yscoco.kanha.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i6 = typedValue.data;
        int defaultColor = colorStateListC.getDefaultColor();
        int[] iArr = f4630t;
        int[] iArr2 = FrameLayout.EMPTY_STATE_SET;
        int[] iArr3 = f4631u;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateListC.getColorForState(iArr3, defaultColor), i6, defaultColor});
    }

    public final InsetDrawable c(u0 u0Var, ColorStateList colorStateList) {
        TypedArray typedArray = (TypedArray) u0Var.f423c;
        y4.j jVar = new y4.j(p.a(getContext(), typedArray.getResourceId(17, 0), typedArray.getResourceId(18, 0)).a());
        jVar.m(colorStateList);
        return new InsetDrawable((Drawable) jVar, typedArray.getDimensionPixelSize(22, 0), typedArray.getDimensionPixelSize(23, 0), typedArray.getDimensionPixelSize(21, 0), typedArray.getDimensionPixelSize(20, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f4641r == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.f4641r);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public MenuItem getCheckedItem() {
        return this.f4633i.f4529e.f4518b;
    }

    public int getDividerInsetEnd() {
        return this.f4633i.f4541s;
    }

    public int getDividerInsetStart() {
        return this.f4633i.f4540r;
    }

    public int getHeaderCount() {
        return this.f4633i.f4526b.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.f4633i.f4535l;
    }

    public int getItemHorizontalPadding() {
        return this.f4633i.f4536n;
    }

    public int getItemIconPadding() {
        return this.f4633i.f4538p;
    }

    public ColorStateList getItemIconTintList() {
        return this.f4633i.f4534k;
    }

    public int getItemMaxLines() {
        return this.f4633i.f4546x;
    }

    public ColorStateList getItemTextColor() {
        return this.f4633i.f4533j;
    }

    public int getItemVerticalPadding() {
        return this.f4633i.f4537o;
    }

    public Menu getMenu() {
        return this.f4632h;
    }

    public int getSubheaderInsetEnd() {
        return this.f4633i.f4543u;
    }

    public int getSubheaderInsetStart() {
        return this.f4633i.f4542t;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        no.nordicsemi.android.support.v18.scanner.b.l0(this);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.m);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        int mode = View.MeasureSpec.getMode(i3);
        int i7 = this.f4634j;
        if (mode == Integer.MIN_VALUE) {
            i3 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i3), i7), 1073741824);
        } else if (mode == 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        }
        super.onMeasure(i3, i6);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f1527a);
        this.f4632h.t(savedState.f4643c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f4643c = bundle;
        this.f4632h.v(bundle);
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i6, int i7, int i8) {
        int i9;
        super.onSizeChanged(i3, i6, i7, i8);
        boolean z4 = getParent() instanceof DrawerLayout;
        RectF rectF = this.f4642s;
        if (!z4 || (i9 = this.f4640q) <= 0 || !(getBackground() instanceof y4.j)) {
            this.f4641r = null;
            rectF.setEmpty();
            return;
        }
        y4.j jVar = (y4.j) getBackground();
        n nVarG = jVar.f10934a.f10917a.g();
        WeakHashMap weakHashMap = a1.f9068a;
        if (Gravity.getAbsoluteGravity(this.f4639p, j0.d(this)) == 3) {
            float f = i9;
            nVarG.f = new y4.a(f);
            nVarG.f10962g = new y4.a(f);
        } else {
            float f3 = i9;
            nVarG.f10961e = new y4.a(f3);
            nVarG.f10963h = new y4.a(f3);
        }
        jVar.setShapeAppearanceModel(nVarG.a());
        if (this.f4641r == null) {
            this.f4641r = new Path();
        }
        this.f4641r.reset();
        rectF.set(0.0f, 0.0f, i3, i6);
        r rVar = q.f10979a;
        y4.i iVar = jVar.f10934a;
        rVar.a(iVar.f10917a, iVar.f10924i, rectF, null, this.f4641r);
        invalidate();
    }

    public void setBottomInsetScrimEnabled(boolean z4) {
        this.f4638o = z4;
    }

    public void setCheckedItem(int i3) {
        MenuItem menuItemFindItem = this.f4632h.findItem(i3);
        if (menuItemFindItem != null) {
            this.f4633i.f4529e.b((m) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(int i3) {
        t tVar = this.f4633i;
        tVar.f4541s = i3;
        tVar.f(false);
    }

    public void setDividerInsetStart(int i3) {
        t tVar = this.f4633i;
        tVar.f4540r = i3;
        tVar.f(false);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        no.nordicsemi.android.support.v18.scanner.b.j0(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        t tVar = this.f4633i;
        tVar.f4535l = drawable;
        tVar.f(false);
    }

    public void setItemBackgroundResource(int i3) {
        setItemBackground(c0.c.b(getContext(), i3));
    }

    public void setItemHorizontalPadding(int i3) {
        t tVar = this.f4633i;
        tVar.f4536n = i3;
        tVar.f(false);
    }

    public void setItemHorizontalPaddingResource(int i3) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i3);
        t tVar = this.f4633i;
        tVar.f4536n = dimensionPixelSize;
        tVar.f(false);
    }

    public void setItemIconPadding(int i3) {
        t tVar = this.f4633i;
        tVar.f4538p = i3;
        tVar.f(false);
    }

    public void setItemIconPaddingResource(int i3) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i3);
        t tVar = this.f4633i;
        tVar.f4538p = dimensionPixelSize;
        tVar.f(false);
    }

    public void setItemIconSize(int i3) {
        t tVar = this.f4633i;
        if (tVar.f4539q != i3) {
            tVar.f4539q = i3;
            tVar.f4544v = true;
            tVar.f(false);
        }
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        t tVar = this.f4633i;
        tVar.f4534k = colorStateList;
        tVar.f(false);
    }

    public void setItemMaxLines(int i3) {
        t tVar = this.f4633i;
        tVar.f4546x = i3;
        tVar.f(false);
    }

    public void setItemTextAppearance(int i3) {
        t tVar = this.f4633i;
        tVar.f4532i = i3;
        tVar.f(false);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        t tVar = this.f4633i;
        tVar.f4533j = colorStateList;
        tVar.f(false);
    }

    public void setItemVerticalPadding(int i3) {
        t tVar = this.f4633i;
        tVar.f4537o = i3;
        tVar.f(false);
    }

    public void setItemVerticalPaddingResource(int i3) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i3);
        t tVar = this.f4633i;
        tVar.f4537o = dimensionPixelSize;
        tVar.f(false);
    }

    public void setNavigationItemSelectedListener(j jVar) {
    }

    @Override // android.view.View
    public void setOverScrollMode(int i3) {
        super.setOverScrollMode(i3);
        t tVar = this.f4633i;
        if (tVar != null) {
            tVar.A = i3;
            NavigationMenuView navigationMenuView = tVar.f4525a;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i3);
            }
        }
    }

    public void setSubheaderInsetEnd(int i3) {
        t tVar = this.f4633i;
        tVar.f4543u = i3;
        tVar.f(false);
    }

    public void setSubheaderInsetStart(int i3) {
        t tVar = this.f4633i;
        tVar.f4542t = i3;
        tVar.f(false);
    }

    public void setTopInsetScrimEnabled(boolean z4) {
        this.f4637n = z4;
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.yscoco.kanha.R.attr.navigationViewStyle);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x016c A[PHI: r15
  0x016c: PHI (r15v4 android.graphics.drawable.Drawable) = 
  (r15v3 android.graphics.drawable.Drawable)
  (r15v7 android.graphics.drawable.Drawable)
  (r15v3 android.graphics.drawable.Drawable)
 binds: [B:47:0x0132, B:53:0x0156, B:51:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v21 */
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
    public NavigationView(Context context, AttributeSet attributeSet, int i3) {
        ColorStateList colorStateListB;
        int i6;
        boolean z4;
        ?? r3;
        super(d5.a.a(context, attributeSet, i3, com.yscoco.kanha.R.style.Widget_Design_NavigationView), attributeSet, i3);
        t tVar = new t();
        this.f4633i = tVar;
        this.f4635k = new int[2];
        this.f4637n = true;
        this.f4638o = true;
        this.f4639p = 0;
        this.f4640q = 0;
        this.f4642s = new RectF();
        Context context2 = getContext();
        com.google.android.material.internal.i iVar = new com.google.android.material.internal.i(context2);
        this.f4632h = iVar;
        u0 u0VarN = d0.n(context2, attributeSet, z3.a.O, i3, com.yscoco.kanha.R.style.Widget_Design_NavigationView, new int[0]);
        TypedArray typedArray = (TypedArray) u0VarN.f423c;
        if (typedArray.hasValue(1)) {
            Drawable drawableY = u0VarN.y(1);
            WeakHashMap weakHashMap = a1.f9068a;
            i0.q(this, drawableY);
        }
        this.f4640q = typedArray.getDimensionPixelSize(7, 0);
        this.f4639p = typedArray.getInt(0, 0);
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            p pVarA = p.d(context2, attributeSet, i3, com.yscoco.kanha.R.style.Widget_Design_NavigationView).a();
            Drawable background = getBackground();
            y4.j jVar = new y4.j(pVarA);
            if (background instanceof ColorDrawable) {
                jVar.m(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            jVar.k(context2);
            WeakHashMap weakHashMap2 = a1.f9068a;
            i0.q(this, jVar);
        }
        if (typedArray.hasValue(8)) {
            setElevation(typedArray.getDimensionPixelSize(8, 0));
        }
        setFitsSystemWindows(typedArray.getBoolean(2, false));
        this.f4634j = typedArray.getDimensionPixelSize(3, 0);
        ColorStateList colorStateListX = typedArray.hasValue(30) ? u0VarN.x(30) : null;
        int resourceId = typedArray.hasValue(33) ? typedArray.getResourceId(33, 0) : 0;
        if (resourceId == 0 && colorStateListX == null) {
            colorStateListX = b(R.attr.textColorSecondary);
        }
        if (typedArray.hasValue(14)) {
            colorStateListB = u0VarN.x(14);
        } else {
            colorStateListB = b(R.attr.textColorSecondary);
        }
        int resourceId2 = typedArray.hasValue(24) ? typedArray.getResourceId(24, 0) : 0;
        if (typedArray.hasValue(13)) {
            setItemIconSize(typedArray.getDimensionPixelSize(13, 0));
        }
        ColorStateList colorStateListX2 = typedArray.hasValue(25) ? u0VarN.x(25) : null;
        if (resourceId2 == 0 && colorStateListX2 == null) {
            colorStateListX2 = b(R.attr.textColorPrimary);
        }
        Drawable drawableY2 = u0VarN.y(10);
        if (drawableY2 == null && (typedArray.hasValue(17) || typedArray.hasValue(18))) {
            drawableY2 = c(u0VarN, u3.f.r(getContext(), u0VarN, 19));
            ColorStateList colorStateListR = u3.f.r(context2, u0VarN, 16);
            if (colorStateListR != null) {
                tVar.m = new RippleDrawable(w4.a.c(colorStateListR), null, c(u0VarN, null));
                i6 = 0;
                tVar.f(false);
            } else {
                i6 = 0;
            }
        } else {
            i6 = 0;
        }
        if (typedArray.hasValue(11)) {
            setItemHorizontalPadding(typedArray.getDimensionPixelSize(11, i6));
        }
        if (typedArray.hasValue(26)) {
            setItemVerticalPadding(typedArray.getDimensionPixelSize(26, i6));
        }
        setDividerInsetStart(typedArray.getDimensionPixelSize(6, i6));
        setDividerInsetEnd(typedArray.getDimensionPixelSize(5, i6));
        setSubheaderInsetStart(typedArray.getDimensionPixelSize(32, i6));
        setSubheaderInsetEnd(typedArray.getDimensionPixelSize(31, i6));
        setTopInsetScrimEnabled(typedArray.getBoolean(34, this.f4637n));
        setBottomInsetScrimEnabled(typedArray.getBoolean(4, this.f4638o));
        int dimensionPixelSize = typedArray.getDimensionPixelSize(12, i6);
        setItemMaxLines(typedArray.getInt(15, 1));
        iVar.f8765e = new a2.b(16, this);
        tVar.f4528d = 1;
        tVar.h(context2, iVar);
        if (resourceId != 0) {
            tVar.f4530g = resourceId;
            z4 = false;
            tVar.f(false);
        } else {
            z4 = false;
        }
        tVar.f4531h = colorStateListX;
        tVar.f(z4);
        tVar.f4534k = colorStateListB;
        tVar.f(z4);
        int overScrollMode = getOverScrollMode();
        tVar.A = overScrollMode;
        NavigationMenuView navigationMenuView = tVar.f4525a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (resourceId2 != 0) {
            tVar.f4532i = resourceId2;
            tVar.f(z4);
        }
        tVar.f4533j = colorStateListX2;
        tVar.f(z4);
        tVar.f4535l = drawableY2;
        tVar.f(z4);
        tVar.f4538p = dimensionPixelSize;
        tVar.f(z4);
        iVar.b(tVar, iVar.f8761a);
        if (tVar.f4525a == null) {
            NavigationMenuView navigationMenuView2 = (NavigationMenuView) tVar.f.inflate(com.yscoco.kanha.R.layout.design_navigation_menu, this, z4);
            tVar.f4525a = navigationMenuView2;
            navigationMenuView2.setAccessibilityDelegateCompat(new com.google.android.material.internal.q(tVar, tVar.f4525a));
            if (tVar.f4529e == null) {
                tVar.f4529e = new l(tVar);
            }
            int i7 = tVar.A;
            if (i7 != -1) {
                tVar.f4525a.setOverScrollMode(i7);
            }
            tVar.f4526b = (LinearLayout) tVar.f.inflate(com.yscoco.kanha.R.layout.design_navigation_item_header, (ViewGroup) tVar.f4525a, false);
            tVar.f4525a.setAdapter(tVar.f4529e);
        }
        addView(tVar.f4525a);
        if (typedArray.hasValue(27)) {
            r3 = 0;
            int resourceId3 = typedArray.getResourceId(27, 0);
            l lVar = tVar.f4529e;
            if (lVar != null) {
                lVar.f4519c = true;
            }
            getMenuInflater().inflate(resourceId3, iVar);
            l lVar2 = tVar.f4529e;
            if (lVar2 != null) {
                lVar2.f4519c = false;
            }
            tVar.f(false);
        } else {
            r3 = 0;
        }
        if (typedArray.hasValue(9)) {
            tVar.f4526b.addView(tVar.f.inflate(typedArray.getResourceId(9, r3), tVar.f4526b, (boolean) r3));
            NavigationMenuView navigationMenuView3 = tVar.f4525a;
            navigationMenuView3.setPadding(r3, r3, r3, navigationMenuView3.getPaddingBottom());
        }
        u0VarN.L();
        this.m = new androidx.appcompat.widget.t(3, this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.m);
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f4632h.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f4633i.f4529e.b((m) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
