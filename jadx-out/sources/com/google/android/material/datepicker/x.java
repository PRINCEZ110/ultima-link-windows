package com.google.android.material.datepicker;

import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.s1;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;
import n0.a1;

/* JADX INFO: loaded from: classes.dex */
public final class x extends s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f4359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MaterialCalendarGridView f4360b;

    public x(LinearLayout linearLayout, boolean z4) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.f4359a = textView;
        WeakHashMap weakHashMap = a1.f9068a;
        new n0.e0(R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).d(textView, Boolean.TRUE);
        this.f4360b = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (z4) {
            return;
        }
        textView.setVisibility(8);
    }
}
