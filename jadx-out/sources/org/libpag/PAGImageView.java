package org.libpag;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import o0.f;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class PAGImageView extends View implements PAGAnimator.Listener {
    private volatile int A;
    private volatile int B;
    Paint C;
    private volatile boolean D;
    private volatile boolean E;
    private AtomicBoolean F;
    private boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PAGAnimator f9692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f9693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f9694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected volatile c.a f9695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f9696e;
    private volatile Bitmap f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile Bitmap f9697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile HardwareBuffer f9698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile Bitmap f9699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile HardwareBuffer f9700j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Matrix f9701k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ConcurrentHashMap f9702l;
    private String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile PAGComposition f9703n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f9704o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile Matrix f9705p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f9706q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f9707r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile boolean f9708s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f9709t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9710u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f9711v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    long f9712w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ArrayList f9713x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile int f9714y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private volatile int f9715z;

    public interface PAGImageViewListener {
        void onAnimationCancel(PAGImageView pAGImageView);

        void onAnimationEnd(PAGImageView pAGImageView);

        void onAnimationRepeat(PAGImageView pAGImageView);

        void onAnimationStart(PAGImageView pAGImageView);

        void onAnimationUpdate(PAGImageView pAGImageView);
    }

    static {
        e.a("pag");
    }

    public PAGImageView(Context context) {
        super(context);
        this.f9693b = 30.0f;
        this.f9694c = new AtomicBoolean(false);
        this.f9695d = new c.a();
        this.f9696e = new Object();
        this.f9702l = new ConcurrentHashMap();
        this.f9704o = 2;
        this.f9706q = 1.0f;
        this.f9707r = false;
        this.f9708s = false;
        this.f9710u = 0;
        this.f9711v = -1;
        this.f9712w = 0L;
        this.f9713x = new ArrayList();
        this.C = null;
        this.D = false;
        this.E = false;
        this.F = new AtomicBoolean(true);
        this.G = false;
        e();
    }

    private static native int ContentVersion(PAGComposition pAGComposition);

    @Deprecated
    public static long MaxDiskCache() {
        return PAGDiskCache.MaxDiskSize();
    }

    @Deprecated
    public static void SetMaxDiskCache(long j2) {
        PAGDiskCache.SetMaxDiskSize(j2);
    }

    private void b() {
        boolean z4 = false;
        if (this.f9708s) {
            this.f9708s = false;
            z4 = true;
        }
        PAGComposition pAGComposition = this.f9703n;
        if (pAGComposition != null) {
            int iContentVersion = ContentVersion(pAGComposition);
            int i3 = this.f9711v;
            boolean z6 = (i3 < 0 || i3 == iContentVersion) ? z4 : true;
            this.f9711v = iContentVersion;
            z4 = z6;
        }
        if (z4) {
            this.f9702l.clear();
            if (this.f9695d.a() || this.f9695d.a(pAGComposition, this.f9714y, this.f9715z, this.f9693b)) {
                return;
            }
            Log.w("PAGImageView", "initDecoder failed in checkStatusChange, composition=" + pAGComposition);
        }
    }

    private void c() {
        boolean z4 = this.D && isShown() && d();
        if (this.G == z4) {
            return;
        }
        this.G = z4;
        if (!z4) {
            this.f9692a.setDuration(0L);
            return;
        }
        PAGComposition pAGComposition = this.f9703n;
        this.f9692a.setDuration(pAGComposition != null ? pAGComposition.duration() : this.f9712w);
        this.f9692a.update();
    }

    private boolean d() {
        return this.f9714y > 0 && this.f9715z > 0;
    }

    private void e() {
        this.C = new Paint(6);
        this.f9692a = PAGAnimator.a(getContext(), this);
    }

    private void g() {
        int i3 = this.f9704o;
        if (i3 == 0) {
            return;
        }
        this.f9705p = c.a(i3, this.f9695d.f9734a, this.f9695d.f9735b, this.f9714y, this.f9715z);
    }

    private void h() {
        if (!this.f9695d.b() && this.f9710u == 0 && this.f9714y > 0) {
            f();
        }
        if (this.f9695d.b() && this.f9695d.a()) {
            this.f9710u = this.f9695d.d();
        }
    }

    private void i() {
        synchronized (this.f9696e) {
            try {
                this.f = null;
                this.f9697g = null;
                this.f9699i = null;
                if (Build.VERSION.SDK_INT >= 26) {
                    if (this.f9698h != null) {
                        this.f9698h.close();
                        this.f9698h = null;
                    }
                    if (this.f9700j != null) {
                        this.f9700j.close();
                        this.f9700j = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void j() {
        if (a()) {
            this.f9695d.e();
        }
    }

    public void addListener(PAGImageViewListener pAGImageViewListener) {
        synchronized (this) {
            this.f9713x.add(pAGImageViewListener);
        }
    }

    public boolean cacheAllFramesInMemory() {
        return this.f9707r;
    }

    public int currentFrame() {
        return this.f9709t;
    }

    public Bitmap currentImage() {
        return this.f;
    }

    public void f() {
        this.f9695d.c();
        try {
            if (!this.f9695d.b()) {
                if (!this.f9695d.a(this.f9703n, this.f9714y, this.f9715z, this.f9693b)) {
                    Log.w("PAGImageView", "initDecoder failed in initDecoderInfo, composition=" + this.f9703n);
                }
                if (!this.f9695d.b()) {
                    return;
                }
            }
            g();
            this.f9694c.set(false);
        } finally {
            this.f9695d.g();
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    public boolean flush() {
        if (!this.f9695d.b()) {
            f();
            if (!this.f9695d.b()) {
                postInvalidate();
                return false;
            }
        }
        if (this.f9695d.a()) {
            this.f9710u = this.f9695d.d();
        }
        int iA = c.a(this.f9692a.progress(), this.f9710u);
        this.f9709t = iA;
        if (!a(iA)) {
            this.E = false;
            return false;
        }
        this.E = false;
        postInvalidate();
        return true;
    }

    public PAGComposition getComposition() {
        if (this.m != null) {
            return null;
        }
        return this.f9703n;
    }

    public String getPath() {
        return this.m;
    }

    public boolean isPlaying() {
        return this.f9692a.isRunning();
    }

    public Matrix matrix() {
        return this.f9705p;
    }

    public int numFrames() {
        h();
        return this.f9710u;
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationCancel(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f9713x);
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((PAGImageViewListener) obj).onAnimationCancel(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationEnd(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f9713x);
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((PAGImageViewListener) obj).onAnimationEnd(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationRepeat(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f9713x);
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((PAGImageViewListener) obj).onAnimationRepeat(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationStart(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f9713x);
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((PAGImageViewListener) obj).onAnimationStart(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationUpdate(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        if (this.D) {
            PAGComposition pAGComposition = this.f9703n;
            if (this.G && pAGComposition != null) {
                pAGAnimator.setDuration(pAGComposition.duration());
            }
            flush();
            synchronized (this) {
                arrayList = new ArrayList(this.f9713x);
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((PAGImageViewListener) obj).onAnimationUpdate(this);
            }
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        this.D = true;
        super.onAttachedToWindow();
        c();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.D = false;
        super.onDetachedFromWindow();
        c();
        this.f9695d.f();
        if (this.f9692a.isRunning()) {
            i();
        }
        this.f9702l.clear();
        this.f9711v = -1;
        this.f9708s = false;
        this.f9694c.set(false);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f9694c.get() || this.f == null || this.f.isRecycled()) {
            return;
        }
        super.onDraw(canvas);
        int saveCount = canvas.getSaveCount();
        canvas.save();
        Matrix matrix = this.f9701k;
        if (matrix != null) {
            canvas.concat(matrix);
        }
        if (this.f9705p != null) {
            canvas.concat(this.f9705p);
        }
        try {
            canvas.drawBitmap(this.f, 0.0f, 0.0f, this.C);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        canvas.restoreToCount(saveCount);
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i6, int i7, int i8) {
        super.onSizeChanged(i3, i6, i7, i8);
        this.f9694c.set(true);
        this.f9695d.f();
        this.A = i3;
        this.B = i6;
        this.f9714y = (int) (this.f9706q * i3);
        this.f9715z = (int) (this.f9706q * i6);
        i();
        this.E = true;
        c();
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z4) {
        super.onVisibilityAggregated(z4);
        c();
    }

    public void pause() {
        this.f9692a.cancel();
    }

    public void play() {
        this.f9692a.a();
    }

    public void removeListener(PAGImageViewListener pAGImageViewListener) {
        synchronized (this) {
            this.f9713x.remove(pAGImageViewListener);
        }
    }

    public float renderScale() {
        return this.f9706q;
    }

    public int repeatCount() {
        return this.f9692a.repeatCount();
    }

    public int scaleMode() {
        return this.f9704o;
    }

    public void setCacheAllFramesInMemory(boolean z4) {
        this.f9708s = z4 != this.f9707r;
        this.f9707r = z4;
    }

    public void setComposition(PAGComposition pAGComposition) {
        setComposition(pAGComposition, 30.0f);
    }

    public void setCurrentFrame(int i3) {
        int i6;
        h();
        if (this.f9710u == 0 || !this.f9695d.b() || i3 < 0 || i3 >= (i6 = this.f9710u)) {
            return;
        }
        this.f9709t = i3;
        this.f9692a.setProgress(c.a(i3, i6));
        this.f9692a.update();
    }

    public void setMatrix(Matrix matrix) {
        this.f9705p = matrix;
        this.f9704o = 0;
        if (d()) {
            postInvalidate();
        }
    }

    public boolean setPath(String str) {
        return setPath(str, 30.0f);
    }

    public void setPathAsync(String str, PAGFile.LoadListener loadListener) {
        setPathAsync(str, 30.0f, loadListener);
    }

    public void setRenderScale(float f) {
        if (this.f9706q == f) {
            return;
        }
        if (f < 0.0f || f > 1.0f) {
            f = 1.0f;
        }
        this.f9706q = f;
        this.f9714y = (int) (this.A * f);
        this.f9715z = (int) (this.B * f);
        g();
        if (f < 1.0f) {
            Matrix matrix = new Matrix();
            this.f9701k = matrix;
            float f3 = 1.0f / f;
            matrix.setScale(f3, f3);
        }
    }

    public void setRepeatCount(int i3) {
        this.f9692a.setRepeatCount(i3);
    }

    public void setScaleMode(int i3) {
        if (i3 == this.f9704o) {
            return;
        }
        this.f9704o = i3;
        if (!d()) {
            this.f9705p = null;
        } else {
            g();
            postInvalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, float f, PAGFile.LoadListener loadListener) {
        PAGComposition pAGCompositionA = a(str);
        a(str, pAGCompositionA, f);
        if (loadListener != null) {
            loadListener.onLoad(pAGCompositionA instanceof PAGFile ? (PAGFile) pAGCompositionA : null);
        }
    }

    public void setComposition(PAGComposition pAGComposition, float f) {
        a((String) null, pAGComposition, f);
    }

    public boolean setPath(String str, float f) {
        PAGComposition pAGCompositionA = a(str);
        a(str, pAGCompositionA, f);
        return pAGCompositionA != null;
    }

    public void setPathAsync(final String str, final float f, final PAGFile.LoadListener loadListener) {
        NativeTask.Run(new Runnable() { // from class: org.libpag.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f9742a.a(str, f, loadListener);
            }
        });
    }

    private PAGComposition a(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("assets://")) {
            return PAGFile.Load(getContext().getAssets(), str.substring(9));
        }
        return PAGFile.Load(str);
    }

    private void a(String str, PAGComposition pAGComposition, float f) {
        this.f9694c.set(true);
        this.f9695d.f();
        this.f9693b = f;
        this.f9705p = null;
        i();
        this.m = str;
        this.f9703n = pAGComposition;
        this.f9709t = 0;
        this.f9692a.setProgress(pAGComposition == null ? 0.0d : pAGComposition.getProgress());
        long jDuration = pAGComposition == null ? 0L : pAGComposition.duration();
        this.f9712w = jDuration;
        if (this.G) {
            this.f9692a.setDuration(jDuration);
        }
        this.f9692a.update();
    }

    public PAGImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9693b = 30.0f;
        this.f9694c = new AtomicBoolean(false);
        this.f9695d = new c.a();
        this.f9696e = new Object();
        this.f9702l = new ConcurrentHashMap();
        this.f9704o = 2;
        this.f9706q = 1.0f;
        this.f9707r = false;
        this.f9708s = false;
        this.f9710u = 0;
        this.f9711v = -1;
        this.f9712w = 0L;
        this.f9713x = new ArrayList();
        this.C = null;
        this.D = false;
        this.E = false;
        this.F = new AtomicBoolean(true);
        this.G = false;
        e();
    }

    private boolean a() {
        if (this.f9695d.b() && this.f9695d.a()) {
            this.f9710u = this.f9695d.d();
        }
        return this.f9702l.size() == this.f9710u;
    }

    private boolean a(int i3) {
        HardwareBuffer hardwareBuffer;
        Bitmap bitmap;
        if (!this.f9695d.b() || this.f9694c.get()) {
            return false;
        }
        b();
        j();
        Bitmap bitmap2 = (Bitmap) this.f9702l.get(Integer.valueOf(i3));
        if (bitmap2 != null) {
            this.f = bitmap2;
            return true;
        }
        if (this.f9694c.get() || !this.f9695d.a()) {
            return false;
        }
        if (!this.E && !this.f9695d.a(i3)) {
            return true;
        }
        synchronized (this.f9696e) {
            try {
                if (this.f9697g == null || this.f9707r) {
                    Pair pairA = a.a(this.f9695d.f9734a, this.f9695d.f9735b, false);
                    Object obj = pairA.first;
                    if (obj == null) {
                        return false;
                    }
                    this.f9697g = (Bitmap) obj;
                    if (Build.VERSION.SDK_INT >= 26) {
                        this.f9698h = f.b(pairA.second);
                    }
                }
                if (this.f9697g == null) {
                    return false;
                }
                if (!this.f9707r) {
                    if (this.f9699i == null) {
                        Pair pairA2 = a.a(this.f9695d.f9734a, this.f9695d.f9735b, false);
                        if (pairA2.first == null) {
                            return false;
                        }
                        if (Build.VERSION.SDK_INT >= 26) {
                            this.f9700j = f.b(pairA2.second);
                        }
                        this.f9699i = (Bitmap) pairA2.first;
                    }
                    if (this.F.get()) {
                        bitmap = this.f9697g;
                        hardwareBuffer = this.f9698h;
                    } else {
                        bitmap = this.f9699i;
                        hardwareBuffer = this.f9700j;
                    }
                    AtomicBoolean atomicBoolean = this.F;
                    atomicBoolean.set(!atomicBoolean.get());
                } else {
                    hardwareBuffer = this.f9698h;
                    bitmap = this.f9697g;
                }
                if (hardwareBuffer != null) {
                    if (!this.f9695d.a(i3, hardwareBuffer)) {
                        return false;
                    }
                } else {
                    if (!this.f9695d.a(bitmap, i3)) {
                        return false;
                    }
                    bitmap.prepareToDraw();
                }
                this.f = bitmap;
                if (this.f9707r && bitmap != null) {
                    this.f9702l.put(Integer.valueOf(i3), bitmap);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public PAGImageView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f9693b = 30.0f;
        this.f9694c = new AtomicBoolean(false);
        this.f9695d = new c.a();
        this.f9696e = new Object();
        this.f9702l = new ConcurrentHashMap();
        this.f9704o = 2;
        this.f9706q = 1.0f;
        this.f9707r = false;
        this.f9708s = false;
        this.f9710u = 0;
        this.f9711v = -1;
        this.f9712w = 0L;
        this.f9713x = new ArrayList();
        this.C = null;
        this.D = false;
        this.E = false;
        this.F = new AtomicBoolean(true);
        this.G = false;
        e();
    }
}
