package j;

import android.view.ActionProvider;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class n extends n0.d implements ActionProvider.VisibilityListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ActionProvider f8810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a2.c f8811c;

    public n(r rVar, ActionProvider actionProvider) {
        this.f8810b = actionProvider;
    }

    @Override // n0.d
    public final boolean a() {
        return this.f8810b.isVisible();
    }

    @Override // n0.d
    public final View b(m mVar) {
        return this.f8810b.onCreateActionView(mVar);
    }

    @Override // n0.d
    public final boolean c() {
        return this.f8810b.overridesItemVisibility();
    }

    @Override // n0.d
    public final void d(a2.c cVar) {
        this.f8811c = cVar;
        this.f8810b.setVisibilityListener(this);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z4) {
        a2.c cVar = this.f8811c;
        if (cVar != null) {
            k kVar = ((m) cVar.f68b).f8797n;
            kVar.f8767h = true;
            kVar.p(true);
        }
    }
}
