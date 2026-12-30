package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.SparseArray;
import androidx.databinding.n;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import l3.a;
import no.nordicsemi.android.support.v18.scanner.b;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new n(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Parcel f3522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zan f3524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3525e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3526g;

    public SafeParcelResponse(int i3, Parcel parcel, zan zanVar) {
        this.f3521a = i3;
        m.d(parcel);
        this.f3522b = parcel;
        this.f3523c = 2;
        this.f3524d = zanVar;
        this.f3525e = zanVar == null ? null : zanVar.f3535c;
        this.f = 2;
    }

    public static void k(StringBuilder sb, Map map, Parcel parcel) {
        BigInteger bigInteger;
        Parcel parcelObtain;
        BigInteger[] bigIntegerArr;
        long[] jArrCreateLongArray;
        float[] fArrCreateFloatArray;
        double[] dArrCreateDoubleArray;
        BigDecimal[] bigDecimalArr;
        boolean[] zArrCreateBooleanArray;
        String[] strArrCreateStringArray;
        Parcel[] parcelArr;
        BigInteger bigInteger2;
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse$Field) entry.getValue()).f3516g, entry);
        }
        sb.append('{');
        int iR0 = b.r0(parcel);
        boolean z4 = false;
        while (parcel.dataPosition() < iR0) {
            int i3 = parcel.readInt();
            Map.Entry entry2 = (Map.Entry) sparseArray.get((char) i3);
            if (entry2 != null) {
                if (z4) {
                    sb.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse$Field fastJsonResponse$Field = (FastJsonResponse$Field) entry2.getValue();
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                StringToIntConverter stringToIntConverter = fastJsonResponse$Field.f3520k;
                String str2 = fastJsonResponse$Field.f3518i;
                int i6 = fastJsonResponse$Field.f3514d;
                if (stringToIntConverter != null) {
                    switch (i6) {
                        case 0:
                            o(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.h(fastJsonResponse$Field, Integer.valueOf(b.b0(parcel, i3))));
                            break;
                        case 1:
                            int iE0 = b.e0(parcel, i3);
                            int iDataPosition = parcel.dataPosition();
                            if (iE0 == 0) {
                                bigInteger2 = null;
                            } else {
                                byte[] bArrCreateByteArray = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition + iE0);
                                bigInteger2 = new BigInteger(bArrCreateByteArray);
                            }
                            o(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.h(fastJsonResponse$Field, bigInteger2));
                            break;
                        case 2:
                            o(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.h(fastJsonResponse$Field, Long.valueOf(b.d0(parcel, i3))));
                            break;
                        case 3:
                            o(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.h(fastJsonResponse$Field, Float.valueOf(b.W(parcel, i3))));
                            break;
                        case 4:
                            o(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.h(fastJsonResponse$Field, Double.valueOf(b.V(parcel, i3))));
                            break;
                        case 5:
                            o(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.h(fastJsonResponse$Field, b.n(parcel, i3)));
                            break;
                        case 6:
                            o(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.h(fastJsonResponse$Field, Boolean.valueOf(b.T(parcel, i3))));
                            break;
                        case 7:
                            o(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.h(fastJsonResponse$Field, b.t(parcel, i3)));
                            break;
                        case 8:
                        case 9:
                            o(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.h(fastJsonResponse$Field, b.p(parcel, i3)));
                            break;
                        case 10:
                            Bundle bundleO = b.o(parcel, i3);
                            HashMap map2 = new HashMap();
                            for (String str3 : bundleO.keySet()) {
                                String string = bundleO.getString(str3);
                                m.d(string);
                                map2.put(str3, string);
                            }
                            o(sb, fastJsonResponse$Field, FastSafeParcelableJsonResponse.h(fastJsonResponse$Field, map2));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            throw new IllegalArgumentException(a3.n.e(i6, "Unknown field out type = "));
                    }
                } else if (fastJsonResponse$Field.f3515e) {
                    sb.append("[");
                    switch (i6) {
                        case 0:
                            int[] iArrR = b.r(parcel, i3);
                            int length = iArrR.length;
                            for (int i7 = 0; i7 < length; i7++) {
                                if (i7 != 0) {
                                    sb.append(",");
                                }
                                sb.append(iArrR[i7]);
                            }
                            break;
                        case 1:
                            int iE1 = b.e0(parcel, i3);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iE1 == 0) {
                                bigIntegerArr = null;
                            } else {
                                int i8 = parcel.readInt();
                                bigIntegerArr = new BigInteger[i8];
                                for (int i9 = 0; i9 < i8; i9++) {
                                    bigIntegerArr[i9] = new BigInteger(parcel.createByteArray());
                                }
                                parcel.setDataPosition(iDataPosition2 + iE1);
                            }
                            int length2 = bigIntegerArr.length;
                            for (int i10 = 0; i10 < length2; i10++) {
                                if (i10 != 0) {
                                    sb.append(",");
                                }
                                sb.append(bigIntegerArr[i10]);
                            }
                            break;
                        case 2:
                            int iE2 = b.e0(parcel, i3);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iE2 == 0) {
                                jArrCreateLongArray = null;
                            } else {
                                jArrCreateLongArray = parcel.createLongArray();
                                parcel.setDataPosition(iDataPosition3 + iE2);
                            }
                            int length3 = jArrCreateLongArray.length;
                            for (int i11 = 0; i11 < length3; i11++) {
                                if (i11 != 0) {
                                    sb.append(",");
                                }
                                sb.append(jArrCreateLongArray[i11]);
                            }
                            break;
                        case 3:
                            int iE3 = b.e0(parcel, i3);
                            int iDataPosition4 = parcel.dataPosition();
                            if (iE3 == 0) {
                                fArrCreateFloatArray = null;
                            } else {
                                fArrCreateFloatArray = parcel.createFloatArray();
                                parcel.setDataPosition(iDataPosition4 + iE3);
                            }
                            int length4 = fArrCreateFloatArray.length;
                            for (int i12 = 0; i12 < length4; i12++) {
                                if (i12 != 0) {
                                    sb.append(",");
                                }
                                sb.append(fArrCreateFloatArray[i12]);
                            }
                            break;
                        case 4:
                            int iE4 = b.e0(parcel, i3);
                            int iDataPosition5 = parcel.dataPosition();
                            if (iE4 == 0) {
                                dArrCreateDoubleArray = null;
                            } else {
                                dArrCreateDoubleArray = parcel.createDoubleArray();
                                parcel.setDataPosition(iDataPosition5 + iE4);
                            }
                            int length5 = dArrCreateDoubleArray.length;
                            for (int i13 = 0; i13 < length5; i13++) {
                                if (i13 != 0) {
                                    sb.append(",");
                                }
                                sb.append(dArrCreateDoubleArray[i13]);
                            }
                            break;
                        case 5:
                            int iE5 = b.e0(parcel, i3);
                            int iDataPosition6 = parcel.dataPosition();
                            if (iE5 == 0) {
                                bigDecimalArr = null;
                            } else {
                                int i14 = parcel.readInt();
                                bigDecimalArr = new BigDecimal[i14];
                                for (int i15 = 0; i15 < i14; i15++) {
                                    bigDecimalArr[i15] = new BigDecimal(new BigInteger(parcel.createByteArray()), parcel.readInt());
                                }
                                parcel.setDataPosition(iDataPosition6 + iE5);
                            }
                            int length6 = bigDecimalArr.length;
                            for (int i16 = 0; i16 < length6; i16++) {
                                if (i16 != 0) {
                                    sb.append(",");
                                }
                                sb.append(bigDecimalArr[i16]);
                            }
                            break;
                        case 6:
                            int iE6 = b.e0(parcel, i3);
                            int iDataPosition7 = parcel.dataPosition();
                            if (iE6 == 0) {
                                zArrCreateBooleanArray = null;
                            } else {
                                zArrCreateBooleanArray = parcel.createBooleanArray();
                                parcel.setDataPosition(iDataPosition7 + iE6);
                            }
                            int length7 = zArrCreateBooleanArray.length;
                            for (int i17 = 0; i17 < length7; i17++) {
                                if (i17 != 0) {
                                    sb.append(",");
                                }
                                sb.append(zArrCreateBooleanArray[i17]);
                            }
                            break;
                        case 7:
                            int iE7 = b.e0(parcel, i3);
                            int iDataPosition8 = parcel.dataPosition();
                            if (iE7 == 0) {
                                strArrCreateStringArray = null;
                            } else {
                                strArrCreateStringArray = parcel.createStringArray();
                                parcel.setDataPosition(iDataPosition8 + iE7);
                            }
                            int length8 = strArrCreateStringArray.length;
                            for (int i18 = 0; i18 < length8; i18++) {
                                if (i18 != 0) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(strArrCreateStringArray[i18]);
                                sb.append("\"");
                            }
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            int iE8 = b.e0(parcel, i3);
                            int iDataPosition9 = parcel.dataPosition();
                            if (iE8 == 0) {
                                parcelArr = null;
                            } else {
                                int i19 = parcel.readInt();
                                Parcel[] parcelArr2 = new Parcel[i19];
                                for (int i20 = 0; i20 < i19; i20++) {
                                    int i21 = parcel.readInt();
                                    if (i21 != 0) {
                                        int iDataPosition10 = parcel.dataPosition();
                                        Parcel parcelObtain2 = Parcel.obtain();
                                        parcelObtain2.appendFrom(parcel, iDataPosition10, i21);
                                        parcelArr2[i20] = parcelObtain2;
                                        parcel.setDataPosition(iDataPosition10 + i21);
                                    } else {
                                        parcelArr2[i20] = null;
                                    }
                                }
                                parcel.setDataPosition(iDataPosition9 + iE8);
                                parcelArr = parcelArr2;
                            }
                            int length9 = parcelArr.length;
                            for (int i22 = 0; i22 < length9; i22++) {
                                if (i22 > 0) {
                                    sb.append(",");
                                }
                                parcelArr[i22].setDataPosition(0);
                                m.d(str2);
                                m.d(fastJsonResponse$Field.f3519j);
                                Map map3 = (Map) fastJsonResponse$Field.f3519j.f3534b.get(str2);
                                m.d(map3);
                                k(sb, map3, parcelArr[i22]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb.append("]");
                } else {
                    switch (i6) {
                        case 0:
                            sb.append(b.b0(parcel, i3));
                            break;
                        case 1:
                            int iE9 = b.e0(parcel, i3);
                            int iDataPosition11 = parcel.dataPosition();
                            if (iE9 == 0) {
                                bigInteger = null;
                            } else {
                                byte[] bArrCreateByteArray2 = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition11 + iE9);
                                bigInteger = new BigInteger(bArrCreateByteArray2);
                            }
                            sb.append(bigInteger);
                            break;
                        case 2:
                            sb.append(b.d0(parcel, i3));
                            break;
                        case 3:
                            sb.append(b.W(parcel, i3));
                            break;
                        case 4:
                            sb.append(b.V(parcel, i3));
                            break;
                        case 5:
                            sb.append(b.n(parcel, i3));
                            break;
                        case 6:
                            sb.append(b.T(parcel, i3));
                            break;
                        case 7:
                            String strT = b.t(parcel, i3);
                            sb.append("\"");
                            sb.append(a.a(strT));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] bArrP = b.p(parcel, i3);
                            sb.append("\"");
                            sb.append(bArrP == null ? null : Base64.encodeToString(bArrP, 0));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] bArrP2 = b.p(parcel, i3);
                            sb.append("\"");
                            sb.append(bArrP2 == null ? null : Base64.encodeToString(bArrP2, 10));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle bundleO2 = b.o(parcel, i3);
                            Set<String> setKeySet = bundleO2.keySet();
                            sb.append("{");
                            boolean z6 = true;
                            for (String str4 : setKeySet) {
                                if (!z6) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(str4);
                                sb.append("\":\"");
                                sb.append(a.a(bundleO2.getString(str4)));
                                sb.append("\"");
                                z6 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            int iE10 = b.e0(parcel, i3);
                            int iDataPosition12 = parcel.dataPosition();
                            if (iE10 == 0) {
                                parcelObtain = null;
                            } else {
                                parcelObtain = Parcel.obtain();
                                parcelObtain.appendFrom(parcel, iDataPosition12, iE10);
                                parcel.setDataPosition(iDataPosition12 + iE10);
                            }
                            parcelObtain.setDataPosition(0);
                            m.d(str2);
                            m.d(fastJsonResponse$Field.f3519j);
                            Map map4 = (Map) fastJsonResponse$Field.f3519j.f3534b.get(str2);
                            m.d(map4);
                            k(sb, map4, parcelObtain);
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out");
                    }
                }
                z4 = true;
            }
        }
        if (parcel.dataPosition() != iR0) {
            throw new SafeParcelReader$ParseException(a3.n.e(iR0, "Overread allowed size end="), parcel);
        }
        sb.append('}');
    }

    public static final void l(StringBuilder sb, int i3, Object obj) {
        switch (i3) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                m.d(obj);
                sb.append(a.a(obj.toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                byte[] bArr = (byte[]) obj;
                sb.append(bArr != null ? Base64.encodeToString(bArr, 0) : null);
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                byte[] bArr2 = (byte[]) obj;
                sb.append(bArr2 != null ? Base64.encodeToString(bArr2, 10) : null);
                sb.append("\"");
                return;
            case 10:
                m.d(obj);
                b.s0(sb, (HashMap) obj);
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException(a3.n.e(i3, "Unknown type = "));
        }
    }

    public static final void o(StringBuilder sb, FastJsonResponse$Field fastJsonResponse$Field, Object obj) {
        boolean z4 = fastJsonResponse$Field.f3513c;
        int i3 = fastJsonResponse$Field.f3512b;
        if (!z4) {
            l(sb, i3, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (i6 != 0) {
                sb.append(",");
            }
            l(sb, i3, arrayList.get(i6));
        }
        sb.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final Map a() {
        zan zanVar = this.f3524d;
        if (zanVar == null) {
            return null;
        }
        String str = this.f3525e;
        m.d(str);
        return (Map) zanVar.f3534b.get(str);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final Object e() {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final boolean g() {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final Parcel j() {
        int i3 = this.f;
        Parcel parcel = this.f3522b;
        if (i3 != 0) {
            if (i3 != 1) {
                return parcel;
            }
            e.V(parcel, this.f3526g);
            this.f = 2;
            return parcel;
        }
        int iT = e.T(parcel, 20293);
        this.f3526g = iT;
        e.V(parcel, iT);
        this.f = 2;
        return parcel;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final String toString() {
        zan zanVar = this.f3524d;
        m.e(zanVar, "Cannot convert to JSON on client side.");
        Parcel parcelJ = j();
        parcelJ.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        String str = this.f3525e;
        m.d(str);
        Map map = (Map) zanVar.f3534b.get(str);
        m.d(map);
        k(sb, map, parcelJ);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 1, 4);
        parcel.writeInt(this.f3521a);
        Parcel parcelJ = j();
        if (parcelJ != null) {
            int iT2 = e.T(parcel, 2);
            parcel.appendFrom(parcelJ, 0, parcelJ.dataSize());
            e.V(parcel, iT2);
        }
        e.O(parcel, 3, this.f3523c != 0 ? this.f3524d : null, i3);
        e.V(parcel, iT);
    }
}
