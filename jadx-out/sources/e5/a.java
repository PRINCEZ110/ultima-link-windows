package e5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import androidx.appcompat.widget.w2;
import com.google.android.material.internal.a0;
import com.google.android.material.internal.z;
import y4.g;
import y4.j;
import y4.k;
import y4.n;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j implements z {
    public final a0 A;
    public final w2 B;
    public final Rect C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public float J;
    public float K;
    public float L;
    public float M;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f8422x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Context f8423y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Paint.FontMetrics f8424z;

    public a(Context context, int i3) {
        super(context, null, 0, i3);
        this.f8424z = new Paint.FontMetrics();
        a0 a0Var = new a0(this);
        this.A = a0Var;
        this.B = new w2(2, this);
        this.C = new Rect();
        this.J = 1.0f;
        this.K = 1.0f;
        this.L = 0.5f;
        this.M = 1.0f;
        this.f8423y = context;
        float f = context.getResources().getDisplayMetrics().density;
        TextPaint textPaint = a0Var.f4450a;
        textPaint.density = f;
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    @Override // y4.j, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        float fW = w();
        float f = (float) (-((Math.sqrt(2.0d) * ((double) this.H)) - ((double) this.H)));
        canvas.scale(this.J, this.K, (getBounds().width() * 0.5f) + getBounds().left, (getBounds().height() * this.L) + getBounds().top);
        canvas.translate(fW, f);
        super.draw(canvas);
        if (this.f8422x == null) {
            canvas2 = canvas;
        } else {
            Rect bounds = getBounds();
            float fCenterY = bounds.centerY();
            a0 a0Var = this.A;
            TextPaint textPaint = a0Var.f4450a;
            Paint.FontMetrics fontMetrics = this.f8424z;
            textPaint.getFontMetrics(fontMetrics);
            int i3 = (int) (fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f));
            if (a0Var.f != null) {
                textPaint.drawableState = getState();
                a0Var.f.e(this.f8423y, a0Var.f4450a, a0Var.f4451b);
                textPaint.setAlpha((int) (this.M * 255.0f));
            }
            CharSequence charSequence = this.f8422x;
            canvas2 = canvas;
            canvas2.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), i3, textPaint);
        }
        canvas2.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) Math.max(this.A.f4450a.getTextSize(), this.F);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f = this.D * 2;
        CharSequence charSequence = this.f8422x;
        return (int) Math.max(f + (charSequence == null ? 0.0f : this.A.a(charSequence.toString())), this.E);
    }

    @Override // y4.j, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        n nVarG = this.f10934a.f10917a.g();
        nVarG.f10966k = x();
        setShapeAppearanceModel(nVarG.a());
    }

    public final float w() {
        int i3;
        Rect rect = this.C;
        if (((rect.right - getBounds().right) - this.I) - this.G < 0) {
            i3 = ((rect.right - getBounds().right) - this.I) - this.G;
        } else {
            if (((rect.left - getBounds().left) - this.I) + this.G <= 0) {
                return 0.0f;
            }
            i3 = ((rect.left - getBounds().left) - this.I) + this.G;
        }
        return i3;
    }

    public final k x() {
        float f = -w();
        float fWidth = ((float) (((double) getBounds().width()) - (Math.sqrt(2.0d) * ((double) this.H)))) / 2.0f;
        return new k(new g(this.H), Math.min(Math.max(f, -fWidth), fWidth));
    }
}
