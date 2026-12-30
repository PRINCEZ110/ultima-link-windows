package j;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class o extends FrameLayout implements i.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollapsibleActionView f8812a;

    /* JADX WARN: Multi-variable type inference failed */
    public o(View view) {
        super(view.getContext());
        this.f8812a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // i.c
    public final void onActionViewCollapsed() {
        this.f8812a.onActionViewCollapsed();
    }

    @Override // i.c
    public final void onActionViewExpanded() {
        this.f8812a.onActionViewExpanded();
    }
}
