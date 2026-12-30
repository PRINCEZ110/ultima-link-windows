package j;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: loaded from: classes.dex */
public final class g implements x, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f8750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutInflater f8751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f8752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ExpandedMenuView f8753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w f8754e;
    public f f;

    public g(ContextWrapper contextWrapper) {
        this.f8750a = contextWrapper;
        this.f8751b = LayoutInflater.from(contextWrapper);
    }

    @Override // j.x
    public final void a(k kVar, boolean z4) {
        w wVar = this.f8754e;
        if (wVar != null) {
            wVar.a(kVar, z4);
        }
    }

    @Override // j.x
    public final boolean c(m mVar) {
        return false;
    }

    @Override // j.x
    public final void e(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f8753d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // j.x
    public final void f(boolean z4) {
        f fVar = this.f;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // j.x
    public final int getId() {
        return 0;
    }

    @Override // j.x
    public final void h(Context context, k kVar) {
        if (this.f8750a != null) {
            this.f8750a = context;
            if (this.f8751b == null) {
                this.f8751b = LayoutInflater.from(context);
            }
        }
        this.f8752c = kVar;
        f fVar = this.f;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // j.x
    public final boolean i() {
        return false;
    }

    @Override // j.x
    public final Parcelable j() {
        if (this.f8753d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f8753d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // j.x
    public final boolean k(m mVar) {
        return false;
    }

    @Override // j.x
    public final void l(w wVar) {
        throw null;
    }

    @Override // j.x
    public final boolean m(d0 d0Var) {
        boolean zHasVisibleItems = d0Var.hasVisibleItems();
        Context context = d0Var.f8761a;
        if (!zHasVisibleItems) {
            return false;
        }
        l lVar = new l();
        lVar.f8783a = d0Var;
        androidx.appcompat.app.i iVar = new androidx.appcompat.app.i(context);
        androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) iVar.f362b;
        g gVar = new g(eVar.f287a);
        lVar.f8785c = gVar;
        gVar.f8754e = lVar;
        d0Var.b(gVar, context);
        g gVar2 = lVar.f8785c;
        if (gVar2.f == null) {
            gVar2.f = new f(gVar2);
        }
        eVar.f292g = gVar2.f;
        eVar.f293h = lVar;
        View view = d0Var.f8773o;
        if (view != null) {
            eVar.f291e = view;
        } else {
            eVar.f289c = d0Var.f8772n;
            eVar.f290d = d0Var.m;
        }
        eVar.f = lVar;
        androidx.appcompat.app.j jVarA = iVar.a();
        lVar.f8784b = jVarA;
        jVarA.setOnDismissListener(lVar);
        WindowManager.LayoutParams attributes = lVar.f8784b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        lVar.f8784b.show();
        w wVar = this.f8754e;
        if (wVar == null) {
            return true;
        }
        wVar.e(d0Var);
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j2) {
        this.f8752c.q(this.f.getItem(i3), this, 0);
    }
}
