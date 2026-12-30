package com.yscoco.kanha.ui.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import androidx.lifecycle.m;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FragmentListAdapter extends FragmentStateAdapter {
    private final List<Fragment> fragmentList;

    public FragmentListAdapter(s0 s0Var, m mVar, List<Fragment> list) {
        super(s0Var, mVar);
        this.fragmentList = list;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i3) {
        return this.fragmentList.get(i3);
    }

    @Override // androidx.recyclerview.widget.t0
    public int getItemCount() {
        return this.fragmentList.size();
    }
}
