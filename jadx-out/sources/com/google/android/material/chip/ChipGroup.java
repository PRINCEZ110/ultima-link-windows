package com.google.android.material.chip;

import a2.b;
import a2.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.internal.FlowLayout;
import com.google.android.material.internal.a;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import i4.e;
import i4.f;
import i4.g;
import i4.h;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
public class ChipGroup extends FlowLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4220e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f4221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f4222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4223i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f4224j;

    public ChipGroup(Context context) {
        this(context, null);
    }

    private int getVisibleChipCount() {
        int i3 = 0;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            if ((getChildAt(i6) instanceof Chip) && getChildAt(i6).getVisibility() == 0) {
                i3++;
            }
        }
        return i3;
    }

    @Override // com.google.android.material.internal.FlowLayout
    public final boolean a() {
        return this.f4424c;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        return this.f4222h.c();
    }

    public List<Integer> getCheckedChipIds() {
        return this.f4222h.b(this);
    }

    public int getChipSpacingHorizontal() {
        return this.f4220e;
    }

    public int getChipSpacingVertical() {
        return this.f;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i3 = this.f4223i;
        if (i3 != -1) {
            a aVar = this.f4222h;
            com.google.android.material.internal.g gVar = (com.google.android.material.internal.g) aVar.f4445a.get(Integer.valueOf(i3));
            if (gVar != null && aVar.a(gVar)) {
                aVar.d();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) d.a.a(getRowCount(), this.f4424c ? getVisibleChipCount() : -1, this.f4222h.f4448d ? 1 : 2).f8249a);
    }

    public void setChipSpacing(int i3) {
        setChipSpacingHorizontal(i3);
        setChipSpacingVertical(i3);
    }

    public void setChipSpacingHorizontal(int i3) {
        if (this.f4220e != i3) {
            this.f4220e = i3;
            setItemSpacing(i3);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i3) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i3));
    }

    public void setChipSpacingResource(int i3) {
        setChipSpacing(getResources().getDimensionPixelOffset(i3));
    }

    public void setChipSpacingVertical(int i3) {
        if (this.f != i3) {
            this.f = i3;
            setLineSpacing(i3);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i3) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i3));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i3) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(f fVar) {
        if (fVar == null) {
            setOnCheckedStateChangeListener(null);
        } else {
            setOnCheckedStateChangeListener(new c(18, this));
        }
    }

    public void setOnCheckedStateChangeListener(g gVar) {
        this.f4221g = gVar;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f4224j.f8677a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z4) {
        this.f4222h.f4449e = z4;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i3) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i3) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Override // com.google.android.material.internal.FlowLayout
    public void setSingleLine(boolean z4) {
        super.setSingleLine(z4);
    }

    public void setSingleSelection(boolean z4) {
        a aVar = this.f4222h;
        if (aVar.f4448d != z4) {
            aVar.f4448d = z4;
            boolean zIsEmpty = aVar.f4446b.isEmpty();
            Iterator it = aVar.f4445a.values().iterator();
            while (it.hasNext()) {
                aVar.e((com.google.android.material.internal.g) it.next(), false);
            }
            if (zIsEmpty) {
                return;
            }
            aVar.d();
        }
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.chipGroupStyle);
    }

    public void setSingleLine(int i3) {
        setSingleLine(getResources().getBoolean(i3));
    }

    public ChipGroup(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_MaterialComponents_ChipGroup), attributeSet, i3);
        a aVar = new a();
        this.f4222h = aVar;
        h hVar = new h(this);
        this.f4224j = hVar;
        TypedArray typedArrayM = d0.m(getContext(), attributeSet, z3.a.f11176j, i3, R.style.Widget_MaterialComponents_ChipGroup, new int[0]);
        int dimensionPixelOffset = typedArrayM.getDimensionPixelOffset(1, 0);
        setChipSpacingHorizontal(typedArrayM.getDimensionPixelOffset(2, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayM.getDimensionPixelOffset(3, dimensionPixelOffset));
        setSingleLine(typedArrayM.getBoolean(5, false));
        setSingleSelection(typedArrayM.getBoolean(6, false));
        setSelectionRequired(typedArrayM.getBoolean(4, false));
        this.f4223i = typedArrayM.getResourceId(0, -1);
        typedArrayM.recycle();
        aVar.f4447c = new b(21, this);
        super.setOnHierarchyChangeListener(hVar);
        WeakHashMap weakHashMap = a1.f9068a;
        i0.s(this, 1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setSingleSelection(int i3) {
        setSingleSelection(getResources().getBoolean(i3));
    }
}
