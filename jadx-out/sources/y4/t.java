package y4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class t extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f10993c;

    public t(v vVar) {
        this.f10993c = vVar;
    }

    @Override // y4.y
    public final void a(Matrix matrix, x4.a aVar, int i3, Canvas canvas) {
        v vVar = this.f10993c;
        float f = vVar.f;
        float f3 = vVar.f11002g;
        RectF rectF = new RectF(vVar.f10998b, vVar.f10999c, vVar.f11000d, vVar.f11001e);
        Paint paint = aVar.f10778b;
        boolean z4 = f3 < 0.0f;
        Path path = aVar.f10782g;
        int[] iArr = x4.a.f10775k;
        if (z4) {
            iArr[0] = 0;
            iArr[1] = aVar.f;
            iArr[2] = aVar.f10781e;
            iArr[3] = aVar.f10780d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f3);
            path.close();
            float f7 = -i3;
            rectF.inset(f7, f7);
            iArr[0] = 0;
            iArr[1] = aVar.f10780d;
            iArr[2] = aVar.f10781e;
            iArr[3] = aVar.f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0) {
            return;
        }
        float f8 = 1.0f - (i3 / fWidth);
        float[] fArr = x4.a.f10776l;
        fArr[1] = f8;
        fArr[2] = ((1.0f - f8) / 2.0f) + f8;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z4) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, aVar.f10783h);
        }
        canvas.drawArc(rectF, f, f3, true, paint);
        canvas.restore();
    }
}
