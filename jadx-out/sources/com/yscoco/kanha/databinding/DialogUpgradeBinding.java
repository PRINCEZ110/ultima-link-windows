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
public final class DialogUpgradeBinding implements a {
    public final ConstraintLayout clBack;
    public final ConstraintLayout clChoose;
    public final ImageView ivBgUpgrade;
    private final ConstraintLayout rootView;
    public final TextView tvBack;
    public final TextView tvCancel;
    public final TextView tvFirmwareUpgrade;
    public final TextView tvOk;
    public final TextView tvPercent;
    public final TextView tvProgress;
    public final TextView tvTips;
    public final View viewHeightLine;
    public final View viewHeightLine2;
    public final View viewWidthLine;

    private DialogUpgradeBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, View view, View view2, View view3) {
        this.rootView = constraintLayout;
        this.clBack = constraintLayout2;
        this.clChoose = constraintLayout3;
        this.ivBgUpgrade = imageView;
        this.tvBack = textView;
        this.tvCancel = textView2;
        this.tvFirmwareUpgrade = textView3;
        this.tvOk = textView4;
        this.tvPercent = textView5;
        this.tvProgress = textView6;
        this.tvTips = textView7;
        this.viewHeightLine = view;
        this.viewHeightLine2 = view2;
        this.viewWidthLine = view3;
    }

    public static DialogUpgradeBinding bind(View view) {
        View viewG;
        View viewG2;
        View viewG3;
        int i3 = R.id.cl_back;
        ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
        if (constraintLayout != null) {
            i3 = R.id.cl_choose;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) e.g(view, i3);
            if (constraintLayout2 != null) {
                i3 = R.id.iv_bg_upgrade;
                ImageView imageView = (ImageView) e.g(view, i3);
                if (imageView != null) {
                    i3 = R.id.tv_back;
                    TextView textView = (TextView) e.g(view, i3);
                    if (textView != null) {
                        i3 = R.id.tv_cancel;
                        TextView textView2 = (TextView) e.g(view, i3);
                        if (textView2 != null) {
                            i3 = R.id.tv_firmware_upgrade;
                            TextView textView3 = (TextView) e.g(view, i3);
                            if (textView3 != null) {
                                i3 = R.id.tv_ok;
                                TextView textView4 = (TextView) e.g(view, i3);
                                if (textView4 != null) {
                                    i3 = R.id.tv_percent;
                                    TextView textView5 = (TextView) e.g(view, i3);
                                    if (textView5 != null) {
                                        i3 = R.id.tv_progress;
                                        TextView textView6 = (TextView) e.g(view, i3);
                                        if (textView6 != null) {
                                            i3 = R.id.tv_tips;
                                            TextView textView7 = (TextView) e.g(view, i3);
                                            if (textView7 != null && (viewG = e.g(view, (i3 = R.id.view_height_line))) != null && (viewG2 = e.g(view, (i3 = R.id.view_height_line2))) != null && (viewG3 = e.g(view, (i3 = R.id.view_width_line))) != null) {
                                                return new DialogUpgradeBinding((ConstraintLayout) view, constraintLayout, constraintLayout2, imageView, textView, textView2, textView3, textView4, textView5, textView6, textView7, viewG, viewG2, viewG3);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static DialogUpgradeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogUpgradeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_upgrade, viewGroup, false);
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
