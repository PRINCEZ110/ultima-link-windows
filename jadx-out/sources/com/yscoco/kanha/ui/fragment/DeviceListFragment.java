package com.yscoco.kanha.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.app.u0;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yscoco.kanha.R;
import com.yscoco.kanha.constant.Constant;
import com.yscoco.kanha.data.DeviceListItem;
import com.yscoco.kanha.data.DevicePopInfo;
import com.yscoco.kanha.databinding.FragmentDeviceListBinding;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.model.DeviceListModel;
import com.yscoco.kanha.ui.DeviceScanActivity;
import com.yscoco.kanha.ui.HomeActivity;
import com.yscoco.kanha.ui.adapter.DeviceListAdapter;
import com.yscoco.kanha.ui.base.BaseFragment;
import com.yscoco.kanha.ui.dialog.DeviceDialogFragment;
import com.yscoco.kanha.ui.dialog.LoadingDialogFragment;
import com.yscoco.kanha.ui.dialog.MsgDialogFragment;
import com.yscoco.kanha.ui.dialog.PickerDialogFragment;
import com.yscoco.kanha.viewmodel.DeviceListViewModel;
import com.yscoco.kanha.viewmodel.DevicePopViewModel;
import com.yscoco.kanha.viewmodel.DeviceViewModel;
import com.yscoco.lib.util.BluetoothUtil;
import com.yscoco.lib.util.LocationUtil;
import com.yscoco.lib.util.LogUtil;
import com.yscoco.lib.util.ThemeUtil;
import g5.g;
import g5.i;
import g5.u;
import g5.w;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DeviceListFragment extends BaseFragment<FragmentDeviceListBinding> {
    private DeviceListAdapter adapter;
    private DevicePopViewModel devicePopViewModel;
    private DeviceListViewModel viewModel;
    private DeviceViewModel viewModel2;
    private final PickerDialogFragment pickerDialogFragment = new PickerDialogFragment();
    private final DeviceDialogFragment deviceDialogFragment = new DeviceDialogFragment();
    private final LoadingDialogFragment loadingDialogFragment = new LoadingDialogFragment();
    private final MsgDialogFragment msgDialogFragment = new MsgDialogFragment();

    /* JADX INFO: renamed from: com.yscoco.kanha.ui.fragment.DeviceListFragment$1, reason: invalid class name */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            final String[] strArr;
            boolean zA;
            if (!BluetoothUtil.isBluetoothEnable()) {
                DeviceListFragment.this.startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
                return;
            }
            if (!LocationUtil.isLocationOpen(DeviceListFragment.this.getContext())) {
                LocationUtil.jumpLocationSetting(DeviceListFragment.this.getContext());
                return;
            }
            if (Build.VERSION.SDK_INT > 30) {
                Context context = DeviceListFragment.this.getContext();
                strArr = Constant.PERMISSIONS_V31;
                zA = i.a(context, u.b(strArr));
            } else {
                Context context2 = DeviceListFragment.this.getContext();
                strArr = Constant.PERMISSIONS;
                zA = i.a(context2, u.b(strArr));
            }
            if (zA) {
                DeviceListFragment.this.jumpScanDeviceActivity();
            } else {
                DeviceListFragment deviceListFragment = DeviceListFragment.this;
                deviceListFragment.showPermissionDialog(deviceListFragment.getString(R.string.scanning_permission_prompt), new MsgDialogFragment.OnDialogClick() { // from class: com.yscoco.kanha.ui.fragment.DeviceListFragment.1.1
                    @Override // com.yscoco.kanha.ui.dialog.MsgDialogFragment.OnDialogClick
                    public void onCancel() {
                    }

                    @Override // com.yscoco.kanha.ui.dialog.MsgDialogFragment.OnDialogClick
                    public void onConfirm() {
                        androidx.emoji2.text.u uVar = new androidx.emoji2.text.u(DeviceListFragment.this.getContext());
                        uVar.h(strArr);
                        uVar.m(new g() { // from class: com.yscoco.kanha.ui.fragment.DeviceListFragment.1.1.1
                            @Override // g5.g
                            public void onDenied(List<String> list, boolean z4) {
                                if (z4) {
                                    Context context3 = DeviceListFragment.this.getContext();
                                    Activity activityG = u.g(context3);
                                    if (activityG != null) {
                                        w.d(new a2.b(19, activityG), u.j(activityG, list), 1025);
                                    } else {
                                        Intent intentJ = u.j(context3, list);
                                        if (!(context3 instanceof Activity)) {
                                            intentJ.addFlags(268435456);
                                        }
                                        w.c(new com.airbnb.lottie.c(context3), intentJ);
                                    }
                                }
                            }

                            @Override // g5.g
                            public void onGranted(List<String> list, boolean z4) {
                                if (z4) {
                                    DeviceListFragment.this.jumpScanDeviceActivity();
                                }
                            }
                        });
                    }
                });
            }
        }
    }

    private void clickDevice(final String str) {
        if (!BluetoothUtil.isBluetoothEnable()) {
            showOpenBluetoothTip();
        } else {
            showLoadingDialog();
            this.viewModel.connectDevice(str, new DeviceListModel.IConnectCallBack() { // from class: com.yscoco.kanha.ui.fragment.DeviceListFragment.2
                @Override // com.yscoco.kanha.model.DeviceListModel.IConnectCallBack
                public void onFail() {
                    DeviceListFragment.this.loadingDialogFragment.dismiss();
                    Toast.makeText(DeviceListFragment.this.getContext(), R.string.disconnect_time_out, 0).show();
                }

                @Override // com.yscoco.kanha.model.DeviceListModel.IConnectCallBack
                public void onSuccess() {
                    DeviceListFragment.this.loadingDialogFragment.dismiss();
                    DeviceListFragment.this.jumpDeviceActivity(str);
                }
            });
        }
    }

    private void hideDeviceDialog() {
        if (!this.deviceDialogFragment.isAdded() || isDetached() || isHidden()) {
            return;
        }
        this.deviceDialogFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jumpDeviceActivity(String str) {
        FragmentActivity fragmentActivityC = c();
        DeviceManager.getInstance().setCurrentMac(str);
        if (fragmentActivityC instanceof HomeActivity) {
            ((HomeActivity) fragmentActivityC).changeFragment(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jumpScanDeviceActivity() {
        if (!BluetoothUtil.isBluetoothEnable()) {
            startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
        } else if (LocationUtil.isLocationOpen(requireContext())) {
            startActivity(new Intent(c(), (Class<?>) DeviceScanActivity.class));
        } else {
            LocationUtil.jumpLocationSetting(getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$0(List list) {
        if (list == null || list.isEmpty()) {
            ((FragmentDeviceListBinding) this.binding).add.setBackgroundResource(R.drawable.bg_add);
            ((FragmentDeviceListBinding) this.binding).rvDeviceList.setVisibility(8);
        } else {
            ((FragmentDeviceListBinding) this.binding).add.setBackgroundResource(R.drawable.ic_add);
            ((FragmentDeviceListBinding) this.binding).rvDeviceList.setVisibility(0);
            this.adapter.submitList(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$1(DevicePopInfo devicePopInfo) {
        if (!devicePopInfo.getDeviceInfo().isConnected() || !this.devicePopViewModel.isNeedPop()) {
            hideDeviceDialog();
        } else {
            showDeviceDialog(devicePopInfo);
            this.devicePopViewModel.recordPop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$2(DeviceListItem deviceListItem) {
        clickDevice(deviceListItem.getMac());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void longClickDevice(DeviceListItem deviceListItem) {
        showDeleteDeviceDialog(deviceListItem.getMac());
    }

    private void showDeleteDeviceDialog(final String str) {
        if (this.msgDialogFragment.isAdded()) {
            return;
        }
        this.msgDialogFragment.setTitle(getString(R.string.delete_device));
        this.msgDialogFragment.setMsg(getString(R.string.delete_device_msg));
        this.msgDialogFragment.setOnDialogClick(new MsgDialogFragment.OnDialogClick() { // from class: com.yscoco.kanha.ui.fragment.DeviceListFragment.3
            @Override // com.yscoco.kanha.ui.dialog.MsgDialogFragment.OnDialogClick
            public void onCancel() {
            }

            @Override // com.yscoco.kanha.ui.dialog.MsgDialogFragment.OnDialogClick
            public void onConfirm() {
                DeviceListFragment.this.viewModel.deleteDevice(str);
            }
        });
        this.msgDialogFragment.setShowCancel(true);
        this.msgDialogFragment.show(getChildFragmentManager(), this.TAG);
    }

    private void showDeviceDialog(DevicePopInfo devicePopInfo) {
        if (isDetached() || isHidden() || this.deviceDialogFragment.isAdded()) {
            return;
        }
        this.deviceDialogFragment.setDevicePopInfo(devicePopInfo);
        try {
            this.deviceDialogFragment.showNow(getChildFragmentManager(), this.TAG);
        } catch (IllegalStateException unused) {
            LogUtil.info(this.TAG, "showDeviceDialog ERROR");
        }
    }

    private void showLoadingDialog() {
        if (this.loadingDialogFragment.isAdded()) {
            return;
        }
        this.loadingDialogFragment.show(getChildFragmentManager(), this.TAG);
    }

    private void showOpenBluetoothTip() {
        if (this.msgDialogFragment.isAdded()) {
            return;
        }
        this.msgDialogFragment.setIconResId(0);
        this.msgDialogFragment.setShowCancel(true);
        this.msgDialogFragment.setTitle(getString(R.string.please_open_bluetooth));
        this.msgDialogFragment.setMsg(getString(R.string.open_bluetooth_tip));
        this.msgDialogFragment.setOnDialogClick(new MsgDialogFragment.OnDialogClick() { // from class: com.yscoco.kanha.ui.fragment.DeviceListFragment.4
            @Override // com.yscoco.kanha.ui.dialog.MsgDialogFragment.OnDialogClick
            public void onCancel() {
            }

            @Override // com.yscoco.kanha.ui.dialog.MsgDialogFragment.OnDialogClick
            public void onConfirm() {
                DeviceListFragment.this.startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
            }
        });
        this.msgDialogFragment.show(getChildFragmentManager(), this.TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPermissionDialog(String str, MsgDialogFragment.OnDialogClick onDialogClick) {
        if (this.msgDialogFragment.isAdded()) {
            return;
        }
        this.msgDialogFragment.setIconResId(0);
        this.msgDialogFragment.setShowCancel(true);
        this.msgDialogFragment.setTitle(getString(R.string.tips));
        this.msgDialogFragment.setMsg(str);
        this.msgDialogFragment.setOnDialogClick(onDialogClick);
        this.msgDialogFragment.show(getChildFragmentManager(), this.TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateConnectStateUI(Boolean bool) {
        LogUtil.info(this.TAG, "isVisible " + isResumed());
        if (bool.booleanValue() && isResumed()) {
            ((HomeActivity) c()).changeFragment(1);
        }
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment, androidx.lifecycle.i
    public b1.b getDefaultViewModelCreationExtras() {
        return b1.a.f2580b;
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initData() {
        DeviceViewModel deviceViewModel = (DeviceViewModel) new u0(this).s(DeviceViewModel.class);
        this.viewModel2 = deviceViewModel;
        deviceViewModel.getConnectStateLiveData().e(this, new d(2, this));
        DeviceListViewModel deviceListViewModel = (DeviceListViewModel) new u0(this).s(DeviceListViewModel.class);
        this.viewModel = deviceListViewModel;
        deviceListViewModel.getDeviceListLiveData().e(this, new d(3, this));
        DevicePopViewModel devicePopViewModel = (DevicePopViewModel) new u0(requireActivity()).s(DevicePopViewModel.class);
        this.devicePopViewModel = devicePopViewModel;
        devicePopViewModel.getDevicePopInfoLiveData().e(this, new d(4, this));
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initListener() {
        ((FragmentDeviceListBinding) this.binding).deviceListAdd.setOnClickListener(new AnonymousClass1());
        this.adapter.setOnItemClickListener(new d(0, this));
        this.adapter.setOnItemLongClickListener(new d(1, this));
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initView() {
        ((FragmentDeviceListBinding) this.binding).getRoot().setPadding(0, ThemeUtil.getStatusBarHeight(requireContext()), 0, 0);
        DeviceListAdapter deviceListAdapter = new DeviceListAdapter();
        this.adapter = deviceListAdapter;
        ((FragmentDeviceListBinding) this.binding).rvDeviceList.setAdapter(deviceListAdapter);
        RecyclerView recyclerView = ((FragmentDeviceListBinding) this.binding).rvDeviceList;
        getContext();
        recyclerView.setLayoutManager(new GridLayoutManager());
        ((FragmentDeviceListBinding) this.binding).rvDeviceList.setHasFixedSize(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.viewModel.getDeviceList();
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public FragmentDeviceListBinding getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return FragmentDeviceListBinding.inflate(getLayoutInflater());
    }
}
