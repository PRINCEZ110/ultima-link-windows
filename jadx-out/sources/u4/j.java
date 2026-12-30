package u4;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Looper;
import android.provider.Settings;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import androidx.appcompat.app.u0;
import androidx.databinding.t;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j extends l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final i f10562q = new i();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m f10563l;
    public final w0.e m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final w0.d f10564n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10565o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10566p;

    public j(Context context, d dVar, m mVar) {
        super(context, dVar);
        this.f10566p = false;
        this.f10563l = mVar;
        mVar.f10580b = this;
        w0.e eVar = new w0.e();
        this.m = eVar;
        eVar.f10694b = 1.0f;
        eVar.f10695c = false;
        eVar.f10693a = Math.sqrt(50.0f);
        eVar.f10695c = false;
        w0.d dVar2 = new w0.d(this);
        this.f10564n = dVar2;
        dVar2.f10691k = eVar;
        if (this.f10576h != 1.0f) {
            this.f10576h = 1.0f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            Rect bounds = getBounds();
            float fB = b();
            m mVar = this.f10563l;
            mVar.f10579a.a();
            mVar.a(canvas, bounds, fB);
            m mVar2 = this.f10563l;
            Paint paint = this.f10577i;
            mVar2.c(canvas, paint);
            int iG = u3.f.g(this.f10571b.f10540c[0], this.f10578j);
            this.f10563l.b(canvas, paint, 0.0f, this.f10565o, iG);
            canvas.restore();
        }
    }

    @Override // u4.l
    public final boolean f(boolean z4, boolean z6, boolean z7) {
        boolean zF = super.f(z4, z6, z7);
        a aVar = this.f10572c;
        ContentResolver contentResolver = this.f10570a.getContentResolver();
        aVar.getClass();
        float f = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f == 0.0f) {
            this.f10566p = true;
            return zF;
        }
        this.f10566p = false;
        float f3 = 50.0f / f;
        w0.e eVar = this.m;
        eVar.getClass();
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        eVar.f10693a = Math.sqrt(f3);
        eVar.f10695c = false;
        return zF;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f10563l.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f10563l.e();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f10564n.b();
        this.f10565o = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i3) {
        boolean z4 = this.f10566p;
        w0.d dVar = this.f10564n;
        if (z4) {
            dVar.b();
            this.f10565o = i3 / 10000.0f;
            invalidateSelf();
            return true;
        }
        dVar.f10683b = this.f10565o * 10000.0f;
        dVar.f10684c = true;
        float f = i3;
        if (dVar.f) {
            dVar.f10692l = f;
            return true;
        }
        if (dVar.f10691k == null) {
            dVar.f10691k = new w0.e(f);
        }
        w0.e eVar = dVar.f10691k;
        double d3 = f;
        eVar.f10700i = d3;
        double d7 = (float) d3;
        if (d7 > Float.MAX_VALUE) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d7 < -3.4028235E38f) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(dVar.f10688h * 0.75f);
        eVar.f10696d = dAbs;
        eVar.f10697e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z6 = dVar.f;
        if (!z6 && !z6) {
            dVar.f = true;
            if (!dVar.f10684c) {
                i iVar = dVar.f10686e;
                j jVar = dVar.f10685d;
                iVar.getClass();
                dVar.f10683b = jVar.f10565o * 10000.0f;
            }
            float f3 = dVar.f10683b;
            if (f3 > Float.MAX_VALUE || f3 < -3.4028235E38f) {
                throw new IllegalArgumentException("Starting value need to be in between min value and max value");
            }
            ThreadLocal threadLocal = w0.a.f;
            if (threadLocal.get() == null) {
                threadLocal.set(new w0.a());
            }
            w0.a aVar = (w0.a) threadLocal.get();
            ArrayList arrayList = aVar.f10670b;
            if (arrayList.size() == 0) {
                if (aVar.f10672d == null) {
                    aVar.f10672d = new u0(aVar.f10671c);
                }
                u0 u0Var = aVar.f10672d;
                ((Choreographer) u0Var.f423c).postFrameCallback((t) u0Var.f424d);
            }
            if (!arrayList.contains(dVar)) {
                arrayList.add(dVar);
                return true;
            }
        }
        return true;
    }
}
