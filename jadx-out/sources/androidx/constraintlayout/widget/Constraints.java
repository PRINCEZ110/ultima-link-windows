package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Constraints extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f1243a;

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new n();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        n nVar = new n(context, attributeSet);
        nVar.f1379m0 = 1.0f;
        nVar.f1380n0 = false;
        nVar.f1381o0 = 0.0f;
        nVar.f1382p0 = 0.0f;
        nVar.f1383q0 = 0.0f;
        nVar.f1384r0 = 0.0f;
        nVar.f1385s0 = 1.0f;
        nVar.t0 = 1.0f;
        nVar.f1386u0 = 0.0f;
        nVar.f1387v0 = 0.0f;
        nVar.f1388w0 = 0.0f;
        nVar.f1389x0 = 0.0f;
        nVar.f1390y0 = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f1394d);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 15) {
                nVar.f1379m0 = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1379m0);
            } else if (index == 28) {
                nVar.f1381o0 = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1381o0);
                nVar.f1380n0 = true;
            } else if (index == 23) {
                nVar.f1383q0 = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1383q0);
            } else if (index == 24) {
                nVar.f1384r0 = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1384r0);
            } else if (index == 22) {
                nVar.f1382p0 = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1382p0);
            } else if (index == 20) {
                nVar.f1385s0 = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1385s0);
            } else if (index == 21) {
                nVar.t0 = typedArrayObtainStyledAttributes.getFloat(index, nVar.t0);
            } else if (index == 16) {
                nVar.f1386u0 = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1386u0);
            } else if (index == 17) {
                nVar.f1387v0 = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1387v0);
            } else if (index == 18) {
                nVar.f1388w0 = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1388w0);
            } else if (index == 19) {
                nVar.f1389x0 = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1389x0);
            } else if (index == 27) {
                nVar.f1390y0 = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1390y0);
            }
        }
        return nVar;
    }

    public m getConstraintSet() {
        if (this.f1243a == null) {
            this.f1243a = new m();
        }
        m mVar = this.f1243a;
        mVar.getClass();
        int childCount = getChildCount();
        HashMap map = mVar.f1378c;
        map.clear();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            n nVar = (n) childAt.getLayoutParams();
            int id = childAt.getId();
            if (mVar.f1377b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new h());
            }
            h hVar = (h) map.get(Integer.valueOf(id));
            if (childAt instanceof ConstraintHelper) {
                ConstraintHelper constraintHelper = (ConstraintHelper) childAt;
                i iVar = hVar.f1314d;
                hVar.c(id, nVar);
                if (constraintHelper instanceof Barrier) {
                    iVar.f1324d0 = 1;
                    Barrier barrier = (Barrier) constraintHelper;
                    iVar.f1320b0 = barrier.getType();
                    iVar.f1326e0 = barrier.getReferencedIds();
                    iVar.f1322c0 = barrier.getMargin();
                }
            }
            hVar.c(id, nVar);
        }
        return this.f1243a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Log.v("Constraints", " ################# init");
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Log.v("Constraints", " ################# init");
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new c(layoutParams);
    }
}
