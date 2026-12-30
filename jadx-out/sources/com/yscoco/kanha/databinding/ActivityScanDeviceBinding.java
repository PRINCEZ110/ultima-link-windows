package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.yscoco.kanha.R;
import o3.e;
import org.libpag.PAGView;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityScanDeviceBinding implements a {
    public final ImageView ivArrow;
    public final ImageView ivDeviceTips;
    public final FrameLayout llScanDevice;
    public final PAGView pag;
    private final ConstraintLayout rootView;
    public final RecyclerView rvScanDeviceList;
    public final TextView tvScannedDevice;
    public final TextView tvScanningDevice;

    private ActivityScanDeviceBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, FrameLayout frameLayout, PAGView pAGView, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.ivArrow = imageView;
        this.ivDeviceTips = imageView2;
        this.llScanDevice = frameLayout;
        this.pag = pAGView;
        this.rvScanDeviceList = recyclerView;
        this.tvScannedDevice = textView;
        this.tvScanningDevice = textView2;
    }

    public static ActivityScanDeviceBinding bind(View view) {
        int i3 = R.id.iv_arrow;
        ImageView imageView = (ImageView) e.g(view, i3);
        if (imageView != null) {
            i3 = R.id.iv_device_tips;
            ImageView imageView2 = (ImageView) e.g(view, i3);
            if (imageView2 != null) {
                i3 = R.id.ll_scan_device;
                FrameLayout frameLayout = (FrameLayout) e.g(view, i3);
                if (frameLayout != null) {
                    i3 = R.id.pag;
                    PAGView pAGView = (PAGView) e.g(view, i3);
                    if (pAGView != null) {
                        i3 = R.id.rv_scan_device_list;
                        RecyclerView recyclerView = (RecyclerView) e.g(view, i3);
                        if (recyclerView != null) {
                            i3 = R.id.tv_scanned_device;
                            TextView textView = (TextView) e.g(view, i3);
                            if (textView != null) {
                                i3 = R.id.tv_scanning_device;
                                TextView textView2 = (TextView) e.g(view, i3);
                                if (textView2 != null) {
                                    return new ActivityScanDeviceBinding((ConstraintLayout) view, imageView, imageView2, frameLayout, pAGView, recyclerView, textView, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static ActivityScanDeviceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityScanDeviceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_scan_device, viewGroup, false);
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
