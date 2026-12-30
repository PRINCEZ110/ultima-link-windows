package com.yscoco.kanha.ui.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.o;
import b1.b;
import com.yscoco.kanha.databinding.DialogChooseMapBinding;

/* JADX INFO: loaded from: classes.dex */
public class MapSelectDialogFragment extends o {
    private static final String TAG = "MapSelectDialogFragment";
    private double latitude;
    private double longitude;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateDialog$0(View view) {
        dismiss();
    }

    @Override // androidx.lifecycle.i
    public b getDefaultViewModelCreationExtras() {
        return b1.a.f2580b;
    }

    @Override // androidx.fragment.app.o
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        DialogChooseMapBinding dialogChooseMapBindingInflate = DialogChooseMapBinding.inflate(requireActivity().getLayoutInflater());
        dialogChooseMapBindingInflate.tvCancel.setOnClickListener(new com.google.android.material.textfield.a(9, this));
        builder.setView(dialogChooseMapBindingInflate.getRoot());
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCanceledOnTouchOutside(true);
        alertDialogCreate.getWindow().setDimAmount(0.4f);
        return alertDialogCreate;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        if (getDialog() == null || (window = getDialog().getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        requireActivity().getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        attributes.height = -2;
        window.setAttributes(attributes);
    }

    public void setLatitudeAndLongitude(double d3, double d7) {
        this.latitude = d3;
        this.longitude = d7;
    }
}
