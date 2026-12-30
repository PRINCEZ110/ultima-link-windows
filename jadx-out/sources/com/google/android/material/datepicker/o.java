package com.google.android.material.datepicker;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import java.util.ArrayList;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class o extends a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f4312a = e0.g(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Calendar f4313b = e0.g(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f4314c;

    public o(MaterialCalendar materialCalendar) {
        this.f4314c = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void a(Canvas canvas, RecyclerView recyclerView) {
        o oVar = this;
        if ((recyclerView.getAdapter() instanceof h0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            h0 h0Var = (h0) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            MaterialCalendar materialCalendar = oVar.f4314c;
            ArrayList arrayListN = materialCalendar.f4244c.n();
            int size = arrayListN.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayListN.get(i3);
                i3++;
                m0.c cVar = (m0.c) obj;
                Object obj2 = cVar.f8950a;
                Object obj3 = cVar.f8951b;
                if (obj2 != null) {
                    if (obj3 != null) {
                        long jLongValue = ((Long) obj2).longValue();
                        Calendar calendar = oVar.f4312a;
                        calendar.setTimeInMillis(jLongValue);
                        long jLongValue2 = ((Long) obj3).longValue();
                        Calendar calendar2 = oVar.f4313b;
                        calendar2.setTimeInMillis(jLongValue2);
                        int i6 = calendar.get(1) - h0Var.f4296a.f4245d.f4231a.f4261c;
                        int i7 = calendar2.get(1) - h0Var.f4296a.f4245d.f4231a.f4261c;
                        View viewQ = gridLayoutManager.q(i6);
                        View viewQ2 = gridLayoutManager.q(i7);
                        int i8 = gridLayoutManager.F;
                        int i9 = i6 / i8;
                        int i10 = i7 / i8;
                        for (int i11 = i9; i11 <= i10; i11++) {
                            View viewQ3 = gridLayoutManager.q(gridLayoutManager.F * i11);
                            if (viewQ3 != null) {
                                int top = viewQ3.getTop() + ((Rect) ((androidx.recyclerview.widget.b) materialCalendar.f4248h.f4286d).f2078b).top;
                                int bottom = viewQ3.getBottom() - ((Rect) ((androidx.recyclerview.widget.b) materialCalendar.f4248h.f4286d).f2078b).bottom;
                                canvas.drawRect((i11 != i9 || viewQ == null) ? 0 : (viewQ.getWidth() / 2) + viewQ.getLeft(), top, (i11 != i10 || viewQ2 == null) ? recyclerView.getWidth() : (viewQ2.getWidth() / 2) + viewQ2.getLeft(), bottom, (Paint) materialCalendar.f4248h.f4289h);
                            }
                        }
                    }
                }
                oVar = this;
            }
        }
    }
}
