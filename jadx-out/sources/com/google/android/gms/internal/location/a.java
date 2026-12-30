package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f3563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3564c;

    public /* synthetic */ a(IBinder iBinder, String str, int i3) {
        this.f3562a = i3;
        this.f3563b = iBinder;
        this.f3564c = str;
    }

    public Parcel a(Parcel parcel, int i3) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f3563b.transact(i3, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e7) {
                parcelObtain.recycle();
                throw e7;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.f3562a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f3563b;
    }

    public Parcel b(Parcel parcel, int i3) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f3563b.transact(i3, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e7) {
                parcelObtain.recycle();
                throw e7;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }

    public Parcel f() {
        switch (this.f3562a) {
            case 1:
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(this.f3564c);
                return parcelObtain;
            default:
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(this.f3564c);
                return parcelObtain2;
        }
    }

    public void g(Parcel parcel, int i3) {
        switch (this.f3562a) {
            case 0:
                Parcel parcelObtain = Parcel.obtain();
                try {
                    this.f3563b.transact(i3, parcel, parcelObtain, 0);
                    parcelObtain.readException();
                    return;
                } finally {
                    parcel.recycle();
                    parcelObtain.recycle();
                }
            default:
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    this.f3563b.transact(i3, parcel, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return;
                } finally {
                    parcel.recycle();
                    parcelObtain2.recycle();
                }
        }
    }
}
