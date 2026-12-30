package com.yscoco.kanha.ui.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.o;
import b1.b;
import com.yscoco.kanha.databinding.DialogLoadingBinding;
import com.yscoco.lib.util.AnimUtil;

/* JADX INFO: loaded from: classes.dex */
public class LoadingDialogFragment extends o {
    private final DismissTask dismissTask = new DismissTask(this, 0);
    private long dismissTime;
    private Handler handler;

    public class DismissTask implements Runnable {
        public /* synthetic */ DismissTask(LoadingDialogFragment loadingDialogFragment, int i3) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            LoadingDialogFragment.this.dismiss();
        }

        private DismissTask() {
        }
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
        DialogLoadingBinding dialogLoadingBindingInflate = DialogLoadingBinding.inflate(requireActivity().getLayoutInflater());
        AnimUtil.startRotateAnimation(dialogLoadingBindingInflate.ivLoading, 1.0f);
        builder.setView(dialogLoadingBindingInflate.getRoot());
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        alertDialogCreate.getWindow().setDimAmount(0.4f);
        if (this.dismissTime != 0) {
            this.handler.removeCallbacks(this.dismissTask);
            this.handler.postDelayed(this.dismissTask, this.dismissTime);
        }
        return alertDialogCreate;
    }

    public void setDismissTime(long j2) {
        this.dismissTime = j2;
    }
}
