package com.yscoco.kanha.ui.dialog;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.o;
import b1.b;
import com.yscoco.kanha.data.DevicePopInfo;
import com.yscoco.kanha.databinding.DialogDeviceBinding;

/* JADX INFO: loaded from: classes.dex */
public class DeviceDialogFragment extends o {
    private DevicePopInfo devicePopInfo;
    private final DismissTask dismissTask = new DismissTask(this, 0);
    private long dismissTime = 4000;
    private Handler handler;

    public class DismissTask implements Runnable {
        public /* synthetic */ DismissTask(DeviceDialogFragment deviceDialogFragment, int i3) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            DeviceDialogFragment.this.dismiss();
        }

        private DismissTask() {
        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private void initData(DialogDeviceBinding dialogDeviceBinding) {
        DevicePopInfo devicePopInfo = this.devicePopInfo;
        if (devicePopInfo != null) {
            dialogDeviceBinding.tvTitle.setText(devicePopInfo.getDeviceInfo().getDeviceName());
            dialogDeviceBinding.ivDeviceContent.setImageResource(this.devicePopInfo.getProduct().getProductImage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateDialog$0(View view) {
        dismiss();
    }

    @Override // androidx.fragment.app.o
    public void dismiss() {
        super.dismiss();
        this.handler.removeCallbacks(this.dismissTask);
    }

    @Override // androidx.lifecycle.i
    public b getDefaultViewModelCreationExtras() {
        return b1.a.f2580b;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.handler = new Handler();
    }

    @Override // androidx.fragment.app.o
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        DialogDeviceBinding dialogDeviceBindingInflate = DialogDeviceBinding.inflate(requireActivity().getLayoutInflater());
        builder.setView(dialogDeviceBindingInflate.getRoot());
        dialogDeviceBindingInflate.tvCancel.setOnClickListener(new com.google.android.material.textfield.a(7, this));
        initData(dialogDeviceBindingInflate);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCanceledOnTouchOutside(true);
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.clearFlags(2);
            window.setDimAmount(0.0f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
        }
        if (this.dismissTime != 0) {
            this.handler.removeCallbacks(this.dismissTask);
            this.handler.postDelayed(this.dismissTask, this.dismissTime);
        }
        return alertDialogCreate;
    }

    public void setDevicePopInfo(DevicePopInfo devicePopInfo) {
        this.devicePopInfo = devicePopInfo;
    }
}
