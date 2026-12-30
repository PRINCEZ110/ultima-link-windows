package y1;

import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.airbnb.lottie.w;
import t1.p;
import t1.q;
import t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10863a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x1.b f10865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x1.e f10867e;
    public final Object f;

    public i(String str, x1.b bVar, x1.b bVar2, x1.d dVar, boolean z4) {
        this.f10864b = str;
        this.f10865c = bVar;
        this.f10867e = bVar2;
        this.f = dVar;
        this.f10866d = z4;
    }

    @Override // y1.b
    public final t1.d a(w wVar, com.airbnb.lottie.j jVar, z1.b bVar) {
        switch (this.f10863a) {
            case 0:
                return new p(wVar, bVar, this);
            case 1:
                return new q(wVar, bVar, this);
            default:
                return new u(bVar, this);
        }
    }

    public String toString() {
        switch (this.f10863a) {
            case 0:
                return "RectangleShape{position=" + this.f10867e + ", size=" + ((x1.e) this.f) + '}';
            case 1:
            default:
                return super.toString();
            case 2:
                return "Trim Path: {start: " + this.f10865c + ", end: " + ((x1.b) this.f10867e) + ", offset: " + ((x1.b) this.f) + "}";
        }
    }

    public i(String str, x1.e eVar, x1.a aVar, x1.b bVar, boolean z4) {
        this.f10864b = str;
        this.f10867e = eVar;
        this.f = aVar;
        this.f10865c = bVar;
        this.f10866d = z4;
    }

    public i(String str, ShapeTrimPath$Type shapeTrimPath$Type, x1.b bVar, x1.b bVar2, x1.b bVar3, boolean z4) {
        this.f10864b = shapeTrimPath$Type;
        this.f10865c = bVar;
        this.f10867e = bVar2;
        this.f = bVar3;
        this.f10866d = z4;
    }
}
