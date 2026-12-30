package v4;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class b extends m2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Typeface f10638h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f10639i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10640j;

    public b(a aVar, Typeface typeface) {
        this.f10638h = typeface;
        this.f10639i = aVar;
    }

    @Override // m2.a
    public final void H(int i3) {
        if (this.f10640j) {
            return;
        }
        this.f10639i.u(this.f10638h);
    }

    @Override // m2.a
    public final void I(Typeface typeface, boolean z4) {
        if (this.f10640j) {
            return;
        }
        this.f10639i.u(typeface);
    }
}
