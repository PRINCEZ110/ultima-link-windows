package m1;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import com.yscoco.kanha.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class z extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f9039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f9040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f9041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f9042d;

    public z(g gVar, ViewGroup viewGroup, View view, View view2) {
        this.f9042d = gVar;
        this.f9039a = viewGroup;
        this.f9040b = view;
        this.f9041c = view2;
    }

    @Override // m1.o, m1.m
    public final void b() {
        this.f9039a.getOverlay().remove(this.f9040b);
    }

    @Override // m1.o, m1.m
    public final void c() {
        View view = this.f9040b;
        if (view.getParent() == null) {
            this.f9039a.getOverlay().add(view);
            return;
        }
        g gVar = this.f9042d;
        ArrayList arrayList = gVar.m;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).cancel();
        }
        ArrayList arrayList2 = gVar.f9012q;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) gVar.f9012q.clone();
        int size2 = arrayList3.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((m) arrayList3.get(i3)).d();
        }
    }

    @Override // m1.m
    public final void e(n nVar) {
        this.f9041c.setTag(R.id.save_overlay_view, null);
        this.f9039a.getOverlay().remove(this.f9040b);
        nVar.v(this);
    }
}
