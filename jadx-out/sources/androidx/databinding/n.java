package androidx.databinding;

import android.accounts.Account;
import android.database.CursorWindow;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import android.support.v4.os.ResultReceiver;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.common.internal.zax;
import com.google.android.gms.common.internal.zzak;
import com.google.android.gms.common.internal.zzk;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.converter.zac;
import com.google.android.gms.common.server.response.SafeParcelResponse;
import com.google.android.gms.common.server.response.zal;
import com.google.android.gms.common.server.response.zan;
import com.google.android.gms.internal.location.zze;
import com.google.android.gms.internal.location.zzeg;
import com.google.android.gms.internal.location.zzek;
import com.google.android.gms.internal.location.zzh;
import com.google.android.gms.internal.location.zzj;
import com.google.android.gms.location.LocationRequest;
import com.google.android.material.internal.ParcelableSparseBooleanArray;
import java.lang.reflect.Method;
import java.util.ArrayList;
import no.nordicsemi.android.support.v18.scanner.ScanResult;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1540a;

    public /* synthetic */ n(int i3) {
        this.f1540a = i3;
    }

    public static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i3) {
        int iT = o3.e.T(parcel, 20293);
        int i6 = getServiceRequest.f3441a;
        o3.e.X(parcel, 1, 4);
        parcel.writeInt(i6);
        int i7 = getServiceRequest.f3442b;
        o3.e.X(parcel, 2, 4);
        parcel.writeInt(i7);
        int i8 = getServiceRequest.f3443c;
        o3.e.X(parcel, 3, 4);
        parcel.writeInt(i8);
        o3.e.P(parcel, 4, getServiceRequest.f3444d);
        o3.e.L(parcel, 5, getServiceRequest.f3445e);
        o3.e.R(parcel, 6, getServiceRequest.f, i3);
        o3.e.J(parcel, 7, getServiceRequest.f3446g);
        o3.e.O(parcel, 8, getServiceRequest.f3447h, i3);
        o3.e.R(parcel, 10, getServiceRequest.f3448i, i3);
        o3.e.R(parcel, 11, getServiceRequest.f3449j, i3);
        boolean z4 = getServiceRequest.f3450k;
        o3.e.X(parcel, 12, 4);
        parcel.writeInt(z4 ? 1 : 0);
        int i9 = getServiceRequest.f3451l;
        o3.e.X(parcel, 13, 4);
        parcel.writeInt(i9);
        boolean z6 = getServiceRequest.m;
        o3.e.X(parcel, 14, 4);
        parcel.writeInt(z6 ? 1 : 0);
        o3.e.P(parcel, 15, getServiceRequest.f3452n);
        o3.e.V(parcel, iT);
    }

    /* JADX WARN: Code duplicated, block: B:193:0x0372  */
    /* JADX WARN: Code duplicated, block: B:197:0x0382  */
    /* JADX WARN: Code duplicated, block: B:198:0x0384  */
    /* JADX WARN: Code duplicated, block: B:201:0x0390  */
    /* JADX WARN: Code duplicated, block: B:202:0x0392  */
    /* JADX WARN: Code duplicated, block: B:205:0x039c  */
    /* JADX WARN: Code duplicated, block: B:206:0x039e  */
    /* JADX WARN: Code duplicated, block: B:209:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:210:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:215:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:219:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:221:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:223:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:224:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:226:0x03df  */
    /* JADX WARN: Code duplicated, block: B:229:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:235:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:238:0x0418  */
    /* JADX WARN: Code duplicated, block: B:244:0x0425  */
    /* JADX WARN: Code duplicated, block: B:246:0x042b  */
    /* JADX WARN: Code duplicated, block: B:248:0x0437  */
    /* JADX WARN: Code duplicated, block: B:250:0x0445  */
    /* JADX WARN: Code duplicated, block: B:252:0x0463 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x0465  */
    /* JADX WARN: Code duplicated, block: B:259:0x047e  */
    /* JADX WARN: Code duplicated, block: B:268:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:270:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:272:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:273:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:275:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:276:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:278:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:281:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:283:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:285:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:288:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:291:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:292:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:294:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:295:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:298:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:299:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:479:0x0486 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x0496 A[SYNTHETIC] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        b.b bVar;
        int i3;
        boolean z4;
        long j2;
        boolean z6;
        long j5;
        boolean z7;
        long j6;
        boolean z8;
        int i6;
        boolean z9;
        float f;
        boolean z10;
        boolean z11;
        long j7;
        boolean z12;
        int i7;
        long j8;
        int i8;
        boolean z13;
        int i9;
        int i10;
        boolean z14;
        int i11;
        boolean z15;
        WorkSource workSource;
        zze zzeVar;
        int i12;
        zze zzeVar2;
        boolean z16;
        int i13;
        boolean z17;
        long jMin;
        long j9;
        boolean z18;
        WorkSource workSource2;
        int size;
        int i14;
        WorkSource workSource3;
        int i15;
        String str;
        Method method;
        zze zzeVar3;
        boolean z19;
        Method method2;
        switch (this.f1540a) {
            case 0:
                return new ObservableParcelable(parcel.readParcelable(n.class.getClassLoader()));
            case 1:
                return new ActivityResult(parcel);
            case 2:
                return new ObservableBoolean(parcel.readInt() == 1);
            case 3:
                return new ObservableChar((char) parcel.readInt());
            case 4:
                return new ObservableFloat(parcel.readFloat());
            case 5:
                return new ObservableLong(parcel.readLong());
            case 6:
                ResultReceiver resultReceiver = new ResultReceiver();
                IBinder strongBinder = parcel.readStrongBinder();
                int i16 = b.c.f2577b;
                if (strongBinder == null) {
                    bVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("android.support.v4.os.IResultReceiver");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b.b)) {
                        b.a aVar = new b.a();
                        aVar.f2576a = strongBinder;
                        bVar = aVar;
                    } else {
                        bVar = (b.b) iInterfaceQueryLocalInterface;
                    }
                }
                resultReceiver.f214a = bVar;
                return resultReceiver;
            case 7:
                int iR0 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB0 = 0;
                String[] strArr = null;
                CursorWindow[] cursorWindowArr = null;
                int iB1 = 0;
                Bundle bundleO = null;
                while (parcel.dataPosition() < iR0) {
                    int i17 = parcel.readInt();
                    char c2 = (char) i17;
                    if (c2 == 1) {
                        int iE0 = no.nordicsemi.android.support.v18.scanner.b.e0(parcel, i17);
                        int iDataPosition = parcel.dataPosition();
                        if (iE0 == 0) {
                            strArr = null;
                        } else {
                            String[] strArrCreateStringArray = parcel.createStringArray();
                            parcel.setDataPosition(iDataPosition + iE0);
                            strArr = strArrCreateStringArray;
                        }
                    } else if (c2 == 2) {
                        cursorWindowArr = (CursorWindow[]) no.nordicsemi.android.support.v18.scanner.b.v(parcel, i17, CursorWindow.CREATOR);
                    } else if (c2 == 3) {
                        iB1 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i17);
                    } else if (c2 == 4) {
                        bundleO = no.nordicsemi.android.support.v18.scanner.b.o(parcel, i17);
                    } else if (c2 != 1000) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i17);
                    } else {
                        iB0 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i17);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR0);
                DataHolder dataHolder = new DataHolder(iB0, strArr, cursorWindowArr, iB1, bundleO);
                dataHolder.f3421c = new Bundle();
                int i18 = 0;
                while (true) {
                    String[] strArr2 = dataHolder.f3420b;
                    if (i18 >= strArr2.length) {
                        CursorWindow[] cursorWindowArr2 = dataHolder.f3422d;
                        dataHolder.f3424g = new int[cursorWindowArr2.length];
                        int numRows = 0;
                        for (int i19 = 0; i19 < cursorWindowArr2.length; i19++) {
                            dataHolder.f3424g[i19] = numRows;
                            numRows = (cursorWindowArr2[i19].getNumRows() - (numRows - cursorWindowArr2[i19].getStartPosition())) + numRows;
                        }
                        return dataHolder;
                    }
                    dataHolder.f3421c.putInt(strArr2[i18], i18);
                    i18++;
                }
                break;
            case 8:
                int iR1 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                ArrayList arrayListW = null;
                int iB2 = 0;
                while (parcel.dataPosition() < iR1) {
                    int i20 = parcel.readInt();
                    char c7 = (char) i20;
                    if (c7 == 1) {
                        iB2 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i20);
                    } else if (c7 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i20);
                    } else {
                        arrayListW = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i20, MethodInvocation.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR1);
                return new TelemetryData(iB2, arrayListW);
            case 9:
                int iR2 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                GoogleSignInAccount googleSignInAccount = null;
                int iB3 = 0;
                Account account = null;
                int iB4 = 0;
                while (parcel.dataPosition() < iR2) {
                    int i21 = parcel.readInt();
                    char c8 = (char) i21;
                    if (c8 == 1) {
                        iB4 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i21);
                    } else if (c8 == 2) {
                        account = (Account) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i21, Account.CREATOR);
                    } else if (c8 == 3) {
                        iB3 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i21);
                    } else if (c8 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i21);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i21, GoogleSignInAccount.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR2);
                return new zat(iB4, account, iB3, googleSignInAccount);
            case 10:
                int iR3 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB5 = 0;
                int iB6 = 0;
                Scope[] scopeArr = null;
                int iB7 = 0;
                while (parcel.dataPosition() < iR3) {
                    int i22 = parcel.readInt();
                    char c9 = (char) i22;
                    if (c9 == 1) {
                        iB7 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i22);
                    } else if (c9 == 2) {
                        iB5 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i22);
                    } else if (c9 == 3) {
                        iB6 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i22);
                    } else if (c9 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i22);
                    } else {
                        scopeArr = (Scope[]) no.nordicsemi.android.support.v18.scanner.b.v(parcel, i22, Scope.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR3);
                return new zax(iB7, iB5, iB6, scopeArr);
            case 11:
                int iR4 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB8 = 0;
                while (parcel.dataPosition() < iR4) {
                    int i23 = parcel.readInt();
                    if (((char) i23) != 1) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i23);
                    } else {
                        iB8 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i23);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR4);
                return new zzak(iB8);
            case 12:
                int iR5 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                Feature[] featureArr = null;
                ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
                Bundle bundleO2 = null;
                int iB9 = 0;
                while (parcel.dataPosition() < iR5) {
                    int i24 = parcel.readInt();
                    char c10 = (char) i24;
                    if (c10 == 1) {
                        bundleO2 = no.nordicsemi.android.support.v18.scanner.b.o(parcel, i24);
                    } else if (c10 == 2) {
                        featureArr = (Feature[]) no.nordicsemi.android.support.v18.scanner.b.v(parcel, i24, Feature.CREATOR);
                    } else if (c10 == 3) {
                        iB9 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i24);
                    } else if (c10 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i24);
                    } else {
                        connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i24, ConnectionTelemetryConfiguration.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR5);
                zzk zzkVar = new zzk();
                zzkVar.f3482a = bundleO2;
                zzkVar.f3483b = featureArr;
                zzkVar.f3484c = iB9;
                zzkVar.f3485d = connectionTelemetryConfiguration;
                return zzkVar;
            case 13:
                int iR6 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                Bundle bundle = new Bundle();
                Scope[] scopeArr2 = GetServiceRequest.f3439o;
                Feature[] featureArr2 = GetServiceRequest.f3440p;
                Feature[] featureArr3 = featureArr2;
                int iB10 = 0;
                int iB11 = 0;
                int iB12 = 0;
                String strT = null;
                IBinder iBinderZ = null;
                Account account2 = null;
                boolean zT = false;
                int iB13 = 0;
                boolean zT2 = false;
                String strT2 = null;
                while (parcel.dataPosition() < iR6) {
                    int i25 = parcel.readInt();
                    switch ((char) i25) {
                        case 1:
                            iB10 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i25);
                            break;
                        case 2:
                            iB11 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i25);
                            break;
                        case 3:
                            iB12 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i25);
                            break;
                        case 4:
                            strT = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i25);
                            break;
                        case 5:
                            iBinderZ = no.nordicsemi.android.support.v18.scanner.b.Z(parcel, i25);
                            break;
                        case 6:
                            scopeArr2 = (Scope[]) no.nordicsemi.android.support.v18.scanner.b.v(parcel, i25, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = no.nordicsemi.android.support.v18.scanner.b.o(parcel, i25);
                            break;
                        case '\b':
                            account2 = (Account) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i25, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i25);
                            break;
                        case '\n':
                            featureArr2 = (Feature[]) no.nordicsemi.android.support.v18.scanner.b.v(parcel, i25, Feature.CREATOR);
                            break;
                        case 11:
                            featureArr3 = (Feature[]) no.nordicsemi.android.support.v18.scanner.b.v(parcel, i25, Feature.CREATOR);
                            break;
                        case '\f':
                            zT = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i25);
                            break;
                        case '\r':
                            iB13 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i25);
                            break;
                        case 14:
                            zT2 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i25);
                            break;
                        case 15:
                            strT2 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i25);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR6);
                return new GetServiceRequest(iB10, iB11, iB12, strT, iBinderZ, scopeArr2, bundle, account2, featureArr2, featureArr3, zT, iB13, zT2, strT2);
            case 14:
                int iR7 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                String strT3 = null;
                int iB14 = 0;
                while (parcel.dataPosition() < iR7) {
                    int i26 = parcel.readInt();
                    char c11 = (char) i26;
                    if (c11 == 1) {
                        iB14 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i26);
                    } else if (c11 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i26);
                    } else {
                        strT3 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i26);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR7);
                return new Scope(iB14, strT3);
            case 15:
                int iR8 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB15 = 0;
                int iB16 = 0;
                Uri uri = null;
                int iB17 = 0;
                while (parcel.dataPosition() < iR8) {
                    int i27 = parcel.readInt();
                    char c12 = (char) i27;
                    if (c12 == 1) {
                        iB17 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i27);
                    } else if (c12 == 2) {
                        uri = (Uri) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i27, Uri.CREATOR);
                    } else if (c12 == 3) {
                        iB15 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i27);
                    } else if (c12 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i27);
                    } else {
                        iB16 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i27);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR8);
                return new WebImage(iB17, uri, iB15, iB16);
            case 16:
                int iR9 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                LocationRequest locationRequest = null;
                ArrayList arrayListW2 = null;
                boolean zT3 = false;
                boolean zT4 = false;
                boolean zT5 = false;
                boolean zT6 = false;
                long jD0 = Long.MAX_VALUE;
                while (parcel.dataPosition() < iR9) {
                    int i28 = parcel.readInt();
                    char c13 = (char) i28;
                    if (c13 == 1) {
                        locationRequest = (LocationRequest) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i28, LocationRequest.CREATOR);
                    } else if (c13 == 5) {
                        arrayListW2 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i28, ClientIdentity.CREATOR);
                    } else if (c13 == '\b') {
                        zT3 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i28);
                    } else if (c13 != '\t') {
                        switch (c13) {
                            case 11:
                                zT5 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i28);
                                break;
                            case '\f':
                                zT6 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i28);
                                break;
                            case '\r':
                                no.nordicsemi.android.support.v18.scanner.b.t(parcel, i28);
                                break;
                            case 14:
                                jD0 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i28);
                                break;
                            default:
                                no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i28);
                                break;
                        }
                    } else {
                        zT4 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i28);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR9);
                zzeg zzegVar = new zzeg();
                int i29 = locationRequest.f3694a;
                long j10 = locationRequest.f3695b;
                c3.m.a("intervalMillis must be greater than or equal to 0", j10 >= 0);
                if (i29 != 100 && i29 != 102 && i29 != 104) {
                    if (i29 == 105) {
                        i3 = 105;
                    } else {
                        i3 = i29;
                        z4 = false;
                    }
                    c3.m.b(z4, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i3));
                    j2 = locationRequest.f3696c;
                    if (j2 != -1 || j2 >= 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    c3.m.a("minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL", z6);
                    j5 = locationRequest.f3697d;
                    if (j5 >= 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    c3.m.a("maxUpdateDelayMillis must be greater than or equal to 0", z7);
                    j6 = locationRequest.f3698e;
                    if (j6 > 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    c3.m.a("durationMillis must be greater than 0", z8);
                    i6 = locationRequest.f;
                    if (i6 > 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    c3.m.a("maxUpdates must be greater than 0", z9);
                    f = locationRequest.f3699g;
                    if (f >= 0.0f) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    c3.m.a("minUpdateDistanceMeters must be greater than or equal to 0", z10);
                    z11 = locationRequest.f3700h;
                    j7 = locationRequest.f3701i;
                    if (j7 != -1 || j7 >= 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c3.m.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", z12);
                    i7 = locationRequest.f3702j;
                    if (i7 != 0) {
                        j8 = j7;
                        if (i7 != 1) {
                            if (i7 == 2) {
                                z13 = true;
                                i8 = 2;
                            } else {
                                i8 = i7;
                                z13 = false;
                            }
                        }
                        c3.m.b(z13, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i8));
                        i9 = locationRequest.f3703k;
                        if (i9 != 0 || i9 == 1) {
                            i10 = i9;
                            z14 = true;
                        } else if (i9 == 2) {
                            z14 = true;
                            i10 = 2;
                        } else {
                            i10 = i9;
                            z14 = false;
                        }
                        i11 = i7;
                        c3.m.b(z14, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i10));
                        z15 = locationRequest.f3704l;
                        workSource = locationRequest.m;
                        zzeVar = locationRequest.f3705n;
                        if (zzeVar == null && zzeVar.f != null) {
                            throw new IllegalArgumentException();
                        }
                        if (arrayListW2 != null) {
                            if (arrayListW2.isEmpty()) {
                                workSource3 = null;
                            } else {
                                workSource2 = new WorkSource();
                                size = arrayListW2.size();
                                i14 = 0;
                                while (i14 < size) {
                                    int i30 = i14 + 1;
                                    ClientIdentity clientIdentity = (ClientIdentity) arrayListW2.get(i14);
                                    int i31 = size;
                                    i15 = clientIdentity.f3432a;
                                    str = clientIdentity.f3433b;
                                    method = l3.b.f8940b;
                                    int i32 = i9;
                                    if (method != null) {
                                        if (str == null) {
                                            str = "";
                                        }
                                        zzeVar3 = zzeVar;
                                        String str2 = str;
                                        z19 = z11;
                                        try {
                                            method.invoke(workSource2, Integer.valueOf(i15), str2);
                                        } catch (Exception e7) {
                                            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e7);
                                        }
                                    } else {
                                        zzeVar3 = zzeVar;
                                        z19 = z11;
                                        method2 = l3.b.f8939a;
                                        if (method2 != null) {
                                            try {
                                                method2.invoke(workSource2, Integer.valueOf(i15));
                                            } catch (Exception e8) {
                                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e8);
                                            }
                                        }
                                    }
                                    size = i31;
                                    i14 = i30;
                                    z11 = z19;
                                    i9 = i32;
                                    zzeVar = zzeVar3;
                                }
                                workSource3 = workSource2;
                            }
                            i12 = i9;
                            zzeVar2 = zzeVar;
                            z16 = z11;
                            workSource = workSource3;
                        } else {
                            z15 = z15;
                            i12 = i9;
                            zzeVar2 = zzeVar;
                            z16 = z11;
                        }
                        if (zT3) {
                            i11 = 1;
                        }
                        if (zT4) {
                            i13 = 2;
                        } else {
                            i13 = i12;
                        }
                        if (zT5) {
                            z17 = true;
                        } else {
                            z17 = z15;
                        }
                        if (zT6) {
                            z16 = true;
                        }
                        if (jD0 != Long.MAX_VALUE) {
                            if (jD0 != -1 || jD0 >= 0) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            c3.m.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", z18);
                        } else {
                            jD0 = j8;
                        }
                        if (j2 == -1) {
                            jMin = j10;
                        } else if (i29 == 105) {
                            jMin = j2;
                        } else {
                            jMin = Math.min(j2, j10);
                        }
                        long jMax = Math.max(j5, j10);
                        if (jD0 == -1) {
                            j9 = j10;
                        } else {
                            j9 = jD0;
                        }
                        zzegVar.f3588a = new LocationRequest(i29, j10, jMin, jMax, Long.MAX_VALUE, j6, i6, f, z16, j9, i11, i13, z17, new WorkSource(workSource), zzeVar2);
                        return zzegVar;
                    }
                    j8 = j7;
                    i8 = i7;
                    z13 = true;
                    c3.m.b(z13, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i8));
                    i9 = locationRequest.f3703k;
                    if (i9 != 0) {
                        i10 = i9;
                        z14 = true;
                    } else {
                        i10 = i9;
                        z14 = true;
                    }
                    i11 = i7;
                    c3.m.b(z14, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i10));
                    z15 = locationRequest.f3704l;
                    workSource = locationRequest.m;
                    zzeVar = locationRequest.f3705n;
                    if (zzeVar == null) {
                    }
                    if (arrayListW2 != null) {
                        if (arrayListW2.isEmpty()) {
                            workSource3 = null;
                        } else {
                            workSource2 = new WorkSource();
                            size = arrayListW2.size();
                            i14 = 0;
                            while (i14 < size) {
                                int i33 = i14 + 1;
                                ClientIdentity clientIdentity2 = (ClientIdentity) arrayListW2.get(i14);
                                int i34 = size;
                                i15 = clientIdentity2.f3432a;
                                str = clientIdentity2.f3433b;
                                method = l3.b.f8940b;
                                int i35 = i9;
                                if (method != null) {
                                    if (str == null) {
                                        str = "";
                                    }
                                    zzeVar3 = zzeVar;
                                    String str3 = str;
                                    z19 = z11;
                                    method.invoke(workSource2, Integer.valueOf(i15), str3);
                                } else {
                                    zzeVar3 = zzeVar;
                                    z19 = z11;
                                    method2 = l3.b.f8939a;
                                    if (method2 != null) {
                                        method2.invoke(workSource2, Integer.valueOf(i15));
                                    }
                                }
                                size = i34;
                                i14 = i33;
                                z11 = z19;
                                i9 = i35;
                                zzeVar = zzeVar3;
                            }
                            workSource3 = workSource2;
                        }
                        i12 = i9;
                        zzeVar2 = zzeVar;
                        z16 = z11;
                        workSource = workSource3;
                    } else {
                        z15 = z15;
                        i12 = i9;
                        zzeVar2 = zzeVar;
                        z16 = z11;
                    }
                    if (zT3) {
                        i11 = 1;
                    }
                    if (zT4) {
                        i13 = 2;
                    } else {
                        i13 = i12;
                    }
                    if (zT5) {
                        z17 = true;
                    } else {
                        z17 = z15;
                    }
                    if (zT6) {
                        z16 = true;
                    }
                    if (jD0 != Long.MAX_VALUE) {
                        if (jD0 != -1) {
                            z18 = true;
                        } else {
                            z18 = true;
                        }
                        c3.m.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", z18);
                    } else {
                        jD0 = j8;
                    }
                    if (j2 == -1) {
                        jMin = j10;
                    } else if (i29 == 105) {
                        jMin = j2;
                    } else {
                        jMin = Math.min(j2, j10);
                    }
                    long jMax2 = Math.max(j5, j10);
                    if (jD0 == -1) {
                        j9 = j10;
                    } else {
                        j9 = jD0;
                    }
                    zzegVar.f3588a = new LocationRequest(i29, j10, jMin, jMax2, Long.MAX_VALUE, j6, i6, f, z16, j9, i11, i13, z17, new WorkSource(workSource), zzeVar2);
                    return zzegVar;
                }
                i3 = i29;
                z4 = true;
                c3.m.b(z4, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i3));
                j2 = locationRequest.f3696c;
                if (j2 != -1) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                c3.m.a("minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL", z6);
                j5 = locationRequest.f3697d;
                if (j5 >= 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                c3.m.a("maxUpdateDelayMillis must be greater than or equal to 0", z7);
                j6 = locationRequest.f3698e;
                if (j6 > 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                c3.m.a("durationMillis must be greater than 0", z8);
                i6 = locationRequest.f;
                if (i6 > 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                c3.m.a("maxUpdates must be greater than 0", z9);
                f = locationRequest.f3699g;
                if (f >= 0.0f) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                c3.m.a("minUpdateDistanceMeters must be greater than or equal to 0", z10);
                z11 = locationRequest.f3700h;
                j7 = locationRequest.f3701i;
                if (j7 != -1) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                c3.m.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", z12);
                i7 = locationRequest.f3702j;
                if (i7 != 0) {
                    j8 = j7;
                    if (i7 != 1) {
                        if (i7 == 2) {
                            z13 = true;
                            i8 = 2;
                        } else {
                            i8 = i7;
                            z13 = false;
                        }
                    }
                    c3.m.b(z13, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i8));
                    i9 = locationRequest.f3703k;
                    if (i9 != 0) {
                        i10 = i9;
                        z14 = true;
                    } else {
                        i10 = i9;
                        z14 = true;
                    }
                    i11 = i7;
                    c3.m.b(z14, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i10));
                    z15 = locationRequest.f3704l;
                    workSource = locationRequest.m;
                    zzeVar = locationRequest.f3705n;
                    if (zzeVar == null) {
                    }
                    if (arrayListW2 != null) {
                        if (arrayListW2.isEmpty()) {
                            workSource3 = null;
                        } else {
                            workSource2 = new WorkSource();
                            size = arrayListW2.size();
                            i14 = 0;
                            while (i14 < size) {
                                int i36 = i14 + 1;
                                ClientIdentity clientIdentity3 = (ClientIdentity) arrayListW2.get(i14);
                                int i37 = size;
                                i15 = clientIdentity3.f3432a;
                                str = clientIdentity3.f3433b;
                                method = l3.b.f8940b;
                                int i38 = i9;
                                if (method != null) {
                                    if (str == null) {
                                        str = "";
                                    }
                                    zzeVar3 = zzeVar;
                                    String str4 = str;
                                    z19 = z11;
                                    method.invoke(workSource2, Integer.valueOf(i15), str4);
                                } else {
                                    zzeVar3 = zzeVar;
                                    z19 = z11;
                                    method2 = l3.b.f8939a;
                                    if (method2 != null) {
                                        method2.invoke(workSource2, Integer.valueOf(i15));
                                    }
                                }
                                size = i37;
                                i14 = i36;
                                z11 = z19;
                                i9 = i38;
                                zzeVar = zzeVar3;
                            }
                            workSource3 = workSource2;
                        }
                        i12 = i9;
                        zzeVar2 = zzeVar;
                        z16 = z11;
                        workSource = workSource3;
                    } else {
                        z15 = z15;
                        i12 = i9;
                        zzeVar2 = zzeVar;
                        z16 = z11;
                    }
                    if (zT3) {
                        i11 = 1;
                    }
                    if (zT4) {
                        i13 = 2;
                    } else {
                        i13 = i12;
                    }
                    if (zT5) {
                        z17 = true;
                    } else {
                        z17 = z15;
                    }
                    if (zT6) {
                        z16 = true;
                    }
                    if (jD0 != Long.MAX_VALUE) {
                        if (jD0 != -1) {
                            z18 = true;
                        } else {
                            z18 = true;
                        }
                        c3.m.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", z18);
                    } else {
                        jD0 = j8;
                    }
                    if (j2 == -1) {
                        jMin = j10;
                    } else if (i29 == 105) {
                        jMin = j2;
                    } else {
                        jMin = Math.min(j2, j10);
                    }
                    long jMax3 = Math.max(j5, j10);
                    if (jD0 == -1) {
                        j9 = j10;
                    } else {
                        j9 = jD0;
                    }
                    zzegVar.f3588a = new LocationRequest(i29, j10, jMin, jMax3, Long.MAX_VALUE, j6, i6, f, z16, j9, i11, i13, z17, new WorkSource(workSource), zzeVar2);
                    return zzegVar;
                }
                j8 = j7;
                i8 = i7;
                z13 = true;
                c3.m.b(z13, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i8));
                i9 = locationRequest.f3703k;
                if (i9 != 0) {
                    i10 = i9;
                    z14 = true;
                } else {
                    i10 = i9;
                    z14 = true;
                }
                i11 = i7;
                c3.m.b(z14, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i10));
                z15 = locationRequest.f3704l;
                workSource = locationRequest.m;
                zzeVar = locationRequest.f3705n;
                if (zzeVar == null) {
                }
                if (arrayListW2 != null) {
                    if (arrayListW2.isEmpty()) {
                        workSource3 = null;
                    } else {
                        workSource2 = new WorkSource();
                        size = arrayListW2.size();
                        i14 = 0;
                        while (i14 < size) {
                            int i39 = i14 + 1;
                            ClientIdentity clientIdentity4 = (ClientIdentity) arrayListW2.get(i14);
                            int i310 = size;
                            i15 = clientIdentity4.f3432a;
                            str = clientIdentity4.f3433b;
                            method = l3.b.f8940b;
                            int i311 = i9;
                            if (method != null) {
                                if (str == null) {
                                    str = "";
                                }
                                zzeVar3 = zzeVar;
                                String str5 = str;
                                z19 = z11;
                                method.invoke(workSource2, Integer.valueOf(i15), str5);
                            } else {
                                zzeVar3 = zzeVar;
                                z19 = z11;
                                method2 = l3.b.f8939a;
                                if (method2 != null) {
                                    method2.invoke(workSource2, Integer.valueOf(i15));
                                }
                            }
                            size = i310;
                            i14 = i39;
                            z11 = z19;
                            i9 = i311;
                            zzeVar = zzeVar3;
                        }
                        workSource3 = workSource2;
                    }
                    i12 = i9;
                    zzeVar2 = zzeVar;
                    z16 = z11;
                    workSource = workSource3;
                } else {
                    z15 = z15;
                    i12 = i9;
                    zzeVar2 = zzeVar;
                    z16 = z11;
                }
                if (zT3) {
                    i11 = 1;
                }
                if (zT4) {
                    i13 = 2;
                } else {
                    i13 = i12;
                }
                if (zT5) {
                    z17 = true;
                } else {
                    z17 = z15;
                }
                if (zT6) {
                    z16 = true;
                }
                if (jD0 != Long.MAX_VALUE) {
                    if (jD0 != -1) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    c3.m.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", z18);
                } else {
                    jD0 = j8;
                }
                if (j2 == -1) {
                    jMin = j10;
                } else if (i29 == 105) {
                    jMin = j2;
                } else {
                    jMin = Math.min(j2, j10);
                }
                long jMax4 = Math.max(j5, j10);
                if (jD0 == -1) {
                    j9 = j10;
                } else {
                    j9 = jD0;
                }
                zzegVar.f3588a = new LocationRequest(i29, j10, jMin, jMax4, Long.MAX_VALUE, j6, i6, f, z16, j9, i11, i13, z17, new WorkSource(workSource), zzeVar2);
                return zzegVar;
            case 17:
                int iR10 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB18 = -1;
                double dV = 0.0d;
                double dV2 = 0.0d;
                String strT4 = null;
                int iB19 = 0;
                short s4 = 0;
                float fW = 0.0f;
                long jD1 = 0;
                int iB20 = 0;
                while (parcel.dataPosition() < iR10) {
                    int i40 = parcel.readInt();
                    switch ((char) i40) {
                        case 1:
                            strT4 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i40);
                            break;
                        case 2:
                            jD1 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i40);
                            break;
                        case 3:
                            no.nordicsemi.android.support.v18.scanner.b.w0(parcel, i40, 4);
                            s4 = (short) parcel.readInt();
                            break;
                        case 4:
                            dV = no.nordicsemi.android.support.v18.scanner.b.V(parcel, i40);
                            break;
                        case 5:
                            dV2 = no.nordicsemi.android.support.v18.scanner.b.V(parcel, i40);
                            break;
                        case 6:
                            fW = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i40);
                            break;
                        case 7:
                            iB19 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i40);
                            break;
                        case '\b':
                            iB20 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i40);
                            break;
                        case '\t':
                            iB18 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i40);
                            break;
                        default:
                            no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i40);
                            break;
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR10);
                return new zzek(strT4, iB19, s4, dV, dV2, fW, jD1, iB20, iB18);
            case 18:
                int iR11 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB21 = 0;
                String strT5 = null;
                String strT6 = null;
                String strT7 = null;
                ArrayList arrayListW3 = null;
                zze zzeVar4 = null;
                while (parcel.dataPosition() < iR11) {
                    int i41 = parcel.readInt();
                    char c14 = (char) i41;
                    if (c14 == 1) {
                        iB21 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i41);
                    } else if (c14 == 3) {
                        strT5 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i41);
                    } else if (c14 == 4) {
                        strT6 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i41);
                    } else if (c14 == 6) {
                        strT7 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i41);
                    } else if (c14 == 7) {
                        zzeVar4 = (zze) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i41, zze.CREATOR);
                    } else if (c14 != '\b') {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i41);
                    } else {
                        arrayListW3 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i41, Feature.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR11);
                return new zze(iB21, strT5, strT6, strT7, arrayListW3, zzeVar4);
            case 19:
                int iR12 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB22 = 1;
                IBinder iBinderZ2 = null;
                IBinder iBinderZ3 = null;
                zzh zzhVar = null;
                while (parcel.dataPosition() < iR12) {
                    int i42 = parcel.readInt();
                    char c15 = (char) i42;
                    if (c15 == 1) {
                        iB22 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i42);
                    } else if (c15 == 2) {
                        zzhVar = (zzh) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i42, zzh.CREATOR);
                    } else if (c15 == 3) {
                        iBinderZ2 = no.nordicsemi.android.support.v18.scanner.b.Z(parcel, i42);
                    } else if (c15 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i42);
                    } else {
                        iBinderZ3 = no.nordicsemi.android.support.v18.scanner.b.Z(parcel, i42);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR12);
                return new zzj(iB22, zzhVar, iBinderZ2, iBinderZ3);
            case 20:
                int i43 = parcel.readInt();
                ParcelableSparseBooleanArray parcelableSparseBooleanArray = new ParcelableSparseBooleanArray(i43);
                int[] iArr = new int[i43];
                boolean[] zArr = new boolean[i43];
                parcel.readIntArray(iArr);
                parcel.readBooleanArray(zArr);
                for (int i44 = 0; i44 < i43; i44++) {
                    parcelableSparseBooleanArray.put(iArr[i44], zArr[i44]);
                }
                return parcelableSparseBooleanArray;
            case 21:
                int iR13 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB23 = 0;
                boolean zT7 = false;
                while (parcel.dataPosition() < iR13) {
                    int i45 = parcel.readInt();
                    char c16 = (char) i45;
                    if (c16 == 1) {
                        zT7 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i45);
                    } else if (c16 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i45);
                    } else {
                        iB23 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i45);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR13);
                return new ModuleAvailabilityResponse(iB23, zT7);
            case 22:
                int iR14 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                boolean zT8 = false;
                int iB24 = 0;
                while (parcel.dataPosition() < iR14) {
                    int i46 = parcel.readInt();
                    char c17 = (char) i46;
                    if (c17 == 1) {
                        iB24 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i46);
                    } else if (c17 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i46);
                    } else {
                        zT8 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i46);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR14);
                return new ModuleInstallResponse(iB24, zT8);
            case 23:
                int iR15 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                String strT8 = null;
                String strT9 = null;
                ArrayList arrayListW4 = null;
                boolean zT9 = false;
                while (parcel.dataPosition() < iR15) {
                    int i47 = parcel.readInt();
                    char c18 = (char) i47;
                    if (c18 == 1) {
                        arrayListW4 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i47, Feature.CREATOR);
                    } else if (c18 == 2) {
                        zT9 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i47);
                    } else if (c18 == 3) {
                        strT8 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i47);
                    } else if (c18 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i47);
                    } else {
                        strT9 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i47);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR15);
                return new ApiFeatureRequest(arrayListW4, zT9, strT8, strT9);
            case 24:
                int iR16 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                StringToIntConverter stringToIntConverter = null;
                int iB25 = 0;
                while (parcel.dataPosition() < iR16) {
                    int i48 = parcel.readInt();
                    char c19 = (char) i48;
                    if (c19 == 1) {
                        iB25 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i48);
                    } else if (c19 != 2) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i48);
                    } else {
                        stringToIntConverter = (StringToIntConverter) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i48, StringToIntConverter.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR16);
                return new zaa(iB25, stringToIntConverter);
            case 25:
                int iR17 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                int iB26 = 0;
                String strT10 = null;
                int iB27 = 0;
                while (parcel.dataPosition() < iR17) {
                    int i49 = parcel.readInt();
                    char c20 = (char) i49;
                    if (c20 == 1) {
                        iB27 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i49);
                    } else if (c20 == 2) {
                        strT10 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i49);
                    } else if (c20 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i49);
                    } else {
                        iB26 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i49);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR17);
                return new zac(iB27, strT10, iB26);
            case 26:
                int iR18 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                String strT11 = null;
                ArrayList arrayListW5 = null;
                int iB28 = 0;
                while (parcel.dataPosition() < iR18) {
                    int i50 = parcel.readInt();
                    char c21 = (char) i50;
                    if (c21 == 1) {
                        iB28 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i50);
                    } else if (c21 == 2) {
                        arrayListW5 = no.nordicsemi.android.support.v18.scanner.b.w(parcel, i50, zal.CREATOR);
                    } else if (c21 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i50);
                    } else {
                        strT11 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i50);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR18);
                return new zan(iB28, strT11, arrayListW5);
            case 27:
                int iR19 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                Parcel parcel2 = null;
                zan zanVar = null;
                int iB29 = 0;
                while (parcel.dataPosition() < iR19) {
                    int i51 = parcel.readInt();
                    char c22 = (char) i51;
                    if (c22 == 1) {
                        iB29 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i51);
                    } else if (c22 == 2) {
                        int iE1 = no.nordicsemi.android.support.v18.scanner.b.e0(parcel, i51);
                        int iDataPosition2 = parcel.dataPosition();
                        if (iE1 == 0) {
                            parcel2 = null;
                        } else {
                            Parcel parcelObtain = Parcel.obtain();
                            parcelObtain.appendFrom(parcel, iDataPosition2, iE1);
                            parcel.setDataPosition(iDataPosition2 + iE1);
                            parcel2 = parcelObtain;
                        }
                    } else if (c22 != 3) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i51);
                    } else {
                        zanVar = (zan) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i51, zan.CREATOR);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR19);
                return new SafeParcelResponse(iB29, parcel2, zanVar);
            default:
                return new ScanResult(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f1540a) {
            case 0:
                return new ObservableParcelable[i3];
            case 1:
                return new ActivityResult[i3];
            case 2:
                return new ObservableBoolean[i3];
            case 3:
                return new ObservableChar[i3];
            case 4:
                return new ObservableFloat[i3];
            case 5:
                return new ObservableLong[i3];
            case 6:
                return new ResultReceiver[i3];
            case 7:
                return new DataHolder[i3];
            case 8:
                return new TelemetryData[i3];
            case 9:
                return new zat[i3];
            case 10:
                return new zax[i3];
            case 11:
                return new zzak[i3];
            case 12:
                return new zzk[i3];
            case 13:
                return new GetServiceRequest[i3];
            case 14:
                return new Scope[i3];
            case 15:
                return new WebImage[i3];
            case 16:
                return new zzeg[i3];
            case 17:
                return new zzek[i3];
            case 18:
                return new zze[i3];
            case 19:
                return new zzj[i3];
            case 20:
                return new ParcelableSparseBooleanArray[i3];
            case 21:
                return new ModuleAvailabilityResponse[i3];
            case 22:
                return new ModuleInstallResponse[i3];
            case 23:
                return new ApiFeatureRequest[i3];
            case 24:
                return new zaa[i3];
            case 25:
                return new zac[i3];
            case 26:
                return new zan[i3];
            case 27:
                return new SafeParcelResponse[i3];
            default:
                return new ScanResult[i3];
        }
    }
}
