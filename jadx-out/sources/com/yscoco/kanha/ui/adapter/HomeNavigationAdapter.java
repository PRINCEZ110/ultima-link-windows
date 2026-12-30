package com.yscoco.kanha.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t0;
import com.yscoco.kanha.R;
import com.yscoco.kanha.data.HomeNavigationItem;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HomeNavigationAdapter extends t0 {
    private LayoutInflater inflater;
    private Context mContext;
    private List<HomeNavigationItem> mData;

    public class HomeNavigationHolder extends s1 {
        ImageView iv;
        TextView tv;

        public HomeNavigationHolder(View view) {
            super(view);
            this.tv = (TextView) view.findViewById(R.id.tv_home_navigation);
            this.iv = (ImageView) view.findViewById(R.id.iv_home_navigation);
        }
    }

    public HomeNavigationAdapter(Context context, List<HomeNavigationItem> list) {
        this.mContext = context;
        this.mData = list;
        this.inflater = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.t0
    public int getItemCount() {
        return 0;
    }

    @Override // androidx.recyclerview.widget.t0
    public HomeNavigationHolder onCreateViewHolder(ViewGroup viewGroup, int i3) {
        return null;
    }

    @Override // androidx.recyclerview.widget.t0
    public void onBindViewHolder(HomeNavigationHolder homeNavigationHolder, int i3) {
        HomeNavigationItem homeNavigationItem = this.mData.get(i3);
        homeNavigationHolder.tv.setText(homeNavigationItem.getName());
        homeNavigationHolder.iv.setImageResource(homeNavigationItem.getItemPicture());
    }
}
