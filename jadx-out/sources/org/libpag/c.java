package org.libpag;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.hardware.HardwareBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile int f9734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile int f9735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile long f9736c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private PAGDecoder f9737d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ReentrantLock f9738e = new ReentrantLock();
        private final AtomicInteger f = new AtomicInteger(0);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private volatile int f9739g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile boolean f9740h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile int f9741i = 0;

        public boolean a() {
            return this.f9740h;
        }

        public boolean b() {
            return this.f9734a > 0 && this.f9735b > 0 && this.f9739g == this.f.get();
        }

        public void c() {
            this.f9738e.lock();
        }

        public int d() {
            return this.f9741i;
        }

        public void e() {
            this.f9738e.lock();
            try {
                PAGDecoder pAGDecoder = this.f9737d;
                if (pAGDecoder != null) {
                    pAGDecoder.release();
                    this.f9737d = null;
                }
                this.f9740h = false;
            } finally {
                this.f9738e.unlock();
            }
        }

        public void f() {
            this.f.incrementAndGet();
            this.f9740h = false;
            this.f9741i = 0;
            if (!this.f9738e.tryLock()) {
                this.f9734a = 0;
                this.f9735b = 0;
                this.f9736c = 0L;
                this.f.incrementAndGet();
                return;
            }
            try {
                e();
                this.f9734a = 0;
                this.f9735b = 0;
                this.f9736c = 0L;
            } finally {
                this.f9738e.unlock();
            }
        }

        public void g() {
            this.f9738e.unlock();
        }

        public boolean a(int i3) {
            if (!this.f9738e.tryLock()) {
                return true;
            }
            try {
                PAGDecoder pAGDecoder = this.f9737d;
                return pAGDecoder != null && pAGDecoder.checkFrameChanged(i3);
            } finally {
                this.f9738e.unlock();
            }
        }

        public boolean a(int i3, HardwareBuffer hardwareBuffer) {
            this.f9738e.lock();
            try {
                PAGDecoder pAGDecoder = this.f9737d;
                return (pAGDecoder == null || hardwareBuffer == null || !pAGDecoder.readFrame(i3, hardwareBuffer)) ? false : true;
            } finally {
                this.f9738e.unlock();
            }
        }

        public boolean a(Bitmap bitmap, int i3) {
            this.f9738e.lock();
            try {
                PAGDecoder pAGDecoder = this.f9737d;
                return (pAGDecoder == null || bitmap == null || !pAGDecoder.copyFrameTo(bitmap, i3)) ? false : true;
            } finally {
                this.f9738e.unlock();
            }
        }

        public boolean a(PAGComposition pAGComposition, int i3, int i6, float f) {
            float f3;
            int iHeight;
            this.f9738e.lock();
            if (pAGComposition != null && i3 > 0 && i6 > 0 && f > 0.0f) {
                try {
                    e();
                    int i7 = this.f.get();
                    if (pAGComposition.width() >= pAGComposition.height()) {
                        f3 = i3 * 1.0f;
                        iHeight = pAGComposition.width();
                    } else {
                        f3 = i6 * 1.0f;
                        iHeight = pAGComposition.height();
                    }
                    PAGDecoder pAGDecoderMake = PAGDecoder.Make(pAGComposition, f, f3 / iHeight);
                    if (pAGDecoderMake == null) {
                        return false;
                    }
                    if (this.f.get() != i7) {
                        pAGDecoderMake.release();
                        return false;
                    }
                    this.f9737d = pAGDecoderMake;
                    this.f9734a = pAGDecoderMake.width();
                    this.f9735b = pAGDecoderMake.height();
                    this.f9741i = pAGDecoderMake.numFrames();
                    this.f9736c = pAGComposition.duration();
                    this.f9739g = i7;
                    this.f9740h = true;
                    return true;
                } finally {
                    this.f9738e.unlock();
                }
            }
            this.f9738e.unlock();
            return false;
        }
    }

    public static double a(int i3, int i6) {
        if (i6 <= 1 || i3 < 0) {
            return 0.0d;
        }
        if (i3 >= i6 - 1) {
            return 1.0d;
        }
        return ((((double) i3) * 1.0d) + 0.1d) / ((double) i6);
    }

    public static Matrix a(int i3, int i6, int i7, int i8, int i9) {
        Matrix matrix = new Matrix();
        if (i3 != 0 && i6 > 0 && i7 > 0 && i8 > 0 && i9 > 0) {
            float f = i8;
            float f3 = i6;
            float f7 = (f * 1.0f) / f3;
            float f8 = i9;
            float f9 = i7;
            float f10 = (1.0f * f8) / f9;
            if (i3 != 1) {
                if (i3 != 3) {
                    float fMin = Math.min(f7, f10);
                    matrix.setScale(fMin, fMin);
                    if (f7 < f10) {
                        matrix.postTranslate(0.0f, (f8 - (f9 * fMin)) * 0.5f);
                        return matrix;
                    }
                    matrix.postTranslate((f - (f3 * fMin)) * 0.5f, 0.0f);
                    return matrix;
                }
                float fMax = Math.max(f7, f10);
                matrix.setScale(fMax, fMax);
                if (f7 > f10) {
                    matrix.postTranslate(0.0f, (f8 - (f9 * fMax)) * 0.5f);
                    return matrix;
                }
                matrix.postTranslate((f - (f3 * fMax)) * 0.5f, 0.0f);
                return matrix;
            }
            matrix.setScale(f7, f10);
        }
        return matrix;
    }

    private static double a(double d3, double d7) {
        return d3 - (((double) ((int) Math.floor(d3 / d7))) * d7);
    }

    public static int a(double d3, int i3) {
        if (i3 <= 1) {
            return 0;
        }
        double dA = a(d3, 1.0d);
        if (dA <= 0.0d && d3 != 0.0d) {
            dA += 1.0d;
        }
        int iFloor = (int) Math.floor(dA * ((double) i3));
        return iFloor == i3 ? i3 - 1 : iFloor;
    }
}
