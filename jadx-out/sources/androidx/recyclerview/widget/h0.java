package androidx.recyclerview.widget;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2168e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f2173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2174l;

    public final void a(View view) {
        int layoutPosition;
        int size = this.f2173k.size();
        View view2 = null;
        int i3 = Integer.MAX_VALUE;
        for (int i6 = 0; i6 < size; i6++) {
            View view3 = ((s1) this.f2173k.get(i6)).itemView;
            e1 e1Var = (e1) view3.getLayoutParams();
            if (view3 != view && !e1Var.f2138a.isRemoved() && (layoutPosition = (e1Var.f2138a.getLayoutPosition() - this.f2167d) * this.f2168e) >= 0 && layoutPosition < i3) {
                view2 = view3;
                if (layoutPosition == 0) {
                    break;
                } else {
                    i3 = layoutPosition;
                }
            }
        }
        if (view2 == null) {
            this.f2167d = -1;
        } else {
            this.f2167d = ((e1) view2.getLayoutParams()).f2138a.getLayoutPosition();
        }
    }

    public final View b(j1 j1Var) {
        List list = this.f2173k;
        if (list == null) {
            View view = j1Var.i(this.f2167d, Long.MAX_VALUE).itemView;
            this.f2167d += this.f2168e;
            return view;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            View view2 = ((s1) this.f2173k.get(i3)).itemView;
            e1 e1Var = (e1) view2.getLayoutParams();
            if (!e1Var.f2138a.isRemoved() && this.f2167d == e1Var.f2138a.getLayoutPosition()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
