package androidx.appcompat.widget;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements s0, DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.app.j f878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n0 f879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatSpinner f881d;

    public m0(AppCompatSpinner appCompatSpinner) {
        this.f881d = appCompatSpinner;
    }

    @Override // androidx.appcompat.widget.s0
    public final boolean b() {
        androidx.appcompat.app.j jVar = this.f878a;
        if (jVar != null) {
            return jVar.isShowing();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.s0
    public final int c() {
        return 0;
    }

    @Override // androidx.appcompat.widget.s0
    public final void dismiss() {
        androidx.appcompat.app.j jVar = this.f878a;
        if (jVar != null) {
            jVar.dismiss();
            this.f878a = null;
        }
    }

    @Override // androidx.appcompat.widget.s0
    public final Drawable f() {
        return null;
    }

    @Override // androidx.appcompat.widget.s0
    public final void h(CharSequence charSequence) {
        this.f880c = charSequence;
    }

    @Override // androidx.appcompat.widget.s0
    public final void i(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.s0
    public final void j(int i3) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.s0
    public final void k(int i3) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.s0
    public final void m(int i3) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.s0
    public final void n(int i3, int i6) {
        if (this.f879b == null) {
            return;
        }
        AppCompatSpinner appCompatSpinner = this.f881d;
        androidx.appcompat.app.i iVar = new androidx.appcompat.app.i(appCompatSpinner.getPopupContext());
        androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) iVar.f362b;
        CharSequence charSequence = this.f880c;
        if (charSequence != null) {
            eVar.f290d = charSequence;
        }
        n0 n0Var = this.f879b;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        eVar.f292g = n0Var;
        eVar.f293h = this;
        eVar.f295j = selectedItemPosition;
        eVar.f294i = true;
        androidx.appcompat.app.j jVarA = iVar.a();
        this.f878a = jVarA;
        AlertController$RecycleListView alertController$RecycleListView = jVarA.f369e.f343e;
        k0.d(alertController$RecycleListView, i3);
        k0.c(alertController$RecycleListView, i6);
        this.f878a.show();
    }

    @Override // androidx.appcompat.widget.s0
    public final int o() {
        return 0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        AppCompatSpinner appCompatSpinner = this.f881d;
        appCompatSpinner.setSelection(i3);
        if (appCompatSpinner.getOnItemClickListener() != null) {
            appCompatSpinner.performItemClick(null, i3, this.f879b.getItemId(i3));
        }
        dismiss();
    }

    @Override // androidx.appcompat.widget.s0
    public final CharSequence p() {
        return this.f880c;
    }

    @Override // androidx.appcompat.widget.s0
    public final void q(ListAdapter listAdapter) {
        this.f879b = (n0) listAdapter;
    }
}
