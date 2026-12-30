package com.tencent.bugly.crashreport.crash;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Comparable<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6486a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6487b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6488c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6489d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6490e = false;
    public int f = 0;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(a aVar) {
        a aVar2 = aVar;
        if (aVar2 == null) {
            return 1;
        }
        long j2 = this.f6487b - aVar2.f6487b;
        if (j2 <= 0) {
            return j2 < 0 ? -1 : 0;
        }
        return 1;
    }
}
