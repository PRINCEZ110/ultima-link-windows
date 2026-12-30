package no.nordicsemi.android.support.v18.scanner;

import android.os.ParcelUuid;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ParcelUuid f9335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ParcelUuid f9336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ParcelUuid f9337e;
    public byte[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f9338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9339h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f9340i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte[] f9341j;

    public final void a(int i3, byte[] bArr, byte[] bArr2) {
        if (bArr != null && i3 < 0) {
            throw new IllegalArgumentException("invalid manufacture id");
        }
        if (bArr2 != null) {
            if (bArr == null) {
                throw new IllegalArgumentException("manufacturerData is null while manufacturerDataMask is not null");
            }
            if (bArr.length != bArr2.length) {
                throw new IllegalArgumentException("size mismatch for manufacturerData and manufacturerDataMask");
            }
        }
        this.f9339h = i3;
        this.f9340i = bArr;
        this.f9341j = bArr2;
    }

    public final void b(ParcelUuid parcelUuid, byte[] bArr, byte[] bArr2) {
        if (parcelUuid == null) {
            throw new IllegalArgumentException("serviceDataUuid is null");
        }
        if (bArr2 != null) {
            if (bArr == null) {
                throw new IllegalArgumentException("serviceData is null while serviceDataMask is not null");
            }
            if (bArr.length != bArr2.length) {
                throw new IllegalArgumentException("size mismatch for service data and service data mask");
            }
        }
        this.f9337e = parcelUuid;
        this.f = bArr;
        this.f9338g = bArr2;
    }
}
