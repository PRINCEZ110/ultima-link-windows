package h4;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: loaded from: classes.dex */
public final class k extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f8575a;

    public k(l lVar) {
        this.f8575a = lVar;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        l lVar = this.f8575a;
        if (lVar.f8571d.isEmpty()) {
            return;
        }
        outline.setPath(lVar.f8571d);
    }
}
