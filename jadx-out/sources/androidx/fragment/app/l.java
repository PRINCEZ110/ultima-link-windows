package androidx.fragment.app;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class l implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f1788a;

    public l(o oVar) {
        this.f1788a = oVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        o oVar = this.f1788a;
        if (oVar.mDialog != null) {
            oVar.onCancel(oVar.mDialog);
        }
    }
}
