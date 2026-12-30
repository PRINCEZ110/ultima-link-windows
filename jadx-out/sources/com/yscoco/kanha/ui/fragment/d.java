package com.yscoco.kanha.ui.fragment;

import androidx.lifecycle.z;
import com.yscoco.kanha.data.DeviceListItem;
import com.yscoco.kanha.data.DevicePopInfo;
import com.yscoco.kanha.model.DeviceModel;
import com.yscoco.kanha.ui.adapter.DeviceListAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements DeviceListAdapter.OnItemClickListener, DeviceListAdapter.OnItemLongClickListener, z, DeviceModel.IDataCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8225b;

    public /* synthetic */ d(int i3, Object obj) {
        this.f8224a = i3;
        this.f8225b = obj;
    }

    @Override // androidx.lifecycle.z
    public void onChanged(Object obj) {
        switch (this.f8224a) {
            case 2:
                ((DeviceListFragment) this.f8225b).updateConnectStateUI((Boolean) obj);
                break;
            case 3:
                ((DeviceListFragment) this.f8225b).lambda$initData$0((List) obj);
                break;
            default:
                ((DeviceListFragment) this.f8225b).lambda$initData$1((DevicePopInfo) obj);
                break;
        }
    }

    @Override // com.yscoco.kanha.ui.adapter.DeviceListAdapter.OnItemClickListener
    public void onClick(DeviceListItem deviceListItem) {
        ((DeviceListFragment) this.f8225b).lambda$initListener$2(deviceListItem);
    }

    @Override // com.yscoco.kanha.ui.adapter.DeviceListAdapter.OnItemLongClickListener
    public void onLongClick(DeviceListItem deviceListItem) {
        ((DeviceListFragment) this.f8225b).longClickDevice(deviceListItem);
    }

    @Override // com.yscoco.kanha.model.DeviceModel.IDataCallback
    public void onResult(Object obj) {
        ((DeviceFragment.AnonymousClass9) this.f8225b).lambda$onConfirm$0((Boolean) obj);
    }
}
