package t1;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements x1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10217a;

    public c() {
        this.f10217a = new ArrayList();
    }

    @Override // x1.e
    public u1.e a() {
        ArrayList arrayList = this.f10217a;
        return ((e2.a) arrayList.get(0)).c() ? new u1.j(1, arrayList) : new u1.m(arrayList);
    }

    @Override // x1.e
    public List b() {
        return this.f10217a;
    }

    @Override // x1.e
    public boolean c() {
        ArrayList arrayList = this.f10217a;
        return arrayList.size() == 1 && ((e2.a) arrayList.get(0)).c();
    }

    public void d(Path path) {
        ArrayList arrayList = this.f10217a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            u uVar = (u) arrayList.get(size);
            com.blankj.utilcode.util.r rVar = d2.g.f8337a;
            if (uVar != null && !uVar.f10324a) {
                d2.g.a(path, uVar.f10327d.l() / 100.0f, uVar.f10328e.l() / 100.0f, uVar.f.l() / 360.0f);
            }
        }
    }

    public c(ArrayList arrayList) {
        this.f10217a = arrayList;
    }
}
