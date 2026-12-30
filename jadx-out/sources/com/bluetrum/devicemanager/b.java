package com.bluetrum.devicemanager;

import com.bluetrum.devicemanager.db.BlockRecord;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ABBlockDb f3213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BlockRecord f3214c;

    public /* synthetic */ b(ABBlockDb aBBlockDb, BlockRecord blockRecord, int i3) {
        this.f3212a = i3;
        this.f3213b = aBBlockDb;
        this.f3214c = blockRecord;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3212a) {
            case 0:
                this.f3213b.lambda$deleteBlockRecord$3(this.f3214c);
                break;
            default:
                this.f3213b.lambda$updateBlockRecord$1(this.f3214c);
                break;
        }
    }
}
