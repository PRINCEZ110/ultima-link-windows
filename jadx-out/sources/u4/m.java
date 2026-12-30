package u4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f10579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f10580b;

    public m(d dVar) {
        this.f10579a = dVar;
    }

    public abstract void a(Canvas canvas, Rect rect, float f);

    public abstract void b(Canvas canvas, Paint paint, float f, float f3, int i3);

    public abstract void c(Canvas canvas, Paint paint);

    public abstract int d();

    public abstract int e();
}
