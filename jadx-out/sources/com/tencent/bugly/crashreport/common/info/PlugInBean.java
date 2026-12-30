package com.tencent.bugly.crashreport.common.info;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class PlugInBean implements Parcelable {
    public static final Parcelable.Creator<PlugInBean> CREATOR = new Parcelable.Creator<PlugInBean>() { // from class: com.tencent.bugly.crashreport.common.info.PlugInBean.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PlugInBean createFromParcel(Parcel parcel) {
            return new PlugInBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ PlugInBean[] newArray(int i3) {
            return new PlugInBean[i3];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6401c;

    public PlugInBean(String str, String str2, String str3) {
        this.f6399a = str;
        this.f6400b = str2;
        this.f6401c = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "plid:" + this.f6399a + " plV:" + this.f6400b + " plUUID:" + this.f6401c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f6399a);
        parcel.writeString(this.f6400b);
        parcel.writeString(this.f6401c);
    }

    public PlugInBean(Parcel parcel) {
        this.f6399a = parcel.readString();
        this.f6400b = parcel.readString();
        this.f6401c = parcel.readString();
    }
}
