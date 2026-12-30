package com.jieli.bluetooth.impl.rcsp.task;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskBase f5629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5630c;

    public /* synthetic */ b(TaskBase taskBase, int i3, int i6) {
        this.f5628a = i6;
        this.f5629b = taskBase;
        this.f5630c = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5628a) {
            case 0:
                this.f5629b.b(this.f5630c);
                break;
            default:
                this.f5629b.a(this.f5630c);
                break;
        }
    }
}
