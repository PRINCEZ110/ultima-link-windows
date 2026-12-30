package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.x;
import com.yscoco.kanha.R;
import com.yscoco.kanha.data.DeviceListItem;

/* JADX INFO: loaded from: classes.dex */
public abstract class ItemDeviceBinding extends x {
    public final ImageView ivDevice;
    protected DeviceListItem mDeviceInfo;
    public final TextView tvDeviceName;

    public ItemDeviceBinding(Object obj, View view, int i3, ImageView imageView, TextView textView) {
        super(obj, view, i3);
        this.ivDevice = imageView;
        this.tvDeviceName = textView;
    }

    public static ItemDeviceBinding bind(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = h.f1538a;
        return bind(view, null);
    }

    public static ItemDeviceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        DataBinderMapperImpl dataBinderMapperImpl = h.f1538a;
        return inflate(layoutInflater, viewGroup, z4, null);
    }

    public DeviceListItem getDeviceInfo() {
        return this.mDeviceInfo;
    }

    public abstract void setDeviceInfo(DeviceListItem deviceListItem);

    @Deprecated
    public static ItemDeviceBinding bind(View view, Object obj) {
        return (ItemDeviceBinding) x.bind(obj, view, R.layout.item_device);
    }

    @Deprecated
    public static ItemDeviceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4, Object obj) {
        return (ItemDeviceBinding) x.inflateInternal(layoutInflater, R.layout.item_device, viewGroup, z4, obj);
    }

    public static ItemDeviceBinding inflate(LayoutInflater layoutInflater) {
        DataBinderMapperImpl dataBinderMapperImpl = h.f1538a;
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemDeviceBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemDeviceBinding) x.inflateInternal(layoutInflater, R.layout.item_device, null, false, obj);
    }
}
