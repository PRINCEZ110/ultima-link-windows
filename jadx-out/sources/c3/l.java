package c3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.internal.GetServiceRequest;

/* JADX INFO: loaded from: classes.dex */
public final class l implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f2848a;

    public l(IBinder iBinder) {
        this.f2848a = iBinder;
    }

    public final void a(o oVar, GetServiceRequest getServiceRequest) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(oVar);
            parcelObtain.writeInt(1);
            androidx.databinding.n.a(getServiceRequest, parcelObtain, 0);
            this.f2848a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2848a;
    }
}
