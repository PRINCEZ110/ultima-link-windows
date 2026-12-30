package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import java.util.Locale;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public final class WebImage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WebImage> CREATOR = new n(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f3427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3429d;

    public WebImage(int i3, Uri uri, int i6, int i7) {
        this.f3426a = i3;
        this.f3427b = uri;
        this.f3428c = i6;
        this.f3429d = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (m.g(this.f3427b, webImage.f3427b) && this.f3428c == webImage.f3428c && this.f3429d == webImage.f3429d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3427b, Integer.valueOf(this.f3428c), Integer.valueOf(this.f3429d)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        return "Image " + this.f3428c + "x" + this.f3429d + " " + this.f3427b.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3426a);
        e.O(parcel, 2, this.f3427b, i3);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3428c);
        e.X(parcel, 4, 4);
        parcel.writeInt(this.f3429d);
        e.V(parcel, iT);
    }
}
