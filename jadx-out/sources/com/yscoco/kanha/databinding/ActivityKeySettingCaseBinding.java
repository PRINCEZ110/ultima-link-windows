package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityKeySettingCaseBinding implements a {
    public final ImageView ivArrow;
    public final ImageView ivDot1;
    public final ImageView ivDot2;
    public final ImageView ivDot3;
    public final LinearLayout llDotsIndicator;
    public final ImageView reset;
    private final ConstraintLayout rootView;
    public final ConstraintLayout titleBar;
    public final TextView tvTitle;
    public final ViewPager2 vpKeySetting;

    private ActivityKeySettingCaseBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, ImageView imageView5, ConstraintLayout constraintLayout2, TextView textView, ViewPager2 viewPager2) {
        this.rootView = constraintLayout;
        this.ivArrow = imageView;
        this.ivDot1 = imageView2;
        this.ivDot2 = imageView3;
        this.ivDot3 = imageView4;
        this.llDotsIndicator = linearLayout;
        this.reset = imageView5;
        this.titleBar = constraintLayout2;
        this.tvTitle = textView;
        this.vpKeySetting = viewPager2;
    }

    public static ActivityKeySettingCaseBinding bind(View view) {
        int i3 = R.id.iv_arrow;
        ImageView imageView = (ImageView) e.g(view, i3);
        if (imageView != null) {
            i3 = R.id.iv_dot_1;
            ImageView imageView2 = (ImageView) e.g(view, i3);
            if (imageView2 != null) {
                i3 = R.id.iv_dot_2;
                ImageView imageView3 = (ImageView) e.g(view, i3);
                if (imageView3 != null) {
                    i3 = R.id.iv_dot_3;
                    ImageView imageView4 = (ImageView) e.g(view, i3);
                    if (imageView4 != null) {
                        i3 = R.id.ll_dots_indicator;
                        LinearLayout linearLayout = (LinearLayout) e.g(view, i3);
                        if (linearLayout != null) {
                            i3 = R.id.reset;
                            ImageView imageView5 = (ImageView) e.g(view, i3);
                            if (imageView5 != null) {
                                i3 = R.id.title_bar;
                                ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
                                if (constraintLayout != null) {
                                    i3 = R.id.tv_title;
                                    TextView textView = (TextView) e.g(view, i3);
                                    if (textView != null) {
                                        i3 = R.id.vp_key_setting;
                                        ViewPager2 viewPager2 = (ViewPager2) e.g(view, i3);
                                        if (viewPager2 != null) {
                                            return new ActivityKeySettingCaseBinding((ConstraintLayout) view, imageView, imageView2, imageView3, imageView4, linearLayout, imageView5, constraintLayout, textView, viewPager2);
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

    public static ActivityKeySettingCaseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityKeySettingCaseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_key_setting_case, viewGroup, false);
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
