package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityAboutUltimaBinding implements a {
    public final ImageView ivArrow;
    private final ConstraintLayout rootView;
    public final ConstraintLayout titleBar;
    public final TextView tvTitle;
    public final WebView webView;

    private ActivityAboutUltimaBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, TextView textView, WebView webView) {
        this.rootView = constraintLayout;
        this.ivArrow = imageView;
        this.titleBar = constraintLayout2;
        this.tvTitle = textView;
        this.webView = webView;
    }

    public static ActivityAboutUltimaBinding bind(View view) {
        int i3 = R.id.iv_arrow;
        ImageView imageView = (ImageView) e.g(view, i3);
        if (imageView != null) {
            i3 = R.id.title_bar;
            ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
            if (constraintLayout != null) {
                i3 = R.id.tv_title;
                TextView textView = (TextView) e.g(view, i3);
                if (textView != null) {
                    i3 = R.id.web_view;
                    WebView webView = (WebView) e.g(view, i3);
                    if (webView != null) {
                        return new ActivityAboutUltimaBinding((ConstraintLayout) view, imageView, constraintLayout, textView, webView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static ActivityAboutUltimaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityAboutUltimaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_about_ultima, viewGroup, false);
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
