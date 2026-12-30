package com.yscoco.kanha.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.u;
import androidx.databinding.x;
import com.yscoco.kanha.data.DeviceListItem;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class ItemDeviceScannedBindingImpl extends ItemDeviceScannedBinding {
    private static final u sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public ItemDeviceScannedBindingImpl(g gVar, View view) {
        this(gVar, view, x.mapBindings(gVar, view, 4, (u) null, sViewsWithIds));
    }

    @Override // androidx.databinding.x
    public void executeBindings() {
        long j2;
        String mac;
        int productImageResId;
        String deviceName;
        synchronized (this) {
            j2 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        DeviceListItem deviceListItem = this.mDeviceInfo;
        long j5 = j2 & 3;
        if (j5 == 0 || deviceListItem == null) {
            mac = null;
            productImageResId = 0;
            deviceName = null;
        } else {
            productImageResId = deviceListItem.getProductImageResId();
            mac = deviceListItem.getMac();
            deviceName = deviceListItem.getDeviceName();
        }
        if (j5 != 0) {
            this.ivDevice.setImageResource(productImageResId);
            e.G(this.tvDeviceMac, mac);
            e.G(this.tvDeviceName, deviceName);
        }
    }

    @Override // androidx.databinding.x
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.mDirtyFlags != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.x
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.x
    public boolean onFieldChange(int i3, Object obj, int i6) {
        return false;
    }

    @Override // com.yscoco.kanha.databinding.ItemDeviceScannedBinding
    public void setDeviceInfo(DeviceListItem deviceListItem) {
        this.mDeviceInfo = deviceListItem;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(1);
        super.requestRebind();
    }

    @Override // androidx.databinding.x
    public boolean setVariable(int i3, Object obj) {
        if (1 != i3) {
            return false;
        }
        setDeviceInfo((DeviceListItem) obj);
        return true;
    }

    private ItemDeviceScannedBindingImpl(g gVar, View view, Object[] objArr) {
        super(gVar, view, 0, (ImageView) objArr[1], (TextView) objArr[3], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.ivDevice.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvDeviceMac.setTag(null);
        this.tvDeviceName.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
