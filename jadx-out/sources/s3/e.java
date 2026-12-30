package s3;

import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.common.zzq;
import com.google.android.gms.internal.location.zze;
import com.google.android.gms.location.ActivityRecognitionResult;
import com.google.android.gms.location.ActivityTransitionEvent;
import com.google.android.gms.location.ActivityTransitionResult;
import com.google.android.gms.location.DetectedActivity;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStates;
import com.google.android.gms.location.SleepSegmentEvent;
import com.google.android.gms.location.zzad;
import com.google.android.gms.location.zzal;
import com.google.android.gms.location.zzas;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.maps.model.FeatureLayerOptions;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PointOfInterest;
import com.google.android.gms.maps.model.StampStyle;
import com.google.android.gms.maps.model.StreetViewPanoramaLink;
import com.google.android.gms.maps.model.StreetViewSource;
import com.google.android.gms.maps.model.StrokeStyle;
import com.google.android.gms.maps.model.StyleSpan;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.gms.signin.internal.zag;
import com.google.android.gms.signin.internal.zak;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10134a;

    public /* synthetic */ e(int i3) {
        this.f10134a = i3;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        com.google.android.gms.internal.maps.d bVar;
        int iB0 = 0;
        boolean zT = false;
        int iB1 = 0;
        int iB2 = 0;
        int iB3 = 0;
        int iB4 = 0;
        boolean zT2 = false;
        int iB5 = 0;
        boolean zT3 = false;
        int iB6 = 0;
        switch (this.f10134a) {
            case 0:
                int iR0 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                zze zzeVar = null;
                boolean zT4 = false;
                while (parcel.dataPosition() < iR0) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 1) {
                        zT4 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i3);
                    } else if (c2 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i3);
                    } else {
                        zzeVar = (zze) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i3, zze.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR0);
                return new zzad(zT4, zzeVar);
            case 1:
                int iR1 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                List listW = LocationResult.f3706b;
                while (parcel.dataPosition() < iR1) {
                    int i6 = parcel.readInt();
                    if (((char) i6) != 1) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i6);
                    } else {
                        listW = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i6, Location.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR1);
                return new LocationResult(listW);
            case 2:
                LocationSettingsStates locationSettingsStates = null;
                int iR2 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                Status status = null;
                while (parcel.dataPosition() < iR2) {
                    int i7 = parcel.readInt();
                    char c7 = (char) i7;
                    if (c7 == 1) {
                        status = (Status) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i7, Status.CREATOR);
                    } else if (c7 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i7);
                    } else {
                        locationSettingsStates = (LocationSettingsStates) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i7, LocationSettingsStates.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR2);
                return new LocationSettingsResult(status, locationSettingsStates);
            case 3:
                int iR3 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB7 = 1;
                int iB8 = 1;
                long jD0 = -1;
                long jD1 = -1;
                while (parcel.dataPosition() < iR3) {
                    int i8 = parcel.readInt();
                    char c8 = (char) i8;
                    if (c8 == 1) {
                        iB7 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i8);
                    } else if (c8 == 2) {
                        iB8 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i8);
                    } else if (c8 == 3) {
                        jD0 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i8);
                    } else if (c8 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i8);
                    } else {
                        jD1 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i8);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR3);
                return new zzal(iB7, iB8, jD0, jD1);
            case 4:
                int iR4 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                long jD2 = 0;
                long jD3 = 0;
                int iB9 = 0;
                int iB10 = 0;
                int iB11 = 0;
                while (parcel.dataPosition() < iR4) {
                    int i9 = parcel.readInt();
                    char c9 = (char) i9;
                    if (c9 == 1) {
                        jD2 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i9);
                    } else if (c9 == 2) {
                        jD3 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i9);
                    } else if (c9 == 3) {
                        iB9 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i9);
                    } else if (c9 == 4) {
                        iB10 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i9);
                    } else if (c9 != 5) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i9);
                    } else {
                        iB11 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i9);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR4);
                return new SleepSegmentEvent(jD2, jD3, iB9, iB10, iB11);
            case 5:
                int iR5 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB12 = 0;
                int iB13 = 0;
                int iB14 = 0;
                int iB15 = 0;
                while (parcel.dataPosition() < iR5) {
                    int i10 = parcel.readInt();
                    char c10 = (char) i10;
                    if (c10 == 1) {
                        iB15 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i10);
                    } else if (c10 == 2) {
                        iB12 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i10);
                    } else if (c10 == 3) {
                        iB13 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i10);
                    } else if (c10 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i10);
                    } else {
                        iB14 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i10);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR5);
                return new zzas(iB15, iB12, iB13, iB14);
            case 6:
                int iR6 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB16 = 0;
                ArrayList arrayListW = null;
                Bundle bundleO = null;
                long jD4 = 0;
                long jD5 = 0;
                long j2 = 0;
                while (parcel.dataPosition() < iR6) {
                    int i11 = parcel.readInt();
                    long j5 = j2;
                    char c11 = (char) i11;
                    if (c11 == 1) {
                        arrayListW = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i11, DetectedActivity.CREATOR);
                    } else if (c11 == 2) {
                        jD5 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i11);
                    } else if (c11 == 3) {
                        jD4 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i11);
                    } else if (c11 == 4) {
                        iB16 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i11);
                    } else if (c11 != 5) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i11);
                    } else {
                        bundleO = no.nordicsemi.android.support.v18.scanner.b.o(parcel, i11);
                    }
                    j2 = j5;
                }
                long j6 = j2;
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR6);
                ActivityRecognitionResult activityRecognitionResult = new ActivityRecognitionResult();
                c3.m.a("Must have at least 1 detected activity", (arrayListW == null || arrayListW.isEmpty()) ? false : true);
                c3.m.a("Must set times", jD5 > j6 && jD4 > j6);
                activityRecognitionResult.f3648a = arrayListW;
                activityRecognitionResult.f3649b = jD5;
                activityRecognitionResult.f3650c = jD4;
                activityRecognitionResult.f3651d = iB16;
                activityRecognitionResult.f3652e = bundleO;
                return activityRecognitionResult;
            case 7:
                int iB17 = 0;
                int iR7 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                long jD6 = 0;
                while (parcel.dataPosition() < iR7) {
                    int i12 = parcel.readInt();
                    char c12 = (char) i12;
                    if (c12 == 1) {
                        iB0 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i12);
                    } else if (c12 == 2) {
                        iB17 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i12);
                    } else if (c12 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i12);
                    } else {
                        jD6 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i12);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR7);
                return new ActivityTransitionEvent(iB0, iB17, jD6);
            case 8:
                Bundle bundleO2 = null;
                int iR8 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                ArrayList arrayListW2 = null;
                while (parcel.dataPosition() < iR8) {
                    int i13 = parcel.readInt();
                    char c13 = (char) i13;
                    if (c13 == 1) {
                        arrayListW2 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i13, ActivityTransitionEvent.CREATOR);
                    } else if (c13 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i13);
                    } else {
                        bundleO2 = no.nordicsemi.android.support.v18.scanner.b.o(parcel, i13);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR8);
                return new ActivityTransitionResult(arrayListW2, bundleO2);
            case 9:
                int iB18 = 0;
                int iR9 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                while (parcel.dataPosition() < iR9) {
                    int i14 = parcel.readInt();
                    char c14 = (char) i14;
                    if (c14 == 1) {
                        iB6 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i14);
                    } else if (c14 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i14);
                    } else {
                        iB18 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i14);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR9);
                return new DetectedActivity(iB6, iB18);
            case 10:
                int iR10 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                long jD7 = 0;
                while (parcel.dataPosition() < iR10) {
                    int i15 = parcel.readInt();
                    char c15 = (char) i15;
                    if (c15 == 2) {
                        jD7 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i15);
                    } else if (c15 != 6) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i15);
                    } else {
                        zT3 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i15);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR10);
                return new DeviceOrientationRequest(jD7, zT3);
            case 11:
                int iR11 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB19 = 0;
                int iB20 = 0;
                CameraPosition cameraPosition = null;
                Float fX = null;
                Float fX2 = null;
                LatLngBounds latLngBounds = null;
                Integer numC0 = null;
                String strT = null;
                byte bU = -1;
                byte bU2 = -1;
                byte bU3 = -1;
                byte bU4 = -1;
                byte bU5 = -1;
                byte bU6 = -1;
                byte bU7 = -1;
                byte bU8 = -1;
                byte bU9 = -1;
                byte bU10 = -1;
                byte bU11 = -1;
                byte bU12 = -1;
                while (parcel.dataPosition() < iR11) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 2:
                            bU = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i16);
                            break;
                        case 3:
                            bU2 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i16);
                            break;
                        case 4:
                            iB20 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i16);
                            break;
                        case 5:
                            cameraPosition = (CameraPosition) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i16, CameraPosition.CREATOR);
                            break;
                        case 6:
                            bU3 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i16);
                            break;
                        case 7:
                            bU4 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i16);
                            break;
                        case '\b':
                            bU5 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i16);
                            break;
                        case '\t':
                            bU6 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i16);
                            break;
                        case '\n':
                            bU7 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i16);
                            break;
                        case 11:
                            bU8 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i16);
                            break;
                        case '\f':
                            bU9 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i16);
                            break;
                        case '\r':
                        case 22:
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i16);
                            break;
                        case 14:
                            bU10 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i16);
                            break;
                        case 15:
                            bU11 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i16);
                            break;
                        case 16:
                            fX = no.nordicsemi.android.support.v18.scanner.b.X(parcel, i16);
                            break;
                        case 17:
                            fX2 = no.nordicsemi.android.support.v18.scanner.b.X(parcel, i16);
                            break;
                        case 18:
                            latLngBounds = (LatLngBounds) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i16, LatLngBounds.CREATOR);
                            break;
                        case 19:
                            bU12 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i16);
                            break;
                        case 20:
                            numC0 = no.nordicsemi.android.support.v18.scanner.b.c0(parcel, i16);
                            break;
                        case 21:
                            strT = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i16);
                            break;
                        case 23:
                            iB19 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i16);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR11);
                GoogleMapOptions googleMapOptions = new GoogleMapOptions();
                googleMapOptions.f3754c = -1;
                googleMapOptions.f3763n = null;
                googleMapOptions.f3764o = null;
                googleMapOptions.f3765p = null;
                googleMapOptions.f3767r = null;
                googleMapOptions.f3768s = null;
                googleMapOptions.f3752a = u3.f.c0(bU);
                googleMapOptions.f3753b = u3.f.c0(bU2);
                googleMapOptions.f3754c = iB20;
                googleMapOptions.f3755d = cameraPosition;
                googleMapOptions.f3756e = u3.f.c0(bU3);
                googleMapOptions.f = u3.f.c0(bU4);
                googleMapOptions.f3757g = u3.f.c0(bU5);
                googleMapOptions.f3758h = u3.f.c0(bU6);
                googleMapOptions.f3759i = u3.f.c0(bU7);
                googleMapOptions.f3760j = u3.f.c0(bU8);
                googleMapOptions.f3761k = u3.f.c0(bU9);
                googleMapOptions.f3762l = u3.f.c0(bU10);
                googleMapOptions.m = u3.f.c0(bU11);
                googleMapOptions.f3763n = fX;
                googleMapOptions.f3764o = fX2;
                googleMapOptions.f3765p = latLngBounds;
                googleMapOptions.f3766q = u3.f.c0(bU12);
                googleMapOptions.f3767r = numC0;
                googleMapOptions.f3768s = strT;
                googleMapOptions.f3769t = iB19;
                return googleMapOptions;
            case 12:
                float fW = 0.0f;
                int iR12 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                float fW2 = 0.0f;
                float fW3 = 0.0f;
                LatLng latLng = null;
                while (parcel.dataPosition() < iR12) {
                    int i17 = parcel.readInt();
                    char c16 = (char) i17;
                    if (c16 == 2) {
                        latLng = (LatLng) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i17, LatLng.CREATOR);
                    } else if (c16 == 3) {
                        fW3 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i17);
                    } else if (c16 == 4) {
                        fW = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i17);
                    } else if (c16 != 5) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i17);
                    } else {
                        fW2 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i17);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR12);
                return new CameraPosition(latLng, fW3, fW, fW2);
            case 13:
                int iR13 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                while (parcel.dataPosition() < iR13) {
                    int i18 = parcel.readInt();
                    if (((char) i18) != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i18);
                    } else {
                        iB5 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i18);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR13);
                return new StreetViewSource(iB5);
            case 14:
                int iR14 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                StrokeStyle strokeStyle = null;
                double dV = 0.0d;
                while (parcel.dataPosition() < iR14) {
                    int i19 = parcel.readInt();
                    char c17 = (char) i19;
                    if (c17 == 2) {
                        strokeStyle = (StrokeStyle) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i19, StrokeStyle.CREATOR);
                    } else if (c17 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i19);
                    } else {
                        dV = no.nordicsemi.android.support.v18.scanner.b.V(parcel, i19);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR14);
                return new StyleSpan(strokeStyle, dV);
            case 15:
                int iR15 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                boolean zT5 = true;
                IBinder iBinderZ = null;
                float fW4 = 0.0f;
                float fW5 = 0.0f;
                while (parcel.dataPosition() < iR15) {
                    int i20 = parcel.readInt();
                    char c18 = (char) i20;
                    if (c18 == 2) {
                        iBinderZ = no.nordicsemi.android.support.v18.scanner.b.Z(parcel, i20);
                    } else if (c18 == 3) {
                        zT2 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i20);
                    } else if (c18 == 4) {
                        fW4 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i20);
                    } else if (c18 == 5) {
                        zT5 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i20);
                    } else if (c18 != 6) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i20);
                    } else {
                        fW5 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i20);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR15);
                TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
                tileOverlayOptions.f3896b = true;
                tileOverlayOptions.f3898d = true;
                tileOverlayOptions.f3899e = 0.0f;
                int i21 = com.google.android.gms.internal.maps.c.f3624b;
                if (iBinderZ == null) {
                    bVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinderZ.queryLocalInterface("com.google.android.gms.maps.model.internal.ITileProviderDelegate");
                    bVar = iInterfaceQueryLocalInterface instanceof com.google.android.gms.internal.maps.d ? (com.google.android.gms.internal.maps.d) iInterfaceQueryLocalInterface : new com.google.android.gms.internal.maps.b(iBinderZ, "com.google.android.gms.maps.model.internal.ITileProviderDelegate", 1);
                }
                tileOverlayOptions.f3895a = bVar;
                tileOverlayOptions.f3896b = zT2;
                tileOverlayOptions.f3897c = fW4;
                tileOverlayOptions.f3898d = zT5;
                tileOverlayOptions.f3899e = fW5;
                return tileOverlayOptions;
            case 16:
                int iR16 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                IBinder iBinderZ2 = null;
                Float fX3 = null;
                while (parcel.dataPosition() < iR16) {
                    int i22 = parcel.readInt();
                    char c19 = (char) i22;
                    if (c19 == 2) {
                        iB4 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i22);
                    } else if (c19 == 3) {
                        iBinderZ2 = no.nordicsemi.android.support.v18.scanner.b.Z(parcel, i22);
                    } else if (c19 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i22);
                    } else {
                        fX3 = no.nordicsemi.android.support.v18.scanner.b.X(parcel, i22);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR16);
                return new Cap(iB4, iBinderZ2 == null ? null : new t4.b(n3.d.g(iBinderZ2)), fX3);
            case 17:
                int iR17 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                String strT2 = null;
                String strT3 = null;
                while (parcel.dataPosition() < iR17) {
                    int i23 = parcel.readInt();
                    char c20 = (char) i23;
                    if (c20 == 1) {
                        strT3 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i23);
                    } else if (c20 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i23);
                    } else {
                        strT2 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i23);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR17);
                return new FeatureLayerOptions(strT3, strT2);
            case 18:
                int iR18 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                boolean zT6 = false;
                boolean zT7 = false;
                LatLng latLng2 = null;
                IBinder iBinderZ3 = null;
                LatLngBounds latLngBounds2 = null;
                float fW6 = 0.0f;
                float fW7 = 0.0f;
                float fW8 = 0.0f;
                float fW9 = 0.0f;
                float fW10 = 0.0f;
                float fW11 = 0.0f;
                float fW12 = 0.0f;
                while (parcel.dataPosition() < iR18) {
                    int i24 = parcel.readInt();
                    switch ((char) i24) {
                        case 2:
                            iBinderZ3 = no.nordicsemi.android.support.v18.scanner.b.Z(parcel, i24);
                            break;
                        case 3:
                            latLng2 = (LatLng) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i24, LatLng.CREATOR);
                            break;
                        case 4:
                            fW6 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i24);
                            break;
                        case 5:
                            fW7 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i24);
                            break;
                        case 6:
                            latLngBounds2 = (LatLngBounds) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i24, LatLngBounds.CREATOR);
                            break;
                        case 7:
                            fW8 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i24);
                            break;
                        case '\b':
                            fW9 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i24);
                            break;
                        case '\t':
                            zT6 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i24);
                            break;
                        case '\n':
                            fW10 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i24);
                            break;
                        case 11:
                            fW11 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i24);
                            break;
                        case '\f':
                            fW12 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i24);
                            break;
                        case '\r':
                            zT7 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i24);
                            break;
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i24);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR18);
                GroundOverlayOptions groundOverlayOptions = new GroundOverlayOptions();
                groundOverlayOptions.f3812h = true;
                groundOverlayOptions.f3813i = 0.0f;
                groundOverlayOptions.f3814j = 0.5f;
                groundOverlayOptions.f3815k = 0.5f;
                groundOverlayOptions.f3816l = false;
                groundOverlayOptions.f3806a = new t4.b(n3.d.g(iBinderZ3));
                groundOverlayOptions.f3807b = latLng2;
                groundOverlayOptions.f3808c = fW6;
                groundOverlayOptions.f3809d = fW7;
                groundOverlayOptions.f3810e = latLngBounds2;
                groundOverlayOptions.f = fW8;
                groundOverlayOptions.f3811g = fW9;
                groundOverlayOptions.f3812h = zT6;
                groundOverlayOptions.f3813i = fW10;
                groundOverlayOptions.f3814j = fW11;
                groundOverlayOptions.f3815k = fW12;
                groundOverlayOptions.f3816l = zT7;
                return groundOverlayOptions;
            case 19:
                int iR19 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                double dV2 = 0.0d;
                double dV3 = 0.0d;
                while (parcel.dataPosition() < iR19) {
                    int i25 = parcel.readInt();
                    char c21 = (char) i25;
                    if (c21 == 2) {
                        dV2 = no.nordicsemi.android.support.v18.scanner.b.V(parcel, i25);
                    } else if (c21 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i25);
                    } else {
                        dV3 = no.nordicsemi.android.support.v18.scanner.b.V(parcel, i25);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR19);
                return new LatLng(dV2, dV3);
            case 20:
                int iR20 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                float fW13 = 1.0f;
                float fW14 = 0.5f;
                boolean zT8 = false;
                boolean zT9 = false;
                boolean zT10 = false;
                int iB21 = 0;
                int iB22 = 0;
                LatLng latLng3 = null;
                String strT4 = null;
                String strT5 = null;
                IBinder iBinderZ4 = null;
                float fW15 = 0.0f;
                float fW16 = 0.0f;
                IBinder iBinderZ5 = null;
                float fW17 = 0.0f;
                float fW18 = 0.0f;
                float fW19 = 0.0f;
                String strT6 = null;
                float fW20 = 0.0f;
                while (parcel.dataPosition() < iR20) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 2:
                            latLng3 = (LatLng) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i26, LatLng.CREATOR);
                            break;
                        case 3:
                            strT4 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i26);
                            break;
                        case 4:
                            strT5 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i26);
                            break;
                        case 5:
                            iBinderZ4 = no.nordicsemi.android.support.v18.scanner.b.Z(parcel, i26);
                            break;
                        case 6:
                            fW15 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i26);
                            break;
                        case 7:
                            fW16 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i26);
                            break;
                        case '\b':
                            zT8 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i26);
                            break;
                        case '\t':
                            zT9 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i26);
                            break;
                        case '\n':
                            zT10 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i26);
                            break;
                        case 11:
                            fW17 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i26);
                            break;
                        case '\f':
                            fW14 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i26);
                            break;
                        case '\r':
                            fW18 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i26);
                            break;
                        case 14:
                            fW13 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i26);
                            break;
                        case 15:
                            fW19 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i26);
                            break;
                        case 16:
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i26);
                            break;
                        case 17:
                            iB21 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i26);
                            break;
                        case 18:
                            iBinderZ5 = no.nordicsemi.android.support.v18.scanner.b.Z(parcel, i26);
                            break;
                        case 19:
                            iB22 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i26);
                            break;
                        case 20:
                            strT6 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i26);
                            break;
                        case 21:
                            fW20 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i26);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR20);
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.f3826e = 0.5f;
                markerOptions.f = 1.0f;
                markerOptions.f3828h = true;
                markerOptions.f3829i = false;
                markerOptions.f3830j = 0.0f;
                markerOptions.f3831k = 0.5f;
                markerOptions.f3832l = 0.0f;
                markerOptions.m = 1.0f;
                markerOptions.f3834o = 0;
                markerOptions.f3822a = latLng3;
                markerOptions.f3823b = strT4;
                markerOptions.f3824c = strT5;
                if (iBinderZ4 == null) {
                    markerOptions.f3825d = null;
                } else {
                    markerOptions.f3825d = new t4.b(n3.d.g(iBinderZ4));
                }
                markerOptions.f3826e = fW15;
                markerOptions.f = fW16;
                markerOptions.f3827g = zT8;
                markerOptions.f3828h = zT9;
                markerOptions.f3829i = zT10;
                markerOptions.f3830j = fW17;
                markerOptions.f3831k = fW14;
                markerOptions.f3832l = fW18;
                markerOptions.m = fW13;
                markerOptions.f3833n = fW19;
                markerOptions.f3836q = iB22;
                markerOptions.f3834o = iB21;
                n3.b bVarG = n3.d.g(iBinderZ5);
                markerOptions.f3835p = bVarG == null ? null : (View) n3.d.h(bVarG);
                markerOptions.f3837r = strT6;
                markerOptions.f3838s = fW20;
                return markerOptions;
            case 21:
                int iR21 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                String strT7 = null;
                String strT8 = null;
                LatLng latLng4 = null;
                while (parcel.dataPosition() < iR21) {
                    int i27 = parcel.readInt();
                    char c22 = (char) i27;
                    if (c22 == 2) {
                        latLng4 = (LatLng) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i27, LatLng.CREATOR);
                    } else if (c22 == 3) {
                        strT7 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i27);
                    } else if (c22 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i27);
                    } else {
                        strT8 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i27);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR21);
                return new PointOfInterest(latLng4, strT7, strT8);
            case 22:
                int iR22 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                IBinder iBinderZ6 = null;
                while (parcel.dataPosition() < iR22) {
                    int i28 = parcel.readInt();
                    if (((char) i28) != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i28);
                    } else {
                        iBinderZ6 = no.nordicsemi.android.support.v18.scanner.b.Z(parcel, i28);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR22);
                return new StampStyle(iBinderZ6);
            case 23:
                int iR23 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                String strT9 = null;
                float fW21 = 0.0f;
                while (parcel.dataPosition() < iR23) {
                    int i29 = parcel.readInt();
                    char c23 = (char) i29;
                    if (c23 == 2) {
                        strT9 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i29);
                    } else if (c23 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i29);
                    } else {
                        fW21 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i29);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR23);
                return new StreetViewPanoramaLink(strT9, fW21);
            case 24:
                int iR24 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB23 = 0;
                String strT10 = null;
                String strT11 = null;
                String strT12 = null;
                String strT13 = null;
                Uri uri = null;
                String strT14 = null;
                long jD8 = 0;
                String strT15 = null;
                ArrayList arrayListW3 = null;
                String strT16 = null;
                String strT17 = null;
                while (parcel.dataPosition() < iR24) {
                    int i30 = parcel.readInt();
                    switch ((char) i30) {
                        case 1:
                            iB23 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i30);
                            break;
                        case 2:
                            strT10 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i30);
                            break;
                        case 3:
                            strT11 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i30);
                            break;
                        case 4:
                            strT12 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i30);
                            break;
                        case 5:
                            strT13 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i30);
                            break;
                        case 6:
                            uri = (Uri) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i30, Uri.CREATOR);
                            break;
                        case 7:
                            strT14 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i30);
                            break;
                        case '\b':
                            jD8 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i30);
                            break;
                        case '\t':
                            strT15 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i30);
                            break;
                        case '\n':
                            arrayListW3 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i30, Scope.CREATOR);
                            break;
                        case 11:
                            strT16 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i30);
                            break;
                        case '\f':
                            strT17 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i30);
                            break;
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i30);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR24);
                return new GoogleSignInAccount(iB23, strT10, strT11, strT12, strT13, uri, strT14, jD8, strT15, arrayListW3, strT16, strT17);
            case 25:
                int iR25 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB24 = 0;
                Bundle bundleO3 = null;
                while (parcel.dataPosition() < iR25) {
                    int i31 = parcel.readInt();
                    char c24 = (char) i31;
                    if (c24 == 1) {
                        iB3 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i31);
                    } else if (c24 == 2) {
                        iB24 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i31);
                    } else if (c24 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i31);
                    } else {
                        bundleO3 = no.nordicsemi.android.support.v18.scanner.b.o(parcel, i31);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR25);
                return new GoogleSignInOptionsExtensionParcelable(iB3, iB24, bundleO3);
            case 26:
                int iR26 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                String strT18 = null;
                ArrayList arrayListU = null;
                while (parcel.dataPosition() < iR26) {
                    int i32 = parcel.readInt();
                    char c25 = (char) i32;
                    if (c25 == 1) {
                        arrayListU = no.nordicsemi.android.support.v18.scanner.b.u(parcel, i32);
                    } else if (c25 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i32);
                    } else {
                        strT18 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i32);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR26);
                return new zag(strT18, arrayListU);
            case 27:
                int iR27 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                zav zavVar = null;
                ConnectionResult connectionResult = null;
                while (parcel.dataPosition() < iR27) {
                    int i33 = parcel.readInt();
                    char c26 = (char) i33;
                    if (c26 == 1) {
                        iB2 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i33);
                    } else if (c26 == 2) {
                        connectionResult = (ConnectionResult) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i33, ConnectionResult.CREATOR);
                    } else if (c26 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i33);
                    } else {
                        zavVar = (zav) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i33, zav.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR27);
                return new zak(iB2, connectionResult, zavVar);
            case 28:
                int iR28 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                String strT19 = null;
                long jD9 = -1;
                while (parcel.dataPosition() < iR28) {
                    int i34 = parcel.readInt();
                    char c27 = (char) i34;
                    if (c27 == 1) {
                        strT19 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i34);
                    } else if (c27 == 2) {
                        iB1 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i34);
                    } else if (c27 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i34);
                    } else {
                        jD9 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i34);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR28);
                return new Feature(iB1, strT19, jD9);
            default:
                int iR29 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB25 = 0;
                int iB26 = 0;
                String strT20 = null;
                while (parcel.dataPosition() < iR29) {
                    int i35 = parcel.readInt();
                    char c28 = (char) i35;
                    if (c28 == 1) {
                        zT = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i35);
                    } else if (c28 == 2) {
                        strT20 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i35);
                    } else if (c28 == 3) {
                        iB25 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i35);
                    } else if (c28 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i35);
                    } else {
                        iB26 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i35);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR29);
                return new zzq(iB25, iB26, strT20, zT);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        switch (this.f10134a) {
            case 0:
                return new zzad[i3];
            case 1:
                return new LocationResult[i3];
            case 2:
                return new LocationSettingsResult[i3];
            case 3:
                return new zzal[i3];
            case 4:
                return new SleepSegmentEvent[i3];
            case 5:
                return new zzas[i3];
            case 6:
                return new ActivityRecognitionResult[i3];
            case 7:
                return new ActivityTransitionEvent[i3];
            case 8:
                return new ActivityTransitionResult[i3];
            case 9:
                return new DetectedActivity[i3];
            case 10:
                return new DeviceOrientationRequest[i3];
            case 11:
                return new GoogleMapOptions[i3];
            case 12:
                return new CameraPosition[i3];
            case 13:
                return new StreetViewSource[i3];
            case 14:
                return new StyleSpan[i3];
            case 15:
                return new TileOverlayOptions[i3];
            case 16:
                return new Cap[i3];
            case 17:
                return new FeatureLayerOptions[i3];
            case 18:
                return new GroundOverlayOptions[i3];
            case 19:
                return new LatLng[i3];
            case 20:
                return new MarkerOptions[i3];
            case 21:
                return new PointOfInterest[i3];
            case 22:
                return new StampStyle[i3];
            case 23:
                return new StreetViewPanoramaLink[i3];
            case 24:
                return new GoogleSignInAccount[i3];
            case 25:
                return new GoogleSignInOptionsExtensionParcelable[i3];
            case 26:
                return new zag[i3];
            case 27:
                return new zak[i3];
            case 28:
                return new Feature[i3];
            default:
                return new zzq[i3];
        }
    }
}
