package com.yscoco.kanha.ui.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.o;
import b1.b;
import com.yscoco.kanha.R;
import com.yscoco.kanha.databinding.DialogCommonBinding;
import com.yscoco.lib.util.StringUtil;

/* JADX INFO: loaded from: classes.dex */
public class MsgDialogFragment extends o {
    private int iconResId;
    private OnDialogClick onDialogClick;
    private String title = "";
    private String msg = "";
    private String confirmText = "";
    private boolean isShowCancel = true;

    public interface OnDialogClick {
        void onCancel();

        void onConfirm();
    }

    private void initCommonStyle(AlertDialog.Builder builder) {
        DialogCommonBinding dialogCommonBindingInflate = DialogCommonBinding.inflate(requireActivity().getLayoutInflater());
        builder.setView(dialogCommonBindingInflate.getRoot());
        dialogCommonBindingInflate.tvMsgTitle.setText(this.title);
        dialogCommonBindingInflate.tvMsg.setText(this.msg);
        if (!StringUtil.isNullOrEmpty(this.confirmText)) {
            dialogCommonBindingInflate.tvOk.setText(this.confirmText);
        }
        if (this.iconResId != 0) {
            dialogCommonBindingInflate.ivMsgIcon.setVisibility(0);
            dialogCommonBindingInflate.tvMsgTitle.setVisibility(8);
            dialogCommonBindingInflate.ivMsgIcon.setImageResource(this.iconResId);
        } else {
            dialogCommonBindingInflate.ivMsgIcon.setVisibility(8);
            dialogCommonBindingInflate.tvMsgTitle.setVisibility(0);
        }
        if (this.isShowCancel) {
            dialogCommonBindingInflate.tvCancel.setVisibility(0);
            dialogCommonBindingInflate.viewWidthLine.setVisibility(0);
        } else {
            dialogCommonBindingInflate.tvCancel.setVisibility(8);
            dialogCommonBindingInflate.viewWidthLine.setVisibility(4);
        }
        final int i3 = 0;
        dialogCommonBindingInflate.tvOk.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.dialog.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MsgDialogFragment f8210b;

            {
                this.f8210b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        this.f8210b.lambda$initCommonStyle$0(view);
                        break;
                    default:
                        this.f8210b.lambda$initCommonStyle$1(view);
                        break;
                }
            }
        });
        final int i6 = 1;
        dialogCommonBindingInflate.tvCancel.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.dialog.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MsgDialogFragment f8210b;

            {
                this.f8210b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i6) {
                    case 0:
                        this.f8210b.lambda$initCommonStyle$0(view);
                        break;
                    default:
                        this.f8210b.lambda$initCommonStyle$1(view);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initCommonStyle$0(View view) {
        dismiss();
        OnDialogClick onDialogClick = this.onDialogClick;
        if (onDialogClick == null) {
            return;
        }
        onDialogClick.onConfirm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initCommonStyle$1(View view) {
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
        initCommonStyle(builder);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        alertDialogCreate.getWindow().setDimAmount(0.4f);
        return alertDialogCreate;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.onDialogClick = null;
        this.iconResId = 0;
        this.isShowCancel = true;
        this.title = "";
        this.msg = "";
        this.confirmText = getString(R.string.yes);
        setCancelable(true);
    }

    public void setConfirmText(String str) {
        this.confirmText = str;
    }

    public void setIconResId(int i3) {
        this.iconResId = i3;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setOnDialogClick(OnDialogClick onDialogClick) {
        this.onDialogClick = onDialogClick;
    }

    public void setShowCancel(boolean z4) {
        this.isShowCancel = z4;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
