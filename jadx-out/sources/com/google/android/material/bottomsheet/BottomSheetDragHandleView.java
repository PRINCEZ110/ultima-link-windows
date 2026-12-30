package com.google.android.material.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatImageView;
import com.yscoco.kanha.R;
import f4.b;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import o0.g;
import y.e;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetDragHandleView extends AppCompatImageView implements AccessibilityManager.AccessibilityStateChangeListener {
    public static final /* synthetic */ int m = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AccessibilityManager f4101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BottomSheetBehavior f4102e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f4106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f4107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f4108l;

    public BottomSheetDragHandleView(Context context) {
        this(context, null);
    }

    private void setBottomSheetBehavior(BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior bottomSheetBehavior2 = this.f4102e;
        b bVar = this.f4108l;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.X.remove(bVar);
            this.f4102e.A(null);
        }
        this.f4102e = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.A(this);
            d(this.f4102e.L);
            ArrayList arrayList = this.f4102e.X;
            if (!arrayList.contains(bVar)) {
                arrayList.add(bVar);
            }
        }
        e();
    }

    public final boolean b() {
        if (!this.f4103g) {
            return false;
        }
        AccessibilityManager accessibilityManager = this.f4101d;
        if (accessibilityManager != null) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
            accessibilityEventObtain.getText().add(this.f4107k);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
        BottomSheetBehavior bottomSheetBehavior = this.f4102e;
        boolean z4 = bottomSheetBehavior.f4070b;
        int i3 = bottomSheetBehavior.L;
        int i6 = 6;
        int i7 = 3;
        if (i3 == 4) {
            if (z4) {
                i6 = i7;
            }
        } else if (i3 != 3) {
            if (!this.f4104h) {
                i7 = 4;
            }
            i6 = i7;
        } else if (z4) {
            i6 = 4;
        }
        bottomSheetBehavior.C(i6);
        return true;
    }

    public final void d(int i3) {
        if (i3 == 4) {
            this.f4104h = true;
        } else if (i3 == 3) {
            this.f4104h = false;
        }
        a1.n(this, g.f9365g, this.f4104h ? this.f4105i : this.f4106j, new com.google.android.material.search.a(10, this));
    }

    public final void e() {
        this.f4103g = this.f && this.f4102e != null;
        int i3 = this.f4102e == null ? 2 : 1;
        WeakHashMap weakHashMap = a1.f9068a;
        i0.s(this, i3);
        setClickable(this.f4103g);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z4) {
        this.f = z4;
        e();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        BottomSheetBehavior<?> bottomSheetBehavior;
        super.onAttachedToWindow();
        View view = this;
        while (true) {
            Object parent = view.getParent();
            bottomSheetBehavior = null;
            view = parent instanceof View ? (View) parent : null;
            if (view == null) {
                break;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof e) {
                y.b bVar = ((e) layoutParams).f10786a;
                if (bVar instanceof BottomSheetBehavior) {
                    bottomSheetBehavior = (BottomSheetBehavior) bVar;
                    break;
                }
            }
        }
        setBottomSheetBehavior(bottomSheetBehavior);
        AccessibilityManager accessibilityManager = this.f4101d;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            onAccessibilityStateChanged(accessibilityManager.isEnabled());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.f4101d;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super.onDetachedFromWindow();
    }

    public BottomSheetDragHandleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomSheetDragHandleStyle);
    }

    public BottomSheetDragHandleView(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_Material3_BottomSheet_DragHandle), attributeSet, i3);
        this.f4105i = getResources().getString(R.string.bottomsheet_action_expand);
        this.f4106j = getResources().getString(R.string.bottomsheet_action_collapse);
        this.f4107k = getResources().getString(R.string.bottomsheet_drag_handle_clicked);
        this.f4108l = new b(this);
        this.f4101d = (AccessibilityManager) getContext().getSystemService("accessibility");
        e();
        a1.p(this, new com.google.android.material.button.e(5, this));
    }
}
