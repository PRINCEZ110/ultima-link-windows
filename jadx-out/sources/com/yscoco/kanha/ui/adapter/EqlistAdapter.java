package com.yscoco.kanha.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t0;
import com.yscoco.kanha.R;
import com.yscoco.kanha.constant.protocol.EqPreset;
import com.yscoco.kanha.data.EqInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EqlistAdapter extends t0 {
    private List<EqInfo> mData;
    private OnItemClickListener onItemClickListener;

    public class EqViewHolder extends s1 {
        ImageView iv;
        TextView tv;

        public EqViewHolder(View view) {
            super(view);
            this.tv = (TextView) view.findViewById(R.id.tv_name);
        }
    }

    public interface OnItemClickListener {
        void onClick(EqPreset eqPreset);
    }

    public EqlistAdapter(List<EqInfo> list) {
        this.mData = list;
    }

    private EqViewHolder createViewHolder(ViewGroup viewGroup) {
        return new EqViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.preset_eq_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.t0
    public int getItemCount() {
        return this.mData.size();
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.t0
    public void onBindViewHolder(EqViewHolder eqViewHolder, int i3) {
        final EqInfo eqInfo = this.mData.get(i3);
        eqViewHolder.tv.setSelected(eqInfo.isSelect());
        eqViewHolder.tv.setText(eqInfo.getName());
        eqViewHolder.tv.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.adapter.EqlistAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EqlistAdapter.this.onItemClickListener != null) {
                    EqlistAdapter.this.onItemClickListener.onClick(eqInfo.getEqPreset());
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.t0
    public EqViewHolder onCreateViewHolder(ViewGroup viewGroup, int i3) {
        return createViewHolder(viewGroup);
    }
}
