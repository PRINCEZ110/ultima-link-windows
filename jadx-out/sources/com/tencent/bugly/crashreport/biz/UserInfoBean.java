package com.tencent.bugly.crashreport.biz;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class UserInfoBean implements Parcelable {
    public static final Parcelable.Creator<UserInfoBean> CREATOR = new Parcelable.Creator<UserInfoBean>() { // from class: com.tencent.bugly.crashreport.biz.UserInfoBean.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ UserInfoBean createFromParcel(Parcel parcel) {
            return new UserInfoBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ UserInfoBean[] newArray(int i3) {
            return new UserInfoBean[i3];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6361e;
    public long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f6364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f6365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f6366k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6367l;
    public String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f6368n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6369o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6370p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f6371q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<String, String> f6372r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<String, String> f6373s;

    public UserInfoBean() {
        this.f6366k = 0L;
        this.f6367l = false;
        this.m = "unknown";
        this.f6370p = -1;
        this.f6371q = -1;
        this.f6372r = null;
        this.f6373s = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f6358b);
        parcel.writeString(this.f6359c);
        parcel.writeString(this.f6360d);
        parcel.writeLong(this.f6361e);
        parcel.writeLong(this.f);
        parcel.writeLong(this.f6362g);
        parcel.writeLong(this.f6363h);
        parcel.writeLong(this.f6364i);
        parcel.writeString(this.f6365j);
        parcel.writeLong(this.f6366k);
        parcel.writeByte(this.f6367l ? (byte) 1 : (byte) 0);
        parcel.writeString(this.m);
        parcel.writeInt(this.f6370p);
        parcel.writeInt(this.f6371q);
        com.tencent.bugly.proguard.a.b(parcel, this.f6372r);
        com.tencent.bugly.proguard.a.b(parcel, this.f6373s);
        parcel.writeString(this.f6368n);
        parcel.writeInt(this.f6369o);
    }

    public UserInfoBean(Parcel parcel) {
        this.f6366k = 0L;
        this.f6367l = false;
        this.m = "unknown";
        this.f6370p = -1;
        this.f6371q = -1;
        this.f6372r = null;
        this.f6373s = null;
        this.f6358b = parcel.readInt();
        this.f6359c = parcel.readString();
        this.f6360d = parcel.readString();
        this.f6361e = parcel.readLong();
        this.f = parcel.readLong();
        this.f6362g = parcel.readLong();
        this.f6363h = parcel.readLong();
        this.f6364i = parcel.readLong();
        this.f6365j = parcel.readString();
        this.f6366k = parcel.readLong();
        this.f6367l = parcel.readByte() == 1;
        this.m = parcel.readString();
        this.f6370p = parcel.readInt();
        this.f6371q = parcel.readInt();
        this.f6372r = com.tencent.bugly.proguard.a.b(parcel);
        this.f6373s = com.tencent.bugly.proguard.a.b(parcel);
        this.f6368n = parcel.readString();
        this.f6369o = parcel.readInt();
    }
}
