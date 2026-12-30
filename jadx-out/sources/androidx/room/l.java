package androidx.room;

import android.app.Service;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.core.content.UnusedAppRestrictionsBackportService;

/* JADX INFO: loaded from: classes.dex */
public final class l extends Binder implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2395a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Service f2396b;

    public l(UnusedAppRestrictionsBackportService unusedAppRestrictionsBackportService) {
        this.f2396b = unusedAppRestrictionsBackportService;
        attachInterface(this, "androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i3 = this.f2395a;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i6) {
        b0.a aVar;
        switch (this.f2395a) {
            case 0:
                if (i3 >= 1 && i3 <= 16777215) {
                    parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
                }
                if (i3 == 1598968902) {
                    parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
                    return true;
                }
                f fVar = null;
                if (i3 == 1) {
                    IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof f)) {
                            fVar = new f();
                            fVar.f2369a = strongBinder;
                        } else {
                            fVar = (f) iInterfaceQueryLocalInterface;
                        }
                    }
                    String string = parcel.readString();
                    s5.d.e(fVar, "callback");
                    int i7 = 0;
                    if (string != null) {
                        MultiInstanceInvalidationService multiInstanceInvalidationService = (MultiInstanceInvalidationService) this.f2396b;
                        synchronized (multiInstanceInvalidationService.f2352c) {
                            try {
                                int i8 = multiInstanceInvalidationService.f2350a + 1;
                                multiInstanceInvalidationService.f2350a = i8;
                                if (multiInstanceInvalidationService.f2352c.register(fVar, Integer.valueOf(i8))) {
                                    multiInstanceInvalidationService.f2351b.put(Integer.valueOf(i8), string);
                                    i7 = i8;
                                } else {
                                    multiInstanceInvalidationService.f2350a--;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(i7);
                    return true;
                }
                if (i3 == 2) {
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                        if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof f)) {
                            fVar = new f();
                            fVar.f2369a = strongBinder2;
                        } else {
                            fVar = (f) iInterfaceQueryLocalInterface2;
                        }
                    }
                    int i9 = parcel.readInt();
                    s5.d.e(fVar, "callback");
                    MultiInstanceInvalidationService multiInstanceInvalidationService2 = (MultiInstanceInvalidationService) this.f2396b;
                    synchronized (multiInstanceInvalidationService2.f2352c) {
                        multiInstanceInvalidationService2.f2352c.unregister(fVar);
                    }
                    parcel2.writeNoException();
                    return true;
                }
                if (i3 != 3) {
                    return super.onTransact(i3, parcel, parcel2, i6);
                }
                int i10 = parcel.readInt();
                String[] strArrCreateStringArray = parcel.createStringArray();
                s5.d.e(strArrCreateStringArray, "tables");
                MultiInstanceInvalidationService multiInstanceInvalidationService3 = (MultiInstanceInvalidationService) this.f2396b;
                synchronized (multiInstanceInvalidationService3.f2352c) {
                    String str = (String) multiInstanceInvalidationService3.f2351b.get(Integer.valueOf(i10));
                    if (str == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                        return true;
                    }
                    int iBeginBroadcast = multiInstanceInvalidationService3.f2352c.beginBroadcast();
                    for (int i11 = 0; i11 < iBeginBroadcast; i11++) {
                        try {
                            Object broadcastCookie = multiInstanceInvalidationService3.f2352c.getBroadcastCookie(i11);
                            s5.d.c(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                            Integer num = (Integer) broadcastCookie;
                            int iIntValue = num.intValue();
                            String str2 = (String) multiInstanceInvalidationService3.f2351b.get(num);
                            if (i10 != iIntValue && str.equals(str2)) {
                                try {
                                    ((f) multiInstanceInvalidationService3.f2352c.getBroadcastItem(i11)).a(strArrCreateStringArray);
                                } catch (RemoteException e7) {
                                    Log.w("ROOM", "Error invoking a remote callback", e7);
                                }
                            }
                        } catch (Throwable th2) {
                            multiInstanceInvalidationService3.f2352c.finishBroadcast();
                            throw th2;
                        }
                    }
                    multiInstanceInvalidationService3.f2352c.finishBroadcast();
                    return true;
                }
            default:
                if (i3 >= 1 && i3 <= 16777215) {
                    parcel.enforceInterface("androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService");
                }
                if (i3 == 1598968902) {
                    parcel2.writeString("androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService");
                    return true;
                }
                if (i3 != 1) {
                    return super.onTransact(i3, parcel, parcel2, i6);
                }
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 == null) {
                    aVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback");
                    if (iInterfaceQueryLocalInterface3 == null || !(iInterfaceQueryLocalInterface3 instanceof b0.a)) {
                        b0.a aVar2 = new b0.a();
                        aVar2.f2579a = strongBinder3;
                        aVar = aVar2;
                    } else {
                        aVar = (b0.a) iInterfaceQueryLocalInterface3;
                    }
                }
                if (aVar == null) {
                    return true;
                }
                ((UnusedAppRestrictionsBackportService) this.f2396b).a();
                return true;
        }
    }

    public l(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f2396b = multiInstanceInvalidationService;
        attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
    }
}
