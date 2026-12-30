package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class IntentSenderRequest implements Parcelable {
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new v3.a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentSender f251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f254d;

    public IntentSenderRequest(IntentSender intentSender, Intent intent, int i3, int i6) {
        this.f251a = intentSender;
        this.f252b = intent;
        this.f253c = i3;
        this.f254d = i6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f251a, i3);
        parcel.writeParcelable(this.f252b, i3);
        parcel.writeInt(this.f253c);
        parcel.writeInt(this.f254d);
    }

    public IntentSenderRequest(Parcel parcel) {
        this.f251a = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f252b = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f253c = parcel.readInt();
        this.f254d = parcel.readInt();
    }
}
