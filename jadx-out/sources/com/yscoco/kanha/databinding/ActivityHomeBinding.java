package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.yscoco.kanha.R;
import o3.e;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityHomeBinding implements a {
    public final BottomNavigationView homeNavigation;
    private final ConstraintLayout rootView;
    public final ViewPager2 viewPager;

    private ActivityHomeBinding(ConstraintLayout constraintLayout, BottomNavigationView bottomNavigationView, ViewPager2 viewPager2) {
        this.rootView = constraintLayout;
        this.homeNavigation = bottomNavigationView;
        this.viewPager = viewPager2;
    }

    public static ActivityHomeBinding bind(View view) {
        int i3 = R.id.home_navigation;
        BottomNavigationView bottomNavigationView = (BottomNavigationView) e.g(view, i3);
        if (bottomNavigationView != null) {
            i3 = R.id.viewPager;
            ViewPager2 viewPager2 = (ViewPager2) e.g(view, i3);
            if (viewPager2 != null) {
                return new ActivityHomeBinding((ConstraintLayout) view, bottomNavigationView, viewPager2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static ActivityHomeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityHomeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_home, viewGroup, false);
        if (z4) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p1.a
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
