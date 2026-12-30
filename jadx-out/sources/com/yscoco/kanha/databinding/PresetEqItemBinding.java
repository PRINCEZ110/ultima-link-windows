package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatButton;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class PresetEqItemBinding implements a {
    private final FrameLayout rootView;
    public final AppCompatButton tvName;

    private PresetEqItemBinding(FrameLayout frameLayout, AppCompatButton appCompatButton) {
        this.rootView = frameLayout;
        this.tvName = appCompatButton;
    }

    public static PresetEqItemBinding bind(View view) {
        int i3 = R.id.tv_name;
        AppCompatButton appCompatButton = (AppCompatButton) e.g(view, i3);
        if (appCompatButton != null) {
            return new PresetEqItemBinding((FrameLayout) view, appCompatButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static PresetEqItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PresetEqItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.preset_eq_item, viewGroup, false);
        if (z4) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p1.a
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
