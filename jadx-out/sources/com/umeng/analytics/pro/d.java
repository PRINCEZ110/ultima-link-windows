package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface d extends IInterface {

    public static class a implements d {
        @Override // com.umeng.analytics.pro.d
        public String a() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.umeng.analytics.pro.d
        public String b(String str) throws RemoteException {
            return null;
        }

        @Override // com.umeng.analytics.pro.d
        public String a(String str) throws RemoteException {
            return null;
        }
    }

    String a() throws RemoteException;

    String a(String str) throws RemoteException;

    String b(String str) throws RemoteException;

    public static abstract class b extends Binder implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f7309a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int f7310b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final int f7311c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f7312d = "com.samsung.android.deviceidservice.IDeviceIdService";

        public static class a implements d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static d f7313a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private IBinder f7314b;

            public a(IBinder iBinder) {
                this.f7314b = iBinder;
            }

            @Override // com.umeng.analytics.pro.d
            public String a() throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f7312d);
                    if (this.f7314b.transact(1, parcelObtain, parcelObtain2, 0) || b.b() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = b.b().a();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f7314b;
            }

            public String b() {
                return b.f7312d;
            }

            @Override // com.umeng.analytics.pro.d
            public String b(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f7312d);
                    parcelObtain.writeString(str);
                    if (this.f7314b.transact(3, parcelObtain, parcelObtain2, 0) || b.b() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = b.b().b(str);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.d
            public String a(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f7312d);
                    parcelObtain.writeString(str);
                    if (!this.f7314b.transact(2, parcelObtain, parcelObtain2, 0) && b.b() != null) {
                        string = b.b().a(str);
                    } else {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, f7312d);
        }

        public static d a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f7312d);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof d)) ? new a(iBinder) : (d) iInterfaceQueryLocalInterface;
        }

        public static d b() {
            return a.f7313a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i6) throws RemoteException {
            if (i3 == 1) {
                parcel.enforceInterface(f7312d);
                String strA = a();
                parcel2.writeNoException();
                parcel2.writeString(strA);
                return true;
            }
            if (i3 == 2) {
                parcel.enforceInterface(f7312d);
                String strA2 = a(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strA2);
                return true;
            }
            if (i3 != 3) {
                if (i3 != 1598968902) {
                    return super.onTransact(i3, parcel, parcel2, i6);
                }
                parcel2.writeString(f7312d);
                return true;
            }
            parcel.enforceInterface(f7312d);
            String strB = b(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strB);
            return true;
        }

        public static boolean a(d dVar) {
            if (a.f7313a != null || dVar == null) {
                return false;
            }
            a.f7313a = dVar;
            return true;
        }
    }
}
