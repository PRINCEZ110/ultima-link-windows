package f5;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.transformation.ExpandableBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f8430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o4.a f8432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExpandableBehavior f8433d;

    public a(ExpandableBehavior expandableBehavior, View view, int i3, o4.a aVar) {
        this.f8433d = expandableBehavior;
        this.f8430a = view;
        this.f8431b = i3;
        this.f8432c = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.f8430a;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        ExpandableBehavior expandableBehavior = this.f8433d;
        if (expandableBehavior.f5076a == this.f8431b) {
            Object obj = this.f8432c;
            expandableBehavior.s((View) obj, view, ((FloatingActionButton) obj).f4396o.f723a, false);
        }
        return false;
    }
}
