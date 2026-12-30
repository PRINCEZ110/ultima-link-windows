package u4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class o extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10584e;
    public Path f;

    public o(s sVar) {
        super(sVar);
        this.f10582c = 300.0f;
    }

    @Override // u4.m
    public final void a(Canvas canvas, Rect rect, float f) {
        this.f10582c = rect.width();
        s sVar = (s) this.f10579a;
        float f3 = sVar.f10538a;
        canvas.translate((rect.width() / 2.0f) + rect.left, Math.max(0.0f, (rect.height() - sVar.f10538a) / 2.0f) + (rect.height() / 2.0f) + rect.top);
        if (sVar.f10604i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f10580b.d() && sVar.f10542e == 1) || (this.f10580b.c() && sVar.f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f10580b.d() || this.f10580b.c()) {
            canvas.translate(0.0f, ((f - 1.0f) * sVar.f10538a) / 2.0f);
        }
        float f7 = this.f10582c;
        canvas.clipRect((-f7) / 2.0f, (-f3) / 2.0f, f7 / 2.0f, f3 / 2.0f);
        this.f10583d = sVar.f10538a * f;
        this.f10584e = sVar.f10539b * f;
    }

    @Override // u4.m
    public final void b(Canvas canvas, Paint paint, float f, float f3, int i3) {
        if (f == f3) {
            return;
        }
        float f7 = this.f10582c;
        float f8 = (-f7) / 2.0f;
        float f9 = ((f * f7) + f8) - (this.f10584e * 2.0f);
        float f10 = (f3 * f7) + f8;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i3);
        canvas.save();
        canvas.clipPath(this.f);
        float f11 = this.f10583d;
        RectF rectF = new RectF(f9, (-f11) / 2.0f, f10, f11 / 2.0f);
        float f12 = this.f10584e;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        canvas.restore();
    }

    @Override // u4.m
    public final void c(Canvas canvas, Paint paint) {
        int iG = u3.f.g(((s) this.f10579a).f10541d, this.f10580b.f10578j);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(iG);
        Path path = new Path();
        this.f = path;
        float f = this.f10582c;
        float f3 = this.f10583d;
        RectF rectF = new RectF((-f) / 2.0f, (-f3) / 2.0f, f / 2.0f, f3 / 2.0f);
        float f7 = this.f10584e;
        path.addRoundRect(rectF, f7, f7, Path.Direction.CCW);
        canvas.drawPath(this.f, paint);
    }

    @Override // u4.m
    public final int d() {
        return ((s) this.f10579a).f10538a;
    }

    @Override // u4.m
    public final int e() {
        return -1;
    }
}
