package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import java.util.ArrayList;
import java.util.Calendar;
import n0.a1;

/* JADX INFO: loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f4257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4258b;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f4257a = e0.g(null);
        if (s.j(getContext(), R.attr.windowFullscreen)) {
            setNextFocusLeftId(com.yscoco.kanha.R.id.cancel_button);
            setNextFocusRightId(com.yscoco.kanha.R.id.confirm_button);
        }
        this.f4258b = s.j(getContext(), com.yscoco.kanha.R.attr.nestedScrollable);
        a1.p(this, new androidx.core.widget.j(3));
    }

    public final v a() {
        return (v) super.getAdapter();
    }

    public final View b(int i3) {
        return getChildAt(i3 - getFirstVisiblePosition());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final Adapter getAdapter() {
        return (v) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((v) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iA;
        int width;
        int iA2;
        int width2;
        int width3;
        int i3;
        int right;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        v vVar = (v) super.getAdapter();
        DateSelector dateSelector = vVar.f4353b;
        Month month = vVar.f4352a;
        c cVar = vVar.f4355d;
        int iMax = Math.max(vVar.a(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(vVar.c(), materialCalendarGridView.getLastVisiblePosition());
        Long item = vVar.getItem(iMax);
        Long item2 = vVar.getItem(iMin);
        ArrayList arrayListN = dateSelector.n();
        int size = arrayListN.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayListN.get(i6);
            i6++;
            m0.c cVar2 = (m0.c) obj;
            Object obj2 = cVar2.f8950a;
            Object obj3 = cVar2.f8951b;
            if (obj2 == null) {
                materialCalendarGridView = this;
            } else if (obj3 != null) {
                Long l6 = (Long) obj2;
                long jLongValue = l6.longValue();
                Long l7 = (Long) obj3;
                long jLongValue2 = l7.longValue();
                if (item == null || item2 == null || l6.longValue() > item2.longValue() || l7.longValue() < item.longValue()) {
                    materialCalendarGridView = this;
                    month = month;
                    i6 = i6;
                    arrayListN = arrayListN;
                    vVar = vVar;
                } else {
                    boolean zL = com.google.android.material.internal.d0.l(materialCalendarGridView);
                    long jLongValue3 = item.longValue();
                    ArrayList arrayList = arrayListN;
                    Calendar calendar = materialCalendarGridView.f4257a;
                    if (jLongValue < jLongValue3) {
                        if (iMax % month.f4262d == 0) {
                            right = 0;
                        } else {
                            right = !zL ? materialCalendarGridView.b(iMax - 1).getRight() : materialCalendarGridView.b(iMax - 1).getLeft();
                        }
                        width = right;
                        iA = iMax;
                    } else {
                        calendar.setTimeInMillis(jLongValue);
                        iA = vVar.a() + (calendar.get(5) - 1);
                        View viewB = materialCalendarGridView.b(iA);
                        width = (viewB.getWidth() / 2) + viewB.getLeft();
                    }
                    if (jLongValue2 > item2.longValue()) {
                        if ((iMin + 1) % month.f4262d == 0) {
                            width2 = materialCalendarGridView.getWidth();
                        } else {
                            width2 = !zL ? materialCalendarGridView.b(iMin).getRight() : materialCalendarGridView.b(iMin).getLeft();
                        }
                        iA2 = iMin;
                    } else {
                        calendar.setTimeInMillis(jLongValue2);
                        iA2 = vVar.a() + (calendar.get(5) - 1);
                        View viewB2 = materialCalendarGridView.b(iA2);
                        width2 = (viewB2.getWidth() / 2) + viewB2.getLeft();
                    }
                    int i7 = width2;
                    Month month2 = month;
                    int itemId = (int) vVar.getItemId(iA);
                    int itemId2 = (int) vVar.getItemId(iA2);
                    int i8 = itemId;
                    while (i8 <= itemId2) {
                        v vVar2 = vVar;
                        int numColumns = materialCalendarGridView.getNumColumns() * i8;
                        int i9 = itemId2;
                        int numColumns2 = (materialCalendarGridView.getNumColumns() + numColumns) - 1;
                        View viewB3 = materialCalendarGridView.b(numColumns);
                        int top = viewB3.getTop() + ((Rect) ((androidx.recyclerview.widget.b) cVar.f4283a).f2078b).top;
                        int i10 = i8;
                        int bottom = viewB3.getBottom() - ((Rect) ((androidx.recyclerview.widget.b) cVar.f4283a).f2078b).bottom;
                        if (zL) {
                            int i11 = iA2 > numColumns2 ? 0 : i7;
                            width3 = numColumns > iA ? getWidth() : width;
                            i3 = i11;
                        } else {
                            i3 = numColumns > iA ? 0 : width;
                            width3 = iA2 > numColumns2 ? getWidth() : i7;
                        }
                        canvas.drawRect(i3, top, width3, bottom, (Paint) cVar.f4289h);
                        i8 = i10 + 1;
                        materialCalendarGridView = this;
                        vVar = vVar2;
                        itemId2 = i9;
                    }
                    materialCalendarGridView = this;
                    month = month2;
                    i6 = i6;
                    arrayListN = arrayList;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z4, int i3, Rect rect) {
        if (!z4) {
            super.onFocusChanged(false, i3, rect);
            return;
        }
        if (i3 == 33) {
            setSelection(((v) super.getAdapter()).c());
        } else if (i3 == 130) {
            setSelection(((v) super.getAdapter()).a());
        } else {
            super.onFocusChanged(true, i3, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (!super.onKeyDown(i3, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((v) super.getAdapter()).a()) {
            return true;
        }
        if (19 != i3) {
            return false;
        }
        setSelection(((v) super.getAdapter()).a());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i3, int i6) {
        if (!this.f4258b) {
            super.onMeasure(i3, i6);
            return;
        }
        super.onMeasure(i3, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i3) {
        if (i3 < ((v) super.getAdapter()).a()) {
            super.setSelection(((v) super.getAdapter()).a());
        } else {
            super.setSelection(i3);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (v) super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof v)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), v.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
