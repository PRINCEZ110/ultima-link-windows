package androidx.appcompat.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class q2 extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScrollingTabContainerView f932a;

    public q2(ScrollingTabContainerView scrollingTabContainerView) {
        this.f932a = scrollingTabContainerView;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f932a.f640b.getChildCount();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i3) {
        ((r2) this.f932a.f640b.getChildAt(i3)).getClass();
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        return i3;
    }

    @Override // android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        if (view != null) {
            getItem(i3);
            throw null;
        }
        getItem(i3);
        ScrollingTabContainerView scrollingTabContainerView = this.f932a;
        new r2(scrollingTabContainerView, scrollingTabContainerView.getContext());
        throw null;
    }
}
