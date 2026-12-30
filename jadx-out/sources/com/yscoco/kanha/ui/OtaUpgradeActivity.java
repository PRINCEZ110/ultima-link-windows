package com.yscoco.kanha.ui;

import android.app.Application;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.u0;
import androidx.lifecycle.z;
import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.yscoco.kanha.R;
import com.yscoco.kanha.data.BatteryInfo;
import com.yscoco.kanha.databinding.ActivityOtaUpgradeBinding;
import com.yscoco.kanha.ui.base.BaseActivity;
import com.yscoco.kanha.viewmodel.DeviceViewModel;
import com.yscoco.kanha.viewmodel.OtaViewModel;
import com.yscoco.lib.util.LogUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class OtaUpgradeActivity extends BaseActivity<ActivityOtaUpgradeBinding> {
    private boolean allow;
    private OtaViewModel viewModel;
    private DeviceViewModel viewModel2;

    public static int compareVersion(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        for (int i3 = 0; i3 < strArrSplit.length && i3 < strArrSplit2.length; i3++) {
            int i6 = Integer.parseInt(strArrSplit[i3]);
            int i7 = Integer.parseInt(strArrSplit2[i3]);
            if (i6 < i7) {
                return -1;
            }
            if (i6 > i7) {
                return 1;
            }
        }
        if (strArrSplit.length != strArrSplit2.length) {
            return strArrSplit.length - strArrSplit2.length;
        }
        return 0;
    }

    private File getUpgradeFile() {
        Application application = getApplication();
        File file = new File(application.getFilesDir(), "update.ufw");
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = application.openFileOutput(file.getName(), 0);
            InputStream inputStreamOpen = application.getAssets().open("update.ufw", 3);
            byte[] bArr = new byte[1024];
            while (true) {
                int i3 = inputStreamOpen.read(bArr);
                if (i3 == -1) {
                    inputStreamOpen.close();
                    fileOutputStreamOpenFileOutput.close();
                    return file;
                }
                fileOutputStreamOpenFileOutput.write(bArr, 0, i3);
            }
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$0(Boolean bool) {
        updateUi(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBatteryUI(BatteryInfo batteryInfo) {
        if (batteryInfo.getRightBattery() <= 20 || batteryInfo.getLeftBattery() <= 20) {
            this.allow = false;
        } else {
            this.allow = true;
        }
    }

    private void updateUi(boolean z4) {
        if (z4) {
            return;
        }
        finish();
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initData() {
        this.viewModel2 = (DeviceViewModel) new u0(this).s(DeviceViewModel.class);
        this.viewModel = (OtaViewModel) new u0(this).s(OtaViewModel.class);
        final int i3 = 0;
        this.viewModel2.getConnectStateLiveData().e(this, new z(this) { // from class: com.yscoco.kanha.ui.j

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ OtaUpgradeActivity f8235b;

            {
                this.f8235b = this;
            }

            @Override // androidx.lifecycle.z
            public final void onChanged(Object obj) {
                switch (i3) {
                    case 0:
                        this.f8235b.lambda$initData$0((Boolean) obj);
                        break;
                    default:
                        this.f8235b.updateBatteryUI((BatteryInfo) obj);
                        break;
                }
            }
        });
        String versionName = this.viewModel.getVersionName();
        final int i6 = 1;
        this.viewModel2.getBatteryLiveData().e(this, new z(this) { // from class: com.yscoco.kanha.ui.j

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ OtaUpgradeActivity f8235b;

            {
                this.f8235b = this;
            }

            @Override // androidx.lifecycle.z
            public final void onChanged(Object obj) {
                switch (i6) {
                    case 0:
                        this.f8235b.lambda$initData$0((Boolean) obj);
                        break;
                    default:
                        this.f8235b.updateBatteryUI((BatteryInfo) obj);
                        break;
                }
            }
        });
        String strSubstring = versionName.substring(Math.max(0, versionName.length() - 5));
        ((ActivityOtaUpgradeBinding) this.binding).textview2.setText(strSubstring);
        this.viewModel2.getBattery();
        Log.i("99998888", strSubstring);
        if (compareVersion(strSubstring, "1.0.0") != 0) {
            if (compareVersion(strSubstring, "1.0.0") == -1) {
                ((ActivityOtaUpgradeBinding) this.binding).textview3.setText(R.string.has_new_version_to_update);
                return;
            }
            return;
        }
        ((ActivityOtaUpgradeBinding) this.binding).textview3.setText(R.string.latest_version);
        ((ActivityOtaUpgradeBinding) this.binding).textview4.setVisibility(8);
        ((ActivityOtaUpgradeBinding) this.binding).textView5.setVisibility(8);
        ((ActivityOtaUpgradeBinding) this.binding).textView6.setVisibility(8);
        ((ActivityOtaUpgradeBinding) this.binding).textview7.setVisibility(8);
        ((ActivityOtaUpgradeBinding) this.binding).textView8.setVisibility(8);
        ((ActivityOtaUpgradeBinding) this.binding).textView9.setVisibility(8);
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
        ((ActivityOtaUpgradeBinding) this.binding).ivArrow.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.OtaUpgradeActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                OtaUpgradeActivity.this.finish();
            }
        });
        ((ActivityOtaUpgradeBinding) this.binding).dateUpdate.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.OtaUpgradeActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (OtaUpgradeActivity.this.allow) {
                    OtaUpgradeActivity.this.viewModel.startOta(new IUpgradeCallback() { // from class: com.yscoco.kanha.ui.OtaUpgradeActivity.2.1
                        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
                        public void onCancelOTA() {
                            LogUtil.info("kanhalog", "onCancelOTA");
                        }

                        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
                        public void onError(BaseError baseError) {
                            LogUtil.info("kanhalog", "onError: " + baseError);
                        }

                        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
                        public void onNeedReconnect(String str, boolean z4) {
                        }

                        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
                        public void onProgress(int i3, float f) {
                            Log.i("kanhalog", "onProgress: " + i3);
                            ((ActivityOtaUpgradeBinding) ((BaseActivity) OtaUpgradeActivity.this).binding).dateUpdate.setText(f + "%");
                            if (f == 100.0f) {
                                ((ActivityOtaUpgradeBinding) ((BaseActivity) OtaUpgradeActivity.this).binding).dateUpdate.setText(R.string.upgrade_success);
                            }
                        }

                        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
                        public void onStartOTA() {
                            LogUtil.info("kanhalog", "onStartOTA");
                        }

                        @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeCallback
                        public void onStopOTA() {
                            ((ActivityOtaUpgradeBinding) ((BaseActivity) OtaUpgradeActivity.this).binding).dateUpdate.setText(R.string.upgrade_success);
                        }
                    });
                } else {
                    ((ActivityOtaUpgradeBinding) ((BaseActivity) OtaUpgradeActivity.this).binding).dateUpdate.setText(R.string.ota_warming2);
                }
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public ActivityOtaUpgradeBinding getViewBinding() {
        return ActivityOtaUpgradeBinding.inflate(getLayoutInflater());
    }
}
