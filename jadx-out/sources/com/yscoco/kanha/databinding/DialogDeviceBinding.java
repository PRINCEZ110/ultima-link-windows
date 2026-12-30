package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class DialogDeviceBinding implements a {
    public final ImageView ivDeviceContent;
    public final LinearLayout llConnect;
    private final ConstraintLayout rootView;
    public final LinearLayout slDevice;
    public final ImageView tvCancel;
    public final TextView tvConnect;
    public final TextView tvTitle;

    private DialogDeviceBinding(ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView2, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.ivDeviceContent = imageView;
        this.llConnect = linearLayout;
        this.slDevice = linearLayout2;
        this.tvCancel = imageView2;
        this.tvConnect = textView;
        this.tvTitle = textView2;
    }

    public static DialogDeviceBinding bind(View view) {
        int i3 = R.id.iv_device_content;
        ImageView imageView = (ImageView) e.g(view, i3);
        if (imageView != null) {
            i3 = R.id.ll_connect;
            LinearLayout linearLayout = (LinearLayout) e.g(view, i3);
            if (linearLayout != null) {
                i3 = R.id.sl_device;
                LinearLayout linearLayout2 = (LinearLayout) e.g(view, i3);
                if (linearLayout2 != null) {
                    i3 = R.id.tv_cancel;
                    ImageView imageView2 = (ImageView) e.g(view, i3);
                    if (imageView2 != null) {
                        i3 = R.id.tv_connect;
                        TextView textView = (TextView) e.g(view, i3);
                        if (textView != null) {
                            i3 = R.id.tv_title;
                            TextView textView2 = (TextView) e.g(view, i3);
                            if (textView2 != null) {
                                return new DialogDeviceBinding((ConstraintLayout) view, imageView, linearLayout, linearLayout2, imageView2, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static DialogDeviceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogDeviceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_device, viewGroup, false);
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
