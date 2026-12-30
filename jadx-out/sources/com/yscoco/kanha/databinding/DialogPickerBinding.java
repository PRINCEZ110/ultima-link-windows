package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.gzuliyujiang.wheelpicker.widget.OptionWheelLayout;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class DialogPickerBinding implements a {
    private final ConstraintLayout rootView;
    public final TextView tvOk;
    public final View viewHeightLine;
    public final OptionWheelLayout wheelOption;

    private DialogPickerBinding(ConstraintLayout constraintLayout, TextView textView, View view, OptionWheelLayout optionWheelLayout) {
        this.rootView = constraintLayout;
        this.tvOk = textView;
        this.viewHeightLine = view;
        this.wheelOption = optionWheelLayout;
    }

    public static DialogPickerBinding bind(View view) {
        View viewG;
        int i3 = R.id.tv_ok;
        TextView textView = (TextView) e.g(view, i3);
        if (textView != null && (viewG = e.g(view, (i3 = R.id.view_height_line))) != null) {
            i3 = R.id.wheel_option;
            OptionWheelLayout optionWheelLayout = (OptionWheelLayout) e.g(view, i3);
            if (optionWheelLayout != null) {
                return new DialogPickerBinding((ConstraintLayout) view, textView, viewG, optionWheelLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static DialogPickerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogPickerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_picker, viewGroup, false);
        if (z4) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p1.a
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
