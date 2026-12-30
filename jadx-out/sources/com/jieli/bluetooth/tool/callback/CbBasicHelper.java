package com.jieli.bluetooth.tool.callback;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CbBasicHelper<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<T> f5917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f5918b;

    public static class CallbackRunnable<T> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<T> f5919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ICallbackHandler<T> f5920b;

        public CallbackRunnable(List<T> list, ICallbackHandler<T> iCallbackHandler) {
            this.f5919a = list;
            this.f5920b = iCallbackHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5920b == null || this.f5919a.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f5919a);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                this.f5920b.onCallback((T) obj);
            }
        }
    }

    public interface ICallbackHandler<T> {
        void onCallback(T t6);
    }

    public CbBasicHelper() {
        this(new Handler(Looper.getMainLooper()));
    }

    public boolean addCallback(T t6) {
        if (t6 == null) {
            return false;
        }
        boolean zContains = this.f5917a.contains(t6);
        return !zContains ? this.f5917a.add(t6) : zContains;
    }

    public void postCbEvent(ICallbackHandler<T> iCallbackHandler) {
        postCbEvent(iCallbackHandler, true);
    }

    public void release() {
        this.f5917a.clear();
        this.f5918b.removeCallbacksAndMessages(null);
    }

    public boolean removeCallback(T t6) {
        if (t6 == null || this.f5917a.isEmpty()) {
            return false;
        }
        return this.f5917a.remove(t6);
    }

    public CbBasicHelper(Handler handler) {
        this.f5917a = new ArrayList();
        this.f5918b = handler;
    }

    public void postCbEvent(ICallbackHandler<T> iCallbackHandler, boolean z4) {
        if (iCallbackHandler == null) {
            return;
        }
        CallbackRunnable callbackRunnable = new CallbackRunnable(this.f5917a, iCallbackHandler);
        if (!z4) {
            callbackRunnable.run();
        } else if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            callbackRunnable.run();
        } else {
            this.f5918b.post(callbackRunnable);
        }
    }
}
