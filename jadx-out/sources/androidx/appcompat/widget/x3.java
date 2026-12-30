package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import android.view.Window;
import com.bluetrum.fota.OtaConstants;

/* JADX INFO: loaded from: classes.dex */
public final class x3 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j.a f991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z3 f992b;

    public x3(z3 z3Var) {
        this.f992b = z3Var;
        Context context = z3Var.f1022a.getContext();
        CharSequence charSequence = z3Var.f1028h;
        j.a aVar = new j.a();
        aVar.f8689e = OtaConstants.DEFAULT_BLOCK_SIZE;
        aVar.f8690g = OtaConstants.DEFAULT_BLOCK_SIZE;
        aVar.f8695l = null;
        aVar.m = null;
        aVar.f8696n = false;
        aVar.f8697o = false;
        aVar.f8698p = 16;
        aVar.f8692i = context;
        aVar.f8685a = charSequence;
        this.f991a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        z3 z3Var = this.f992b;
        Window.Callback callback = z3Var.f1031k;
        if (callback == null || !z3Var.f1032l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f991a);
    }
}
