package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import k3.b;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3540e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f3542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f3546l;
    public final float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f3547n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f3548o;

    public WakeLockEvent(int i3, long j2, int i6, String str, int i7, ArrayList arrayList, String str2, long j5, int i8, String str3, String str4, float f, long j6, String str5, boolean z4) {
        this.f3536a = i3;
        this.f3537b = j2;
        this.f3538c = i6;
        this.f3539d = str;
        this.f3540e = str3;
        this.f = str5;
        this.f3541g = i7;
        this.f3542h = arrayList;
        this.f3543i = str2;
        this.f3544j = j5;
        this.f3545k = i8;
        this.f3546l = str4;
        this.m = f;
        this.f3547n = j6;
        this.f3548o = z4;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int R() {
        return this.f3538c;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long S() {
        return this.f3537b;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String T() {
        List list = this.f3542h;
        String strJoin = list == null ? "" : TextUtils.join(",", list);
        StringBuilder sb = new StringBuilder("\t");
        sb.append(this.f3539d);
        sb.append("\t");
        sb.append(this.f3541g);
        sb.append("\t");
        sb.append(strJoin);
        sb.append("\t");
        sb.append(this.f3545k);
        sb.append("\t");
        String str = this.f3540e;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("\t");
        String str2 = this.f3546l;
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("\t");
        sb.append(this.m);
        sb.append("\t");
        String str3 = this.f;
        sb.append(str3 != null ? str3 : "");
        sb.append("\t");
        sb.append(this.f3548o);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3536a);
        e.X(parcel, 2, 8);
        parcel.writeLong(this.f3537b);
        e.P(parcel, 4, this.f3539d);
        e.X(parcel, 5, 4);
        parcel.writeInt(this.f3541g);
        e.Q(parcel, 6, this.f3542h);
        e.X(parcel, 8, 8);
        parcel.writeLong(this.f3544j);
        e.P(parcel, 10, this.f3540e);
        e.X(parcel, 11, 4);
        parcel.writeInt(this.f3538c);
        e.P(parcel, 12, this.f3543i);
        e.P(parcel, 13, this.f3546l);
        e.X(parcel, 14, 4);
        parcel.writeInt(this.f3545k);
        e.X(parcel, 15, 4);
        parcel.writeFloat(this.m);
        e.X(parcel, 16, 8);
        parcel.writeLong(this.f3547n);
        e.P(parcel, 17, this.f);
        e.X(parcel, 18, 4);
        parcel.writeInt(this.f3548o ? 1 : 0);
        e.V(parcel, iT);
    }
}
