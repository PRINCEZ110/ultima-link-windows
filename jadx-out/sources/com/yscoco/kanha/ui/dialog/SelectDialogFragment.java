package com.yscoco.kanha.ui.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.o;
import b1.b;
import com.yscoco.kanha.databinding.DialogChooseMapBinding;

/* JADX INFO: loaded from: classes.dex */
public class SelectDialogFragment extends o {
    @Override // androidx.lifecycle.i
    public b getDefaultViewModelCreationExtras() {
        return b1.a.f2580b;
    }

    @Override // androidx.fragment.app.o
    public Dialog onCreateDialog(Bundle bundle) {
        new AlertDialog.Builder(requireActivity());
        DialogChooseMapBinding.inflate(requireActivity().getLayoutInflater());
        return null;
    }
}
