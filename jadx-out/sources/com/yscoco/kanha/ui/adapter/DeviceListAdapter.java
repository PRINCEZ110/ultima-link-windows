package com.yscoco.kanha.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.l0;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.s1;
import com.yscoco.kanha.data.DeviceListItem;
import com.yscoco.kanha.databinding.ItemDeviceBinding;
import com.yscoco.kanha.ui.k;

/* JADX INFO: loaded from: classes.dex */
public class DeviceListAdapter extends l0 {
    private OnItemClickListener onItemClickListener;
    private OnItemLongClickListener onItemLongClickListener;

    public static class DeviceItemViewHolder extends s1 {
        ItemDeviceBinding binding;

        public DeviceItemViewHolder(ItemDeviceBinding itemDeviceBinding) {
            super(itemDeviceBinding.getRoot());
            this.binding = itemDeviceBinding;
        }

        public void setOnClickListener(View.OnClickListener onClickListener) {
            this.binding.getRoot().setOnClickListener(onClickListener);
        }

        public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
            this.binding.getRoot().setOnLongClickListener(onLongClickListener);
        }
    }

    public interface OnItemClickListener {
        void onClick(DeviceListItem deviceListItem);
    }

    public interface OnItemLongClickListener {
        void onLongClick(DeviceListItem deviceListItem);
    }

    public DeviceListAdapter() {
        super(new s() { // from class: com.yscoco.kanha.ui.adapter.DeviceListAdapter.1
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onBindViewHolder$1(DeviceListItem deviceListItem, View view) {
        OnItemLongClickListener onItemLongClickListener = this.onItemLongClickListener;
        if (onItemLongClickListener == null) {
            return false;
        }
        onItemLongClickListener.onLongClick(deviceListItem);
        return true;
    }

    @Override // androidx.recyclerview.widget.t0
    public void onBindViewHolder(s1 s1Var, int i3) {
        DeviceItemViewHolder deviceItemViewHolder = (DeviceItemViewHolder) s1Var;
        final DeviceListItem deviceListItem = (DeviceListItem) getItem(i3);
        deviceItemViewHolder.binding.setDeviceInfo((DeviceListItem) getItem(i3));
        deviceItemViewHolder.setOnClickListener(new k(1, this, deviceListItem));
        deviceItemViewHolder.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.yscoco.kanha.ui.adapter.a
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f8195a.lambda$onBindViewHolder$1(deviceListItem, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.t0
    public s1 onCreateViewHolder(ViewGroup viewGroup, int i3) {
        return new DeviceItemViewHolder(ItemDeviceBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener onItemLongClickListener) {
        this.onItemLongClickListener = onItemLongClickListener;
    }
}
