package com.jieli.jl_bt_ota.tool;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class CallbackRunnable<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<T> f6200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ICallbackHandler<T> f6201b;

    public CallbackRunnable(ArrayList<T> arrayList, ICallbackHandler<T> iCallbackHandler) {
        this.f6200a = arrayList;
        this.f6201b = iCallbackHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList<T> arrayList = this.f6200a;
        if (arrayList == null || arrayList.isEmpty() || this.f6201b == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.f6200a);
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            this.f6201b.onHandle((T) obj);
        }
    }
}
