package z2;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.o;

/* JADX INFO: loaded from: classes.dex */
public class f extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Dialog f11145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DialogInterface.OnCancelListener f11146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AlertDialog f11147c;

    @Override // androidx.fragment.app.o, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f11146b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.o
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f11145a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f11147c == null) {
            Context context = getContext();
            c3.m.d(context);
            this.f11147c = new AlertDialog.Builder(context).create();
        }
        return this.f11147c;
    }
}
