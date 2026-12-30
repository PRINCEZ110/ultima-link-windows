package com.github.gzuliyujiang.wheelpicker;

import com.github.gzuliyujiang.dialog.ModalDialog;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class OptionPicker extends ModalDialog {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f3277c;

    @Override // com.github.gzuliyujiang.dialog.BaseDialog
    public final void d() {
        List list = this.f3277c;
        if (list == null || list.size() == 0) {
            this.f3277c = g();
        }
        throw null;
    }

    @Override // com.github.gzuliyujiang.dialog.ModalDialog
    public final void f() {
    }

    public List g() {
        return null;
    }
}
