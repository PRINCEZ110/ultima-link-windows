package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public final class w implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityChooserView f972a;

    public w(ActivityChooserView activityChooserView) {
        this.f972a = activityChooserView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ActivityChooserView activityChooserView = this.f972a;
        v vVar = activityChooserView.f551a;
        if (view == activityChooserView.f) {
            activityChooserView.a();
            vVar.getClass();
            throw null;
        }
        if (view != activityChooserView.f554d) {
            throw new IllegalArgumentException();
        }
        vVar.getClass();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        m mVar;
        j.k kVar;
        ActivityChooserView activityChooserView = this.f972a;
        PopupWindow.OnDismissListener onDismissListener = activityChooserView.f559j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        n0.d dVar = activityChooserView.f556g;
        if (dVar == null || (mVar = dVar.f9082a) == null || (kVar = mVar.f857c) == null) {
            return;
        }
        kVar.c(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j2) {
        ((v) adapterView.getAdapter()).getClass();
        ActivityChooserView activityChooserView = this.f972a;
        activityChooserView.a();
        activityChooserView.f551a.getClass();
        throw null;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ActivityChooserView activityChooserView = this.f972a;
        if (view != activityChooserView.f) {
            throw new IllegalArgumentException();
        }
        activityChooserView.f551a.getClass();
        throw null;
    }
}
