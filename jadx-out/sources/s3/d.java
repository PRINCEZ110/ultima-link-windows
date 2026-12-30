package s3;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.common.zzo;
import com.google.android.gms.internal.location.zze;
import com.google.android.gms.internal.location.zzek;
import com.google.android.gms.location.ActivityTransition;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.DeviceOrientation;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsStates;
import com.google.android.gms.location.SleepClassifyEvent;
import com.google.android.gms.location.SleepSegmentRequest;
import com.google.android.gms.location.zzal;
import com.google.android.gms.location.zzas;
import com.google.android.gms.location.zzb;
import com.google.android.gms.maps.StreetViewPanoramaOptions;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.FeatureStyle;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.StampStyle;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewPanoramaLink;
import com.google.android.gms.maps.model.StreetViewPanoramaLocation;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;
import com.google.android.gms.maps.model.StreetViewSource;
import com.google.android.gms.maps.model.StrokeStyle;
import com.google.android.gms.maps.model.StyleSpan;
import com.google.android.gms.maps.model.Tile;
import com.google.android.gms.maps.model.VisibleRegion;
import com.google.android.gms.signin.internal.zaa;
import com.google.android.gms.signin.internal.zai;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10133a;

    public /* synthetic */ d(int i3) {
        this.f10133a = i3;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f10133a) {
            case 0:
                int iR0 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                zzal[] zzalVarArr = null;
                long jD0 = 0;
                int iB0 = 1;
                int iB1 = 1;
                int iB2 = 1000;
                while (parcel.dataPosition() < iR0) {
                    int i3 = parcel.readInt();
                    switch ((char) i3) {
                        case 1:
                            iB0 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i3);
                            break;
                        case 2:
                            iB1 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i3);
                            break;
                        case 3:
                            jD0 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i3);
                            break;
                        case 4:
                            iB2 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i3);
                            break;
                        case 5:
                            zzalVarArr = (zzal[]) no.nordicsemi.android.support.v18.scanner.b.v(parcel, i3, zzal.CREATOR);
                            break;
                        case 6:
                            no.nordicsemi.android.support.v18.scanner.b.T(parcel, i3);
                            break;
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i3);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR0);
                return new LocationAvailability(iB2, iB0, iB1, jD0, zzalVarArr);
            case 1:
                int iR1 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                WorkSource workSource = new WorkSource();
                zze zzeVar = null;
                boolean zT = false;
                int iB3 = 0;
                int iB4 = 0;
                boolean zT2 = false;
                long jD1 = -1;
                float fW = 0.0f;
                int iB5 = Integer.MAX_VALUE;
                long jD2 = Long.MAX_VALUE;
                long jD3 = Long.MAX_VALUE;
                long jD4 = 0;
                long jD5 = 600000;
                long jD6 = 3600000;
                int iB6 = 102;
                while (parcel.dataPosition() < iR1) {
                    int i6 = parcel.readInt();
                    switch ((char) i6) {
                        case 1:
                            iB6 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i6);
                            break;
                        case 2:
                            jD6 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i6);
                            break;
                        case 3:
                            jD5 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i6);
                            break;
                        case 4:
                        case 14:
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i6);
                            break;
                        case 5:
                            jD2 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i6);
                            break;
                        case 6:
                            iB5 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i6);
                            break;
                        case 7:
                            fW = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i6);
                            break;
                        case '\b':
                            jD4 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i6);
                            break;
                        case '\t':
                            zT = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i6);
                            break;
                        case '\n':
                            jD3 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i6);
                            break;
                        case 11:
                            jD1 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i6);
                            break;
                        case '\f':
                            iB3 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i6);
                            break;
                        case '\r':
                            iB4 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i6);
                            break;
                        case 15:
                            zT2 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i6);
                            break;
                        case 16:
                            workSource = (WorkSource) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i6, WorkSource.CREATOR);
                            break;
                        case 17:
                            zzeVar = (zze) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i6, zze.CREATOR);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR1);
                return new LocationRequest(iB6, jD6, jD5, jD4, jD2, jD3, iB5, fW, zT, jD1, iB3, iB4, zT2, workSource, zzeVar);
            case 2:
                int iR2 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                boolean zT3 = false;
                ArrayList arrayListW = null;
                boolean zT4 = false;
                while (parcel.dataPosition() < iR2) {
                    int i7 = parcel.readInt();
                    char c2 = (char) i7;
                    if (c2 == 1) {
                        arrayListW = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i7, LocationRequest.CREATOR);
                    } else if (c2 == 2) {
                        zT3 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i7);
                    } else if (c2 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i7);
                    } else {
                        zT4 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i7);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR2);
                return new LocationSettingsRequest(arrayListW, zT3, zT4);
            case 3:
                int iR3 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                boolean zT5 = false;
                boolean zT6 = false;
                boolean zT7 = false;
                boolean zT8 = false;
                boolean zT9 = false;
                boolean zT10 = false;
                while (parcel.dataPosition() < iR3) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 1:
                            zT5 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i8);
                            break;
                        case 2:
                            zT6 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i8);
                            break;
                        case 3:
                            zT7 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i8);
                            break;
                        case 4:
                            zT8 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i8);
                            break;
                        case 5:
                            zT9 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i8);
                            break;
                        case 6:
                            zT10 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i8);
                            break;
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i8);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR3);
                return new LocationSettingsStates(zT5, zT6, zT7, zT8, zT9, zT10);
            case 4:
                int iR4 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB7 = 0;
                int iB8 = 0;
                int iB9 = 0;
                int iB10 = 0;
                int iB11 = 0;
                int iB12 = 0;
                int iB13 = 0;
                boolean zT11 = false;
                int iB14 = 0;
                while (parcel.dataPosition() < iR4) {
                    int i9 = parcel.readInt();
                    switch ((char) i9) {
                        case 1:
                            iB7 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i9);
                            break;
                        case 2:
                            iB8 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i9);
                            break;
                        case 3:
                            iB9 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i9);
                            break;
                        case 4:
                            iB10 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i9);
                            break;
                        case 5:
                            iB11 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i9);
                            break;
                        case 6:
                            iB12 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i9);
                            break;
                        case 7:
                            iB13 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i9);
                            break;
                        case '\b':
                            zT11 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i9);
                            break;
                        case '\t':
                            iB14 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i9);
                            break;
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i9);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR4);
                return new SleepClassifyEvent(iB7, iB8, iB9, iB10, iB11, iB12, iB13, zT11, iB14);
            case 5:
                int iR5 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB15 = 0;
                ArrayList arrayListW2 = null;
                while (parcel.dataPosition() < iR5) {
                    int i10 = parcel.readInt();
                    char c7 = (char) i10;
                    if (c7 == 1) {
                        arrayListW2 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i10, zzas.CREATOR);
                    } else if (c7 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i10);
                    } else {
                        iB15 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i10);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR5);
                return new SleepSegmentRequest(iB15, arrayListW2);
            case 6:
                int iR6 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                WorkSource workSource2 = null;
                String strT = null;
                int[] iArrR = null;
                String strT2 = null;
                String strT3 = null;
                long jD7 = 0;
                long jD8 = 0;
                boolean zT12 = false;
                boolean zT13 = false;
                while (parcel.dataPosition() < iR6) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            jD7 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i11);
                            break;
                        case 2:
                            zT12 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i11);
                            break;
                        case 3:
                            workSource2 = (WorkSource) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i11, WorkSource.CREATOR);
                            break;
                        case 4:
                            strT = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i11);
                            break;
                        case 5:
                            iArrR = no.nordicsemi.android.support.v18.scanner.b.r(parcel, i11);
                            break;
                        case 6:
                            zT13 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i11);
                            break;
                        case 7:
                            strT2 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i11);
                            break;
                        case '\b':
                            jD8 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i11);
                            break;
                        case '\t':
                            strT3 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i11);
                            break;
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i11);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR6);
                return new zzb(jD7, zT12, workSource2, strT, iArrR, zT13, strT2, jD8, strT3);
            case 7:
                int iR7 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB16 = 0;
                int iB17 = 0;
                while (parcel.dataPosition() < iR7) {
                    int i12 = parcel.readInt();
                    char c8 = (char) i12;
                    if (c8 == 1) {
                        iB16 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i12);
                    } else if (c8 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i12);
                    } else {
                        iB17 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i12);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR7);
                return new ActivityTransition(iB16, iB17);
            case 8:
                int iR8 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                ArrayList arrayListW3 = null;
                String strT4 = null;
                ArrayList arrayListW4 = null;
                String strT5 = null;
                while (parcel.dataPosition() < iR8) {
                    int i13 = parcel.readInt();
                    char c9 = (char) i13;
                    if (c9 == 1) {
                        arrayListW3 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i13, ActivityTransition.CREATOR);
                    } else if (c9 == 2) {
                        strT4 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i13);
                    } else if (c9 == 3) {
                        arrayListW4 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i13, ClientIdentity.CREATOR);
                    } else if (c9 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i13);
                    } else {
                        strT5 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i13);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR8);
                return new ActivityTransitionRequest(arrayListW3, strT4, arrayListW4, strT5);
            case 9:
                int iR9 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                WorkSource workSource3 = new WorkSource();
                zze zzeVar2 = null;
                int iB18 = 0;
                boolean zT14 = false;
                int iB19 = 0;
                long jD9 = Long.MAX_VALUE;
                long jD10 = Long.MAX_VALUE;
                int iB20 = 102;
                while (parcel.dataPosition() < iR9) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            jD9 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i14);
                            break;
                        case 2:
                            iB18 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i14);
                            break;
                        case 3:
                            iB20 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i14);
                            break;
                        case 4:
                            jD10 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i14);
                            break;
                        case 5:
                            zT14 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i14);
                            break;
                        case 6:
                            workSource3 = (WorkSource) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i14, WorkSource.CREATOR);
                            break;
                        case 7:
                            iB19 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i14);
                            break;
                        case '\b':
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i14);
                            break;
                        case '\t':
                            zzeVar2 = (zze) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i14, zze.CREATOR);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR9);
                return new CurrentLocationRequest(jD9, iB18, iB20, jD10, zT14, iB19, workSource3, zzeVar2);
            case 10:
                int iR10 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                float fW2 = 0.0f;
                float fW3 = 0.0f;
                float fW4 = 0.0f;
                float fW5 = 0.0f;
                byte bU = 0;
                long jD11 = 0;
                while (true) {
                    float[] fArr = null;
                    while (true) {
                        if (parcel.dataPosition() >= iR10) {
                            no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR10);
                            return new DeviceOrientation(fArr, fW2, fW3, jD11, bU, fW4, fW5);
                        }
                        int i15 = parcel.readInt();
                        char c10 = (char) i15;
                        if (c10 == 1) {
                            int iE0 = no.nordicsemi.android.support.v18.scanner.b.e0(parcel, i15);
                            int iDataPosition = parcel.dataPosition();
                            if (iE0 == 0) {
                            }
                            float[] fArrCreateFloatArray = parcel.createFloatArray();
                            parcel.setDataPosition(iDataPosition + iE0);
                            fArr = fArrCreateFloatArray;
                            break;
                        } else {
                            switch (c10) {
                                case 4:
                                    fW2 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i15);
                                    break;
                                case 5:
                                    fW3 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i15);
                                    break;
                                case 6:
                                    jD11 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i15);
                                    break;
                                case 7:
                                    bU = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i15);
                                    break;
                                case '\b':
                                    fW4 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i15);
                                    break;
                                case '\t':
                                    fW5 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i15);
                                    break;
                                default:
                                    no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i15);
                                    break;
                            }
                        }
                    }
                }
                break;
            case 11:
                int iR11 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                ArrayList arrayListW5 = null;
                int iB21 = 0;
                String strT6 = null;
                while (parcel.dataPosition() < iR11) {
                    int i16 = parcel.readInt();
                    char c11 = (char) i16;
                    if (c11 == 1) {
                        arrayListW5 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i16, zzek.CREATOR);
                    } else if (c11 == 2) {
                        iB21 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i16);
                    } else if (c11 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i16);
                    } else {
                        strT6 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i16);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR11);
                return new GeofencingRequest(iB21, strT6, arrayListW5);
            case 12:
                int iR12 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                StreetViewPanoramaCamera streetViewPanoramaCamera = null;
                LatLng latLng = null;
                Integer numC0 = null;
                StreetViewSource streetViewSource = null;
                byte bU2 = 0;
                byte bU3 = 0;
                byte bU4 = 0;
                byte bU5 = 0;
                byte bU6 = 0;
                String strT7 = null;
                while (parcel.dataPosition() < iR12) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 2:
                            streetViewPanoramaCamera = (StreetViewPanoramaCamera) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i17, StreetViewPanoramaCamera.CREATOR);
                            break;
                        case 3:
                            strT7 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i17);
                            break;
                        case 4:
                            latLng = (LatLng) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i17, LatLng.CREATOR);
                            break;
                        case 5:
                            numC0 = no.nordicsemi.android.support.v18.scanner.b.c0(parcel, i17);
                            break;
                        case 6:
                            bU2 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i17);
                            break;
                        case 7:
                            bU3 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i17);
                            break;
                        case '\b':
                            bU4 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i17);
                            break;
                        case '\t':
                            bU5 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i17);
                            break;
                        case '\n':
                            bU6 = no.nordicsemi.android.support.v18.scanner.b.U(parcel, i17);
                            break;
                        case 11:
                            streetViewSource = (StreetViewSource) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i17, StreetViewSource.CREATOR);
                            break;
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i17);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR12);
                StreetViewPanoramaOptions streetViewPanoramaOptions = new StreetViewPanoramaOptions();
                Boolean bool = Boolean.TRUE;
                streetViewPanoramaOptions.f3777e = bool;
                streetViewPanoramaOptions.f = bool;
                streetViewPanoramaOptions.f3778g = bool;
                streetViewPanoramaOptions.f3779h = bool;
                streetViewPanoramaOptions.f3781j = StreetViewSource.f3883b;
                streetViewPanoramaOptions.f3773a = streetViewPanoramaCamera;
                streetViewPanoramaOptions.f3775c = latLng;
                streetViewPanoramaOptions.f3776d = numC0;
                streetViewPanoramaOptions.f3774b = strT7;
                streetViewPanoramaOptions.f3777e = u3.f.c0(bU2);
                streetViewPanoramaOptions.f = u3.f.c0(bU3);
                streetViewPanoramaOptions.f3778g = u3.f.c0(bU4);
                streetViewPanoramaOptions.f3779h = u3.f.c0(bU5);
                streetViewPanoramaOptions.f3780i = u3.f.c0(bU6);
                streetViewPanoramaOptions.f3781j = streetViewSource;
                return streetViewPanoramaOptions;
            case 13:
                int iR13 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                float fW6 = 0.0f;
                float fW7 = 0.0f;
                while (parcel.dataPosition() < iR13) {
                    int i18 = parcel.readInt();
                    char c12 = (char) i18;
                    if (c12 == 2) {
                        fW6 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i18);
                    } else if (c12 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i18);
                    } else {
                        fW7 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i18);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR13);
                return new StreetViewPanoramaOrientation(fW6, fW7);
            case 14:
                int iR14 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                StampStyle stampStyle = null;
                int iB22 = 0;
                int iB23 = 0;
                boolean zT15 = false;
                float fW8 = 0.0f;
                while (parcel.dataPosition() < iR14) {
                    int i19 = parcel.readInt();
                    char c13 = (char) i19;
                    if (c13 == 2) {
                        fW8 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i19);
                    } else if (c13 == 3) {
                        iB22 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i19);
                    } else if (c13 == 4) {
                        iB23 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i19);
                    } else if (c13 == 5) {
                        zT15 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i19);
                    } else if (c13 != 6) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i19);
                    } else {
                        stampStyle = (StampStyle) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i19, StampStyle.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR14);
                return new StrokeStyle(fW8, iB22, iB23, zT15, stampStyle);
            case 15:
                int iR15 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                byte[] bArrP = null;
                int iB24 = 0;
                int iB25 = 0;
                while (parcel.dataPosition() < iR15) {
                    int i20 = parcel.readInt();
                    char c14 = (char) i20;
                    if (c14 == 2) {
                        iB24 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i20);
                    } else if (c14 == 3) {
                        iB25 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i20);
                    } else if (c14 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i20);
                    } else {
                        bArrP = no.nordicsemi.android.support.v18.scanner.b.p(parcel, i20);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR15);
                return new Tile(iB24, iB25, bArrP);
            case 16:
                int iR16 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                LatLng latLng2 = null;
                LatLng latLng3 = null;
                LatLng latLng4 = null;
                LatLng latLng5 = null;
                LatLngBounds latLngBounds = null;
                while (parcel.dataPosition() < iR16) {
                    int i21 = parcel.readInt();
                    char c15 = (char) i21;
                    if (c15 == 2) {
                        latLng2 = (LatLng) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i21, LatLng.CREATOR);
                    } else if (c15 == 3) {
                        latLng3 = (LatLng) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i21, LatLng.CREATOR);
                    } else if (c15 == 4) {
                        latLng4 = (LatLng) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i21, LatLng.CREATOR);
                    } else if (c15 == 5) {
                        latLng5 = (LatLng) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i21, LatLng.CREATOR);
                    } else if (c15 != 6) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i21);
                    } else {
                        latLngBounds = (LatLngBounds) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i21, LatLngBounds.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR16);
                return new VisibleRegion(latLng2, latLng3, latLng4, latLng5, latLngBounds);
            case 17:
                int iR17 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                LatLng latLng6 = null;
                boolean zT16 = false;
                float fW9 = 0.0f;
                float fW10 = 0.0f;
                double dV = 0.0d;
                ArrayList arrayListW6 = null;
                int iB26 = 0;
                int iB27 = 0;
                boolean zT17 = false;
                while (parcel.dataPosition() < iR17) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 2:
                            latLng6 = (LatLng) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i22, LatLng.CREATOR);
                            break;
                        case 3:
                            dV = no.nordicsemi.android.support.v18.scanner.b.V(parcel, i22);
                            break;
                        case 4:
                            fW9 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i22);
                            break;
                        case 5:
                            iB26 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i22);
                            break;
                        case 6:
                            iB27 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i22);
                            break;
                        case 7:
                            fW10 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i22);
                            break;
                        case '\b':
                            zT17 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i22);
                            break;
                        case '\t':
                            zT16 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i22);
                            break;
                        case '\n':
                            arrayListW6 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i22, PatternItem.CREATOR);
                            break;
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i22);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR17);
                CircleOptions circleOptions = new CircleOptions();
                circleOptions.f3790a = latLng6;
                circleOptions.f3791b = dV;
                circleOptions.f3792c = fW9;
                circleOptions.f3793d = iB26;
                circleOptions.f3794e = iB27;
                circleOptions.f = fW10;
                circleOptions.f3795g = zT17;
                circleOptions.f3796h = zT16;
                circleOptions.f3797i = arrayListW6;
                return circleOptions;
            case 18:
                int iR18 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                Integer numC1 = null;
                Integer numC2 = null;
                Float fX = null;
                Float fX2 = null;
                while (parcel.dataPosition() < iR18) {
                    int i23 = parcel.readInt();
                    char c16 = (char) i23;
                    if (c16 == 1) {
                        numC1 = no.nordicsemi.android.support.v18.scanner.b.c0(parcel, i23);
                    } else if (c16 == 2) {
                        numC2 = no.nordicsemi.android.support.v18.scanner.b.c0(parcel, i23);
                    } else if (c16 == 3) {
                        fX = no.nordicsemi.android.support.v18.scanner.b.X(parcel, i23);
                    } else if (c16 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i23);
                    } else {
                        fX2 = no.nordicsemi.android.support.v18.scanner.b.X(parcel, i23);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR18);
                return new FeatureStyle(numC1, numC2, fX, fX2);
            case 19:
                int iR19 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                LatLng latLng7 = null;
                LatLng latLng8 = null;
                while (parcel.dataPosition() < iR19) {
                    int i24 = parcel.readInt();
                    char c17 = (char) i24;
                    if (c17 == 2) {
                        latLng7 = (LatLng) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i24, LatLng.CREATOR);
                    } else if (c17 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i24);
                    } else {
                        latLng8 = (LatLng) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i24, LatLng.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR19);
                return new LatLngBounds(latLng7, latLng8);
            case 20:
                int iR20 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                String strT8 = null;
                while (parcel.dataPosition() < iR20) {
                    int i25 = parcel.readInt();
                    if (((char) i25) != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i25);
                    } else {
                        strT8 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i25);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR20);
                return new MapStyleOptions(strT8);
            case 21:
                int iR21 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                Float fX3 = null;
                int iB28 = 0;
                while (parcel.dataPosition() < iR21) {
                    int i26 = parcel.readInt();
                    char c18 = (char) i26;
                    if (c18 == 2) {
                        iB28 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i26);
                    } else if (c18 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i26);
                    } else {
                        fX3 = no.nordicsemi.android.support.v18.scanner.b.X(parcel, i26);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR21);
                return new PatternItem(iB28, fX3);
            case 22:
                int iR22 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                ArrayList arrayListW7 = null;
                Cap cap = null;
                Cap cap2 = null;
                ArrayList arrayListW8 = null;
                ArrayList arrayListW9 = null;
                int iB29 = 0;
                boolean zT18 = false;
                boolean zT19 = false;
                boolean zT20 = false;
                int iB30 = 0;
                float fW11 = 0.0f;
                float fW12 = 0.0f;
                while (parcel.dataPosition() < iR22) {
                    int i27 = parcel.readInt();
                    switch ((char) i27) {
                        case 2:
                            arrayListW7 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i27, LatLng.CREATOR);
                            break;
                        case 3:
                            fW11 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i27);
                            break;
                        case 4:
                            iB29 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i27);
                            break;
                        case 5:
                            fW12 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i27);
                            break;
                        case 6:
                            zT18 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i27);
                            break;
                        case 7:
                            zT19 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i27);
                            break;
                        case '\b':
                            zT20 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i27);
                            break;
                        case '\t':
                            cap = (Cap) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i27, Cap.CREATOR);
                            break;
                        case '\n':
                            cap2 = (Cap) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i27, Cap.CREATOR);
                            break;
                        case 11:
                            iB30 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i27);
                            break;
                        case '\f':
                            arrayListW8 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i27, PatternItem.CREATOR);
                            break;
                        case '\r':
                            arrayListW9 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i27, StyleSpan.CREATOR);
                            break;
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i27);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR22);
                return new PolylineOptions(arrayListW7, fW11, iB29, fW12, zT18, zT19, zT20, cap, cap2, iB30, arrayListW8, arrayListW9);
            case 23:
                int iR23 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                float fW13 = 0.0f;
                float fW14 = 0.0f;
                float fW15 = 0.0f;
                while (parcel.dataPosition() < iR23) {
                    int i28 = parcel.readInt();
                    char c19 = (char) i28;
                    if (c19 == 2) {
                        fW13 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i28);
                    } else if (c19 == 3) {
                        fW14 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i28);
                    } else if (c19 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i28);
                    } else {
                        fW15 = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i28);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR23);
                return new StreetViewPanoramaCamera(fW13, fW14, fW15);
            case 24:
                int iR24 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                StreetViewPanoramaLink[] streetViewPanoramaLinkArr = null;
                LatLng latLng9 = null;
                String strT9 = null;
                while (parcel.dataPosition() < iR24) {
                    int i29 = parcel.readInt();
                    char c20 = (char) i29;
                    if (c20 == 2) {
                        streetViewPanoramaLinkArr = (StreetViewPanoramaLink[]) no.nordicsemi.android.support.v18.scanner.b.v(parcel, i29, StreetViewPanoramaLink.CREATOR);
                    } else if (c20 == 3) {
                        latLng9 = (LatLng) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i29, LatLng.CREATOR);
                    } else if (c20 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i29);
                    } else {
                        strT9 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i29);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR24);
                return new StreetViewPanoramaLocation(streetViewPanoramaLinkArr, latLng9, strT9);
            case 25:
                int iR25 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                ArrayList arrayListW10 = null;
                int i30 = 0;
                ArrayList arrayListW11 = null;
                Account account = null;
                String strT10 = null;
                String strT11 = null;
                String strT12 = null;
                int iB31 = 0;
                boolean zT21 = false;
                boolean zT22 = false;
                boolean zT23 = false;
                while (parcel.dataPosition() < iR25) {
                    int i31 = parcel.readInt();
                    switch ((char) i31) {
                        case 1:
                            iB31 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i31);
                            break;
                        case 2:
                            arrayListW11 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i31, Scope.CREATOR);
                            break;
                        case 3:
                            account = (Account) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i31, Account.CREATOR);
                            break;
                        case 4:
                            zT21 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i31);
                            break;
                        case 5:
                            zT22 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i31);
                            break;
                        case 6:
                            zT23 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i31);
                            break;
                        case 7:
                            strT10 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i31);
                            break;
                        case '\b':
                            strT11 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i31);
                            break;
                        case '\t':
                            arrayListW10 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i31, GoogleSignInOptionsExtensionParcelable.CREATOR);
                            break;
                        case '\n':
                            strT12 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i31);
                            break;
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i31);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR25);
                HashMap map = new HashMap();
                if (arrayListW10 != null) {
                    int size = arrayListW10.size();
                    while (i30 < size) {
                        Object obj = arrayListW10.get(i30);
                        i30++;
                        GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) obj;
                        map.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.f3382b), googleSignInOptionsExtensionParcelable);
                    }
                }
                return new GoogleSignInOptions(iB31, arrayListW11, account, zT21, zT22, zT23, strT10, strT11, map, strT12);
            case 26:
                int iR26 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                Intent intent = null;
                int iB32 = 0;
                int iB33 = 0;
                while (parcel.dataPosition() < iR26) {
                    int i32 = parcel.readInt();
                    char c21 = (char) i32;
                    if (c21 == 1) {
                        iB32 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i32);
                    } else if (c21 == 2) {
                        iB33 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i32);
                    } else if (c21 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i32);
                    } else {
                        intent = (Intent) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i32, Intent.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR26);
                return new zaa(iB32, iB33, intent);
            case 27:
                int iR27 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                zat zatVar = null;
                int iB34 = 0;
                while (parcel.dataPosition() < iR27) {
                    int i33 = parcel.readInt();
                    char c22 = (char) i33;
                    if (c22 == 1) {
                        iB34 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i33);
                    } else if (c22 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i33);
                    } else {
                        zatVar = (zat) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i33, zat.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR27);
                return new zai(iB34, zatVar);
            case 28:
                int iR28 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                PendingIntent pendingIntent = null;
                int iB35 = 0;
                int iB36 = 0;
                String strT13 = null;
                while (parcel.dataPosition() < iR28) {
                    int i34 = parcel.readInt();
                    char c23 = (char) i34;
                    if (c23 == 1) {
                        iB35 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i34);
                    } else if (c23 == 2) {
                        iB36 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i34);
                    } else if (c23 == 3) {
                        pendingIntent = (PendingIntent) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i34, PendingIntent.CREATOR);
                    } else if (c23 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i34);
                    } else {
                        strT13 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i34);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR28);
                return new ConnectionResult(iB35, iB36, pendingIntent, strT13);
            default:
                int iR29 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                boolean zT24 = false;
                boolean zT25 = false;
                boolean zT26 = false;
                boolean zT27 = false;
                String strT14 = null;
                IBinder iBinderZ = null;
                while (parcel.dataPosition() < iR29) {
                    int i35 = parcel.readInt();
                    switch ((char) i35) {
                        case 1:
                            strT14 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i35);
                            break;
                        case 2:
                            zT24 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i35);
                            break;
                        case 3:
                            zT25 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i35);
                            break;
                        case 4:
                            iBinderZ = no.nordicsemi.android.support.v18.scanner.b.Z(parcel, i35);
                            break;
                        case 5:
                            zT26 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i35);
                            break;
                        case 6:
                            zT27 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i35);
                            break;
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i35);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR29);
                return new zzo(strT14, zT24, zT25, iBinderZ, zT26, zT27);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        switch (this.f10133a) {
            case 0:
                return new LocationAvailability[i3];
            case 1:
                return new LocationRequest[i3];
            case 2:
                return new LocationSettingsRequest[i3];
            case 3:
                return new LocationSettingsStates[i3];
            case 4:
                return new SleepClassifyEvent[i3];
            case 5:
                return new SleepSegmentRequest[i3];
            case 6:
                return new zzb[i3];
            case 7:
                return new ActivityTransition[i3];
            case 8:
                return new ActivityTransitionRequest[i3];
            case 9:
                return new CurrentLocationRequest[i3];
            case 10:
                return new DeviceOrientation[i3];
            case 11:
                return new GeofencingRequest[i3];
            case 12:
                return new StreetViewPanoramaOptions[i3];
            case 13:
                return new StreetViewPanoramaOrientation[i3];
            case 14:
                return new StrokeStyle[i3];
            case 15:
                return new Tile[i3];
            case 16:
                return new VisibleRegion[i3];
            case 17:
                return new CircleOptions[i3];
            case 18:
                return new FeatureStyle[i3];
            case 19:
                return new LatLngBounds[i3];
            case 20:
                return new MapStyleOptions[i3];
            case 21:
                return new PatternItem[i3];
            case 22:
                return new PolylineOptions[i3];
            case 23:
                return new StreetViewPanoramaCamera[i3];
            case 24:
                return new StreetViewPanoramaLocation[i3];
            case 25:
                return new GoogleSignInOptions[i3];
            case 26:
                return new zaa[i3];
            case 27:
                return new zai[i3];
            case 28:
                return new ConnectionResult[i3];
            default:
                return new zzo[i3];
        }
    }
}
