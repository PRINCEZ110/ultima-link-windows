package y4;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f10910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10911b;

    public b(float f, d dVar) {
        while (dVar instanceof b) {
            dVar = ((b) dVar).f10910a;
            f += ((b) dVar).f10911b;
        }
        this.f10910a = dVar;
        this.f10911b = f;
    }

    @Override // y4.d
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f10910a.a(rectF) + this.f10911b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f10910a.equals(bVar.f10910a) && this.f10911b == bVar.f10911b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10910a, Float.valueOf(this.f10911b)});
    }
}
