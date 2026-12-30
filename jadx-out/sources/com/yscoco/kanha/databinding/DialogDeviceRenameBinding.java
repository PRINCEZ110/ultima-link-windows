package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class DialogDeviceRenameBinding implements a {
    public final ConstraintLayout msgHeaderContainer;
    private final ConstraintLayout rootView;
    public final TextView tvCancel;
    public final EditText tvMsg;
    public final TextView tvMsgTitle;
    public final TextView tvOk;
    public final View viewHeightLine;
    public final View viewWidthLine;

    private DialogDeviceRenameBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, EditText editText, TextView textView2, TextView textView3, View view, View view2) {
        this.rootView = constraintLayout;
        this.msgHeaderContainer = constraintLayout2;
        this.tvCancel = textView;
        this.tvMsg = editText;
        this.tvMsgTitle = textView2;
        this.tvOk = textView3;
        this.viewHeightLine = view;
        this.viewWidthLine = view2;
    }

    public static DialogDeviceRenameBinding bind(View view) {
        View viewG;
        View viewG2;
        int i3 = R.id.msg_header_container;
        ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
        if (constraintLayout != null) {
            i3 = R.id.tv_cancel;
            TextView textView = (TextView) e.g(view, i3);
            if (textView != null) {
                i3 = R.id.tv_msg;
                EditText editText = (EditText) e.g(view, i3);
                if (editText != null) {
                    i3 = R.id.tv_msg_title;
                    TextView textView2 = (TextView) e.g(view, i3);
                    if (textView2 != null) {
                        i3 = R.id.tv_ok;
                        TextView textView3 = (TextView) e.g(view, i3);
                        if (textView3 != null && (viewG = e.g(view, (i3 = R.id.view_height_line))) != null && (viewG2 = e.g(view, (i3 = R.id.view_width_line))) != null) {
                            return new DialogDeviceRenameBinding((ConstraintLayout) view, constraintLayout, textView, editText, textView2, textView3, viewG, viewG2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static DialogDeviceRenameBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogDeviceRenameBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_device_rename, viewGroup, false);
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
