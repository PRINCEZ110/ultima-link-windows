package androidx.appcompat.widget;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes.dex */
public final class d2 extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f758b;

    public /* synthetic */ d2(int i3, Object obj) {
        this.f757a = i3;
        this.f758b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f757a) {
            case 0:
                g2 g2Var = (g2) this.f758b;
                if (g2Var.f799z.isShowing()) {
                    g2Var.d();
                }
                break;
            default:
                j3 j3Var = (j3) this.f758b;
                j3Var.f9961a = true;
                j3Var.notifyDataSetChanged();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f757a) {
            case 0:
                ((g2) this.f758b).dismiss();
                break;
            default:
                j3 j3Var = (j3) this.f758b;
                j3Var.f9961a = false;
                j3Var.notifyDataSetInvalidated();
                break;
        }
    }
}
