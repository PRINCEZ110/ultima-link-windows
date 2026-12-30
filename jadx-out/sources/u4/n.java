package u4;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class n extends l {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m f10581l;
    public p.j m;

    public n(Context context, d dVar, m mVar, p.j jVar) {
        super(context, dVar);
        this.f10581l = mVar;
        mVar.f10580b = this;
        this.m = jVar;
        jVar.f9782a = this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        Rect bounds = getBounds();
        float fB = b();
        m mVar = this.f10581l;
        mVar.f10579a.a();
        mVar.a(canvas, bounds, fB);
        m mVar2 = this.f10581l;
        Paint paint = this.f10577i;
        mVar2.c(canvas, paint);
        int i3 = 0;
        while (true) {
            p.j jVar = this.m;
            int[] iArr = (int[]) jVar.f9784c;
            if (i3 >= iArr.length) {
                canvas.restore();
                return;
            }
            float[] fArr = (float[]) jVar.f9783b;
            int i6 = i3 * 2;
            this.f10581l.b(canvas, paint, fArr[i6], fArr[i6 + 1], iArr[i3]);
            i3++;
        }
    }

    @Override // u4.l
    public final boolean f(boolean z4, boolean z6, boolean z7) {
        boolean zF = super.f(z4, z6, z7);
        if (!isRunning()) {
            this.m.a();
        }
        a aVar = this.f10572c;
        ContentResolver contentResolver = this.f10570a.getContentResolver();
        aVar.getClass();
        Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (z4 && z7) {
            this.m.p();
        }
        return zF;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f10581l.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f10581l.e();
    }
}
