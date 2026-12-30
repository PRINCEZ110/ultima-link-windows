package u4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class e extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10545e;
    public float f;

    public e(h hVar) {
        super(hVar);
        this.f10543c = 1;
    }

    @Override // u4.m
    public final void a(Canvas canvas, Rect rect, float f) {
        float fWidth = rect.width() / g();
        float fHeight = rect.height() / g();
        h hVar = (h) this.f10579a;
        float f3 = (hVar.f10559g / 2.0f) + hVar.f10560h;
        canvas.translate((f3 * fWidth) + rect.left, (f3 * fHeight) + rect.top);
        canvas.scale(fWidth, fHeight);
        canvas.rotate(-90.0f);
        float f7 = -f3;
        canvas.clipRect(f7, f7, f3, f3);
        this.f10543c = hVar.f10561i == 0 ? 1 : -1;
        int i3 = hVar.f10538a;
        this.f10544d = i3 * f;
        this.f10545e = hVar.f10539b * f;
        this.f = (hVar.f10559g - i3) / 2.0f;
        if ((this.f10580b.d() && hVar.f10542e == 2) || (this.f10580b.c() && hVar.f == 1)) {
            this.f = (((1.0f - f) * hVar.f10538a) / 2.0f) + this.f;
        } else if ((this.f10580b.d() && hVar.f10542e == 1) || (this.f10580b.c() && hVar.f == 2)) {
            this.f -= ((1.0f - f) * hVar.f10538a) / 2.0f;
        }
    }

    @Override // u4.m
    public final void b(Canvas canvas, Paint paint, float f, float f3, int i3) {
        if (f == f3) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i3);
        paint.setStrokeWidth(this.f10544d);
        float f7 = this.f10543c;
        float f8 = f * 360.0f * f7;
        float f9 = (f3 >= f ? f3 - f : (1.0f + f3) - f) * 360.0f * f7;
        float f10 = this.f;
        float f11 = -f10;
        canvas.drawArc(new RectF(f11, f11, f10, f10), f8, f9, false, paint);
        if (this.f10545e <= 0.0f || Math.abs(f9) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        f(canvas, paint, this.f10544d, this.f10545e, f8);
        f(canvas, paint, this.f10544d, this.f10545e, f8 + f9);
    }

    @Override // u4.m
    public final void c(Canvas canvas, Paint paint) {
        int iG = u3.f.g(((h) this.f10579a).f10541d, this.f10580b.f10578j);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(iG);
        paint.setStrokeWidth(this.f10544d);
        float f = this.f;
        float f3 = -f;
        canvas.drawArc(new RectF(f3, f3, f, f), 0.0f, 360.0f, false, paint);
    }

    @Override // u4.m
    public final int d() {
        return g();
    }

    @Override // u4.m
    public final int e() {
        return g();
    }

    public final void f(Canvas canvas, Paint paint, float f, float f3, float f7) {
        canvas.save();
        canvas.rotate(f7);
        float f8 = this.f;
        float f9 = f / 2.0f;
        canvas.drawRoundRect(new RectF(f8 - f9, f3, f8 + f9, -f3), f3, f3, paint);
        canvas.restore();
    }

    public final int g() {
        d dVar = this.f10579a;
        return (((h) dVar).f10560h * 2) + ((h) dVar).f10559g;
    }
}
