package com.jieli.bluetooth.impl.rcsp.task;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskBase f5632b;

    public /* synthetic */ c(TaskBase taskBase, int i3) {
        this.f5631a = i3;
        this.f5632b = taskBase;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5631a) {
            case 0:
                this.f5632b.b();
                break;
            default:
                this.f5632b.a();
                break;
        }
    }
}
