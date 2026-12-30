package com.tencent.bugly.crashreport.crash;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class CrashDetailBean implements Parcelable, Comparable<CrashDetailBean> {
    public static final Parcelable.Creator<CrashDetailBean> CREATOR = new Parcelable.Creator<CrashDetailBean>() { // from class: com.tencent.bugly.crashreport.crash.CrashDetailBean.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CrashDetailBean createFromParcel(Parcel parcel) {
            return new CrashDetailBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CrashDetailBean[] newArray(int i3) {
            return new CrashDetailBean[i3];
        }
    };
    public String A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public String H;
    public String I;
    public String J;
    public String K;
    public long L;
    public boolean M;
    public Map<String, String> N;
    public int O;
    public int P;
    public Map<String, String> Q;
    public Map<String, String> R;
    public byte[] S;
    public String T;
    public String U;
    private String V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6466e;
    public String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f6467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map<String, PlugInBean> f6468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<String, PlugInBean> f6469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6471k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6472l;
    public String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f6473n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f6474o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f6475p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f6476q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f6477r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f6478s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f6479t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f6480u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f6481v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f6482w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public byte[] f6483x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<String, String> f6484y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f6485z;

    public CrashDetailBean() {
        this.f6462a = -1L;
        this.f6463b = 0;
        this.f6464c = UUID.randomUUID().toString();
        this.f6465d = false;
        this.f6466e = "";
        this.f = "";
        this.f6467g = "";
        this.f6468h = null;
        this.f6469i = null;
        this.f6470j = false;
        this.f6471k = false;
        this.f6472l = 0;
        this.m = "";
        this.f6473n = "";
        this.f6474o = "";
        this.f6475p = "";
        this.f6476q = "";
        this.f6477r = -1L;
        this.f6478s = null;
        this.f6479t = 0;
        this.f6480u = "";
        this.f6481v = "";
        this.f6482w = null;
        this.f6483x = null;
        this.f6484y = null;
        this.f6485z = "";
        this.A = "";
        this.B = -1L;
        this.C = -1L;
        this.D = -1L;
        this.E = -1L;
        this.F = -1L;
        this.G = -1L;
        this.H = "";
        this.V = "";
        this.I = "";
        this.J = "";
        this.K = "";
        this.L = -1L;
        this.M = false;
        this.N = null;
        this.O = -1;
        this.P = -1;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = "";
        this.U = null;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(CrashDetailBean crashDetailBean) {
        CrashDetailBean crashDetailBean2 = crashDetailBean;
        if (crashDetailBean2 == null) {
            return 1;
        }
        long j2 = this.f6477r - crashDetailBean2.f6477r;
        if (j2 <= 0) {
            return j2 < 0 ? -1 : 0;
        }
        return 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f6463b);
        parcel.writeString(this.f6464c);
        parcel.writeByte(this.f6465d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f6466e);
        parcel.writeString(this.f);
        parcel.writeString(this.f6467g);
        parcel.writeByte(this.f6470j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6471k ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f6472l);
        parcel.writeString(this.m);
        parcel.writeString(this.f6473n);
        parcel.writeString(this.f6474o);
        parcel.writeString(this.f6475p);
        parcel.writeString(this.f6476q);
        parcel.writeLong(this.f6477r);
        parcel.writeString(this.f6478s);
        parcel.writeInt(this.f6479t);
        parcel.writeString(this.f6480u);
        parcel.writeString(this.f6481v);
        parcel.writeString(this.f6482w);
        com.tencent.bugly.proguard.a.b(parcel, this.f6484y);
        parcel.writeString(this.f6485z);
        parcel.writeString(this.A);
        parcel.writeLong(this.B);
        parcel.writeLong(this.C);
        parcel.writeLong(this.D);
        parcel.writeLong(this.E);
        parcel.writeLong(this.F);
        parcel.writeLong(this.G);
        parcel.writeString(this.H);
        parcel.writeString(this.V);
        parcel.writeString(this.I);
        parcel.writeString(this.J);
        parcel.writeString(this.K);
        parcel.writeLong(this.L);
        parcel.writeByte(this.M ? (byte) 1 : (byte) 0);
        com.tencent.bugly.proguard.a.b(parcel, this.N);
        com.tencent.bugly.proguard.a.a(parcel, this.f6468h);
        com.tencent.bugly.proguard.a.a(parcel, this.f6469i);
        parcel.writeInt(this.O);
        parcel.writeInt(this.P);
        com.tencent.bugly.proguard.a.b(parcel, this.Q);
        com.tencent.bugly.proguard.a.b(parcel, this.R);
        parcel.writeByteArray(this.S);
        parcel.writeByteArray(this.f6483x);
        parcel.writeString(this.T);
        parcel.writeString(this.U);
    }

    public CrashDetailBean(Parcel parcel) {
        this.f6462a = -1L;
        this.f6463b = 0;
        this.f6464c = UUID.randomUUID().toString();
        this.f6465d = false;
        this.f6466e = "";
        this.f = "";
        this.f6467g = "";
        this.f6468h = null;
        this.f6469i = null;
        this.f6470j = false;
        this.f6471k = false;
        this.f6472l = 0;
        this.m = "";
        this.f6473n = "";
        this.f6474o = "";
        this.f6475p = "";
        this.f6476q = "";
        this.f6477r = -1L;
        this.f6478s = null;
        this.f6479t = 0;
        this.f6480u = "";
        this.f6481v = "";
        this.f6482w = null;
        this.f6483x = null;
        this.f6484y = null;
        this.f6485z = "";
        this.A = "";
        this.B = -1L;
        this.C = -1L;
        this.D = -1L;
        this.E = -1L;
        this.F = -1L;
        this.G = -1L;
        this.H = "";
        this.V = "";
        this.I = "";
        this.J = "";
        this.K = "";
        this.L = -1L;
        this.M = false;
        this.N = null;
        this.O = -1;
        this.P = -1;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = "";
        this.U = null;
        this.f6463b = parcel.readInt();
        this.f6464c = parcel.readString();
        this.f6465d = parcel.readByte() == 1;
        this.f6466e = parcel.readString();
        this.f = parcel.readString();
        this.f6467g = parcel.readString();
        this.f6470j = parcel.readByte() == 1;
        this.f6471k = parcel.readByte() == 1;
        this.f6472l = parcel.readInt();
        this.m = parcel.readString();
        this.f6473n = parcel.readString();
        this.f6474o = parcel.readString();
        this.f6475p = parcel.readString();
        this.f6476q = parcel.readString();
        this.f6477r = parcel.readLong();
        this.f6478s = parcel.readString();
        this.f6479t = parcel.readInt();
        this.f6480u = parcel.readString();
        this.f6481v = parcel.readString();
        this.f6482w = parcel.readString();
        this.f6484y = com.tencent.bugly.proguard.a.b(parcel);
        this.f6485z = parcel.readString();
        this.A = parcel.readString();
        this.B = parcel.readLong();
        this.C = parcel.readLong();
        this.D = parcel.readLong();
        this.E = parcel.readLong();
        this.F = parcel.readLong();
        this.G = parcel.readLong();
        this.H = parcel.readString();
        this.V = parcel.readString();
        this.I = parcel.readString();
        this.J = parcel.readString();
        this.K = parcel.readString();
        this.L = parcel.readLong();
        this.M = parcel.readByte() == 1;
        this.N = com.tencent.bugly.proguard.a.b(parcel);
        this.f6468h = com.tencent.bugly.proguard.a.a(parcel);
        this.f6469i = com.tencent.bugly.proguard.a.a(parcel);
        this.O = parcel.readInt();
        this.P = parcel.readInt();
        this.Q = com.tencent.bugly.proguard.a.b(parcel);
        this.R = com.tencent.bugly.proguard.a.b(parcel);
        this.S = parcel.createByteArray();
        this.f6483x = parcel.createByteArray();
        this.T = parcel.readString();
        this.U = parcel.readString();
    }
}
