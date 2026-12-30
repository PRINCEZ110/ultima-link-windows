package androidx.databinding;

import android.view.View;
import java.util.WeakHashMap;
import n0.a1;
import n0.m0;

/* JADX INFO: loaded from: classes.dex */
public final class s implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1542a;

    public /* synthetic */ s(int i3) {
        this.f1542a = i3;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f1542a) {
            case 0:
                x.getBinding(view).mRebindRunnable.run();
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = a1.f9068a;
                m0.c(view);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i3 = this.f1542a;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
