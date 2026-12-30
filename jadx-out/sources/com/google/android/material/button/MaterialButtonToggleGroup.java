package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import com.google.android.material.internal.d0;
import com.google.android.material.timepicker.g;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.j0;
import n0.o;
import y4.n;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f4124k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a2.c f4126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f4127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f4128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer[] f4129e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashSet f4133j;

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (c(i3)) {
                return i3;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i3 = 0;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            if ((getChildAt(i6) instanceof MaterialButton) && c(i6)) {
                i3++;
            }
        }
        return i3;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap weakHashMap = a1.f9068a;
            materialButton.setId(j0.a());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f4126b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void a() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i3 = firstVisibleChildIndex + 1; i3 < getChildCount(); i3++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i3);
            int iMin = Math.min(materialButton.getStrokeWidth(), ((MaterialButton) getChildAt(i3 - 1)).getStrokeWidth());
            ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                o.g(layoutParams2, 0);
                o.h(layoutParams2, -iMin);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = -iMin;
                o.h(layoutParams2, 0);
            }
            materialButton.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else {
            o.g(layoutParams3, 0);
            o.h(layoutParams3, 0);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i3, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        b(materialButton.getId(), materialButton.f4121l);
        p shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f4125a.add(new f(shapeAppearanceModel.f10972e, shapeAppearanceModel.f10974h, shapeAppearanceModel.f, shapeAppearanceModel.f10973g));
        materialButton.setEnabled(isEnabled());
        a1.p(materialButton, new e(0, this));
    }

    public final void b(int i3, boolean z4) {
        if (i3 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i3);
            return;
        }
        HashSet hashSet = new HashSet(this.f4133j);
        if (z4 && !hashSet.contains(Integer.valueOf(i3))) {
            if (this.f4130g && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i3));
        } else {
            if (z4 || !hashSet.contains(Integer.valueOf(i3))) {
                return;
            }
            if (!this.f4131h || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i3));
            }
        }
        d(hashSet);
    }

    public final boolean c(int i3) {
        return getChildAt(i3).getVisibility() != 8;
    }

    public final void d(Set set) {
        HashSet hashSet = this.f4133j;
        this.f4133j = new HashSet(set);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            int id = ((MaterialButton) getChildAt(i3)).getId();
            boolean zContains = set.contains(Integer.valueOf(id));
            View viewFindViewById = findViewById(id);
            if (viewFindViewById instanceof MaterialButton) {
                this.f = true;
                ((MaterialButton) viewFindViewById).setChecked(zContains);
                this.f = false;
            }
            if (hashSet.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                set.contains(Integer.valueOf(id));
                Iterator it = this.f4127c.iterator();
                while (it.hasNext()) {
                    ((g) it.next()).a();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f4128d);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            treeMap.put((MaterialButton) getChildAt(i3), Integer.valueOf(i3));
        }
        this.f4129e = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void e() {
        f fVar;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i3 = 0; i3 < childCount; i3++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i3);
            if (materialButton.getVisibility() != 8) {
                n nVarG = materialButton.getShapeAppearanceModel().g();
                f fVar2 = (f) this.f4125a.get(i3);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z4 = getOrientation() == 0;
                    y4.a aVar = f.f4155e;
                    if (i3 == firstVisibleChildIndex) {
                        fVar = z4 ? d0.l(this) ? new f(aVar, aVar, fVar2.f4157b, fVar2.f4158c) : new f(fVar2.f4156a, fVar2.f4159d, aVar, aVar) : new f(fVar2.f4156a, aVar, fVar2.f4157b, aVar);
                    } else if (i3 != lastVisibleChildIndex) {
                        fVar2 = null;
                    } else if (z4) {
                        fVar = d0.l(this) ? new f(fVar2.f4156a, fVar2.f4159d, aVar, aVar) : new f(aVar, aVar, fVar2.f4157b, fVar2.f4158c);
                    } else {
                        fVar = new f(aVar, fVar2.f4159d, aVar, fVar2.f4158c);
                    }
                    fVar2 = fVar;
                }
                if (fVar2 == null) {
                    nVarG.b(0.0f);
                } else {
                    nVarG.f10961e = fVar2.f4156a;
                    nVarG.f10963h = fVar2.f4159d;
                    nVarG.f = fVar2.f4157b;
                    nVarG.f10962g = fVar2.f4158c;
                }
                materialButton.setShapeAppearanceModel(nVarG.a());
            }
        }
    }

    public int getCheckedButtonId() {
        if (!this.f4130g || this.f4133j.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f4133j.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            int id = ((MaterialButton) getChildAt(i3)).getId();
            if (this.f4133j.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i3, int i6) {
        Integer[] numArr = this.f4129e;
        if (numArr != null && i6 < numArr.length) {
            return numArr[i6].intValue();
        }
        Log.w("MButtonToggleGroup", "Child order wasn't updated");
        return i6;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i3 = this.f4132i;
        if (i3 != -1) {
            d(Collections.singleton(Integer.valueOf(i3)));
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) d.a.a(1, getVisibleButtonCount(), this.f4130g ? 1 : 2).f8249a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        e();
        a();
        super.onMeasure(i3, i6);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f4125a.remove(iIndexOfChild);
        }
        e();
        a();
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            ((MaterialButton) getChildAt(i3)).setEnabled(z4);
        }
    }

    public void setSelectionRequired(boolean z4) {
        this.f4131h = z4;
    }

    public void setSingleSelection(boolean z4) {
        if (this.f4130g != z4) {
            this.f4130g = z4;
            d(new HashSet());
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            ((MaterialButton) getChildAt(i3)).setA11yClassName((this.f4130g ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonToggleGroupStyle);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup), attributeSet, i3);
        this.f4125a = new ArrayList();
        this.f4126b = new a2.c(12, this);
        this.f4127c = new LinkedHashSet();
        this.f4128d = new d(this);
        this.f = false;
        this.f4133j = new HashSet();
        TypedArray typedArrayM = d0.m(getContext(), attributeSet, z3.a.f11191z, i3, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup, new int[0]);
        setSingleSelection(typedArrayM.getBoolean(3, false));
        this.f4132i = typedArrayM.getResourceId(1, -1);
        this.f4131h = typedArrayM.getBoolean(2, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayM.getBoolean(0, true));
        typedArrayM.recycle();
        WeakHashMap weakHashMap = a1.f9068a;
        i0.s(this, 1);
    }

    public void setSingleSelection(int i3) {
        setSingleSelection(getResources().getBoolean(i3));
    }
}
