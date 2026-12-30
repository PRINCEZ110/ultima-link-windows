package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentServiceBinding implements a {
    public final AppCompatTextView Instagram;
    public final LinearLayout facebook;
    public final AppCompatTextView facebook2;
    public final ImageView ivServiceChat;
    public final ImageView ivServiceEmail;
    public final ImageView ivServicePhone;
    public final ConstraintLayout llServiceChat;
    public final ConstraintLayout llServiceEmail;
    public final ConstraintLayout llServicePhone;
    private final ConstraintLayout rootView;
    public final TextView tvServiceChat1;
    public final TextView tvServiceEmail1;
    public final TextView tvServicePhone1;
    public final TextView tvServicePhone2;
    public final TextView tvTitle;

    private FragmentServiceBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, LinearLayout linearLayout, AppCompatTextView appCompatTextView2, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = constraintLayout;
        this.Instagram = appCompatTextView;
        this.facebook = linearLayout;
        this.facebook2 = appCompatTextView2;
        this.ivServiceChat = imageView;
        this.ivServiceEmail = imageView2;
        this.ivServicePhone = imageView3;
        this.llServiceChat = constraintLayout2;
        this.llServiceEmail = constraintLayout3;
        this.llServicePhone = constraintLayout4;
        this.tvServiceChat1 = textView;
        this.tvServiceEmail1 = textView2;
        this.tvServicePhone1 = textView3;
        this.tvServicePhone2 = textView4;
        this.tvTitle = textView5;
    }

    public static FragmentServiceBinding bind(View view) {
        int i3 = R.id.Instagram;
        AppCompatTextView appCompatTextView = (AppCompatTextView) e.g(view, i3);
        if (appCompatTextView != null) {
            i3 = R.id.facebook;
            LinearLayout linearLayout = (LinearLayout) e.g(view, i3);
            if (linearLayout != null) {
                i3 = R.id.facebook2;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) e.g(view, i3);
                if (appCompatTextView2 != null) {
                    i3 = R.id.iv_service_chat;
                    ImageView imageView = (ImageView) e.g(view, i3);
                    if (imageView != null) {
                        i3 = R.id.iv_service_email;
                        ImageView imageView2 = (ImageView) e.g(view, i3);
                        if (imageView2 != null) {
                            i3 = R.id.iv_service_phone;
                            ImageView imageView3 = (ImageView) e.g(view, i3);
                            if (imageView3 != null) {
                                i3 = R.id.ll_service_chat;
                                ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
                                if (constraintLayout != null) {
                                    i3 = R.id.ll_service_email;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) e.g(view, i3);
                                    if (constraintLayout2 != null) {
                                        i3 = R.id.ll_service_phone;
                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) e.g(view, i3);
                                        if (constraintLayout3 != null) {
                                            i3 = R.id.tv_service_chat1;
                                            TextView textView = (TextView) e.g(view, i3);
                                            if (textView != null) {
                                                i3 = R.id.tv_service_email1;
                                                TextView textView2 = (TextView) e.g(view, i3);
                                                if (textView2 != null) {
                                                    i3 = R.id.tv_service_phone1;
                                                    TextView textView3 = (TextView) e.g(view, i3);
                                                    if (textView3 != null) {
                                                        i3 = R.id.tv_service_phone2;
                                                        TextView textView4 = (TextView) e.g(view, i3);
                                                        if (textView4 != null) {
                                                            i3 = R.id.tv_title;
                                                            TextView textView5 = (TextView) e.g(view, i3);
                                                            if (textView5 != null) {
                                                                return new FragmentServiceBinding((ConstraintLayout) view, appCompatTextView, linearLayout, appCompatTextView2, imageView, imageView2, imageView3, constraintLayout, constraintLayout2, constraintLayout3, textView, textView2, textView3, textView4, textView5);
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

    public static FragmentServiceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentServiceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_service, viewGroup, false);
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
