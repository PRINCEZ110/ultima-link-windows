package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class a implements v.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f1175d;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1177g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f1172a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1173b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1174c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public DependencyNode$Type f1176e = DependencyNode$Type.f1161a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1178h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f1179i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1180j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f1181k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f1182l = new ArrayList();

    public a(f fVar) {
        this.f1175d = fVar;
    }

    @Override // v.d
    public final void a(v.d dVar) {
        ArrayList arrayList = this.f1182l;
        int size = arrayList.size();
        int i3 = 0;
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            if (!((a) obj).f1180j) {
                return;
            }
        }
        this.f1174c = true;
        f fVar = this.f1172a;
        if (fVar != null) {
            fVar.a(this);
        }
        if (this.f1173b) {
            this.f1175d.a(this);
            return;
        }
        int size2 = arrayList.size();
        a aVar = null;
        int i7 = 0;
        while (i7 < size2) {
            Object obj2 = arrayList.get(i7);
            i7++;
            a aVar2 = (a) obj2;
            if (!(aVar2 instanceof b)) {
                i3++;
                aVar = aVar2;
            }
        }
        if (aVar != null && i3 == 1 && aVar.f1180j) {
            b bVar = this.f1179i;
            if (bVar != null) {
                if (!bVar.f1180j) {
                    return;
                } else {
                    this.f = this.f1178h * bVar.f1177g;
                }
            }
            d(aVar.f1177g + this.f);
        }
        f fVar2 = this.f1172a;
        if (fVar2 != null) {
            fVar2.a(this);
        }
    }

    public final void b(f fVar) {
        this.f1181k.add(fVar);
        if (this.f1180j) {
            fVar.a(fVar);
        }
    }

    public final void c() {
        this.f1182l.clear();
        this.f1181k.clear();
        this.f1180j = false;
        this.f1177g = 0;
        this.f1174c = false;
        this.f1173b = false;
    }

    public void d(int i3) {
        if (this.f1180j) {
            return;
        }
        this.f1180j = true;
        this.f1177g = i3;
        ArrayList arrayList = this.f1181k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            v.d dVar = (v.d) obj;
            dVar.a(dVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1175d.f1187b.Y);
        sb.append(":");
        sb.append(this.f1176e);
        sb.append("(");
        sb.append(this.f1180j ? Integer.valueOf(this.f1177g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f1182l.size());
        sb.append(":d=");
        sb.append(this.f1181k.size());
        sb.append(">");
        return sb.toString();
    }
}
