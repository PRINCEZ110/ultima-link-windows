package com.yscoco.kanha.ui.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.o;
import b1.b;
import com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout;
import com.yscoco.kanha.R;
import com.yscoco.kanha.databinding.DialogPickerBinding;
import com.yscoco.kanha.ui.k;
import com.yscoco.lib.util.DisplayUtil;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PickerDialogFragment extends o {
    private static final String TAG = "PickerDialogFragment";
    private List<?> data;
    private int defaultPosition;
    private OnSelectedListener listener;

    public interface OnSelectedListener {
        void onSelected(int i3, String str);
    }

    private void initPickerStyle(BaseWheelLayout baseWheelLayout) {
        baseWheelLayout.setIndicatorEnabled(false);
        baseWheelLayout.setCurtainEnabled(true);
        baseWheelLayout.setAtmosphericEnabled(true);
        baseWheelLayout.setCurtainColor(getContext().getColor(R.color.picker_selected_item_bg_color));
        baseWheelLayout.setCurtainCorner(1);
        baseWheelLayout.setCurtainRadius(DisplayUtil.dpToPx(getContext(), 5.0f));
        baseWheelLayout.setVisibleItemCount(3);
        baseWheelLayout.setSelectedTextBold(false);
        baseWheelLayout.setSelectedTextColor(getContext().getColor(R.color.text_color));
        baseWheelLayout.setTextColor(getContext().getColor(R.color.text_color));
        baseWheelLayout.setSelectedTextSize(DisplayUtil.spToPx(getContext(), 17.0f));
        baseWheelLayout.setTextSize(DisplayUtil.spToPx(getContext(), 15.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateDialog$0(DialogPickerBinding dialogPickerBinding, View view) {
        dismiss();
        OnSelectedListener onSelectedListener = this.listener;
        if (onSelectedListener == null) {
            return;
        }
        onSelectedListener.onSelected(dialogPickerBinding.wheelOption.getWheelView().getCurrentPosition(), (String) dialogPickerBinding.wheelOption.getWheelView().getCurrentItem());
    }

    @Override // androidx.lifecycle.i
    public b getDefaultViewModelCreationExtras() {
        return b1.a.f2580b;
    }

    @Override // androidx.fragment.app.o
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        DialogPickerBinding dialogPickerBindingInflate = DialogPickerBinding.inflate(requireActivity().getLayoutInflater());
        builder.setView(dialogPickerBindingInflate.getRoot());
        initPickerStyle(dialogPickerBindingInflate.wheelOption);
        List<?> list = this.data;
        if (list != null) {
            dialogPickerBindingInflate.wheelOption.setData(list);
        }
        dialogPickerBindingInflate.wheelOption.setDefaultPosition(this.defaultPosition);
        dialogPickerBindingInflate.tvOk.setOnClickListener(new k(4, this, dialogPickerBindingInflate));
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCanceledOnTouchOutside(true);
        alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        alertDialogCreate.getWindow().setDimAmount(0.4f);
        return alertDialogCreate;
    }

    public void setData(List<String> list) {
        if (list == null) {
            return;
        }
        this.data = list;
    }

    public void setDefaultPosition(int i3) {
        this.defaultPosition = i3;
    }

    public void setSelectedListener(OnSelectedListener onSelectedListener) {
        if (onSelectedListener == null) {
            return;
        }
        this.listener = onSelectedListener;
    }
}
