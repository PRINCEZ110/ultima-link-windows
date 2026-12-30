package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityDualConnectionBinding implements a {
    public final ImageView icDoubleDevice;
    public final ImageView ivArrow;
    public final ConstraintLayout meDoubleDevice2;
    private final ConstraintLayout rootView;
    public final Switch swGameMode;
    public final ConstraintLayout titleBar;
    public final TextView tvIcDoubleDevice;
    public final TextView tvTitle;

    private ActivityDualConnectionBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout2, Switch r6, ConstraintLayout constraintLayout3, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.icDoubleDevice = imageView;
        this.ivArrow = imageView2;
        this.meDoubleDevice2 = constraintLayout2;
        this.swGameMode = r6;
        this.titleBar = constraintLayout3;
        this.tvIcDoubleDevice = textView;
        this.tvTitle = textView2;
    }

    public static ActivityDualConnectionBinding bind(View view) {
        int i3 = R.id.ic_doubleDevice;
        ImageView imageView = (ImageView) e.g(view, i3);
        if (imageView != null) {
            i3 = R.id.iv_arrow;
            ImageView imageView2 = (ImageView) e.g(view, i3);
            if (imageView2 != null) {
                i3 = R.id.me_doubleDevice2;
                ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
                if (constraintLayout != null) {
                    i3 = R.id.sw_game_mode;
                    Switch r7 = (Switch) e.g(view, i3);
                    if (r7 != null) {
                        i3 = R.id.title_bar;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) e.g(view, i3);
                        if (constraintLayout2 != null) {
                            i3 = R.id.tv_ic_doubleDevice;
                            TextView textView = (TextView) e.g(view, i3);
                            if (textView != null) {
                                i3 = R.id.tv_title;
                                TextView textView2 = (TextView) e.g(view, i3);
                                if (textView2 != null) {
                                    return new ActivityDualConnectionBinding((ConstraintLayout) view, imageView, imageView2, constraintLayout, r7, constraintLayout2, textView, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static ActivityDualConnectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityDualConnectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_dual_connection, viewGroup, false);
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
