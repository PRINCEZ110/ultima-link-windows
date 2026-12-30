package com.jieli.jl_bt_ota.tool;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseCallbackHelper<T> {
    protected final ArrayList<T> callbacks = new ArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f6199a = new Handler(Looper.getMainLooper());

    public boolean addCallback(T t6) {
        if (t6 == null) {
            return false;
        }
        boolean zContains = this.callbacks.contains(t6);
        return !zContains ? this.callbacks.add(t6) : zContains;
    }

    public void callbackEvent(ICallbackHandler<T> iCallbackHandler) {
        if (iCallbackHandler == null) {
            return;
        }
        CallbackRunnable callbackRunnable = new CallbackRunnable(this.callbacks, iCallbackHandler);
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            callbackRunnable.run();
        } else {
            this.f6199a.post(callbackRunnable);
        }
    }

    public void release() {
        this.callbacks.clear();
        this.f6199a.removeCallbacksAndMessages(null);
    }

    public boolean removeCallback(T t6) {
        if (t6 == null || this.callbacks.isEmpty()) {
            return false;
        }
        return this.callbacks.remove(t6);
    }
}
