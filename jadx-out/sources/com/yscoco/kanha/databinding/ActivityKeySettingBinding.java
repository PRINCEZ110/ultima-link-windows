package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityKeySettingBinding implements a {
    public final ImageView ivArrow;
    public final ImageView ivVpTab;
    public final ImageView reset;
    private final ConstraintLayout rootView;
    public final ConstraintLayout titleBar;
    public final TextView tvTitle;
    public final ViewPager2 vpKeySetting;

    private ActivityKeySettingBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout2, TextView textView, ViewPager2 viewPager2) {
        this.rootView = constraintLayout;
        this.ivArrow = imageView;
        this.ivVpTab = imageView2;
        this.reset = imageView3;
        this.titleBar = constraintLayout2;
        this.tvTitle = textView;
        this.vpKeySetting = viewPager2;
    }

    public static ActivityKeySettingBinding bind(View view) {
        int i3 = R.id.iv_arrow;
        ImageView imageView = (ImageView) e.g(view, i3);
        if (imageView != null) {
            i3 = R.id.iv_vp_tab;
            ImageView imageView2 = (ImageView) e.g(view, i3);
            if (imageView2 != null) {
                i3 = R.id.reset;
                ImageView imageView3 = (ImageView) e.g(view, i3);
                if (imageView3 != null) {
                    i3 = R.id.title_bar;
                    ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
                    if (constraintLayout != null) {
                        i3 = R.id.tv_title;
                        TextView textView = (TextView) e.g(view, i3);
                        if (textView != null) {
                            i3 = R.id.vp_key_setting;
                            ViewPager2 viewPager2 = (ViewPager2) e.g(view, i3);
                            if (viewPager2 != null) {
                                return new ActivityKeySettingBinding((ConstraintLayout) view, imageView, imageView2, imageView3, constraintLayout, textView, viewPager2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static ActivityKeySettingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityKeySettingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_key_setting, viewGroup, false);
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
