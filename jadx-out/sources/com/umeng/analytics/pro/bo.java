package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes.dex */
public class bo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[] f7181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7182b = -1;

    public bo(int i3) {
        this.f7181a = new short[i3];
    }

    private void d() {
        short[] sArr = this.f7181a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f7181a = sArr2;
    }

    public short a() {
        short[] sArr = this.f7181a;
        int i3 = this.f7182b;
        this.f7182b = i3 - 1;
        return sArr[i3];
    }

    public short b() {
        return this.f7181a[this.f7182b];
    }

    public void c() {
        this.f7182b = -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("<ShortStack vector:[");
        for (int i3 = 0; i3 < this.f7181a.length; i3++) {
            if (i3 != 0) {
                sb.append(" ");
            }
            if (i3 == this.f7182b) {
                sb.append(">>");
            }
            sb.append((int) this.f7181a[i3]);
            if (i3 == this.f7182b) {
                sb.append("<<");
            }
        }
        sb.append("]>");
        return sb.toString();
    }

    public void a(short s4) {
        if (this.f7181a.length == this.f7182b + 1) {
            d();
        }
        short[] sArr = this.f7181a;
        int i3 = this.f7182b + 1;
        this.f7182b = i3;
        sArr[i3] = s4;
    }
}
