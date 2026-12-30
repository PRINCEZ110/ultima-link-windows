package com.yscoco.kanha.ui;

import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import androidx.appcompat.app.u0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.yscoco.kanha.R;
import com.yscoco.kanha.data.DeviceListItem;
import com.yscoco.kanha.databinding.ActivityScanDeviceBinding;
import com.yscoco.kanha.model.DeviceScanModel;
import com.yscoco.kanha.ui.adapter.DeviceScanListAdapter;
import com.yscoco.kanha.ui.base.BaseActivity;
import com.yscoco.kanha.ui.dialog.LoadingDialogFragment;
import com.yscoco.kanha.ui.dialog.MsgDialogFragment;
import com.yscoco.kanha.util.AnrDebugLog;
import com.yscoco.kanha.viewmodel.DeviceScanViewModel;
import com.yscoco.lib.util.ToastUtil;
import java.util.List;
import org.libpag.PAGFile;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes.dex */
public class DeviceScanActivity extends BaseActivity<ActivityScanDeviceBinding> {
    private DeviceScanListAdapter adapter;
    private final LoadingDialogFragment loadingDialogFragment = new LoadingDialogFragment();
    private final MsgDialogFragment msgDialogFragment = new MsgDialogFragment();
    private DeviceScanViewModel viewModel;

    private void clickScannedDevice(final DeviceListItem deviceListItem) {
        showLoadingDialog();
        this.viewModel.validateDevice(deviceListItem.getMac(), new DeviceScanModel.IResultCallBack() { // from class: com.yscoco.kanha.ui.DeviceScanActivity.2
            @Override // com.yscoco.kanha.model.DeviceScanModel.IResultCallBack
            public void onFail() {
                DeviceScanActivity.this.showValidateFailDialog();
                DeviceScanActivity.this.hideLoadingDialog();
            }

            @Override // com.yscoco.kanha.model.DeviceScanModel.IResultCallBack
            public void onSuccess() {
                DeviceScanActivity.this.connectDevice(deviceListItem.getMac());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideLoadingDialog() {
        if (isDestroyed()) {
            return;
        }
        this.loadingDialogFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$0(List list) {
        this.adapter.submitList(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$1(View view) {
        AnrDebugLog.log(this.TAG, "ivArrow onClick before finish()");
        long jStart = AnrDebugLog.start();
        finish();
        AnrDebugLog.logWithDuration(this.TAG, "ivArrow onClick after finish()", jStart);
    }

    private void showLoadingDialog() {
        if (this.loadingDialogFragment.isAdded()) {
            return;
        }
        this.loadingDialogFragment.show(getSupportFragmentManager(), this.TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showValidateFailDialog() {
        if (this.msgDialogFragment.isAdded()) {
            return;
        }
        this.msgDialogFragment.setTitle("");
        this.msgDialogFragment.setMsg(getString(R.string.device_validate_fail));
        this.msgDialogFragment.setShowCancel(false);
        this.msgDialogFragment.show(getSupportFragmentManager(), this.TAG);
    }

    private void startRotateAnimation(View view) {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setDuration(3000L);
        view.startAnimation(rotateAnimation);
    }

    public void connectDevice(String str) {
        showLoadingDialog();
        this.viewModel.connectDevice(str, new DeviceScanModel.IResultCallBack() { // from class: com.yscoco.kanha.ui.DeviceScanActivity.3
            @Override // com.yscoco.kanha.model.DeviceScanModel.IResultCallBack
            public void onFail() {
                DeviceScanActivity.this.hideLoadingDialog();
                DeviceScanActivity deviceScanActivity = DeviceScanActivity.this;
                ToastUtil.showToast(deviceScanActivity, deviceScanActivity.getString(R.string.device_connect_fail));
            }

            @Override // com.yscoco.kanha.model.DeviceScanModel.IResultCallBack
            public void onSuccess() {
                DeviceScanActivity.this.hideLoadingDialog();
                DeviceScanActivity.this.finish();
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initData() {
        long jStart = AnrDebugLog.start();
        AnrDebugLog.log(this.TAG, "initData start");
        PAGView pAGView = (PAGView) findViewById(R.id.pag);
        long jStart2 = AnrDebugLog.start();
        PAGFile pAGFileLoad = PAGFile.Load(getAssets(), "search.pag");
        AnrDebugLog.logWithDuration(this.TAG, "PAGFile.Load(search.pag)", jStart2);
        long jStart3 = AnrDebugLog.start();
        pAGView.setComposition(pAGFileLoad);
        pAGView.setRepeatCount(0);
        pAGView.play();
        AnrDebugLog.logWithDuration(this.TAG, "PAG setComposition+play", jStart3);
        long jStart4 = AnrDebugLog.start();
        this.viewModel = (DeviceScanViewModel) new u0(this).s(DeviceScanViewModel.class);
        AnrDebugLog.logWithDuration(this.TAG, "ViewModelProvider.get", jStart4);
        long jStart5 = AnrDebugLog.start();
        this.viewModel.getDeviceListLiveData().e(this, new com.google.android.material.search.a(4, this));
        AnrDebugLog.logWithDuration(this.TAG, "observe deviceListLiveData", jStart5);
        AnrDebugLog.logWithDuration(this.TAG, "initData end (total)", jStart);
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
        ((ActivityScanDeviceBinding) this.binding).ivArrow.setOnClickListener(new com.google.android.material.textfield.a(3, this));
        this.adapter.setOnItemClickListener(new DeviceScanListAdapter.OnItemClickListener() { // from class: com.yscoco.kanha.ui.DeviceScanActivity.1
            @Override // com.yscoco.kanha.ui.adapter.DeviceScanListAdapter.OnItemClickListener
            public void onClick(DeviceListItem deviceListItem) {
                DeviceScanActivity.this.connectDevice(deviceListItem.getMac());
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
        this.adapter = new DeviceScanListAdapter();
        ((ActivityScanDeviceBinding) this.binding).rvScanDeviceList.setLayoutManager(new LinearLayoutManager(1));
        ((ActivityScanDeviceBinding) this.binding).rvScanDeviceList.setAdapter(this.adapter);
        ((ActivityScanDeviceBinding) this.binding).rvScanDeviceList.setHasFixedSize(true);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AnrDebugLog.log(this.TAG, "onBackPressed start");
        long jStart = AnrDebugLog.start();
        super.onBackPressed();
        AnrDebugLog.logWithDuration(this.TAG, "onBackPressed end", jStart);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        long jStart = AnrDebugLog.start();
        AnrDebugLog.log(this.TAG, "onDestroy start");
        super.onDestroy();
        AnrDebugLog.logWithDuration(this.TAG, "onDestroy end", jStart);
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public ActivityScanDeviceBinding getViewBinding() {
        return ActivityScanDeviceBinding.inflate(getLayoutInflater());
    }
}
