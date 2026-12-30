package com.google.android.gms.common.api;

import a0.u;
import a3.n;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import c3.m;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.umeng.analytics.pro.bc;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new v3.a(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PendingIntent f3402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConnectionResult f3403d;

    public Status(int i3, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.f3400a = i3;
        this.f3401b = str;
        this.f3402c = pendingIntent;
        this.f3403d = connectionResult;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f3400a == status.f3400a && m.g(this.f3401b, status.f3401b) && m.g(this.f3402c, status.f3402c) && m.g(this.f3403d, status.f3403d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3400a), this.f3401b, this.f3402c, this.f3403d});
    }

    public final String toString() {
        u uVar = new u(this);
        String strE = this.f3401b;
        if (strE == null) {
            int i3 = this.f3400a;
            switch (i3) {
                case -1:
                    strE = "SUCCESS_CACHE";
                    break;
                case 0:
                    strE = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strE = n.e(i3, "unknown status code: ");
                    break;
                case 2:
                    strE = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strE = "SERVICE_DISABLED";
                    break;
                case 4:
                    strE = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strE = "INVALID_ACCOUNT";
                    break;
                case 6:
                    strE = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    strE = "NETWORK_ERROR";
                    break;
                case 8:
                    strE = "INTERNAL_ERROR";
                    break;
                case 10:
                    strE = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strE = "ERROR";
                    break;
                case 14:
                    strE = "INTERRUPTED";
                    break;
                case 15:
                    strE = "TIMEOUT";
                    break;
                case 16:
                    strE = "CANCELED";
                    break;
                case 17:
                    strE = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strE = "DEAD_CLIENT";
                    break;
                case 19:
                    strE = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strE = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strE = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strE = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        uVar.l(strE, "statusCode");
        uVar.l(this.f3402c, bc.f7096z);
        return uVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(this.f3400a);
        o3.e.P(parcel, 2, this.f3401b);
        o3.e.O(parcel, 3, this.f3402c, i3);
        o3.e.O(parcel, 4, this.f3403d, i3);
        o3.e.V(parcel, iT);
    }
}
