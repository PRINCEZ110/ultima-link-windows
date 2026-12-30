package no.nordicsemi.android.support.v18.scanner;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ScanSettings implements Parcelable {
    public static final Parcelable.Creator<ScanSettings> CREATOR = new v3.a(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9294e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f9297i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9298j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f9299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f9300l;
    public final boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f9301n;

    public ScanSettings(int i3, int i6, long j2, int i7, int i8, boolean z4, int i9, boolean z6, boolean z7, boolean z8, long j5, long j6, long j7, long j8) {
        this.f9292c = i3;
        this.f9293d = i6;
        this.f9294e = j2;
        this.f9295g = i8;
        this.f = i7;
        this.m = z4;
        this.f9301n = i9;
        this.f9296h = z6;
        this.f9297i = z7;
        this.f9298j = z8;
        this.f9299k = j5 * 1000000;
        this.f9300l = j6;
        this.f9290a = j7;
        this.f9291b = j8;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f9292c);
        parcel.writeInt(this.f9293d);
        parcel.writeLong(this.f9294e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.f9295g);
        parcel.writeInt(this.m ? 1 : 0);
        parcel.writeInt(this.f9301n);
        parcel.writeInt(this.f9296h ? 1 : 0);
        parcel.writeInt(this.f9297i ? 1 : 0);
        parcel.writeLong(this.f9299k);
        parcel.writeLong(this.f9300l);
        parcel.writeLong(this.f9290a);
        parcel.writeLong(this.f9291b);
    }

    public ScanSettings(Parcel parcel) {
        this.f9292c = parcel.readInt();
        this.f9293d = parcel.readInt();
        this.f9294e = parcel.readLong();
        this.f = parcel.readInt();
        this.f9295g = parcel.readInt();
        this.m = parcel.readInt() != 0;
        this.f9301n = parcel.readInt();
        this.f9296h = parcel.readInt() == 1;
        this.f9297i = parcel.readInt() == 1;
        this.f9299k = parcel.readLong();
        this.f9300l = parcel.readLong();
        this.f9290a = parcel.readLong();
        this.f9291b = parcel.readLong();
    }
}
