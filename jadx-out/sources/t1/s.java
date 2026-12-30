package t1;

import android.graphics.Path;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.airbnb.lottie.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s implements n, u1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f10316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u1.n f10317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10318e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f10314a = new Path();
    public final c f = new c();

    public s(w wVar, z1.b bVar, y1.n nVar) {
        this.f10315b = nVar.f10883d;
        this.f10316c = wVar;
        u1.n nVar2 = new u1.n(nVar.f10882c.f10766a);
        this.f10317d = nVar2;
        bVar.d(nVar2);
        nVar2.a(this);
    }

    @Override // u1.a
    public final void b() {
        this.f10318e = false;
        this.f10316c.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:12:0x002d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0039 A[SYNTHETIC] */
    @Override // t1.d
    public final void c(List list, List list2) {
        ArrayList arrayList = null;
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i3 >= arrayList2.size()) {
                this.f10317d.f10500k = arrayList;
                return;
            }
            d dVar = (d) arrayList2.get(i3);
            if (dVar instanceof u) {
                u uVar = (u) dVar;
                if (uVar.f10326c == ShapeTrimPath$Type.f3026a) {
                    this.f.f10217a.add(uVar);
                    uVar.d(this);
                } else if (!(dVar instanceof r)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((r) dVar);
                }
            } else if (!(dVar instanceof r)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((r) dVar);
            }
            i3++;
        }
    }

    @Override // t1.n
    public final Path f() {
        boolean z4 = this.f10318e;
        Path path = this.f10314a;
        if (z4) {
            return path;
        }
        path.reset();
        if (this.f10315b) {
            this.f10318e = true;
            return path;
        }
        Path path2 = (Path) this.f10317d.f();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f.d(path);
        this.f10318e = true;
        return path;
    }
}
