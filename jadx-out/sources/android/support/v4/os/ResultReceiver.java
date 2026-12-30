package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import b.b;
import b.c;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new n(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f214a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        synchronized (this) {
            try {
                if (this.f214a == null) {
                    this.f214a = new c(this);
                }
                parcel.writeStrongBinder(this.f214a.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
