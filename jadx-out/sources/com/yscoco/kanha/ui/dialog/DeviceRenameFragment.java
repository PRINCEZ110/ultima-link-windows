package com.yscoco.kanha.ui.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import androidx.fragment.app.o;
import b1.b;
import com.yscoco.kanha.databinding.DialogDeviceRenameBinding;
import com.yscoco.kanha.ui.k;
import com.yscoco.lib.util.StringUtil;

/* JADX INFO: loaded from: classes.dex */
public class DeviceRenameFragment extends o {
    private String lastDeviceName;
    private OnDialogClick onDialogClick;

    public interface OnDialogClick {
        void onCancel();

        void onConfirm(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateDialog$0(DialogDeviceRenameBinding dialogDeviceRenameBinding, View view) {
        dismiss();
        OnDialogClick onDialogClick = this.onDialogClick;
        if (onDialogClick == null) {
            return;
        }
        onDialogClick.onConfirm(dialogDeviceRenameBinding.tvMsg.getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateDialog$1(View view) {
        dismiss();
        OnDialogClick onDialogClick = this.onDialogClick;
        if (onDialogClick == null) {
            return;
        }
        onDialogClick.onCancel();
    }

    @Override // androidx.lifecycle.i
    public b getDefaultViewModelCreationExtras() {
        return b1.a.f2580b;
    }

    @Override // androidx.fragment.app.o
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        DialogDeviceRenameBinding dialogDeviceRenameBindingInflate = DialogDeviceRenameBinding.inflate(requireActivity().getLayoutInflater());
        if (!StringUtil.isNullOrEmpty(this.lastDeviceName)) {
            dialogDeviceRenameBindingInflate.tvMsg.setText(this.lastDeviceName);
        }
        builder.setView(dialogDeviceRenameBindingInflate.getRoot());
        dialogDeviceRenameBindingInflate.tvMsg.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        dialogDeviceRenameBindingInflate.tvOk.setOnClickListener(new k(3, this, dialogDeviceRenameBindingInflate));
        dialogDeviceRenameBindingInflate.tvCancel.setOnClickListener(new com.google.android.material.textfield.a(8, this));
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        alertDialogCreate.getWindow().setDimAmount(0.4f);
        return alertDialogCreate;
    }

    public void setLastDeviceName(String str) {
        this.lastDeviceName = str;
    }

    public void setOnDialogClick(OnDialogClick onDialogClick) {
        this.onDialogClick = onDialogClick;
    }
}
