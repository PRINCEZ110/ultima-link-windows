package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;
import com.yscoco.kanha.util.ProgressButton;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityOtaUpgradeBinding implements a {
    public final ProgressButton dateUpdate;
    public final ImageView ivArrow;
    public final ImageView otaLogo;
    private final ConstraintLayout rootView;
    public final TextView textView5;
    public final TextView textView6;
    public final TextView textView8;
    public final TextView textView9;
    public final TextView textview1;
    public final TextView textview2;
    public final TextView textview3;
    public final TextView textview4;
    public final TextView textview7;
    public final ConstraintLayout titleBar;
    public final TextView tvTitle;

    private ActivityOtaUpgradeBinding(ConstraintLayout constraintLayout, ProgressButton progressButton, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, ConstraintLayout constraintLayout2, TextView textView10) {
        this.rootView = constraintLayout;
        this.dateUpdate = progressButton;
        this.ivArrow = imageView;
        this.otaLogo = imageView2;
        this.textView5 = textView;
        this.textView6 = textView2;
        this.textView8 = textView3;
        this.textView9 = textView4;
        this.textview1 = textView5;
        this.textview2 = textView6;
        this.textview3 = textView7;
        this.textview4 = textView8;
        this.textview7 = textView9;
        this.titleBar = constraintLayout2;
        this.tvTitle = textView10;
    }

    public static ActivityOtaUpgradeBinding bind(View view) {
        int i3 = R.id.date_update;
        ProgressButton progressButton = (ProgressButton) e.g(view, i3);
        if (progressButton != null) {
            i3 = R.id.iv_arrow;
            ImageView imageView = (ImageView) e.g(view, i3);
            if (imageView != null) {
                i3 = R.id.ota_logo;
                ImageView imageView2 = (ImageView) e.g(view, i3);
                if (imageView2 != null) {
                    i3 = R.id.textView5;
                    TextView textView = (TextView) e.g(view, i3);
                    if (textView != null) {
                        i3 = R.id.textView6;
                        TextView textView2 = (TextView) e.g(view, i3);
                        if (textView2 != null) {
                            i3 = R.id.textView8;
                            TextView textView3 = (TextView) e.g(view, i3);
                            if (textView3 != null) {
                                i3 = R.id.textView9;
                                TextView textView4 = (TextView) e.g(view, i3);
                                if (textView4 != null) {
                                    i3 = R.id.textview1;
                                    TextView textView5 = (TextView) e.g(view, i3);
                                    if (textView5 != null) {
                                        i3 = R.id.textview2;
                                        TextView textView6 = (TextView) e.g(view, i3);
                                        if (textView6 != null) {
                                            i3 = R.id.textview3;
                                            TextView textView7 = (TextView) e.g(view, i3);
                                            if (textView7 != null) {
                                                i3 = R.id.textview4;
                                                TextView textView8 = (TextView) e.g(view, i3);
                                                if (textView8 != null) {
                                                    i3 = R.id.textview7;
                                                    TextView textView9 = (TextView) e.g(view, i3);
                                                    if (textView9 != null) {
                                                        i3 = R.id.title_bar;
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
                                                        if (constraintLayout != null) {
                                                            i3 = R.id.tv_title;
                                                            TextView textView10 = (TextView) e.g(view, i3);
                                                            if (textView10 != null) {
                                                                return new ActivityOtaUpgradeBinding((ConstraintLayout) view, progressButton, imageView, imageView2, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, constraintLayout, textView10);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static ActivityOtaUpgradeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityOtaUpgradeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_ota_upgrade, viewGroup, false);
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
