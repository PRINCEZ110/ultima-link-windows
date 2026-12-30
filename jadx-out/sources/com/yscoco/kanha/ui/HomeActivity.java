package com.yscoco.kanha.ui;

import android.os.Handler;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import com.yscoco.kanha.R;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.databinding.ActivityHomeBinding;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.ui.adapter.ViewPagerAdapter;
import com.yscoco.kanha.ui.base.BaseActivity;
import com.yscoco.kanha.ui.fragment.DeviceFragment;
import com.yscoco.kanha.ui.fragment.DeviceListFragment;
import com.yscoco.kanha.ui.fragment.MeFragment;
import com.yscoco.kanha.ui.fragment.ServiceFragment;
import com.yscoco.kanha.ui.fragment.StoreFragment;
import com.yscoco.kanha.util.AnrDebugLog;
import com.yscoco.lib.util.ThemeUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HomeActivity extends BaseActivity<ActivityHomeBinding> {
    private final List<Fragment> fragments = new ArrayList();
    private DeviceFragment deviceFragment = new DeviceFragment();
    private DeviceListFragment deviceListFragment = new DeviceListFragment();
    private MeFragment meFragment = new MeFragment();
    private StoreFragment storeFragment = new StoreFragment();
    private ServiceFragment serviceFragment = new ServiceFragment();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$changeFragment$0(int i3) {
        ((ActivityHomeBinding) this.binding).viewPager.c(i3, false);
    }

    public void changeFragment(int i3) {
        int currentItem = ((ActivityHomeBinding) this.binding).viewPager.getCurrentItem();
        if (currentItem == 1 || currentItem == 0) {
            new Handler().postDelayed(new d(i3, 0, this), 500L);
        }
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initData() {
        long jStart = AnrDebugLog.start();
        AnrDebugLog.log(this.TAG, "initData start");
        long jStart2 = AnrDebugLog.start();
        DeviceInfo currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
        AnrDebugLog.logWithDuration(this.TAG, "DeviceManager.getCurrentDeviceInfo", jStart2);
        if (currentDeviceInfo == null || !currentDeviceInfo.isConnected()) {
            ((ActivityHomeBinding) this.binding).viewPager.c(0, false);
        } else {
            ((ActivityHomeBinding) this.binding).viewPager.c(1, false);
        }
        ((ActivityHomeBinding) this.binding).viewPager.setUserInputEnabled(false);
        long jStart3 = AnrDebugLog.start();
        ((ActivityHomeBinding) this.binding).homeNavigation.setOnItemSelectedListener(new com.google.android.material.navigation.h() { // from class: com.yscoco.kanha.ui.HomeActivity.1
            @Override // com.google.android.material.navigation.h
            public boolean onNavigationItemSelected(MenuItem menuItem) {
                DeviceInfo currentDeviceInfo2 = DeviceManager.getInstance().getCurrentDeviceInfo();
                if ((currentDeviceInfo2 == null || !currentDeviceInfo2.isConnected()) && menuItem.getItemId() == R.id.action_home) {
                    ((ActivityHomeBinding) ((BaseActivity) HomeActivity.this).binding).viewPager.c(0, false);
                    return true;
                }
                if (menuItem.getItemId() == R.id.action_home && DeviceManager.getInstance().getCurrentDeviceInfo().isConnected()) {
                    ((ActivityHomeBinding) ((BaseActivity) HomeActivity.this).binding).viewPager.c(1, false);
                    return true;
                }
                if (menuItem.getItemId() == R.id.action_service) {
                    ((ActivityHomeBinding) ((BaseActivity) HomeActivity.this).binding).viewPager.c(2, false);
                }
                if (menuItem.getItemId() == R.id.action_store) {
                    ((ActivityHomeBinding) ((BaseActivity) HomeActivity.this).binding).viewPager.c(3, false);
                }
                if (menuItem.getItemId() == R.id.action_mine) {
                    ((ActivityHomeBinding) ((BaseActivity) HomeActivity.this).binding).viewPager.c(4, false);
                }
                return true;
            }
        });
        AnrDebugLog.logWithDuration(this.TAG, "setOnItemSelectedListener", jStart3);
        AnrDebugLog.logWithDuration(this.TAG, "initData end (total)", jStart);
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
        long jStart = AnrDebugLog.start();
        AnrDebugLog.log(this.TAG, "initView start");
        ThemeUtil.setStatusBarTransparent(getWindow());
        this.fragments.add(this.deviceListFragment);
        this.fragments.add(this.deviceFragment);
        this.fragments.add(this.serviceFragment);
        this.fragments.add(this.storeFragment);
        this.fragments.add(this.meFragment);
        long jStart2 = AnrDebugLog.start();
        ((ActivityHomeBinding) this.binding).viewPager.setAdapter(new ViewPagerAdapter(getSupportFragmentManager(), getLifecycle()));
        AnrDebugLog.logWithDuration(this.TAG, "ViewPager setAdapter", jStart2);
        long jStart3 = AnrDebugLog.start();
        ((ActivityHomeBinding) this.binding).viewPager.setOffscreenPageLimit(2);
        AnrDebugLog.logWithDuration(this.TAG, "setOffscreenPageLimit(2)", jStart3);
        AnrDebugLog.logWithDuration(this.TAG, "initView end (total)", jStart);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (((ActivityHomeBinding) this.binding).viewPager.getCurrentItem() == 1) {
            ((ActivityHomeBinding) this.binding).viewPager.setCurrentItem(0);
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public ActivityHomeBinding getViewBinding() {
        return ActivityHomeBinding.inflate(getLayoutInflater());
    }
}
