package z2;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class a extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Dialog f11132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DialogInterface.OnCancelListener f11133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AlertDialog f11134c;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f11133b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f11132a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f11134c == null) {
            Activity activity = getActivity();
            c3.m.d(activity);
            this.f11134c = new AlertDialog.Builder(activity).create();
        }
        return this.f11134c;
    }
}
