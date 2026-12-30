package com.tencent.bugly.crashreport.common.strategy;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class StrategyBean implements Parcelable {
    public static final Parcelable.Creator<StrategyBean> CREATOR = new Parcelable.Creator<StrategyBean>() { // from class: com.tencent.bugly.crashreport.common.strategy.StrategyBean.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StrategyBean createFromParcel(Parcel parcel) {
            return new StrategyBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ StrategyBean[] newArray(int i3) {
            return new StrategyBean[i3];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f6428a = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static String f6429w = "http://android.bugly.qq.com/rqd/async";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static String f6430x = "http://android.bugly.qq.com/rqd/async";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static String f6431y = "http://rqd.uu.qq.com/rqd/sync";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6435e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6441l;
    public long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f6442n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f6443o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f6444p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f6445q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f6446r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<String, String> f6447s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f6448t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f6449u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f6450v;

    public StrategyBean() {
        this.f6432b = -1L;
        this.f6433c = -1L;
        this.f6434d = true;
        this.f6435e = true;
        this.f = true;
        this.f6436g = true;
        this.f6437h = false;
        this.f6438i = true;
        this.f6439j = true;
        this.f6440k = true;
        this.f6441l = true;
        this.f6442n = 30000L;
        this.f6443o = f6429w;
        this.f6444p = f6430x;
        this.f6445q = f6431y;
        this.f6448t = 10;
        this.f6449u = 300000L;
        this.f6450v = -1L;
        this.f6433c = System.currentTimeMillis();
        StringBuilder sbQ = n.q("S(@L@L@)");
        f6428a = sbQ.toString();
        sbQ.setLength(0);
        sbQ.append("*^@K#K");
        sbQ.append("@!");
        this.f6446r = sbQ.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f6433c);
        parcel.writeByte(this.f6434d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6435e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f6443o);
        parcel.writeString(this.f6444p);
        parcel.writeString(this.f6446r);
        com.tencent.bugly.proguard.a.b(parcel, this.f6447s);
        parcel.writeByte(this.f6436g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6437h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6440k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6441l ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f6442n);
        parcel.writeByte(this.f6438i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6439j ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.m);
        parcel.writeInt(this.f6448t);
        parcel.writeLong(this.f6449u);
        parcel.writeLong(this.f6450v);
    }

    public StrategyBean(Parcel parcel) {
        this.f6432b = -1L;
        this.f6433c = -1L;
        boolean z4 = true;
        this.f6434d = true;
        this.f6435e = true;
        this.f = true;
        this.f6436g = true;
        this.f6437h = false;
        this.f6438i = true;
        this.f6439j = true;
        this.f6440k = true;
        this.f6441l = true;
        this.f6442n = 30000L;
        this.f6443o = f6429w;
        this.f6444p = f6430x;
        this.f6445q = f6431y;
        this.f6448t = 10;
        this.f6449u = 300000L;
        this.f6450v = -1L;
        try {
            f6428a = "S(@L@L@)";
            this.f6433c = parcel.readLong();
            this.f6434d = parcel.readByte() == 1;
            this.f6435e = parcel.readByte() == 1;
            this.f = parcel.readByte() == 1;
            this.f6443o = parcel.readString();
            this.f6444p = parcel.readString();
            this.f6446r = parcel.readString();
            this.f6447s = com.tencent.bugly.proguard.a.b(parcel);
            this.f6436g = parcel.readByte() == 1;
            this.f6437h = parcel.readByte() == 1;
            this.f6440k = parcel.readByte() == 1;
            this.f6441l = parcel.readByte() == 1;
            this.f6442n = parcel.readLong();
            this.f6438i = parcel.readByte() == 1;
            if (parcel.readByte() != 1) {
                z4 = false;
            }
            this.f6439j = z4;
            this.m = parcel.readLong();
            this.f6448t = parcel.readInt();
            this.f6449u = parcel.readLong();
            this.f6450v = parcel.readLong();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }
}
