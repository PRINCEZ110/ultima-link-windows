package n3;

import a3.n;
import android.os.IBinder;
import android.os.IInterface;
import c3.m;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.google.android.gms.internal.location.b implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9250b;

    public d(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 2);
        this.f9250b = obj;
    }

    public static b g(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return iInterfaceQueryLocalInterface instanceof b ? (b) iInterfaceQueryLocalInterface : new k(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 3);
    }

    public static Object h(b bVar) {
        if (bVar instanceof d) {
            return ((d) bVar).f9250b;
        }
        IBinder iBinderAsBinder = bVar.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i3 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i3++;
                field = field2;
            }
        }
        if (i3 != 1) {
            throw new IllegalArgumentException(n.e(declaredFields.length, "Unexpected number of IObjectWrapper declared fields: "));
        }
        m.d(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e7) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e7);
        } catch (NullPointerException e8) {
            throw new IllegalArgumentException("Binder object is null.", e8);
        }
    }
}
