package v3;

import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.ParcelUuid;
import android.os.Parcelable;
import androidx.activity.result.IntentSenderRequest;
import androidx.databinding.ObservableByte;
import androidx.databinding.ObservableDouble;
import androidx.databinding.ObservableInt;
import androidx.databinding.ObservableShort;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;
import com.google.android.gms.common.server.FavaDiagnosticsEntity;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.server.converter.zac;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import com.google.android.gms.common.server.response.zal;
import com.google.android.gms.common.server.response.zam;
import com.google.android.gms.internal.location.zze;
import com.google.android.gms.internal.location.zzee;
import com.google.android.gms.internal.location.zzeg;
import com.google.android.gms.internal.location.zzei;
import com.google.android.gms.internal.location.zzem;
import com.google.android.gms.internal.location.zzh;
import com.google.android.gms.internal.location.zzl;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.internal.ParcelableSparseIntArray;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import no.nordicsemi.android.support.v18.scanner.ScanFilter;
import no.nordicsemi.android.support.v18.scanner.ScanSettings;
import no.nordicsemi.android.support.v18.scanner.b;
import no.nordicsemi.android.support.v18.scanner.k;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10637a;

    public /* synthetic */ a(int i3) {
        this.f10637a = i3;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f10637a) {
            case 0:
                int iR0 = b.r0(parcel);
                ArrayList arrayList = new ArrayList();
                float fW = 0.0f;
                ArrayList arrayListW = null;
                int iB0 = 0;
                int iB1 = 0;
                boolean zT = false;
                boolean zT2 = false;
                boolean zT3 = false;
                int iB2 = 0;
                float fW2 = 0.0f;
                ArrayList arrayListW2 = null;
                while (parcel.dataPosition() < iR0) {
                    int i3 = parcel.readInt();
                    switch ((char) i3) {
                        case 2:
                            arrayListW2 = b.w(parcel, i3, LatLng.CREATOR);
                            break;
                        case 3:
                            ClassLoader classLoader = a.class.getClassLoader();
                            int iE0 = b.e0(parcel, i3);
                            int iDataPosition = parcel.dataPosition();
                            if (iE0 != 0) {
                                parcel.readList(arrayList, classLoader);
                                parcel.setDataPosition(iDataPosition + iE0);
                            }
                            break;
                        case 4:
                            fW = b.W(parcel, i3);
                            break;
                        case 5:
                            iB0 = b.b0(parcel, i3);
                            break;
                        case 6:
                            iB1 = b.b0(parcel, i3);
                            break;
                        case 7:
                            fW2 = b.W(parcel, i3);
                            break;
                        case '\b':
                            zT = b.T(parcel, i3);
                            break;
                        case '\t':
                            zT2 = b.T(parcel, i3);
                            break;
                        case '\n':
                            zT3 = b.T(parcel, i3);
                            break;
                        case 11:
                            iB2 = b.b0(parcel, i3);
                            break;
                        case '\f':
                            arrayListW = b.w(parcel, i3, PatternItem.CREATOR);
                            break;
                        default:
                            b.o0(parcel, i3);
                            break;
                    }
                }
                b.C(parcel, iR0);
                return new PolygonOptions(arrayListW2, arrayList, fW, iB0, iB1, fW2, zT, zT2, zT3, iB2, arrayListW);
            case 1:
                return new IntentSenderRequest(parcel);
            case 2:
                return new ObservableByte(parcel.readByte());
            case 3:
                return new ObservableDouble(parcel.readDouble());
            case 4:
                return new ObservableInt(parcel.readInt());
            case 5:
                return new ObservableShort((short) parcel.readInt());
            case 6:
                int iR1 = b.r0(parcel);
                int iB3 = 0;
                ParcelFileDescriptor parcelFileDescriptor = null;
                int iB4 = 0;
                while (parcel.dataPosition() < iR1) {
                    int i6 = parcel.readInt();
                    char c2 = (char) i6;
                    if (c2 == 1) {
                        iB3 = b.b0(parcel, i6);
                    } else if (c2 == 2) {
                        parcelFileDescriptor = (ParcelFileDescriptor) b.s(parcel, i6, ParcelFileDescriptor.CREATOR);
                    } else if (c2 != 3) {
                        b.o0(parcel, i6);
                    } else {
                        iB4 = b.b0(parcel, i6);
                    }
                }
                b.C(parcel, iR1);
                return new BitmapTeleporter(iB3, parcelFileDescriptor, iB4);
            case 7:
                int iR2 = b.r0(parcel);
                String strT = null;
                int iB5 = 0;
                while (parcel.dataPosition() < iR2) {
                    int i7 = parcel.readInt();
                    char c7 = (char) i7;
                    if (c7 == 1) {
                        iB5 = b.b0(parcel, i7);
                    } else if (c7 != 2) {
                        b.o0(parcel, i7);
                    } else {
                        strT = b.t(parcel, i7);
                    }
                }
                b.C(parcel, iR2);
                return new ClientIdentity(iB5, strT);
            case 8:
                int iR3 = b.r0(parcel);
                int iB6 = -1;
                int iB7 = 0;
                int iB8 = 0;
                int iB9 = 0;
                int iB10 = 0;
                String strT2 = null;
                String strT3 = null;
                long jD0 = 0;
                long jD1 = 0;
                while (parcel.dataPosition() < iR3) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 1:
                            iB7 = b.b0(parcel, i8);
                            break;
                        case 2:
                            iB8 = b.b0(parcel, i8);
                            break;
                        case 3:
                            iB9 = b.b0(parcel, i8);
                            break;
                        case 4:
                            jD0 = b.d0(parcel, i8);
                            break;
                        case 5:
                            jD1 = b.d0(parcel, i8);
                            break;
                        case 6:
                            strT2 = b.t(parcel, i8);
                            break;
                        case 7:
                            strT3 = b.t(parcel, i8);
                            break;
                        case '\b':
                            iB10 = b.b0(parcel, i8);
                            break;
                        case '\t':
                            iB6 = b.b0(parcel, i8);
                            break;
                        default:
                            b.o0(parcel, i8);
                            break;
                    }
                }
                b.C(parcel, iR3);
                return new MethodInvocation(iB7, iB8, iB9, jD0, jD1, strT2, strT3, iB10, iB6);
            case 9:
                int iR4 = b.r0(parcel);
                int iB11 = 0;
                boolean zT4 = false;
                boolean zT5 = false;
                IBinder iBinderZ = null;
                ConnectionResult connectionResult = null;
                while (parcel.dataPosition() < iR4) {
                    int i9 = parcel.readInt();
                    char c8 = (char) i9;
                    if (c8 == 1) {
                        iB11 = b.b0(parcel, i9);
                    } else if (c8 == 2) {
                        iBinderZ = b.Z(parcel, i9);
                    } else if (c8 == 3) {
                        connectionResult = (ConnectionResult) b.s(parcel, i9, ConnectionResult.CREATOR);
                    } else if (c8 == 4) {
                        zT4 = b.T(parcel, i9);
                    } else if (c8 != 5) {
                        b.o0(parcel, i9);
                    } else {
                        zT5 = b.T(parcel, i9);
                    }
                }
                b.C(parcel, iR4);
                return new zav(iB11, iBinderZ, connectionResult, zT4, zT5);
            case 10:
                int iR5 = b.r0(parcel);
                int iB12 = 0;
                int iB13 = 0;
                int iB14 = 0;
                boolean zT6 = false;
                boolean zT7 = false;
                while (parcel.dataPosition() < iR5) {
                    int i10 = parcel.readInt();
                    char c9 = (char) i10;
                    if (c9 == 1) {
                        iB12 = b.b0(parcel, i10);
                    } else if (c9 == 2) {
                        zT6 = b.T(parcel, i10);
                    } else if (c9 == 3) {
                        zT7 = b.T(parcel, i10);
                    } else if (c9 == 4) {
                        iB13 = b.b0(parcel, i10);
                    } else if (c9 != 5) {
                        b.o0(parcel, i10);
                    } else {
                        iB14 = b.b0(parcel, i10);
                    }
                }
                b.C(parcel, iR5);
                return new RootTelemetryConfiguration(iB12, iB13, iB14, zT6, zT7);
            case 11:
                return new BinderWrapper(parcel);
            case 12:
                int iR6 = b.r0(parcel);
                RootTelemetryConfiguration rootTelemetryConfiguration = null;
                int[] iArrR = null;
                int[] iArrR2 = null;
                boolean zT8 = false;
                boolean zT9 = false;
                int iB15 = 0;
                while (parcel.dataPosition() < iR6) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            rootTelemetryConfiguration = (RootTelemetryConfiguration) b.s(parcel, i11, RootTelemetryConfiguration.CREATOR);
                            break;
                        case 2:
                            zT8 = b.T(parcel, i11);
                            break;
                        case 3:
                            zT9 = b.T(parcel, i11);
                            break;
                        case 4:
                            iArrR = b.r(parcel, i11);
                            break;
                        case 5:
                            iB15 = b.b0(parcel, i11);
                            break;
                        case 6:
                            iArrR2 = b.r(parcel, i11);
                            break;
                        default:
                            b.o0(parcel, i11);
                            break;
                    }
                }
                b.C(parcel, iR6);
                return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, zT8, zT9, iArrR, iB15, iArrR2);
            case 13:
                BadgeState$State badgeState$State = new BadgeState$State();
                badgeState$State.f3994i = 255;
                badgeState$State.f3995j = -2;
                badgeState$State.f3996k = -2;
                badgeState$State.f4001q = Boolean.TRUE;
                badgeState$State.f3987a = parcel.readInt();
                badgeState$State.f3988b = (Integer) parcel.readSerializable();
                badgeState$State.f3989c = (Integer) parcel.readSerializable();
                badgeState$State.f3990d = (Integer) parcel.readSerializable();
                badgeState$State.f3991e = (Integer) parcel.readSerializable();
                badgeState$State.f = (Integer) parcel.readSerializable();
                badgeState$State.f3992g = (Integer) parcel.readSerializable();
                badgeState$State.f3993h = (Integer) parcel.readSerializable();
                badgeState$State.f3994i = parcel.readInt();
                badgeState$State.f3995j = parcel.readInt();
                badgeState$State.f3996k = parcel.readInt();
                badgeState$State.m = parcel.readString();
                badgeState$State.f3998n = parcel.readInt();
                badgeState$State.f4000p = (Integer) parcel.readSerializable();
                badgeState$State.f4002r = (Integer) parcel.readSerializable();
                badgeState$State.f4003s = (Integer) parcel.readSerializable();
                badgeState$State.f4004t = (Integer) parcel.readSerializable();
                badgeState$State.f4005u = (Integer) parcel.readSerializable();
                badgeState$State.f4006v = (Integer) parcel.readSerializable();
                badgeState$State.f4007w = (Integer) parcel.readSerializable();
                badgeState$State.f4001q = (Boolean) parcel.readSerializable();
                badgeState$State.f3997l = (Locale) parcel.readSerializable();
                return badgeState$State;
            case 14:
                int iR7 = b.r0(parcel);
                String strT4 = null;
                ConnectionResult connectionResult2 = null;
                int iB16 = 0;
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < iR7) {
                    int i12 = parcel.readInt();
                    char c10 = (char) i12;
                    if (c10 == 1) {
                        iB16 = b.b0(parcel, i12);
                    } else if (c10 == 2) {
                        strT4 = b.t(parcel, i12);
                    } else if (c10 == 3) {
                        pendingIntent = (PendingIntent) b.s(parcel, i12, PendingIntent.CREATOR);
                    } else if (c10 != 4) {
                        b.o0(parcel, i12);
                    } else {
                        connectionResult2 = (ConnectionResult) b.s(parcel, i12, ConnectionResult.CREATOR);
                    }
                }
                b.C(parcel, iR7);
                return new Status(iB16, strT4, pendingIntent, connectionResult2);
            case 15:
                int iR8 = b.r0(parcel);
                IBinder iBinderZ2 = null;
                IBinder iBinderZ3 = null;
                PendingIntent pendingIntent2 = null;
                String strT5 = null;
                int iB17 = 0;
                while (parcel.dataPosition() < iR8) {
                    int i13 = parcel.readInt();
                    char c11 = (char) i13;
                    if (c11 == 1) {
                        iB17 = b.b0(parcel, i13);
                    } else if (c11 == 2) {
                        iBinderZ2 = b.Z(parcel, i13);
                    } else if (c11 == 3) {
                        iBinderZ3 = b.Z(parcel, i13);
                    } else if (c11 == 4) {
                        pendingIntent2 = (PendingIntent) b.s(parcel, i13, PendingIntent.CREATOR);
                    } else if (c11 != 6) {
                        b.o0(parcel, i13);
                    } else {
                        strT5 = b.t(parcel, i13);
                    }
                }
                b.C(parcel, iR8);
                return new zzee(iB17, iBinderZ2, iBinderZ3, pendingIntent2, strT5);
            case 16:
                int iR9 = b.r0(parcel);
                zzeg zzegVar = null;
                IBinder iBinderZ4 = null;
                IBinder iBinderZ5 = null;
                PendingIntent pendingIntent3 = null;
                IBinder iBinderZ6 = null;
                String strT6 = null;
                int iB18 = 1;
                while (parcel.dataPosition() < iR9) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            iB18 = b.b0(parcel, i14);
                            break;
                        case 2:
                            zzegVar = (zzeg) b.s(parcel, i14, zzeg.CREATOR);
                            break;
                        case 3:
                            iBinderZ4 = b.Z(parcel, i14);
                            break;
                        case 4:
                            pendingIntent3 = (PendingIntent) b.s(parcel, i14, PendingIntent.CREATOR);
                            break;
                        case 5:
                            iBinderZ5 = b.Z(parcel, i14);
                            break;
                        case 6:
                            iBinderZ6 = b.Z(parcel, i14);
                            break;
                        case 7:
                        default:
                            b.o0(parcel, i14);
                            break;
                        case '\b':
                            strT6 = b.t(parcel, i14);
                            break;
                    }
                }
                b.C(parcel, iR9);
                return new zzei(iB18, zzegVar, iBinderZ4, iBinderZ5, pendingIntent3, iBinderZ6, strT6);
            case 17:
                int iR10 = b.r0(parcel);
                String strT7 = "";
                ArrayList arrayListU = null;
                PendingIntent pendingIntent4 = null;
                while (parcel.dataPosition() < iR10) {
                    int i15 = parcel.readInt();
                    char c12 = (char) i15;
                    if (c12 == 1) {
                        arrayListU = b.u(parcel, i15);
                    } else if (c12 == 2) {
                        pendingIntent4 = (PendingIntent) b.s(parcel, i15, PendingIntent.CREATOR);
                    } else if (c12 != 3) {
                        b.o0(parcel, i15);
                    } else {
                        strT7 = b.t(parcel, i15);
                    }
                }
                b.C(parcel, iR10);
                return new zzem(arrayListU, pendingIntent4, strT7);
            case 18:
                int iR11 = b.r0(parcel);
                DeviceOrientationRequest deviceOrientationRequest = zzh.f3614e;
                List listW = zzh.f3613d;
                String strT8 = null;
                while (parcel.dataPosition() < iR11) {
                    int i16 = parcel.readInt();
                    char c13 = (char) i16;
                    if (c13 == 1) {
                        deviceOrientationRequest = (DeviceOrientationRequest) b.s(parcel, i16, DeviceOrientationRequest.CREATOR);
                    } else if (c13 == 2) {
                        listW = b.w(parcel, i16, ClientIdentity.CREATOR);
                    } else if (c13 != 3) {
                        b.o0(parcel, i16);
                    } else {
                        strT8 = b.t(parcel, i16);
                    }
                }
                b.C(parcel, iR11);
                return new zzh(deviceOrientationRequest, listW, strT8);
            case 19:
                int iR12 = b.r0(parcel);
                Status status = null;
                while (parcel.dataPosition() < iR12) {
                    int i17 = parcel.readInt();
                    if (((char) i17) != 1) {
                        b.o0(parcel, i17);
                    } else {
                        status = (Status) b.s(parcel, i17, Status.CREATOR);
                    }
                }
                b.C(parcel, iR12);
                return new zzl(status);
            case 20:
                int i18 = parcel.readInt();
                ParcelableSparseIntArray parcelableSparseIntArray = new ParcelableSparseIntArray(i18);
                int[] iArr = new int[i18];
                int[] iArr2 = new int[i18];
                parcel.readIntArray(iArr);
                parcel.readIntArray(iArr2);
                for (int i19 = 0; i19 < i18; i19++) {
                    parcelableSparseIntArray.put(iArr[i19], iArr2[i19]);
                }
                return parcelableSparseIntArray;
            case 21:
                int iR13 = b.r0(parcel);
                PendingIntent pendingIntent5 = null;
                while (parcel.dataPosition() < iR13) {
                    int i20 = parcel.readInt();
                    if (((char) i20) != 1) {
                        b.o0(parcel, i20);
                    } else {
                        pendingIntent5 = (PendingIntent) b.s(parcel, i20, PendingIntent.CREATOR);
                    }
                }
                b.C(parcel, iR13);
                return new ModuleInstallIntentResponse(pendingIntent5);
            case 22:
                int iR14 = b.r0(parcel);
                int iB19 = 0;
                int iB20 = 0;
                int iB21 = 0;
                Long lValueOf = null;
                Long lValueOf2 = null;
                while (parcel.dataPosition() < iR14) {
                    int i21 = parcel.readInt();
                    char c14 = (char) i21;
                    if (c14 == 1) {
                        iB19 = b.b0(parcel, i21);
                    } else if (c14 == 2) {
                        iB20 = b.b0(parcel, i21);
                    } else if (c14 == 3) {
                        int iE1 = b.e0(parcel, i21);
                        if (iE1 == 0) {
                            lValueOf = null;
                        } else {
                            b.v0(parcel, iE1, 8);
                            lValueOf = Long.valueOf(parcel.readLong());
                        }
                    } else if (c14 == 4) {
                        int iE2 = b.e0(parcel, i21);
                        if (iE2 == 0) {
                            lValueOf2 = null;
                        } else {
                            b.v0(parcel, iE2, 8);
                            lValueOf2 = Long.valueOf(parcel.readLong());
                        }
                    } else if (c14 != 5) {
                        b.o0(parcel, i21);
                    } else {
                        iB21 = b.b0(parcel, i21);
                    }
                }
                b.C(parcel, iR14);
                return new ModuleInstallStatusUpdate(iB19, iB20, lValueOf, lValueOf2, iB21);
            case 23:
                int iR15 = b.r0(parcel);
                int iB22 = 0;
                String strT9 = null;
                int iB23 = 0;
                while (parcel.dataPosition() < iR15) {
                    int i22 = parcel.readInt();
                    char c15 = (char) i22;
                    if (c15 == 1) {
                        iB22 = b.b0(parcel, i22);
                    } else if (c15 == 2) {
                        strT9 = b.t(parcel, i22);
                    } else if (c15 != 3) {
                        b.o0(parcel, i22);
                    } else {
                        iB23 = b.b0(parcel, i22);
                    }
                }
                b.C(parcel, iR15);
                return new FavaDiagnosticsEntity(iB22, strT9, iB23);
            case 24:
                int iR16 = b.r0(parcel);
                ArrayList arrayListW3 = null;
                int iB24 = 0;
                while (parcel.dataPosition() < iR16) {
                    int i23 = parcel.readInt();
                    char c16 = (char) i23;
                    if (c16 == 1) {
                        iB24 = b.b0(parcel, i23);
                    } else if (c16 != 2) {
                        b.o0(parcel, i23);
                    } else {
                        arrayListW3 = b.w(parcel, i23, zac.CREATOR);
                    }
                }
                b.C(parcel, iR16);
                return new StringToIntConverter(iB24, arrayListW3);
            case 25:
                int iR17 = b.r0(parcel);
                String strT10 = null;
                int iB25 = 0;
                FastJsonResponse$Field fastJsonResponse$Field = null;
                while (parcel.dataPosition() < iR17) {
                    int i24 = parcel.readInt();
                    char c17 = (char) i24;
                    if (c17 == 1) {
                        iB25 = b.b0(parcel, i24);
                    } else if (c17 == 2) {
                        strT10 = b.t(parcel, i24);
                    } else if (c17 != 3) {
                        b.o0(parcel, i24);
                    } else {
                        fastJsonResponse$Field = (FastJsonResponse$Field) b.s(parcel, i24, FastJsonResponse$Field.CREATOR);
                    }
                }
                b.C(parcel, iR17);
                return new zam(iB25, strT10, fastJsonResponse$Field);
            case 26:
                int iR18 = b.r0(parcel);
                String strT11 = null;
                int iB26 = 0;
                ArrayList arrayListW4 = null;
                while (parcel.dataPosition() < iR18) {
                    int i25 = parcel.readInt();
                    char c18 = (char) i25;
                    if (c18 == 1) {
                        iB26 = b.b0(parcel, i25);
                    } else if (c18 == 2) {
                        strT11 = b.t(parcel, i25);
                    } else if (c18 != 3) {
                        b.o0(parcel, i25);
                    } else {
                        arrayListW4 = b.w(parcel, i25, zam.CREATOR);
                    }
                }
                b.C(parcel, iR18);
                return new zal(iB26, strT11, arrayListW4);
            case 27:
                k kVar = new k();
                if (parcel.readInt() == 1) {
                    kVar.f9333a = parcel.readString();
                }
                if (parcel.readInt() == 1) {
                    String string = parcel.readString();
                    if (string != null && !BluetoothAdapter.checkBluetoothAddress(string)) {
                        throw new IllegalArgumentException("invalid device address ".concat(string));
                    }
                    kVar.f9334b = string;
                }
                if (parcel.readInt() == 1) {
                    ParcelUuid parcelUuid = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                    kVar.f9335c = parcelUuid;
                    kVar.f9336d = null;
                    if (parcel.readInt() == 1) {
                        ParcelUuid parcelUuid2 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                        if (parcelUuid2 != null && parcelUuid == null) {
                            throw new IllegalArgumentException("uuid is null while uuidMask is not null!");
                        }
                        kVar.f9335c = parcelUuid;
                        kVar.f9336d = parcelUuid2;
                    }
                }
                if (parcel.readInt() == 1) {
                    ParcelUuid parcelUuid3 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                    if (parcel.readInt() == 1) {
                        byte[] bArr = new byte[parcel.readInt()];
                        parcel.readByteArray(bArr);
                        if (parcel.readInt() != 0) {
                            byte[] bArr2 = new byte[parcel.readInt()];
                            parcel.readByteArray(bArr2);
                            kVar.b(parcelUuid3, bArr, bArr2);
                        } else {
                            if (parcelUuid3 == null) {
                                throw new IllegalArgumentException("serviceDataUuid is null!");
                            }
                            kVar.f9337e = parcelUuid3;
                            kVar.f = bArr;
                            kVar.f9338g = null;
                        }
                    }
                }
                int i26 = parcel.readInt();
                if (parcel.readInt() == 1) {
                    byte[] bArr3 = new byte[parcel.readInt()];
                    parcel.readByteArray(bArr3);
                    if (parcel.readInt() != 0) {
                        byte[] bArr4 = new byte[parcel.readInt()];
                        parcel.readByteArray(bArr4);
                        kVar.a(i26, bArr3, bArr4);
                    } else {
                        if (i26 < 0) {
                            throw new IllegalArgumentException("invalid manufacture id");
                        }
                        kVar.f9339h = i26;
                        kVar.f9340i = bArr3;
                        kVar.f9341j = null;
                    }
                }
                return new ScanFilter(kVar.f9333a, kVar.f9334b, kVar.f9335c, kVar.f9336d, kVar.f9337e, kVar.f, kVar.f9338g, kVar.f9339h, kVar.f9340i, kVar.f9341j);
            case 28:
                return new ScanSettings(parcel);
            default:
                int iR19 = b.r0(parcel);
                zze zzeVar = null;
                int iB27 = 0;
                boolean zT10 = false;
                long jD2 = Long.MAX_VALUE;
                while (parcel.dataPosition() < iR19) {
                    int i27 = parcel.readInt();
                    char c19 = (char) i27;
                    if (c19 == 1) {
                        jD2 = b.d0(parcel, i27);
                    } else if (c19 == 2) {
                        iB27 = b.b0(parcel, i27);
                    } else if (c19 == 3) {
                        zT10 = b.T(parcel, i27);
                    } else if (c19 != 5) {
                        b.o0(parcel, i27);
                    } else {
                        zzeVar = (zze) b.s(parcel, i27, zze.CREATOR);
                    }
                }
                b.C(parcel, iR19);
                return new LastLocationRequest(jD2, iB27, zT10, zzeVar);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f10637a) {
            case 0:
                return new PolygonOptions[i3];
            case 1:
                return new IntentSenderRequest[i3];
            case 2:
                return new ObservableByte[i3];
            case 3:
                return new ObservableDouble[i3];
            case 4:
                return new ObservableInt[i3];
            case 5:
                return new ObservableShort[i3];
            case 6:
                return new BitmapTeleporter[i3];
            case 7:
                return new ClientIdentity[i3];
            case 8:
                return new MethodInvocation[i3];
            case 9:
                return new zav[i3];
            case 10:
                return new RootTelemetryConfiguration[i3];
            case 11:
                return new BinderWrapper[i3];
            case 12:
                return new ConnectionTelemetryConfiguration[i3];
            case 13:
                return new BadgeState$State[i3];
            case 14:
                return new Status[i3];
            case 15:
                return new zzee[i3];
            case 16:
                return new zzei[i3];
            case 17:
                return new zzem[i3];
            case 18:
                return new zzh[i3];
            case 19:
                return new zzl[i3];
            case 20:
                return new ParcelableSparseIntArray[i3];
            case 21:
                return new ModuleInstallIntentResponse[i3];
            case 22:
                return new ModuleInstallStatusUpdate[i3];
            case 23:
                return new FavaDiagnosticsEntity[i3];
            case 24:
                return new StringToIntConverter[i3];
            case 25:
                return new zam[i3];
            case 26:
                return new zal[i3];
            case 27:
                return new ScanFilter[i3];
            case 28:
                return new ScanSettings[i3];
            default:
                return new LastLocationRequest[i3];
        }
    }
}
