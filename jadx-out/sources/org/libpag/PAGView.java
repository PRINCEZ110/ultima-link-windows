package org.libpag;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.opengl.EGLContext;
import android.util.AttributeSet;
import android.view.TextureView;
import androidx.emoji2.text.l;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class PAGView extends TextureView implements TextureView.SurfaceTextureListener, PAGAnimator.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextureView.SurfaceTextureListener f9720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PAGPlayer f9721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PAGSurface f9722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PAGAnimator f9723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f9724e;
    private boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EGLContext f9725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f9726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f9727i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList f9728j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f9729k;

    @Deprecated
    public interface PAGFlushListener {
        void onFlush();
    }

    public interface PAGViewListener {
        void onAnimationCancel(PAGView pAGView);

        void onAnimationEnd(PAGView pAGView);

        void onAnimationRepeat(PAGView pAGView);

        void onAnimationStart(PAGView pAGView);

        void onAnimationUpdate(PAGView pAGView);
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zIsOpaque = PAGView.this.isOpaque();
            PAGView.this.setOpaque(!zIsOpaque);
            PAGView.this.setOpaque(zIsOpaque);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SurfaceTexture f9731a;

        public b(SurfaceTexture surfaceTexture) {
            this.f9731a = surfaceTexture;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f9731a.release();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList;
            synchronized (PAGView.this) {
                arrayList = new ArrayList(PAGView.this.f9728j);
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((PAGFlushListener) obj).onFlush();
            }
        }
    }

    public PAGView(Context context) {
        super(context);
        this.f9724e = "";
        this.f = false;
        this.f9725g = null;
        this.f9726h = new Object();
        this.f9727i = new ArrayList();
        this.f9728j = new ArrayList();
        this.f9729k = false;
        b();
    }

    private void b() {
        setOpaque(false);
        this.f9721b = new PAGPlayer();
        setSurfaceTextureListener(this);
        this.f9723d = PAGAnimator.a(getContext(), this);
    }

    private void c() {
        post(new a());
    }

    public void addListener(PAGViewListener pAGViewListener) {
        synchronized (this) {
            this.f9727i.add(pAGViewListener);
        }
    }

    @Deprecated
    public void addPAGFlushListener(PAGFlushListener pAGFlushListener) {
        synchronized (this) {
            this.f9728j.add(pAGFlushListener);
        }
    }

    public boolean cacheEnabled() {
        return this.f9721b.cacheEnabled();
    }

    public float cacheScale() {
        return this.f9721b.cacheScale();
    }

    public long currentFrame() {
        return this.f9721b.currentFrame();
    }

    public long duration() {
        return this.f9721b.duration();
    }

    public boolean flush() {
        return this.f9721b.flush();
    }

    public void freeCache() {
        PAGSurface pAGSurface = this.f9722c;
        if (pAGSurface != null) {
            pAGSurface.freeCache();
        }
    }

    public RectF getBounds(PAGLayer pAGLayer) {
        return pAGLayer != null ? this.f9721b.getBounds(pAGLayer) : new RectF();
    }

    public PAGComposition getComposition() {
        return this.f9721b.getComposition();
    }

    public PAGLayer[] getLayersUnderPoint(float f, float f3) {
        return this.f9721b.getLayersUnderPoint(f, f3);
    }

    public String getPath() {
        return this.f9724e;
    }

    public double getProgress() {
        return this.f9721b.getProgress();
    }

    public boolean isPlaying() {
        return this.f9723d.isRunning();
    }

    public boolean isSync() {
        return this.f9723d.isSync();
    }

    public Bitmap makeSnapshot() {
        PAGSurface pAGSurface = this.f9722c;
        if (pAGSurface != null) {
            return pAGSurface.makeSnapshot();
        }
        return null;
    }

    public Matrix matrix() {
        return this.f9721b.matrix();
    }

    public float maxFrameRate() {
        return this.f9721b.maxFrameRate();
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationCancel(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f9727i);
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((PAGViewListener) obj).onAnimationCancel(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationEnd(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f9727i);
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((PAGViewListener) obj).onAnimationEnd(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationRepeat(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f9727i);
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((PAGViewListener) obj).onAnimationRepeat(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationStart(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f9727i);
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((PAGViewListener) obj).onAnimationStart(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationUpdate(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this.f9726h) {
            try {
                if (this.f) {
                    this.f9721b.setProgress(pAGAnimator.progress());
                    if (this.f9729k) {
                        pAGAnimator.setDuration(this.f9721b.duration());
                    }
                    boolean zFlush = flush();
                    if (zFlush) {
                        c();
                    }
                    synchronized (this) {
                        arrayList = new ArrayList(this.f9727i);
                    }
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        ((PAGViewListener) obj).onAnimationUpdate(this);
                    }
                    if (this.f9728j.isEmpty()) {
                        return;
                    }
                    post(new c());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        synchronized (this.f9726h) {
            this.f = true;
        }
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        synchronized (this.f9726h) {
            this.f = false;
        }
        a();
        super.onDetachedFromWindow();
        synchronized (this.f9726h) {
            try {
                PAGSurface pAGSurface = this.f9722c;
                if (pAGSurface != null) {
                    pAGSurface.release();
                    this.f9722c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i6) {
        synchronized (this.f9726h) {
            try {
                PAGSurface pAGSurface = this.f9722c;
                if (pAGSurface != null) {
                    pAGSurface.release();
                    this.f9722c = null;
                }
                PAGSurface pAGSurfaceFromSurfaceTexture = PAGSurface.FromSurfaceTexture(surfaceTexture, this.f9725g);
                this.f9722c = pAGSurfaceFromSurfaceTexture;
                this.f9721b.setSurface(pAGSurfaceFromSurfaceTexture);
                PAGSurface pAGSurface2 = this.f9722c;
                if (pAGSurface2 != null) {
                    pAGSurface2.clearAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f9722c == null) {
            return;
        }
        this.f9723d.update();
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f9720a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i3, i6);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        synchronized (this.f9726h) {
            try {
                this.f9721b.setSurface(null);
                PAGSurface pAGSurface = this.f9722c;
                if (pAGSurface != null) {
                    pAGSurface.freeCache();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f9720a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
        }
        post(new b(surfaceTexture));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i6) {
        synchronized (this.f9726h) {
            try {
                PAGSurface pAGSurface = this.f9722c;
                if (pAGSurface != null) {
                    pAGSurface.updateSize();
                    this.f9722c.clearAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f9722c != null) {
            this.f9723d.update();
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f9720a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i3, i6);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f9720a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z4) {
        super.onVisibilityAggregated(z4);
        a();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        if (i3 == 0 && this.f9729k) {
            setVisibility(4);
            setVisibility(0);
        }
    }

    public void pause() {
        this.f9723d.cancel();
    }

    public void play() {
        this.f9721b.prepare();
        this.f9723d.a();
    }

    public void removeListener(PAGViewListener pAGViewListener) {
        synchronized (this) {
            this.f9727i.remove(pAGViewListener);
        }
    }

    @Deprecated
    public void removePAGFlushListener(PAGFlushListener pAGFlushListener) {
        synchronized (this) {
            this.f9728j.remove(pAGFlushListener);
        }
    }

    public int repeatCount() {
        return this.f9723d.repeatCount();
    }

    public int scaleMode() {
        return this.f9721b.scaleMode();
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    public void setCacheEnabled(boolean z4) {
        this.f9721b.setCacheEnabled(z4);
    }

    public void setCacheScale(float f) {
        this.f9721b.setCacheScale(f);
    }

    public void setComposition(PAGComposition pAGComposition) {
        this.f9724e = null;
        this.f9721b.setComposition(pAGComposition);
        this.f9723d.setProgress(this.f9721b.getProgress());
        if (this.f9729k) {
            this.f9723d.setDuration(this.f9721b.duration());
        }
    }

    public void setMatrix(Matrix matrix) {
        this.f9721b.setMatrix(matrix);
    }

    public void setMaxFrameRate(float f) {
        this.f9721b.setMaxFrameRate(f);
    }

    public boolean setPath(String str) {
        PAGFile pAGFileLoad = (str == null || !str.startsWith("assets://")) ? PAGFile.Load(str) : PAGFile.Load(getContext().getAssets(), str.substring(9));
        setComposition(pAGFileLoad);
        this.f9724e = str;
        return pAGFileLoad != null;
    }

    public void setPathAsync(String str, PAGFile.LoadListener loadListener) {
        NativeTask.Run(new l(this, str, loadListener, 8));
    }

    public void setProgress(double d3) {
        this.f9721b.setProgress(d3);
        this.f9723d.setProgress(this.f9721b.getProgress());
        this.f9723d.update();
    }

    public void setRepeatCount(int i3) {
        this.f9723d.setRepeatCount(i3);
    }

    public void setScaleMode(int i3) {
        this.f9721b.setScaleMode(i3);
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        if (surfaceTextureListener == this) {
            super.setSurfaceTextureListener(surfaceTextureListener);
        } else {
            this.f9720a = surfaceTextureListener;
        }
    }

    public void setSync(boolean z4) {
        this.f9723d.setSync(z4);
    }

    public void setUseDiskCache(boolean z4) {
        this.f9721b.setUseDiskCache(z4);
    }

    public void setVideoEnabled(boolean z4) {
        this.f9721b.setVideoEnabled(z4);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        a();
    }

    public void stop() {
        this.f9723d.cancel();
    }

    public boolean useDiskCache() {
        return this.f9721b.useDiskCache();
    }

    public boolean videoEnabled() {
        return this.f9721b.videoEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, PAGFile.LoadListener loadListener) {
        setPath(str);
        if (loadListener != null) {
            loadListener.onLoad((PAGFile) this.f9721b.getComposition());
        }
    }

    private void a() {
        boolean z4;
        synchronized (this.f9726h) {
            z4 = this.f;
        }
        boolean z6 = z4 && isShown();
        synchronized (this.f9726h) {
            try {
                if (this.f9729k == z6) {
                    return;
                }
                this.f9729k = z6;
                if (z6) {
                    this.f9723d.setDuration(this.f9721b.duration());
                    this.f9723d.update();
                } else {
                    this.f9723d.setDuration(0L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public PAGView(Context context, EGLContext eGLContext) {
        super(context);
        this.f9724e = "";
        this.f = false;
        this.f9725g = null;
        this.f9726h = new Object();
        this.f9727i = new ArrayList();
        this.f9728j = new ArrayList();
        this.f9729k = false;
        this.f9725g = eGLContext;
        b();
    }

    public PAGView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9724e = "";
        this.f = false;
        this.f9725g = null;
        this.f9726h = new Object();
        this.f9727i = new ArrayList();
        this.f9728j = new ArrayList();
        this.f9729k = false;
        b();
    }

    public PAGView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f9724e = "";
        this.f = false;
        this.f9725g = null;
        this.f9726h = new Object();
        this.f9727i = new ArrayList();
        this.f9728j = new ArrayList();
        this.f9729k = false;
        b();
    }
}
