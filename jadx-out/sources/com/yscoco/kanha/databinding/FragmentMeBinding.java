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
public final class FragmentMeBinding implements a {
    public final ImageView ivArrow;
    public final ConstraintLayout meAboutUltima;
    public final ImageView meLogo;
    public final ConstraintLayout mePrivacy;
    public final ConstraintLayout meRating;
    public final ConstraintLayout meUserAgreement;
    public final ConstraintLayout meVersion;
    public final ConstraintLayout meWarrantyPolicy;
    private final ConstraintLayout rootView;
    public final ConstraintLayout titleBar;
    public final TextView tvAboutUltima;
    public final TextView tvPrivacyPolicy;
    public final TextView tvRating;
    public final TextView tvUserAgreement;
    public final TextView tvVersion;
    public final TextView tvVersion2;
    public final TextView tvWarrantyPolicy;

    private FragmentMeBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ImageView imageView2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, ConstraintLayout constraintLayout8, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.rootView = constraintLayout;
        this.ivArrow = imageView;
        this.meAboutUltima = constraintLayout2;
        this.meLogo = imageView2;
        this.mePrivacy = constraintLayout3;
        this.meRating = constraintLayout4;
        this.meUserAgreement = constraintLayout5;
        this.meVersion = constraintLayout6;
        this.meWarrantyPolicy = constraintLayout7;
        this.titleBar = constraintLayout8;
        this.tvAboutUltima = textView;
        this.tvPrivacyPolicy = textView2;
        this.tvRating = textView3;
        this.tvUserAgreement = textView4;
        this.tvVersion = textView5;
        this.tvVersion2 = textView6;
        this.tvWarrantyPolicy = textView7;
    }

    public static FragmentMeBinding bind(View view) {
        int i3 = R.id.iv_arrow;
        ImageView imageView = (ImageView) e.g(view, i3);
        if (imageView != null) {
            i3 = R.id.me_about_ultima;
            ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
            if (constraintLayout != null) {
                i3 = R.id.me_logo;
                ImageView imageView2 = (ImageView) e.g(view, i3);
                if (imageView2 != null) {
                    i3 = R.id.me_privacy;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) e.g(view, i3);
                    if (constraintLayout2 != null) {
                        i3 = R.id.me_rating;
                        ConstraintLayout constraintLayout3 = (ConstraintLayout) e.g(view, i3);
                        if (constraintLayout3 != null) {
                            i3 = R.id.me_user_agreement;
                            ConstraintLayout constraintLayout4 = (ConstraintLayout) e.g(view, i3);
                            if (constraintLayout4 != null) {
                                i3 = R.id.me_version;
                                ConstraintLayout constraintLayout5 = (ConstraintLayout) e.g(view, i3);
                                if (constraintLayout5 != null) {
                                    i3 = R.id.me_Warranty_policy;
                                    ConstraintLayout constraintLayout6 = (ConstraintLayout) e.g(view, i3);
                                    if (constraintLayout6 != null) {
                                        i3 = R.id.title_bar;
                                        ConstraintLayout constraintLayout7 = (ConstraintLayout) e.g(view, i3);
                                        if (constraintLayout7 != null) {
                                            i3 = R.id.tv_about_ultima;
                                            TextView textView = (TextView) e.g(view, i3);
                                            if (textView != null) {
                                                i3 = R.id.tv_privacy_policy;
                                                TextView textView2 = (TextView) e.g(view, i3);
                                                if (textView2 != null) {
                                                    i3 = R.id.tv_rating;
                                                    TextView textView3 = (TextView) e.g(view, i3);
                                                    if (textView3 != null) {
                                                        i3 = R.id.tv_user_agreement;
                                                        TextView textView4 = (TextView) e.g(view, i3);
                                                        if (textView4 != null) {
                                                            i3 = R.id.tv_version;
                                                            TextView textView5 = (TextView) e.g(view, i3);
                                                            if (textView5 != null) {
                                                                i3 = R.id.tv_version2;
                                                                TextView textView6 = (TextView) e.g(view, i3);
                                                                if (textView6 != null) {
                                                                    i3 = R.id.tv_Warranty_policy;
                                                                    TextView textView7 = (TextView) e.g(view, i3);
                                                                    if (textView7 != null) {
                                                                        return new FragmentMeBinding((ConstraintLayout) view, imageView, constraintLayout, imageView2, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, constraintLayout7, textView, textView2, textView3, textView4, textView5, textView6, textView7);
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

    public static FragmentMeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_me, viewGroup, false);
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
