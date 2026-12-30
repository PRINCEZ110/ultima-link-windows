package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityEqBinding implements a {
    public final ConstraintLayout Custom;
    public final ConstraintLayout clEq;
    public final ImageView eqRest;
    public final ViewEqAdjustBinding icEqAdjust;
    public final ImageView ivArrow;
    public final LinearLayout llReset;
    public final ConstraintLayout presets;
    public final RecyclerView recyclerViewCustom;
    public final RecyclerView recyclerViewPreset;
    private final ConstraintLayout rootView;
    public final ConstraintLayout titleBar;
    public final TextView tvCustom;
    public final TextView tvCustom2;
    public final TextView tvPresent;
    public final TextView tvPresent2;
    public final TextView tvReset2;
    public final TextView tvTitle;
    public final View viewLine2;

    private ActivityEqBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ImageView imageView, ViewEqAdjustBinding viewEqAdjustBinding, ImageView imageView2, LinearLayout linearLayout, ConstraintLayout constraintLayout4, RecyclerView recyclerView, RecyclerView recyclerView2, ConstraintLayout constraintLayout5, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view) {
        this.rootView = constraintLayout;
        this.Custom = constraintLayout2;
        this.clEq = constraintLayout3;
        this.eqRest = imageView;
        this.icEqAdjust = viewEqAdjustBinding;
        this.ivArrow = imageView2;
        this.llReset = linearLayout;
        this.presets = constraintLayout4;
        this.recyclerViewCustom = recyclerView;
        this.recyclerViewPreset = recyclerView2;
        this.titleBar = constraintLayout5;
        this.tvCustom = textView;
        this.tvCustom2 = textView2;
        this.tvPresent = textView3;
        this.tvPresent2 = textView4;
        this.tvReset2 = textView5;
        this.tvTitle = textView6;
        this.viewLine2 = view;
    }

    public static ActivityEqBinding bind(View view) {
        View viewG;
        View viewG2;
        int i3 = R.id.Custom;
        ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
        if (constraintLayout != null) {
            i3 = R.id.cl_eq;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) e.g(view, i3);
            if (constraintLayout2 != null) {
                i3 = R.id.eq_rest;
                ImageView imageView = (ImageView) e.g(view, i3);
                if (imageView != null && (viewG = e.g(view, (i3 = R.id.ic_eq_adjust))) != null) {
                    ViewEqAdjustBinding viewEqAdjustBindingBind = ViewEqAdjustBinding.bind(viewG);
                    i3 = R.id.iv_arrow;
                    ImageView imageView2 = (ImageView) e.g(view, i3);
                    if (imageView2 != null) {
                        i3 = R.id.ll_reset;
                        LinearLayout linearLayout = (LinearLayout) e.g(view, i3);
                        if (linearLayout != null) {
                            i3 = R.id.presets;
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) e.g(view, i3);
                            if (constraintLayout3 != null) {
                                i3 = R.id.recycler_view_Custom;
                                RecyclerView recyclerView = (RecyclerView) e.g(view, i3);
                                if (recyclerView != null) {
                                    i3 = R.id.recycler_view_preset;
                                    RecyclerView recyclerView2 = (RecyclerView) e.g(view, i3);
                                    if (recyclerView2 != null) {
                                        i3 = R.id.title_bar;
                                        ConstraintLayout constraintLayout4 = (ConstraintLayout) e.g(view, i3);
                                        if (constraintLayout4 != null) {
                                            i3 = R.id.tv_Custom;
                                            TextView textView = (TextView) e.g(view, i3);
                                            if (textView != null) {
                                                i3 = R.id.tv_Custom2;
                                                TextView textView2 = (TextView) e.g(view, i3);
                                                if (textView2 != null) {
                                                    i3 = R.id.tv_present;
                                                    TextView textView3 = (TextView) e.g(view, i3);
                                                    if (textView3 != null) {
                                                        i3 = R.id.tv_present2;
                                                        TextView textView4 = (TextView) e.g(view, i3);
                                                        if (textView4 != null) {
                                                            i3 = R.id.tv_reset2;
                                                            TextView textView5 = (TextView) e.g(view, i3);
                                                            if (textView5 != null) {
                                                                i3 = R.id.tv_title;
                                                                TextView textView6 = (TextView) e.g(view, i3);
                                                                if (textView6 != null && (viewG2 = e.g(view, (i3 = R.id.view_line2))) != null) {
                                                                    return new ActivityEqBinding((ConstraintLayout) view, constraintLayout, constraintLayout2, imageView, viewEqAdjustBindingBind, imageView2, linearLayout, constraintLayout3, recyclerView, recyclerView2, constraintLayout4, textView, textView2, textView3, textView4, textView5, textView6, viewG2);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static ActivityEqBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityEqBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_eq, viewGroup, false);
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
