package androidx.viewpager2.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j1;
import androidx.recyclerview.widget.p1;

/* JADX INFO: loaded from: classes.dex */
public final class j extends LinearLayoutManager {
    public final /* synthetic */ ViewPager2 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ViewPager2 viewPager2) {
        super(1);
        this.E = viewPager2;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void Q(j1 j1Var, p1 p1Var, o0.h hVar) {
        super.Q(j1Var, p1Var, hVar);
        this.E.f2547t.getClass();
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean d0(j1 j1Var, p1 p1Var, int i3, Bundle bundle) {
        this.E.f2547t.getClass();
        return super.d0(j1Var, p1Var, i3, bundle);
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean i0(RecyclerView recyclerView, View view, Rect rect, boolean z4, boolean z6) {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void y0(p1 p1Var, int[] iArr) {
        ViewPager2 viewPager2 = this.E;
        int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.y0(p1Var, iArr);
            return;
        }
        int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }
}
