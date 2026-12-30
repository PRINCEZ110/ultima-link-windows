package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class g extends j.v {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f775l = 0;
    public final /* synthetic */ m m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(m mVar, Context context, j.k kVar, View view) {
        super(context, kVar, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = mVar;
        this.f = 8388613;
        a2.c cVar = mVar.f876x;
        this.f8827h = cVar;
        j.s sVar = this.f8828i;
        if (sVar != null) {
            sVar.l(cVar);
        }
    }

    @Override // j.v
    public final void c() {
        switch (this.f775l) {
            case 0:
                m mVar = this.m;
                mVar.f873u = null;
                mVar.f877y = 0;
                super.c();
                break;
            default:
                m mVar2 = this.m;
                j.k kVar = mVar2.f857c;
                if (kVar != null) {
                    kVar.c(true);
                }
                mVar2.f872t = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(m mVar, Context context, j.d0 d0Var, View view) {
        super(context, d0Var, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = mVar;
        if ((d0Var.A.f8807x & 32) != 32) {
            View view2 = mVar.f863j;
            this.f8825e = view2 == null ? (View) mVar.f861h : view2;
        }
        a2.c cVar = mVar.f876x;
        this.f8827h = cVar;
        j.s sVar = this.f8828i;
        if (sVar != null) {
            sVar.l(cVar);
        }
    }
}
