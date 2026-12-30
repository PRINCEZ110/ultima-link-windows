package com.google.android.material.button;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.datepicker.s;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.yscoco.kanha.R;
import o0.h;

/* JADX INFO: loaded from: classes.dex */
public final class e extends n0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4154e;

    public /* synthetic */ e(int i3, Object obj) {
        this.f4153d = i3;
        this.f4154e = obj;
    }

    @Override // n0.c
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f4153d) {
            case 3:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.f4154e).f4418d);
                break;
            case 6:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setClassName(ViewPager.class.getName());
                accessibilityEvent.setScrollable(false);
                accessibilityEvent.getEventType();
                break;
            default:
                super.c(view, accessibilityEvent);
                break;
        }
    }

    @Override // n0.c
    public void d(View view, h hVar) {
        int i3;
        int i6 = this.f4153d;
        Object obj = this.f4154e;
        View.AccessibilityDelegate accessibilityDelegate = this.f9077a;
        switch (i6) {
            case 0:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, hVar.f9378a);
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                int i7 = MaterialButtonToggleGroup.f4124k;
                if (view instanceof MaterialButton) {
                    int i8 = 0;
                    for (int i9 = 0; i9 < materialButtonToggleGroup.getChildCount(); i9++) {
                        if (materialButtonToggleGroup.getChildAt(i9) == view) {
                            i3 = i8;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i9) instanceof MaterialButton) && materialButtonToggleGroup.c(i9)) {
                                i8++;
                            }
                        }
                    }
                    i3 = -1;
                } else {
                    i3 = -1;
                }
                hVar.i(a5.e.a(0, 1, i3, 1, false, ((MaterialButton) view).f4121l));
                break;
            case 1:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, hVar.f9378a);
                MaterialCalendar materialCalendar = (MaterialCalendar) obj;
                hVar.l(materialCalendar.f4253n.getVisibility() == 0 ? materialCalendar.getString(R.string.mtrl_picker_toggle_to_year_selection) : materialCalendar.getString(R.string.mtrl_picker_toggle_to_day_selection));
                break;
            case 2:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, hVar.f9378a);
                hVar.j(((s) obj).h().P() + ", " + ((Object) hVar.e()));
                break;
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo = hVar.f9378a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                accessibilityNodeInfo.setCheckable(checkableImageButton.f4419e);
                accessibilityNodeInfo.setChecked(checkableImageButton.f4418d);
                break;
            case 4:
                AccessibilityNodeInfo accessibilityNodeInfo2 = hVar.f9378a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                accessibilityNodeInfo2.setCheckable(((NavigationMenuItemView) obj).f4434x);
                break;
            case 5:
            default:
                super.d(view, hVar);
                break;
            case 6:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, hVar.f9378a);
                hVar.h(ViewPager.class.getName());
                hVar.o(false);
                break;
        }
    }

    @Override // n0.c
    public void e(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f4153d) {
            case 5:
                super.e(view, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 1) {
                    BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) this.f4154e;
                    int i3 = BottomSheetDragHandleView.m;
                    bottomSheetDragHandleView.b();
                }
                break;
            default:
                super.e(view, accessibilityEvent);
                break;
        }
    }

    @Override // n0.c
    public boolean g(View view, int i3, Bundle bundle) {
        switch (this.f4153d) {
            case 6:
                ViewPager viewPager = (ViewPager) this.f4154e;
                if (super.g(view, i3, bundle)) {
                    return true;
                }
                if (i3 == 4096 || i3 == 8192) {
                    viewPager.getClass();
                }
                return false;
            default:
                return super.g(view, i3, bundle);
        }
    }
}
