package com.tencent.bugly.proguard;

/* JADX INFO: loaded from: classes.dex */
public final class ap extends j implements Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static byte[] f6651d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f6652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f6654c;

    public ap() {
        this.f6652a = (byte) 0;
        this.f6653b = "";
        this.f6654c = null;
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(StringBuilder sb, int i3) {
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(i iVar) {
        iVar.a(this.f6652a, 0);
        iVar.a(this.f6653b, 1);
        byte[] bArr = this.f6654c;
        if (bArr != null) {
            iVar.a(bArr, 2);
        }
    }

    public ap(byte b3, String str, byte[] bArr) {
        this.f6652a = b3;
        this.f6653b = str;
        this.f6654c = bArr;
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(h hVar) {
        this.f6652a = hVar.a(this.f6652a, 0, true);
        this.f6653b = hVar.b(1, true);
        if (f6651d == null) {
            f6651d = new byte[]{0};
        }
        this.f6654c = hVar.c(2, false);
    }
}
