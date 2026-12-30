package h4;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8548a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f8550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f8551d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f8549b = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8552e = -1;
    public int f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8553g = 0.0f;

    public c(float f) {
        this.f8548a = f;
    }

    public final void a(float f, float f3, float f7, boolean z4) {
        if (f7 <= 0.0f) {
            return;
        }
        d dVar = new d(Float.MIN_VALUE, f, f3, f7);
        ArrayList arrayList = this.f8549b;
        if (z4) {
            if (this.f8550c == null) {
                this.f8550c = dVar;
                this.f8552e = arrayList.size();
            }
            if (this.f != -1 && arrayList.size() - this.f > 1) {
                throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
            }
            if (f7 != this.f8550c.f8557d) {
                throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
            }
            this.f8551d = dVar;
            this.f = arrayList.size();
        } else {
            if (this.f8550c == null && f7 < this.f8553g) {
                throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
            }
            if (this.f8551d != null && f7 > this.f8553g) {
                throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
            }
        }
        this.f8553g = f7;
        arrayList.add(dVar);
    }

    public final e b() {
        if (this.f8550c == null) {
            throw new IllegalStateException("There must be a keyline marked as focal.");
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = this.f8549b;
            int size = arrayList2.size();
            float f = this.f8548a;
            if (i3 >= size) {
                return new e(f, arrayList, this.f8552e, this.f);
            }
            d dVar = (d) arrayList2.get(i3);
            arrayList.add(new d((i3 * f) + (this.f8550c.f8555b - (this.f8552e * f)), dVar.f8555b, dVar.f8556c, dVar.f8557d));
            i3++;
        }
    }
}
