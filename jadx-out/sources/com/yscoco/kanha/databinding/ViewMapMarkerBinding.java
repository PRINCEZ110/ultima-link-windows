package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class ViewMapMarkerBinding implements a {
    public final ImageView ivDeviceImage;
    public final ImageView ivMapMarker;
    private final LinearLayout rootView;

    private ViewMapMarkerBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2) {
        this.rootView = linearLayout;
        this.ivDeviceImage = imageView;
        this.ivMapMarker = imageView2;
    }

    public static ViewMapMarkerBinding bind(View view) {
        int i3 = R.id.iv_device_image;
        ImageView imageView = (ImageView) e.g(view, i3);
        if (imageView != null) {
            i3 = R.id.iv_map_marker;
            ImageView imageView2 = (ImageView) e.g(view, i3);
            if (imageView2 != null) {
                return new ViewMapMarkerBinding((LinearLayout) view, imageView, imageView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static ViewMapMarkerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewMapMarkerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.view_map_marker, viewGroup, false);
        if (z4) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p1.a
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
