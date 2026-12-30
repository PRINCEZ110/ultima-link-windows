package com.google.android.gms.common.server.response;

import a0.u;
import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.server.converter.zaa;
import j3.a;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class FastJsonResponse$Field<I, O> extends AbstractSafeParcelable {
    public static final a CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3515e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f3517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3518i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public zan f3519j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final StringToIntConverter f3520k;

    public FastJsonResponse$Field(int i3, int i6, boolean z4, int i7, boolean z6, String str, int i8, String str2, zaa zaaVar) {
        this.f3511a = i3;
        this.f3512b = i6;
        this.f3513c = z4;
        this.f3514d = i7;
        this.f3515e = z6;
        this.f = str;
        this.f3516g = i8;
        if (str2 == null) {
            this.f3517h = null;
            this.f3518i = null;
        } else {
            this.f3517h = SafeParcelResponse.class;
            this.f3518i = str2;
        }
        if (zaaVar == null) {
            this.f3520k = null;
            return;
        }
        StringToIntConverter stringToIntConverter = zaaVar.f3507b;
        if (stringToIntConverter == null) {
            throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
        }
        this.f3520k = stringToIntConverter;
    }

    public final String toString() {
        u uVar = new u(this);
        uVar.l(Integer.valueOf(this.f3511a), "versionCode");
        uVar.l(Integer.valueOf(this.f3512b), "typeIn");
        uVar.l(Boolean.valueOf(this.f3513c), "typeInArray");
        uVar.l(Integer.valueOf(this.f3514d), "typeOut");
        uVar.l(Boolean.valueOf(this.f3515e), "typeOutArray");
        uVar.l(this.f, "outputFieldName");
        uVar.l(Integer.valueOf(this.f3516g), "safeParcelFieldId");
        String str = this.f3518i;
        if (str == null) {
            str = null;
        }
        uVar.l(str, "concreteTypeName");
        Class cls = this.f3517h;
        if (cls != null) {
            uVar.l(cls.getCanonicalName(), "concreteType.class");
        }
        if (this.f3520k != null) {
            uVar.l(StringToIntConverter.class.getCanonicalName(), "converterName");
        }
        return uVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3511a);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3512b);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3513c ? 1 : 0);
        e.X(parcel, 4, 4);
        parcel.writeInt(this.f3514d);
        e.X(parcel, 5, 4);
        parcel.writeInt(this.f3515e ? 1 : 0);
        e.P(parcel, 6, this.f);
        e.X(parcel, 7, 4);
        parcel.writeInt(this.f3516g);
        String str = this.f3518i;
        if (str == null) {
            str = null;
        }
        e.P(parcel, 8, str);
        StringToIntConverter stringToIntConverter = this.f3520k;
        e.O(parcel, 9, stringToIntConverter != null ? new zaa(stringToIntConverter) : null, i3);
        e.V(parcel, iT);
    }
}
