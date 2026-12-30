package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.app.u0;
import j.j;
import j.k;
import j.m;
import j.z;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements j, z, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f471b = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f472a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // j.z
    public final void a(k kVar) {
        this.f472a = kVar;
    }

    @Override // j.j
    public final boolean c(m mVar) {
        return this.f472a.q(mVar, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j2) {
        c((m) getAdapter().getItem(i3));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        u0 u0VarJ = u0.J(context, attributeSet, f471b, i3);
        TypedArray typedArray = (TypedArray) u0VarJ.f423c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(u0VarJ.y(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(u0VarJ.y(1));
        }
        u0VarJ.L();
    }
}
