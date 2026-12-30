package com.bluetrum.devicemanager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ABBlockDb f3216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3218d;

    public /* synthetic */ c(ABBlockDb aBBlockDb, String str, long j2, int i3) {
        this.f3215a = i3;
        this.f3216b = aBBlockDb;
        this.f3217c = str;
        this.f3218d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3215a) {
            case 0:
                this.f3216b.lambda$insertBlockRecord$0(this.f3217c, this.f3218d);
                break;
            default:
                this.f3216b.lambda$updateBlockRecord$2(this.f3217c, this.f3218d);
                break;
        }
    }
}
