package com.yscoco.kanha.ui.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import androidx.lifecycle.m;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.yscoco.kanha.ui.fragment.DeviceFragment;
import com.yscoco.kanha.ui.fragment.DeviceListFragment;
import com.yscoco.kanha.ui.fragment.MeFragment;
import com.yscoco.kanha.ui.fragment.ServiceFragment;
import com.yscoco.kanha.ui.fragment.StoreFragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ViewPagerAdapter extends FragmentStateAdapter {
    private DeviceFragment deviceFragment;
    private DeviceListFragment deviceListFragment;
    private final List<Fragment> fragments;
    private MeFragment meFragment;
    private ServiceFragment serviceFragment;
    private StoreFragment storeFragment;

    public ViewPagerAdapter(s0 s0Var, m mVar) {
        super(s0Var, mVar);
        ArrayList arrayList = new ArrayList();
        this.fragments = arrayList;
        this.deviceFragment = new DeviceFragment();
        this.deviceListFragment = new DeviceListFragment();
        this.meFragment = new MeFragment();
        this.serviceFragment = new ServiceFragment();
        this.storeFragment = new StoreFragment();
        arrayList.add(this.deviceListFragment);
        arrayList.add(this.deviceFragment);
        arrayList.add(this.serviceFragment);
        arrayList.add(this.storeFragment);
        arrayList.add(this.meFragment);
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i3) {
        return this.fragments.get(i3);
    }

    @Override // androidx.recyclerview.widget.t0
    public int getItemCount() {
        return this.fragments.size();
    }
}
