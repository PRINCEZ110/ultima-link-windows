package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class DialogChooseMapBinding implements a {
    private final ConstraintLayout rootView;
    public final TextView tvAmap;
    public final TextView tvBaiduMap;
    public final TextView tvCancel;
    public final TextView tvTencentMap;
    public final View viewLine1;
    public final View viewLine2;

    private DialogChooseMapBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view, View view2) {
        this.rootView = constraintLayout;
        this.tvAmap = textView;
        this.tvBaiduMap = textView2;
        this.tvCancel = textView3;
        this.tvTencentMap = textView4;
        this.viewLine1 = view;
        this.viewLine2 = view2;
    }

    public static DialogChooseMapBinding bind(View view) {
        View viewG;
        View viewG2;
        int i3 = R.id.tv_amap;
        TextView textView = (TextView) e.g(view, i3);
        if (textView != null) {
            i3 = R.id.tv_baidu_map;
            TextView textView2 = (TextView) e.g(view, i3);
            if (textView2 != null) {
                i3 = R.id.tv_cancel;
                TextView textView3 = (TextView) e.g(view, i3);
                if (textView3 != null) {
                    i3 = R.id.tv_tencent_map;
                    TextView textView4 = (TextView) e.g(view, i3);
                    if (textView4 != null && (viewG = e.g(view, (i3 = R.id.view_line1))) != null && (viewG2 = e.g(view, (i3 = R.id.view_line2))) != null) {
                        return new DialogChooseMapBinding((ConstraintLayout) view, textView, textView2, textView3, textView4, viewG, viewG2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static DialogChooseMapBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogChooseMapBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_choose_map, viewGroup, false);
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
