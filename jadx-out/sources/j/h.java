package j;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f8755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8756b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f8759e;
    public final int f;

    public h(k kVar, LayoutInflater layoutInflater, boolean z4, int i3) {
        this.f8758d = z4;
        this.f8759e = layoutInflater;
        this.f8755a = kVar;
        this.f = i3;
        a();
    }

    public final void a() {
        k kVar = this.f8755a;
        m mVar = kVar.f8780v;
        if (mVar != null) {
            kVar.i();
            ArrayList arrayList = kVar.f8769j;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (((m) arrayList.get(i3)) == mVar) {
                    this.f8756b = i3;
                    return;
                }
            }
        }
        this.f8756b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final m getItem(int i3) {
        ArrayList arrayListL;
        boolean z4 = this.f8758d;
        k kVar = this.f8755a;
        if (z4) {
            kVar.i();
            arrayListL = kVar.f8769j;
        } else {
            arrayListL = kVar.l();
        }
        int i6 = this.f8756b;
        if (i6 >= 0 && i3 >= i6) {
            i3++;
        }
        return (m) arrayListL.get(i3);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z4 = this.f8758d;
        k kVar = this.f8755a;
        if (z4) {
            kVar.i();
            arrayListL = kVar.f8769j;
        } else {
            arrayListL = kVar.l();
        }
        return this.f8756b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        return i3;
    }

    @Override // android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        boolean z4 = false;
        if (view == null) {
            view = this.f8759e.inflate(this.f, viewGroup, false);
        }
        int i6 = getItem(i3).f8787b;
        int i7 = i3 - 1;
        int i8 = i7 >= 0 ? getItem(i7).f8787b : i6;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f8755a.m() && i6 != i8) {
            z4 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z4);
        y yVar = (y) view;
        if (this.f8757c) {
            listMenuItemView.setForceShowIcon(true);
        }
        yVar.b(getItem(i3));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
