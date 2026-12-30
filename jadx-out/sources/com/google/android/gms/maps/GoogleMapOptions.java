package com.google.android.gms.maps;

import a0.u;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import s3.e;
import t3.d;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public final class GoogleMapOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new e(11);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Integer f3751u = Integer.valueOf(Color.argb(255, 236, 233, 225));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f3752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f3753b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CameraPosition f3755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f3756e;
    public Boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f3757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f3758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f3759i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f3760j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Boolean f3761k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Boolean f3762l;
    public Boolean m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Boolean f3766q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3769t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3754c = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Float f3763n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Float f3764o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LatLngBounds f3765p = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Integer f3767r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f3768s = null;

    public static GoogleMapOptions R(Context context, AttributeSet attributeSet) {
        String string;
        LatLngBounds latLngBounds = null;
        if (context == null || attributeSet == null) {
            return null;
        }
        Resources resources = context.getResources();
        int[] iArr = d.f10336a;
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, iArr);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        if (typedArrayObtainAttributes.hasValue(16)) {
            googleMapOptions.f3754c = typedArrayObtainAttributes.getInt(16, -1);
        }
        if (typedArrayObtainAttributes.hasValue(26)) {
            googleMapOptions.f3752a = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(26, false));
        }
        if (typedArrayObtainAttributes.hasValue(25)) {
            googleMapOptions.f3753b = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(25, false));
        }
        if (typedArrayObtainAttributes.hasValue(17)) {
            googleMapOptions.f = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(17, true));
        }
        if (typedArrayObtainAttributes.hasValue(19)) {
            googleMapOptions.f3760j = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(19, true));
        }
        if (typedArrayObtainAttributes.hasValue(21)) {
            googleMapOptions.f3766q = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(21, true));
        }
        if (typedArrayObtainAttributes.hasValue(20)) {
            googleMapOptions.f3757g = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(20, true));
        }
        if (typedArrayObtainAttributes.hasValue(22)) {
            googleMapOptions.f3759i = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(22, true));
        }
        if (typedArrayObtainAttributes.hasValue(24)) {
            googleMapOptions.f3758h = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(24, true));
        }
        if (typedArrayObtainAttributes.hasValue(23)) {
            googleMapOptions.f3756e = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(23, true));
        }
        if (typedArrayObtainAttributes.hasValue(13)) {
            googleMapOptions.f3761k = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(13, false));
        }
        if (typedArrayObtainAttributes.hasValue(18)) {
            googleMapOptions.f3762l = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(18, true));
        }
        if (typedArrayObtainAttributes.hasValue(0)) {
            googleMapOptions.m = Boolean.valueOf(typedArrayObtainAttributes.getBoolean(0, false));
        }
        if (typedArrayObtainAttributes.hasValue(4)) {
            googleMapOptions.f3763n = Float.valueOf(typedArrayObtainAttributes.getFloat(4, Float.NEGATIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(4)) {
            googleMapOptions.f3764o = Float.valueOf(typedArrayObtainAttributes.getFloat(3, Float.POSITIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(1)) {
            googleMapOptions.f3767r = Integer.valueOf(typedArrayObtainAttributes.getColor(1, f3751u.intValue()));
        }
        if (typedArrayObtainAttributes.hasValue(15) && (string = typedArrayObtainAttributes.getString(15)) != null && !string.isEmpty()) {
            googleMapOptions.f3768s = string;
        }
        if (typedArrayObtainAttributes.hasValue(14)) {
            googleMapOptions.f3769t = typedArrayObtainAttributes.getInt(14, 0);
        }
        TypedArray typedArrayObtainAttributes2 = context.getResources().obtainAttributes(attributeSet, iArr);
        Float fValueOf = typedArrayObtainAttributes2.hasValue(11) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(11, 0.0f)) : null;
        Float fValueOf2 = typedArrayObtainAttributes2.hasValue(12) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(12, 0.0f)) : null;
        Float fValueOf3 = typedArrayObtainAttributes2.hasValue(9) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(9, 0.0f)) : null;
        Float fValueOf4 = typedArrayObtainAttributes2.hasValue(10) ? Float.valueOf(typedArrayObtainAttributes2.getFloat(10, 0.0f)) : null;
        typedArrayObtainAttributes2.recycle();
        if (fValueOf != null && fValueOf2 != null && fValueOf3 != null && fValueOf4 != null) {
            latLngBounds = new LatLngBounds(new LatLng(fValueOf.floatValue(), fValueOf2.floatValue()), new LatLng(fValueOf3.floatValue(), fValueOf4.floatValue()));
        }
        googleMapOptions.f3765p = latLngBounds;
        TypedArray typedArrayObtainAttributes3 = context.getResources().obtainAttributes(attributeSet, iArr);
        LatLng latLng = new LatLng(typedArrayObtainAttributes3.hasValue(5) ? typedArrayObtainAttributes3.getFloat(5, 0.0f) : 0.0f, typedArrayObtainAttributes3.hasValue(6) ? typedArrayObtainAttributes3.getFloat(6, 0.0f) : 0.0f);
        float f = typedArrayObtainAttributes3.hasValue(8) ? typedArrayObtainAttributes3.getFloat(8, 0.0f) : 0.0f;
        float f3 = typedArrayObtainAttributes3.hasValue(2) ? typedArrayObtainAttributes3.getFloat(2, 0.0f) : 0.0f;
        float f7 = typedArrayObtainAttributes3.hasValue(7) ? typedArrayObtainAttributes3.getFloat(7, 0.0f) : 0.0f;
        typedArrayObtainAttributes3.recycle();
        googleMapOptions.f3755d = new CameraPosition(latLng, f, f7, f3);
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    public final String toString() {
        u uVar = new u(this);
        uVar.l(Integer.valueOf(this.f3754c), "MapType");
        uVar.l(this.f3761k, "LiteMode");
        uVar.l(this.f3755d, "Camera");
        uVar.l(this.f, "CompassEnabled");
        uVar.l(this.f3756e, "ZoomControlsEnabled");
        uVar.l(this.f3757g, "ScrollGesturesEnabled");
        uVar.l(this.f3758h, "ZoomGesturesEnabled");
        uVar.l(this.f3759i, "TiltGesturesEnabled");
        uVar.l(this.f3760j, "RotateGesturesEnabled");
        uVar.l(this.f3766q, "ScrollGesturesEnabledDuringRotateOrZoom");
        uVar.l(this.f3762l, "MapToolbarEnabled");
        uVar.l(this.m, "AmbientEnabled");
        uVar.l(this.f3763n, "MinZoomPreference");
        uVar.l(this.f3764o, "MaxZoomPreference");
        uVar.l(this.f3767r, "BackgroundColor");
        uVar.l(this.f3765p, "LatLngBoundsForCameraTarget");
        uVar.l(this.f3752a, "ZOrderOnTop");
        uVar.l(this.f3753b, "UseViewLifecycleInFragment");
        uVar.l(Integer.valueOf(this.f3769t), "mapColorScheme");
        return uVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        byte bZ = f.Z(this.f3752a);
        o3.e.X(parcel, 2, 4);
        parcel.writeInt(bZ);
        byte bZ2 = f.Z(this.f3753b);
        o3.e.X(parcel, 3, 4);
        parcel.writeInt(bZ2);
        int i6 = this.f3754c;
        o3.e.X(parcel, 4, 4);
        parcel.writeInt(i6);
        o3.e.O(parcel, 5, this.f3755d, i3);
        byte bZ3 = f.Z(this.f3756e);
        o3.e.X(parcel, 6, 4);
        parcel.writeInt(bZ3);
        byte bZ4 = f.Z(this.f);
        o3.e.X(parcel, 7, 4);
        parcel.writeInt(bZ4);
        byte bZ5 = f.Z(this.f3757g);
        o3.e.X(parcel, 8, 4);
        parcel.writeInt(bZ5);
        byte bZ6 = f.Z(this.f3758h);
        o3.e.X(parcel, 9, 4);
        parcel.writeInt(bZ6);
        byte bZ7 = f.Z(this.f3759i);
        o3.e.X(parcel, 10, 4);
        parcel.writeInt(bZ7);
        byte bZ8 = f.Z(this.f3760j);
        o3.e.X(parcel, 11, 4);
        parcel.writeInt(bZ8);
        byte bZ9 = f.Z(this.f3761k);
        o3.e.X(parcel, 12, 4);
        parcel.writeInt(bZ9);
        byte bZ10 = f.Z(this.f3762l);
        o3.e.X(parcel, 14, 4);
        parcel.writeInt(bZ10);
        byte bZ11 = f.Z(this.m);
        o3.e.X(parcel, 15, 4);
        parcel.writeInt(bZ11);
        o3.e.K(parcel, 16, this.f3763n);
        o3.e.K(parcel, 17, this.f3764o);
        o3.e.O(parcel, 18, this.f3765p, i3);
        byte bZ12 = f.Z(this.f3766q);
        o3.e.X(parcel, 19, 4);
        parcel.writeInt(bZ12);
        o3.e.N(parcel, 20, this.f3767r);
        o3.e.P(parcel, 21, this.f3768s);
        int i7 = this.f3769t;
        o3.e.X(parcel, 23, 4);
        parcel.writeInt(i7);
        o3.e.V(parcel, iT);
    }
}
