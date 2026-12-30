package com.jieli.bluetooth.impl.callback;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
abstract class BaseCbManager<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<T> f5220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f5221b;

    public interface CallbackImpl<T> {
        void onCallback(T t6);
    }

    public class CallbackRunnable implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CallbackImpl<T> f5222a;

        public CallbackRunnable(CallbackImpl<T> callbackImpl) {
            this.f5222a = callbackImpl;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5222a == null || BaseCbManager.this.f5220a.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(BaseCbManager.this.f5220a);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                this.f5222a.onCallback((T) obj);
            }
        }
    }

    public BaseCbManager() {
        this(new Handler(Looper.getMainLooper()));
    }

    public boolean addListener(T t6) {
        if (t6 == null) {
            return false;
        }
        if (this.f5220a.contains(t6)) {
            return true;
        }
        return this.f5220a.add(t6);
    }

    public void callbackEvent(CallbackImpl<T> callbackImpl) {
        callbackEvent(callbackImpl, true);
    }

    public void release() {
        this.f5220a.clear();
        this.f5221b.removeCallbacksAndMessages(null);
    }

    public boolean removeListener(T t6) {
        if (t6 == null || this.f5220a.isEmpty()) {
            return false;
        }
        return this.f5220a.remove(t6);
    }

    public BaseCbManager(Handler handler) {
        this.f5220a = new ArrayList<>();
        this.f5221b = handler;
    }

    public void callbackEvent(CallbackImpl<T> callbackImpl, boolean z4) {
        if (callbackImpl == null) {
            return;
        }
        CallbackRunnable callbackRunnable = new CallbackRunnable(callbackImpl);
        if (!z4) {
            callbackRunnable.run();
        } else if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            this.f5221b.post(callbackRunnable);
        } else {
            callbackRunnable.run();
        }
    }
}
