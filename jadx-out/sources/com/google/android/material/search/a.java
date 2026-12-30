package com.google.android.material.search;

import android.bluetooth.BluetoothDevice;
import android.view.View;
import android.widget.AutoCompleteTextView;
import androidx.lifecycle.z;
import com.bluetrum.devicemanager.models.RemoteEqSetting;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.google.android.material.internal.CheckableImageButton;
import com.jieli.bluetooth.impl.RcspAuth;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.filebrowse.interfaces.lrc.LrcReadObserver;
import com.yscoco.kanha.data.DeviceFindInfo;
import com.yscoco.kanha.data.DevicePopInfo;
import com.yscoco.kanha.model.DeviceFindModel;
import com.yscoco.kanha.model.DeviceListModel;
import com.yscoco.kanha.model.DevicePopModel;
import com.yscoco.kanha.model.DeviceScanModel;
import com.yscoco.kanha.model.EqModelImpl;
import com.yscoco.kanha.ui.DeviceScanActivity;
import com.yscoco.kanha.ui.SplashActivity;
import com.yscoco.kanha.viewmodel.DeviceFindViewModel;
import com.yscoco.kanha.viewmodel.DeviceListViewModel;
import com.yscoco.kanha.viewmodel.DevicePopViewModel;
import com.yscoco.kanha.viewmodel.DeviceScanViewModel;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import o0.t;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements o0.d, RcspAuth.IRcspAuthOp, z, androidx.activity.result.a, DeviceFindModel.IDataCallback, DeviceListModel.IDeviceListCallBack, DevicePopModel.IDataCallback, DeviceScanModel.IDeviceListChangeCallback, t, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4714b;

    public /* synthetic */ a(int i3, Object obj) {
        this.f4713a = i3;
        this.f4714b = obj;
    }

    @Override // androidx.activity.result.a
    public void a(Object obj) {
        ((SplashActivity) this.f4714b).lambda$new$0((Map) obj);
    }

    @Override // o0.t
    public boolean b(View view) {
        BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) this.f4714b;
        int i3 = BottomSheetDragHandleView.m;
        return bottomSheetDragHandleView.b();
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public void onCallback(Object obj) {
        ((LrcReadObserver) obj).onLrcReadStop((String) this.f4714b);
    }

    @Override // androidx.lifecycle.z
    public void onChanged(Object obj) {
        switch (this.f4713a) {
            case 3:
                ((EqModelImpl) this.f4714b).lambda$new$0((RemoteEqSetting) obj);
                break;
            default:
                ((DeviceScanActivity) this.f4714b).lambda$initData$0((List) obj);
                break;
        }
    }

    @Override // com.yscoco.kanha.model.DeviceScanModel.IDeviceListChangeCallback
    public void onDeviceListChange(List list) {
        ((DeviceScanViewModel) this.f4714b).lambda$startScan$0(list);
    }

    @Override // com.yscoco.kanha.model.DeviceFindModel.IDataCallback, com.yscoco.kanha.model.DevicePopModel.IDataCallback
    public void onResult(Object obj) {
        switch (this.f4713a) {
            case 6:
                ((DeviceFindViewModel) this.f4714b).lambda$getDeviceFindInfoLiveData$0((DeviceFindInfo) obj);
                break;
            default:
                ((DevicePopViewModel) this.f4714b).lambda$getDevicePopInfoLiveData$0((DevicePopInfo) obj);
                break;
        }
    }

    @Override // o0.d
    public void onTouchExplorationStateChanged(boolean z4) {
        int i3 = this.f4713a;
        Object obj = this.f4714b;
        switch (i3) {
            case 0:
                int i6 = SearchBar.f4667n0;
                ((SearchBar) obj).setFocusableInTouchMode(z4);
                break;
            default:
                com.google.android.material.textfield.j jVar = (com.google.android.material.textfield.j) obj;
                AutoCompleteTextView autoCompleteTextView = jVar.f4948h;
                if (autoCompleteTextView != null && autoCompleteTextView.getInputType() == 0) {
                    CheckableImageButton checkableImageButton = jVar.f4987d;
                    int i7 = z4 ? 2 : 1;
                    WeakHashMap weakHashMap = a1.f9068a;
                    i0.s(checkableImageButton, i7);
                    break;
                }
                break;
        }
    }

    @Override // com.jieli.bluetooth.impl.RcspAuth.IRcspAuthOp
    public boolean sendAuthDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        return ((RcspOpImpl) this.f4714b).sendDataToDevice(bluetoothDevice, bArr);
    }

    @Override // com.yscoco.kanha.model.DeviceListModel.IDeviceListCallBack
    public void onResult(List list) {
        ((DeviceListViewModel) this.f4714b).lambda$getDeviceList$0(list);
    }
}
