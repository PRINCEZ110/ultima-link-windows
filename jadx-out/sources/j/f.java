package j;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.yscoco.kanha.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8748a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f8749b;

    public f(g gVar) {
        this.f8749b = gVar;
        a();
    }

    public final void a() {
        k kVar = this.f8749b.f8752c;
        m mVar = kVar.f8780v;
        if (mVar != null) {
            kVar.i();
            ArrayList arrayList = kVar.f8769j;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (((m) arrayList.get(i3)) == mVar) {
                    this.f8748a = i3;
                    return;
                }
            }
        }
        this.f8748a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final m getItem(int i3) {
        g gVar = this.f8749b;
        k kVar = gVar.f8752c;
        kVar.i();
        ArrayList arrayList = kVar.f8769j;
        gVar.getClass();
        int i6 = this.f8748a;
        if (i6 >= 0 && i3 >= i6) {
            i3++;
        }
        return (m) arrayList.get(i3);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        g gVar = this.f8749b;
        k kVar = gVar.f8752c;
        kVar.i();
        int size = kVar.f8769j.size();
        gVar.getClass();
        return this.f8748a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        return i3;
    }

    @Override // android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f8749b.f8751b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((y) view).b(getItem(i3));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
