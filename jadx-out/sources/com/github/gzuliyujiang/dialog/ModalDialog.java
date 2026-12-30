package com.github.gzuliyujiang.dialog;

import android.view.View;
import android.widget.LinearLayout;
import com.yscoco.kanha.R;
import p2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class ModalDialog extends BottomDialog implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f3276b;

    @Override // com.github.gzuliyujiang.dialog.BaseDialog
    public final View c() {
        LinearLayout linearLayout = new LinearLayout(null);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, 0, 0, 0);
        int i3 = c.f9799a;
        View viewInflate = View.inflate(null, R.layout.dialog_header_style_default, null);
        this.f3276b = viewInflate;
        if (viewInflate == null) {
            View view = new View(null);
            this.f3276b = view;
            view.setLayoutParams(new LinearLayout.LayoutParams(0, 0));
        }
        linearLayout.addView(this.f3276b);
        new View(null);
        throw null;
    }

    @Override // com.github.gzuliyujiang.dialog.BottomDialog
    public final void e() {
        int i3 = c.f9799a;
    }

    public abstract void f();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == R.id.dialog_modal_cancel) {
            dismiss();
        } else if (id == R.id.dialog_modal_ok) {
            f();
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i3) {
        super.setTitle(i3);
    }
}
