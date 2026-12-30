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
public final class ActivityDeviceFindBinding implements a {
    public final ConstraintLayout clControl;
    public final ConstraintLayout clLocation;
    public final ConstraintLayout clNearFind;
    public final ConstraintLayout clRemoteFind;
    public final ImageView ivArrow;
    public final ImageView ivLocation;
    public final ImageView ivNearFind;
    public final ImageView ivPositioning;
    public final ImageView ivRemoteFind;
    private final ConstraintLayout rootView;
    public final Switch swNearFind;
    public final ConstraintLayout titleBar;
    public final TextView tvDistance;
    public final TextView tvLocation;
    public final TextView tvNearFind;
    public final TextView tvRemoteFind;
    public final TextView tvTime;
    public final TextView tvTitle;
    public final TextView tvTitleLocation;

    private ActivityDeviceFindBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, Switch r11, ConstraintLayout constraintLayout6, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.rootView = constraintLayout;
        this.clControl = constraintLayout2;
        this.clLocation = constraintLayout3;
        this.clNearFind = constraintLayout4;
        this.clRemoteFind = constraintLayout5;
        this.ivArrow = imageView;
        this.ivLocation = imageView2;
        this.ivNearFind = imageView3;
        this.ivPositioning = imageView4;
        this.ivRemoteFind = imageView5;
        this.swNearFind = r11;
        this.titleBar = constraintLayout6;
        this.tvDistance = textView;
        this.tvLocation = textView2;
        this.tvNearFind = textView3;
        this.tvRemoteFind = textView4;
        this.tvTime = textView5;
        this.tvTitle = textView6;
        this.tvTitleLocation = textView7;
    }

    public static ActivityDeviceFindBinding bind(View view) {
        int i3 = R.id.cl_control;
        ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
        if (constraintLayout != null) {
            i3 = R.id.cl_location;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) e.g(view, i3);
            if (constraintLayout2 != null) {
                i3 = R.id.cl_near_find;
                ConstraintLayout constraintLayout3 = (ConstraintLayout) e.g(view, i3);
                if (constraintLayout3 != null) {
                    i3 = R.id.cl_remote_find;
                    ConstraintLayout constraintLayout4 = (ConstraintLayout) e.g(view, i3);
                    if (constraintLayout4 != null) {
                        i3 = R.id.iv_arrow;
                        ImageView imageView = (ImageView) e.g(view, i3);
                        if (imageView != null) {
                            i3 = R.id.iv_location;
                            ImageView imageView2 = (ImageView) e.g(view, i3);
                            if (imageView2 != null) {
                                i3 = R.id.iv_near_find;
                                ImageView imageView3 = (ImageView) e.g(view, i3);
                                if (imageView3 != null) {
                                    i3 = R.id.iv_positioning;
                                    ImageView imageView4 = (ImageView) e.g(view, i3);
                                    if (imageView4 != null) {
                                        i3 = R.id.iv_remote_find;
                                        ImageView imageView5 = (ImageView) e.g(view, i3);
                                        if (imageView5 != null) {
                                            i3 = R.id.sw_near_find;
                                            Switch r14 = (Switch) e.g(view, i3);
                                            if (r14 != null) {
                                                i3 = R.id.title_bar;
                                                ConstraintLayout constraintLayout5 = (ConstraintLayout) e.g(view, i3);
                                                if (constraintLayout5 != null) {
                                                    i3 = R.id.tv_distance;
                                                    TextView textView = (TextView) e.g(view, i3);
                                                    if (textView != null) {
                                                        i3 = R.id.tv_location;
                                                        TextView textView2 = (TextView) e.g(view, i3);
                                                        if (textView2 != null) {
                                                            i3 = R.id.tv_near_find;
                                                            TextView textView3 = (TextView) e.g(view, i3);
                                                            if (textView3 != null) {
                                                                i3 = R.id.tv_remote_find;
                                                                TextView textView4 = (TextView) e.g(view, i3);
                                                                if (textView4 != null) {
                                                                    i3 = R.id.tv_time;
                                                                    TextView textView5 = (TextView) e.g(view, i3);
                                                                    if (textView5 != null) {
                                                                        i3 = R.id.tv_title;
                                                                        TextView textView6 = (TextView) e.g(view, i3);
                                                                        if (textView6 != null) {
                                                                            i3 = R.id.tv_title_location;
                                                                            TextView textView7 = (TextView) e.g(view, i3);
                                                                            if (textView7 != null) {
                                                                                return new ActivityDeviceFindBinding((ConstraintLayout) view, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, imageView, imageView2, imageView3, imageView4, imageView5, r14, constraintLayout5, textView, textView2, textView3, textView4, textView5, textView6, textView7);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static ActivityDeviceFindBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityDeviceFindBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_device_find, viewGroup, false);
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
