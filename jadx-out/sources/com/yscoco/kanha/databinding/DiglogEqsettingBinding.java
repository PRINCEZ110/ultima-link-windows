package com.yscoco.kanha.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;
import p1.a;

/* JADX INFO: loaded from: classes.dex */
public final class DiglogEqsettingBinding implements a {
    private final ConstraintLayout rootView;

    private DiglogEqsettingBinding(ConstraintLayout constraintLayout) {
        this.rootView = constraintLayout;
    }

    public static DiglogEqsettingBinding bind(View view) {
        if (view != null) {
            return new DiglogEqsettingBinding((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static DiglogEqsettingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DiglogEqsettingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R.layout.diglog_eqsetting, viewGroup, false);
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
