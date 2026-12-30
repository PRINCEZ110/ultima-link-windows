package m1;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f8982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8983b;

    public i(View view, ArrayList arrayList) {
        this.f8982a = view;
        this.f8983b = arrayList;
    }

    @Override // m1.m
    public final void e(n nVar) {
        nVar.v(this);
        this.f8982a.setVisibility(8);
        ArrayList arrayList = this.f8983b;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((View) arrayList.get(i3)).setVisibility(0);
        }
    }

    @Override // m1.m
    public final void a() {
    }

    @Override // m1.m
    public final void b() {
    }

    @Override // m1.m
    public final void c() {
    }

    @Override // m1.m
    public final void d() {
    }
}
