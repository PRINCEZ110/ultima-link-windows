package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface b extends IInterface {

    public static class a implements b {
        @Override // com.umeng.analytics.pro.b
        public void a(int i3, long j2, boolean z4, float f, double d3, String str) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.umeng.analytics.pro.b
        public void a(int i3, Bundle bundle) throws RemoteException {
        }
    }

    void a(int i3, long j2, boolean z4, float f, double d3, String str) throws RemoteException;

    void a(int i3, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.b$b, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0004b extends Binder implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f7064a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int f7065b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f7066c = "com.hihonor.cloudservice.oaid.IOAIDCallBack";

        /* JADX INFO: renamed from: com.umeng.analytics.pro.b$b$a */
        public static class a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static b f7067a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private IBinder f7068b;

            public a(IBinder iBinder) {
                this.f7068b = iBinder;
            }

            public String a() {
                return AbstractBinderC0004b.f7066c;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f7068b;
            }

            @Override // com.umeng.analytics.pro.b
            public void a(int i3, long j2, boolean z4, float f, double d3, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0004b.f7066c);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeInt(z4 ? 1 : 0);
                    parcelObtain.writeFloat(f);
                    parcelObtain.writeDouble(d3);
                    parcelObtain.writeString(str);
                    if (this.f7068b.transact(1, parcelObtain, parcelObtain2, 0) || AbstractBinderC0004b.a() == null) {
                        parcelObtain2.readException();
                    } else {
                        AbstractBinderC0004b.a().a(i3, j2, z4, f, d3, str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.b
            public void a(int i3, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0004b.f7066c);
                    parcelObtain.writeInt(i3);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f7068b.transact(2, parcelObtain, parcelObtain2, 0) && AbstractBinderC0004b.a() != null) {
                        AbstractBinderC0004b.a().a(i3, bundle);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0004b() {
            attachInterface(this, f7066c);
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f7066c);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new a(iBinder) : (b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i6) throws RemoteException {
            if (i3 == 1) {
                parcel.enforceInterface(f7066c);
                a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i3 != 2) {
                if (i3 != 1598968902) {
                    return super.onTransact(i3, parcel, parcel2, i6);
                }
                parcel2.writeString(f7066c);
                return true;
            }
            parcel.enforceInterface(f7066c);
            a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }

        public static boolean a(b bVar) {
            if (a.f7067a != null || bVar == null) {
                return false;
            }
            a.f7067a = bVar;
            return true;
        }

        public static b a() {
            return a.f7067a;
        }
    }
}
