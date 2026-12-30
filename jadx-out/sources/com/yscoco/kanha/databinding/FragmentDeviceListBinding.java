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
public final class FragmentDeviceListBinding implements a {
    public final LinearLayout add;
    public final ImageView deviceListAdd;
    public final ConstraintLayout deviceListContainer;
    public final ImageView deviceLogo;
    public final ImageView ivDevicelist;
    private final ConstraintLayout rootView;
    public final RecyclerView rvDeviceList;
    public final TextView tvDeviceList;

    private FragmentDeviceListBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, ImageView imageView, ConstraintLayout constraintLayout2, ImageView imageView2, ImageView imageView3, RecyclerView recyclerView, TextView textView) {
        this.rootView = constraintLayout;
        this.add = linearLayout;
        this.deviceListAdd = imageView;
        this.deviceListContainer = constraintLayout2;
        this.deviceLogo = imageView2;
        this.ivDevicelist = imageView3;
        this.rvDeviceList = recyclerView;
        this.tvDeviceList = textView;
    }

    public static FragmentDeviceListBinding bind(View view) {
        int i3 = R.id.add;
        LinearLayout linearLayout = (LinearLayout) e.g(view, i3);
        if (linearLayout != null) {
            i3 = R.id.device_list_add;
            ImageView imageView = (ImageView) e.g(view, i3);
            if (imageView != null) {
                i3 = R.id.device_list_container;
                ConstraintLayout constraintLayout = (ConstraintLayout) e.g(view, i3);
                if (constraintLayout != null) {
                    i3 = R.id.device_logo;
                    ImageView imageView2 = (ImageView) e.g(view, i3);
                    if (imageView2 != null) {
                        i3 = R.id.iv_devicelist;
                        ImageView imageView3 = (ImageView) e.g(view, i3);
                        if (imageView3 != null) {
                            i3 = R.id.rv_device_list;
                            RecyclerView recyclerView = (RecyclerView) e.g(view, i3);
                            if (recyclerView != null) {
                                i3 = R.id.tv_device_list;
                                TextView textView = (TextView) e.g(view, i3);
                                if (textView != null) {
                                    return new FragmentDeviceListBinding((ConstraintLayout) view, linearLayout, imageView, constraintLayout, imageView2, imageView3, recyclerView, textView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static FragmentDeviceListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentDeviceListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_device_list, viewGroup, false);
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
