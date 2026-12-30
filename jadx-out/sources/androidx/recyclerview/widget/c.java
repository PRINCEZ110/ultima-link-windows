package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class c implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2094a;

    @Override // androidx.recyclerview.widget.m0
    public void a(int i3, int i6) {
        ((l0) this.f2094a).notifyItemRangeRemoved(i3, i6);
    }

    @Override // androidx.recyclerview.widget.m0
    public void b(int i3, int i6) {
        ((l0) this.f2094a).notifyItemMoved(i3, i6);
    }

    @Override // androidx.recyclerview.widget.m0
    public void c(int i3, int i6) {
        ((l0) this.f2094a).notifyItemRangeInserted(i3, i6);
    }

    @Override // androidx.recyclerview.widget.m0
    public void d(int i3, int i6, Object obj) {
        ((l0) this.f2094a).notifyItemRangeChanged(i3, i6, obj);
    }

    public boolean e(int i3, int i6) {
        androidx.fragment.app.i1 i1Var = (androidx.fragment.app.i1) this.f2094a;
        Object obj = i1Var.f1766c.get(i3);
        Object obj2 = i1Var.f1767d.get(i6);
        if (obj != null && obj2 != null) {
            return ((s) ((g) i1Var.f).f2150b.f2349b).areContentsTheSame(obj, obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        throw new AssertionError();
    }

    public boolean f(int i3, int i6) {
        androidx.fragment.app.i1 i1Var = (androidx.fragment.app.i1) this.f2094a;
        Object obj = i1Var.f1766c.get(i3);
        Object obj2 = i1Var.f1767d.get(i6);
        if (obj == null || obj2 == null) {
            return obj == null && obj2 == null;
        }
        return ((s) ((g) i1Var.f).f2150b.f2349b).areItemsTheSame(obj, obj2);
    }

    public Object g(int i3, int i6) {
        androidx.fragment.app.i1 i1Var = (androidx.fragment.app.i1) this.f2094a;
        Object obj = i1Var.f1766c.get(i3);
        Object obj2 = i1Var.f1767d.get(i6);
        if (obj == null || obj2 == null) {
            throw new AssertionError();
        }
        return ((s) ((g) i1Var.f).f2150b.f2349b).getChangePayload(obj, obj2);
    }
}
