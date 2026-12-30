package y1;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PointF f10870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10871c;

    public k(PointF pointF, boolean z4, List list) {
        this.f10870b = pointF;
        this.f10871c = z4;
        this.f10869a = new ArrayList(list);
    }

    public final void a(float f, float f3) {
        if (this.f10870b == null) {
            this.f10870b = new PointF();
        }
        this.f10870b.set(f, f3);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapeData{numCurves=");
        sb.append(this.f10869a.size());
        sb.append("closed=");
        return a3.n.n(sb, this.f10871c, '}');
    }

    public k() {
        this.f10869a = new ArrayList();
    }
}
