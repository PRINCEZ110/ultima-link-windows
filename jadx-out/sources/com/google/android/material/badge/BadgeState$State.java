package com.google.android.material.badge;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
import v3.a;

/* JADX INFO: loaded from: classes.dex */
public final class BadgeState$State implements Parcelable {
    public static final Parcelable.Creator<BadgeState$State> CREATOR = new a(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f3988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f3989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f3990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f3991e;
    public Integer f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f3992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f3993h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Locale f3997l;
    public CharSequence m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3998n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3999o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Integer f4000p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Integer f4002r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Integer f4003s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Integer f4004t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Integer f4005u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f4006v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Integer f4007w;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3994i = 255;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3995j = -2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3996k = -2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Boolean f4001q = Boolean.TRUE;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f3987a);
        parcel.writeSerializable(this.f3988b);
        parcel.writeSerializable(this.f3989c);
        parcel.writeSerializable(this.f3990d);
        parcel.writeSerializable(this.f3991e);
        parcel.writeSerializable(this.f);
        parcel.writeSerializable(this.f3992g);
        parcel.writeSerializable(this.f3993h);
        parcel.writeInt(this.f3994i);
        parcel.writeInt(this.f3995j);
        parcel.writeInt(this.f3996k);
        CharSequence charSequence = this.m;
        parcel.writeString(charSequence == null ? null : charSequence.toString());
        parcel.writeInt(this.f3998n);
        parcel.writeSerializable(this.f4000p);
        parcel.writeSerializable(this.f4002r);
        parcel.writeSerializable(this.f4003s);
        parcel.writeSerializable(this.f4004t);
        parcel.writeSerializable(this.f4005u);
        parcel.writeSerializable(this.f4006v);
        parcel.writeSerializable(this.f4007w);
        parcel.writeSerializable(this.f4001q);
        parcel.writeSerializable(this.f3997l);
    }
}
