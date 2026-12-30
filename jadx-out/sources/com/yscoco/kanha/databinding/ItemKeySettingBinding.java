package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class ItemKeySettingBinding implements a {
    public final AppCompatButton btChangeEarphone;
    public final ImageView ivDoubleClick;
    public final ImageView ivForthClick;
    public final ImageView ivKeySide;
    public final ImageView ivOneClick;
    public final ImageView ivTripleClick;
    public final ConstraintLayout keySettingDoubleClick;
    public final ConstraintLayout keySettingForthClick;
    public final ConstraintLayout keySettingOneClick;
    public final ConstraintLayout keySettingTripleClick;
    private final ConstraintLayout rootView;
    public final TextView tvClickFun;
    public final TextView tvDoubleClick;
    public final TextView tvDoubleClickFun;
    public final TextView tvForthClick;
    public final TextView tvLongPressFun;
    public final TextView tvOneClick;
    public final TextView tvTripleClick;
    public final TextView tvTripleClickFun;

    private ItemKeySettingBinding(ConstraintLayout constraintLayout, AppCompatButton appCompatButton, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8) {
        this.rootView = constraintLayout;
        this.btChangeEarphone = appCompatButton;
        this.ivDoubleClick = imageView;
        this.ivForthClick = imageView2;
        this.ivKeySide = imageView3;
        this.ivOneClick = imageView4;
        this.ivTripleClick = imageView5;
        this.keySettingDoubleClick = constraintLayout2;
        this.keySettingForthClick = constraintLayout3;
        this.keySettingOneClick = constraintLayout4;
        this.keySettingTripleClick = constraintLayout5;
        this.tvClickFun = textView;
        this.tvDoubleClick = textView2;
        this.tvDoubleClickFun = textView3;
        this.tvForthClick = textView4;
        this.tvLongPressFun = textView5;
        this.tvOneClick = textView6;
        this.tvTripleClick = textView7;
        this.tvTripleClickFun = textView8;
    }

    public static ItemKeySettingBinding bind(View view) {
        int i3 = R.id.bt_change_earphone;
        AppCompatButton appCompatButton = (AppCompatButton) e.g(view, i3);
        if (appCompatButton != null) {
            i3 = R.id.iv_double_Click;
            ImageView imageView = (ImageView) e.g(view, i3);
            if (imageView != null) {
                i3 = R.id.iv_forth_Click;
                ImageView imageView2 = (ImageView) e.g(view, i3);
                if (imageView2 != null) {
                    i3 = R.id.iv_key_side;
                    ImageView imageView3 = (ImageView) e.g(view, i3);
                    if (imageView3 != null) {
                        i3 = R.id.iv_one_Click;
                        ImageView imageView4 = (ImageView) e.g(view, i3);
                        if (imageView4 != null) {
                            i3 = R.id.iv_triple_Click;
                            ImageView imageView5 = (ImageView) e.g(view, i3);
                            if (imageView5 != null) {
                                i3 = R.id.key_setting_doubleClick;
                                ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
                                if (constraintLayout != null) {
                                    i3 = R.id.key_setting_forthClick;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) e.g(view, i3);
                                    if (constraintLayout2 != null) {
                                        i3 = R.id.key_setting_oneClick;
                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) e.g(view, i3);
                                        if (constraintLayout3 != null) {
                                            i3 = R.id.key_setting_tripleClick;
                                            ConstraintLayout constraintLayout4 = (ConstraintLayout) e.g(view, i3);
                                            if (constraintLayout4 != null) {
                                                i3 = R.id.tvClickFun;
                                                TextView textView = (TextView) e.g(view, i3);
                                                if (textView != null) {
                                                    i3 = R.id.tv_doubleClick;
                                                    TextView textView2 = (TextView) e.g(view, i3);
                                                    if (textView2 != null) {
                                                        i3 = R.id.tvDoubleClickFun;
                                                        TextView textView3 = (TextView) e.g(view, i3);
                                                        if (textView3 != null) {
                                                            i3 = R.id.tv_forthClick;
                                                            TextView textView4 = (TextView) e.g(view, i3);
                                                            if (textView4 != null) {
                                                                i3 = R.id.tvLongPressFun;
                                                                TextView textView5 = (TextView) e.g(view, i3);
                                                                if (textView5 != null) {
                                                                    i3 = R.id.tv_oneClick;
                                                                    TextView textView6 = (TextView) e.g(view, i3);
                                                                    if (textView6 != null) {
                                                                        i3 = R.id.tv_tripleClick;
                                                                        TextView textView7 = (TextView) e.g(view, i3);
                                                                        if (textView7 != null) {
                                                                            i3 = R.id.tvTripleClickFun;
                                                                            TextView textView8 = (TextView) e.g(view, i3);
                                                                            if (textView8 != null) {
                                                                                return new ItemKeySettingBinding((ConstraintLayout) view, appCompatButton, imageView, imageView2, imageView3, imageView4, imageView5, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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

    public static ItemKeySettingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemKeySettingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.item_key_setting, viewGroup, false);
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
