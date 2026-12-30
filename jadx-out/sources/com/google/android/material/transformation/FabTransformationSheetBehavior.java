package com.google.android.material.transformation;

import a0.u;
import a4.f;
import a4.h;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.yscoco.kanha.R;
import java.util.HashMap;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import y.e;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashMap f5085i;

    public FabTransformationSheetBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    public final void s(View view, View view2, boolean z4, boolean z6) {
        ViewParent parent = view2.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z4) {
                this.f5085i = new HashMap(childCount);
            }
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                boolean z7 = (childAt.getLayoutParams() instanceof e) && (((e) childAt.getLayoutParams()).f10786a instanceof FabTransformationScrimBehavior);
                if (childAt != view2 && !z7) {
                    if (z4) {
                        this.f5085i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        WeakHashMap weakHashMap = a1.f9068a;
                        i0.s(childAt, 4);
                    } else {
                        HashMap map = this.f5085i;
                        if (map != null && map.containsKey(childAt)) {
                            int iIntValue = ((Integer) this.f5085i.get(childAt)).intValue();
                            WeakHashMap weakHashMap2 = a1.f9068a;
                            i0.s(childAt, iIntValue);
                        }
                    }
                }
            }
            if (!z4) {
                this.f5085i = null;
            }
        }
        super.s(view, view2, z4, z6);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    public final u z(Context context, boolean z4) {
        int i3 = z4 ? R.animator.mtrl_fab_transformation_sheet_expand_spec : R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        u uVar = new u(17, false);
        uVar.f38b = f.b(context, i3);
        uVar.f39c = new h();
        return uVar;
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
