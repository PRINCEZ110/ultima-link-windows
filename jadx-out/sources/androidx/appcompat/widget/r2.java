package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class r2 extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScrollingTabContainerView f933a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(ScrollingTabContainerView scrollingTabContainerView, Context context) {
        super(context, null, R.attr.actionBarTabStyle);
        this.f933a = scrollingTabContainerView;
        androidx.appcompat.app.u0 u0VarJ = androidx.appcompat.app.u0.J(context, null, new int[]{android.R.attr.background}, R.attr.actionBarTabStyle);
        if (((TypedArray) u0VarJ.f423c).hasValue(0)) {
            setBackgroundDrawable(u0VarJ.y(0));
        }
        u0VarJ.L();
        setGravity(8388627);
        throw null;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        super.onMeasure(i3, i6);
        ScrollingTabContainerView scrollingTabContainerView = this.f933a;
        if (scrollingTabContainerView.f643e > 0) {
            int measuredWidth = getMeasuredWidth();
            int i7 = scrollingTabContainerView.f643e;
            if (measuredWidth > i7) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), i6);
            }
        }
    }

    @Override // android.view.View
    public final void setSelected(boolean z4) {
        boolean z6 = isSelected() != z4;
        super.setSelected(z4);
        if (z6 && z4) {
            sendAccessibilityEvent(4);
        }
    }
}
