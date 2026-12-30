package com.google.android.gms.common;

import a0.u;
import a3.n;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.umeng.analytics.pro.bc;
import java.util.Arrays;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public final class ConnectionResult extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PendingIntent f3387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConnectionResult f3384e = new ConnectionResult(0);
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new d(28);

    public ConnectionResult(int i3, int i6, PendingIntent pendingIntent, String str) {
        this.f3385a = i3;
        this.f3386b = i6;
        this.f3387c = pendingIntent;
        this.f3388d = str;
    }

    public static String R(int i3) {
        if (i3 == 99) {
            return "UNFINISHED";
        }
        if (i3 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i3) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i3) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return n.f(i3, "UNKNOWN_ERROR_CODE(", ")");
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        return this.f3386b == connectionResult.f3386b && m.g(this.f3387c, connectionResult.f3387c) && m.g(this.f3388d, connectionResult.f3388d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3386b), this.f3387c, this.f3388d});
    }

    public final String toString() {
        u uVar = new u(this);
        uVar.l(R(this.f3386b), "statusCode");
        uVar.l(this.f3387c, bc.f7096z);
        uVar.l(this.f3388d, "message");
        return uVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3385a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3386b);
        e.O(parcel, 3, this.f3387c, i3);
        e.P(parcel, 4, this.f3388d);
        e.V(parcel, iT);
    }

    public ConnectionResult(int i3) {
        this(1, i3, null, null);
    }

    public ConnectionResult(int i3, PendingIntent pendingIntent) {
        this(1, i3, pendingIntent, null);
    }
}
