package com.yscoco.kanha.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.u;
import androidx.databinding.x;
import com.yscoco.kanha.R;
import com.yscoco.kanha.data.DeviceListItem;
import o3.e;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public class ItemDeviceBindingImpl extends ItemDeviceBinding {
    private static final u sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private final ConstraintLayout mboundView1;

    public ItemDeviceBindingImpl(g gVar, View view) {
        this(gVar, view, x.mapBindings(gVar, view, 4, (u) null, sViewsWithIds));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.x
    public void executeBindings() {
        long j2;
        String str;
        int i3;
        synchronized (this) {
            j2 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        DeviceListItem deviceListItem = this.mDeviceInfo;
        long j5 = j2 & 3;
        Drawable drawable = null;
        String deviceName = null;
        int i6 = 0;
        boolean z4 = false;
        if (j5 != 0) {
            if (deviceListItem != null) {
                int productImageResId = deviceListItem.getProductImageResId();
                boolean zIsConnected = deviceListItem.isConnected();
                deviceName = deviceListItem.getDeviceName();
                i3 = productImageResId;
                z4 = zIsConnected;
            } else {
                i3 = 0;
            }
            if (j5 != 0) {
                j2 |= z4 ? 8L : 4L;
            }
            Drawable drawableT = f.t(this.mboundView1.getContext(), z4 ? R.drawable.bg_device_connected : R.drawable.bg_device_disconnected);
            i6 = i3;
            str = deviceName;
            drawable = drawableT;
        } else {
            str = null;
        }
        if ((j2 & 3) != 0) {
            this.ivDevice.setImageResource(i6);
            this.mboundView1.setBackground(drawable);
            e.G(this.tvDeviceName, str);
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

    @Override // com.yscoco.kanha.databinding.ItemDeviceBinding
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

    private ItemDeviceBindingImpl(g gVar, View view, Object[] objArr) {
        super(gVar, view, 0, (ImageView) objArr[2], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.ivDevice.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout2;
        constraintLayout2.setTag(null);
        this.tvDeviceName.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
