package com.google.android.gms.internal.location;

import a3.w;
import android.location.Location;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.signin.internal.zak;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends Binder implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3565a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i3 = this.f3565a;
        return this;
    }

    public boolean f(int i3, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i6) {
        boolean z4 = false;
        switch (this.f3565a) {
            case 0:
                if (i3 > 16777215) {
                    if (!super.onTransact(i3, parcel, parcel2, i6)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                f fVar = (f) this;
                if (i3 != 1) {
                    return false;
                }
                Parcelable.Creator<Status> creator = Status.CREATOR;
                int i7 = e.f3568a;
                Status statusCreateFromParcel = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                Location location = (Location) (parcel.readInt() != 0 ? (Parcelable) Location.CREATOR.createFromParcel(parcel) : null);
                int iDataAvail = parcel.dataAvail();
                if (iDataAvail > 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf(iDataAvail).length() + 45);
                    sb.append("Parcel data not fully consumed, unread size: ");
                    sb.append(iDataAvail);
                    throw new BadParcelableException(sb.toString());
                }
                y3.j jVar = fVar.f3569b.f10894a;
                if (statusCreateFromParcel.f3400a <= 0) {
                    jVar.e(location);
                } else {
                    jVar.d(statusCreateFromParcel.f3402c != null ? new ResolvableApiException(statusCreateFromParcel) : new ApiException(statusCreateFromParcel));
                }
                return true;
            case 1:
                if (i3 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i3, parcel, parcel2, i6)) {
                    return true;
                }
                return f(i3, parcel, parcel2);
            case 2:
                if (i3 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i3, parcel, parcel2, i6)) {
                    return true;
                }
                return f(i3, parcel, parcel2);
            default:
                if (i3 > 16777215) {
                    if (!super.onTransact(i3, parcel, parcel2, i6)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                switch (i3) {
                    case 3:
                        p3.a.b(parcel);
                        break;
                    case 4:
                        p3.a.b(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        p3.a.b(parcel);
                        break;
                    case 7:
                        p3.a.b(parcel);
                        break;
                    case 8:
                        zak zakVar = (zak) p3.a.a(parcel, zak.CREATOR);
                        p3.a.b(parcel);
                        w wVar = (w) this;
                        wVar.f157c.post(new a0.g(4, wVar, zakVar, z4));
                        break;
                    case 9:
                        p3.a.b(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public b(String str, int i3) {
        this.f3565a = i3;
        switch (i3) {
            case 2:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }
}
