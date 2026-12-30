package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class CustomDialogBinding implements a {
    public final AppCompatButton btnDialogCustomOk;
    public final TextView btnDialogNo;
    private final CardView rootView;
    public final TextView tvDialogSplash;

    private CustomDialogBinding(CardView cardView, AppCompatButton appCompatButton, TextView textView, TextView textView2) {
        this.rootView = cardView;
        this.btnDialogCustomOk = appCompatButton;
        this.btnDialogNo = textView;
        this.tvDialogSplash = textView2;
    }

    public static CustomDialogBinding bind(View view) {
        int i3 = R.id.btn_dialog_custom_ok;
        AppCompatButton appCompatButton = (AppCompatButton) e.g(view, i3);
        if (appCompatButton != null) {
            i3 = R.id.btn_dialog_no;
            TextView textView = (TextView) e.g(view, i3);
            if (textView != null) {
                i3 = R.id.tv_dialog_splash;
                TextView textView2 = (TextView) e.g(view, i3);
                if (textView2 != null) {
                    return new CustomDialogBinding((CardView) view, appCompatButton, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static CustomDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CustomDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.custom_dialog, viewGroup, false);
        if (z4) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p1.a
    public CardView getRoot() {
        return this.rootView;
    }
}
