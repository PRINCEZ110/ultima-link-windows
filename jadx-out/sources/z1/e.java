package z1;

import a3.n;
import androidx.emoji2.text.u;
import com.airbnb.lottie.j;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f11108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f11109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f11111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Layer$LayerType f11112e;
    public final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f11113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f11114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x1.d f11115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f11116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f11117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f11118l;
    public final float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f11119n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f11120o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f11121p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final x1.a f11122q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final u f11123r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final x1.b f11124s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f11125t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Layer$MatteType f11126u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f11127v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final t4.b f11128w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final b2.i f11129x;

    public e(List list, j jVar, String str, long j2, Layer$LayerType layer$LayerType, long j5, String str2, List list2, x1.d dVar, int i3, int i6, int i7, float f, float f3, float f7, float f8, x1.a aVar, u uVar, List list3, Layer$MatteType layer$MatteType, x1.b bVar, boolean z4, t4.b bVar2, b2.i iVar) {
        this.f11108a = list;
        this.f11109b = jVar;
        this.f11110c = str;
        this.f11111d = j2;
        this.f11112e = layer$LayerType;
        this.f = j5;
        this.f11113g = str2;
        this.f11114h = list2;
        this.f11115i = dVar;
        this.f11116j = i3;
        this.f11117k = i6;
        this.f11118l = i7;
        this.m = f;
        this.f11119n = f3;
        this.f11120o = f7;
        this.f11121p = f8;
        this.f11122q = aVar;
        this.f11123r = uVar;
        this.f11125t = list3;
        this.f11126u = layer$MatteType;
        this.f11124s = bVar;
        this.f11127v = z4;
        this.f11128w = bVar2;
        this.f11129x = iVar;
    }

    public final String a(String str) {
        int i3;
        StringBuilder sbQ = n.q(str);
        sbQ.append(this.f11110c);
        sbQ.append("\n");
        j jVar = this.f11109b;
        e eVar = (e) jVar.f2991h.c(this.f, null);
        if (eVar != null) {
            sbQ.append("\t\tParents: ");
            sbQ.append(eVar.f11110c);
            for (e eVar2 = (e) jVar.f2991h.c(eVar.f, null); eVar2 != null; eVar2 = (e) jVar.f2991h.c(eVar2.f, null)) {
                sbQ.append("->");
                sbQ.append(eVar2.f11110c);
            }
            sbQ.append(str);
            sbQ.append("\n");
        }
        List list = this.f11114h;
        if (!list.isEmpty()) {
            sbQ.append(str);
            sbQ.append("\tMasks: ");
            sbQ.append(list.size());
            sbQ.append("\n");
        }
        int i6 = this.f11116j;
        if (i6 != 0 && (i3 = this.f11117k) != 0) {
            sbQ.append(str);
            sbQ.append("\tBackground: ");
            sbQ.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i6), Integer.valueOf(i3), Integer.valueOf(this.f11118l)));
        }
        List list2 = this.f11108a;
        if (!list2.isEmpty()) {
            sbQ.append(str);
            sbQ.append("\tShapes:\n");
            for (Object obj : list2) {
                sbQ.append(str);
                sbQ.append("\t\t");
                sbQ.append(obj);
                sbQ.append("\n");
            }
        }
        return sbQ.toString();
    }

    public final String toString() {
        return a("");
    }
}
