package y4;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class u extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f10994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f10995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10996e;

    public u(w wVar, float f, float f3) {
        this.f10994c = wVar;
        this.f10995d = f;
        this.f10996e = f3;
    }

    @Override // y4.y
    public final void a(Matrix matrix, x4.a aVar, int i3, Canvas canvas) {
        w wVar = this.f10994c;
        float f = wVar.f11004c;
        float f3 = this.f10996e;
        float f7 = wVar.f11003b;
        float f8 = this.f10995d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f3, f7 - f8), 0.0f);
        Matrix matrix2 = this.f11007a;
        matrix2.set(matrix);
        matrix2.preTranslate(f8, f3);
        matrix2.preRotate(b());
        aVar.getClass();
        rectF.bottom += i3;
        rectF.offset(0.0f, -i3);
        int i6 = aVar.f;
        int[] iArr = x4.a.f10773i;
        iArr[0] = i6;
        iArr[1] = aVar.f10781e;
        iArr[2] = aVar.f10780d;
        Paint paint = aVar.f10779c;
        float f9 = rectF.left;
        paint.setShader(new LinearGradient(f9, rectF.top, f9, rectF.bottom, iArr, x4.a.f10774j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        w wVar = this.f10994c;
        return (float) Math.toDegrees(Math.atan((wVar.f11004c - this.f10996e) / (wVar.f11003b - this.f10995d)));
    }
}
