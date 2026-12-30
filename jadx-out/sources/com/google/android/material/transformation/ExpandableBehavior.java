package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.l0;
import o4.a;
import y.b;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5076a = 0;

    public ExpandableBehavior() {
    }

    @Override // y.b
    public abstract boolean b(View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y.b
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        Object obj = (a) view2;
        boolean z4 = ((FloatingActionButton) obj).f4396o.f723a;
        if (z4) {
            int i3 = this.f5076a;
            if (i3 != 0 && i3 != 2) {
                return false;
            }
        } else if (this.f5076a != 1) {
            return false;
        }
        this.f5076a = z4 ? 1 : 2;
        s((View) obj, view, z4, true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y.b
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
        a aVar;
        int i6;
        WeakHashMap weakHashMap = a1.f9068a;
        if (!l0.c(view)) {
            ArrayList arrayListO = coordinatorLayout.o(view);
            int size = arrayListO.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = (View) arrayListO.get(i7);
                if (b(view, view2)) {
                    aVar = (a) view2;
                    break;
                }
                i7++;
            }
            if (aVar != null) {
                boolean z4 = ((FloatingActionButton) aVar).f4396o.f723a;
                if (!z4 ? this.f5076a == 1 : !((i6 = this.f5076a) != 0 && i6 != 2)) {
                    int i8 = z4 ? 1 : 2;
                    this.f5076a = i8;
                    view.getViewTreeObserver().addOnPreDrawListener(new f5.a(this, view, i8, aVar));
                }
            }
        }
        return false;
    }

    public abstract void s(View view, View view2, boolean z4, boolean z6);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}
