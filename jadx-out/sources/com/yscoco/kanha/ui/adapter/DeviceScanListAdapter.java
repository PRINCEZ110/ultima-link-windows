package com.yscoco.kanha.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.l0;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.s1;
import com.yscoco.kanha.data.DeviceListItem;
import com.yscoco.kanha.databinding.ItemDeviceScannedBinding;
import com.yscoco.kanha.ui.k;

/* JADX INFO: loaded from: classes.dex */
public class DeviceScanListAdapter extends l0 {
    private OnItemClickListener onItemClickListener;

    public static class DeviceItemViewHolder extends s1 {
        ItemDeviceScannedBinding binding;

        public DeviceItemViewHolder(ItemDeviceScannedBinding itemDeviceScannedBinding) {
            super(itemDeviceScannedBinding.getRoot());
            this.binding = itemDeviceScannedBinding;
        }

        public void setOnClickListener(View.OnClickListener onClickListener) {
            this.binding.getRoot().setOnClickListener(onClickListener);
        }
    }

    public interface OnItemClickListener {
        void onClick(DeviceListItem deviceListItem);
    }

    public DeviceScanListAdapter() {
        super(new s() { // from class: com.yscoco.kanha.ui.adapter.DeviceScanListAdapter.1
            @Override // androidx.recyclerview.widget.s
            public boolean areContentsTheSame(DeviceListItem deviceListItem, DeviceListItem deviceListItem2) {
                return deviceListItem.isConnected() == deviceListItem2.isConnected() && deviceListItem.getDeviceName().equals(deviceListItem2.getDeviceName());
            }

            @Override // androidx.recyclerview.widget.s
            public boolean areItemsTheSame(DeviceListItem deviceListItem, DeviceListItem deviceListItem2) {
                if (deviceListItem.getMac() == null) {
                    return false;
                }
                return deviceListItem.getMac().equals(deviceListItem2.getMac());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(DeviceListItem deviceListItem, View view) {
        OnItemClickListener onItemClickListener = this.onItemClickListener;
        if (onItemClickListener == null) {
            return;
        }
        onItemClickListener.onClick(deviceListItem);
    }

    @Override // androidx.recyclerview.widget.t0
    public void onBindViewHolder(s1 s1Var, int i3) {
        DeviceItemViewHolder deviceItemViewHolder = (DeviceItemViewHolder) s1Var;
        DeviceListItem deviceListItem = (DeviceListItem) getItem(i3);
        deviceItemViewHolder.binding.setDeviceInfo((DeviceListItem) getItem(i3));
        deviceItemViewHolder.setOnClickListener(new k(2, this, deviceListItem));
    }

    @Override // androidx.recyclerview.widget.t0
    public s1 onCreateViewHolder(ViewGroup viewGroup, int i3) {
        return new DeviceItemViewHolder(ItemDeviceScannedBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }
}
