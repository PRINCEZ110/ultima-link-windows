package com.google.android.material.textfield;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.yscoco.kanha.ui.DeviceScanActivity;
import com.yscoco.kanha.ui.EqActivity;
import com.yscoco.kanha.ui.SplashActivity;
import com.yscoco.kanha.ui.WebActivity;
import com.yscoco.kanha.ui.dialog.DeviceDialogFragment;
import com.yscoco.kanha.ui.dialog.DeviceRenameFragment;
import com.yscoco.kanha.ui.dialog.MapSelectDialogFragment;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4929b;

    public /* synthetic */ a(int i3, Object obj) {
        this.f4928a = i3;
        this.f4929b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4928a) {
            case 0:
                d dVar = (d) this.f4929b;
                EditText editText = dVar.f4937i;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (text != null) {
                        text.clear();
                    }
                    dVar.p();
                    break;
                }
                break;
            case 1:
                ((j) this.f4929b).t();
                break;
            case 2:
                t tVar = (t) this.f4929b;
                EditText editText2 = tVar.f;
                if (editText2 != null) {
                    int selectionEnd = editText2.getSelectionEnd();
                    EditText editText3 = tVar.f;
                    if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                        tVar.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    } else {
                        tVar.f.setTransformationMethod(null);
                    }
                    if (selectionEnd >= 0) {
                        tVar.f.setSelection(selectionEnd);
                    }
                    tVar.p();
                    break;
                }
                break;
            case 3:
                ((DeviceScanActivity) this.f4929b).lambda$initListener$1(view);
                break;
            case 4:
                ((EqActivity) this.f4929b).lambda$initListener$3(view);
                break;
            case 5:
                ((SplashActivity) this.f4929b).lambda$showPolicyDialog$1(view);
                break;
            case 6:
                ((WebActivity) this.f4929b).lambda$initListener$0(view);
                break;
            case 7:
                ((DeviceDialogFragment) this.f4929b).lambda$onCreateDialog$0(view);
                break;
            case 8:
                ((DeviceRenameFragment) this.f4929b).lambda$onCreateDialog$1(view);
                break;
            default:
                ((MapSelectDialogFragment) this.f4929b).lambda$onCreateDialog$0(view);
                break;
        }
    }
}
