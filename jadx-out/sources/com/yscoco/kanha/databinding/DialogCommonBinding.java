package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class DialogCommonBinding implements a {
    public final ImageView ivMsgIcon;
    public final ConstraintLayout msgHeaderContainer;
    private final ConstraintLayout rootView;
    public final TextView tvCancel;
    public final TextView tvMsg;
    public final TextView tvMsgTitle;
    public final TextView tvOk;
    public final View viewHeightLine;
    public final View viewWidthLine;

    private DialogCommonBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view, View view2) {
        this.rootView = constraintLayout;
        this.ivMsgIcon = imageView;
        this.msgHeaderContainer = constraintLayout2;
        this.tvCancel = textView;
        this.tvMsg = textView2;
        this.tvMsgTitle = textView3;
        this.tvOk = textView4;
        this.viewHeightLine = view;
        this.viewWidthLine = view2;
    }

    public static DialogCommonBinding bind(View view) {
        View viewG;
        View viewG2;
        int i3 = R.id.iv_msg_icon;
        ImageView imageView = (ImageView) e.g(view, i3);
        if (imageView != null) {
            i3 = R.id.msg_header_container;
            ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
            if (constraintLayout != null) {
                i3 = R.id.tv_cancel;
                TextView textView = (TextView) e.g(view, i3);
                if (textView != null) {
                    i3 = R.id.tv_msg;
                    TextView textView2 = (TextView) e.g(view, i3);
                    if (textView2 != null) {
                        i3 = R.id.tv_msg_title;
                        TextView textView3 = (TextView) e.g(view, i3);
                        if (textView3 != null) {
                            i3 = R.id.tv_ok;
                            TextView textView4 = (TextView) e.g(view, i3);
                            if (textView4 != null && (viewG = e.g(view, (i3 = R.id.view_height_line))) != null && (viewG2 = e.g(view, (i3 = R.id.view_width_line))) != null) {
                                return new DialogCommonBinding((ConstraintLayout) view, imageView, constraintLayout, textView, textView2, textView3, textView4, viewG, viewG2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static DialogCommonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogCommonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_common, viewGroup, false);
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
