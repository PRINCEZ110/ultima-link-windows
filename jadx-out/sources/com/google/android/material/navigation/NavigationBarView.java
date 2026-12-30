package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.appcompat.app.u0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import j.z;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarView extends FrameLayout {
    public static final /* synthetic */ int f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f4624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NavigationBarMenuView f4625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f4626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i.j f4627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f4628e;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new i();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bundle f4629c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4629c = parcel.readBundle(classLoader == null ? getClass().getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeBundle(this.f4629c);
        }
    }

    public NavigationBarView(Context context, AttributeSet attributeSet, int i3, int i6) {
        super(d5.a.a(context, attributeSet, i3, i6), attributeSet, i3);
        f fVar = new f();
        fVar.f4648b = false;
        this.f4626c = fVar;
        Context context2 = getContext();
        u0 u0VarN = d0.n(context2, attributeSet, z3.a.M, i3, i6, 10, 9);
        d dVar = new d(context2, getClass(), getMaxItemCount());
        this.f4624a = dVar;
        NavigationBarMenuView navigationBarMenuViewA = a(context2);
        this.f4625b = navigationBarMenuViewA;
        fVar.f4647a = navigationBarMenuViewA;
        fVar.f4649c = 1;
        navigationBarMenuViewA.setPresenter(fVar);
        dVar.b(fVar, dVar.f8761a);
        getContext();
        fVar.f4647a.C = dVar;
        TypedArray typedArray = (TypedArray) u0VarN.f423c;
        if (typedArray.hasValue(5)) {
            navigationBarMenuViewA.setIconTintList(u0VarN.x(5));
        } else {
            navigationBarMenuViewA.setIconTintList(navigationBarMenuViewA.c());
        }
        setItemIconSize(typedArray.getDimensionPixelSize(4, getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (typedArray.hasValue(10)) {
            setItemTextAppearanceInactive(typedArray.getResourceId(10, 0));
        }
        if (typedArray.hasValue(9)) {
            setItemTextAppearanceActive(typedArray.getResourceId(9, 0));
        }
        if (typedArray.hasValue(11)) {
            setItemTextColor(u0VarN.x(11));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            y4.j jVar = new y4.j();
            Drawable background = getBackground();
            if (background instanceof ColorDrawable) {
                jVar.m(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            jVar.k(context2);
            WeakHashMap weakHashMap = a1.f9068a;
            i0.q(this, jVar);
        }
        if (typedArray.hasValue(7)) {
            setItemPaddingTop(typedArray.getDimensionPixelSize(7, 0));
        }
        if (typedArray.hasValue(6)) {
            setItemPaddingBottom(typedArray.getDimensionPixelSize(6, 0));
        }
        if (typedArray.hasValue(1)) {
            setElevation(typedArray.getDimensionPixelSize(1, 0));
        }
        f0.b.h(getBackground().mutate(), u3.f.r(context2, u0VarN, 0));
        setLabelVisibilityMode(typedArray.getInteger(12, -1));
        int resourceId = typedArray.getResourceId(3, 0);
        if (resourceId != 0) {
            navigationBarMenuViewA.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(u3.f.r(context2, u0VarN, 8));
        }
        int resourceId2 = typedArray.getResourceId(2, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId2, z3.a.L);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
            setItemActiveIndicatorColor(u3.f.q(context2, typedArrayObtainStyledAttributes, 2));
            setItemActiveIndicatorShapeAppearance(p.a(context2, typedArrayObtainStyledAttributes.getResourceId(4, 0), 0).a());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (typedArray.hasValue(13)) {
            int resourceId3 = typedArray.getResourceId(13, 0);
            fVar.f4648b = true;
            getMenuInflater().inflate(resourceId3, dVar);
            fVar.f4648b = false;
            fVar.f(true);
        }
        u0VarN.L();
        addView(navigationBarMenuViewA);
        dVar.f8765e = new a2.c(15, this);
    }

    private MenuInflater getMenuInflater() {
        if (this.f4627d == null) {
            this.f4627d = new i.j(getContext());
        }
        return this.f4627d;
    }

    public abstract NavigationBarMenuView a(Context context);

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f4625b.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f4625b.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f4625b.getItemActiveIndicatorMarginHorizontal();
    }

    public p getItemActiveIndicatorShapeAppearance() {
        return this.f4625b.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f4625b.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f4625b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f4625b.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f4625b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f4625b.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f4625b.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f4625b.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f4625b.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f4625b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f4625b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f4625b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f4625b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f4624a;
    }

    public z getMenuView() {
        return this.f4625b;
    }

    public f getPresenter() {
        return this.f4626c;
    }

    public int getSelectedItemId() {
        return this.f4625b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        no.nordicsemi.android.support.v18.scanner.b.l0(this);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f1527a);
        this.f4624a.t(savedState.f4629c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f4629c = bundle;
        this.f4624a.v(bundle);
        return savedState;
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        no.nordicsemi.android.support.v18.scanner.b.j0(this, f3);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f4625b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z4) {
        this.f4625b.setItemActiveIndicatorEnabled(z4);
    }

    public void setItemActiveIndicatorHeight(int i3) {
        this.f4625b.setItemActiveIndicatorHeight(i3);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i3) {
        this.f4625b.setItemActiveIndicatorMarginHorizontal(i3);
    }

    public void setItemActiveIndicatorShapeAppearance(p pVar) {
        this.f4625b.setItemActiveIndicatorShapeAppearance(pVar);
    }

    public void setItemActiveIndicatorWidth(int i3) {
        this.f4625b.setItemActiveIndicatorWidth(i3);
    }

    public void setItemBackground(Drawable drawable) {
        this.f4625b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i3) {
        this.f4625b.setItemBackgroundRes(i3);
    }

    public void setItemIconSize(int i3) {
        this.f4625b.setItemIconSize(i3);
    }

    public void setItemIconSizeRes(int i3) {
        setItemIconSize(getResources().getDimensionPixelSize(i3));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f4625b.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i3) {
        this.f4625b.setItemPaddingBottom(i3);
    }

    public void setItemPaddingTop(int i3) {
        this.f4625b.setItemPaddingTop(i3);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f4625b.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i3) {
        this.f4625b.setItemTextAppearanceActive(i3);
    }

    public void setItemTextAppearanceInactive(int i3) {
        this.f4625b.setItemTextAppearanceInactive(i3);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f4625b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i3) {
        NavigationBarMenuView navigationBarMenuView = this.f4625b;
        if (navigationBarMenuView.getLabelVisibilityMode() != i3) {
            navigationBarMenuView.setLabelVisibilityMode(i3);
            this.f4626c.f(false);
        }
    }

    public void setOnItemReselectedListener(g gVar) {
    }

    public void setOnItemSelectedListener(h hVar) {
        this.f4628e = hVar;
    }

    public void setSelectedItemId(int i3) {
        d dVar = this.f4624a;
        MenuItem menuItemFindItem = dVar.findItem(i3);
        if (menuItemFindItem == null || dVar.q(menuItemFindItem, this.f4626c, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
