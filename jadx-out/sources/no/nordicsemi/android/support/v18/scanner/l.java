package no.nordicsemi.android.support.v18.scanner;

import a3.n;
import android.os.ParcelUuid;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f9343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray f9344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f9345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9346e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f9347g;

    public l(ArrayList arrayList, SparseArray sparseArray, HashMap map, int i3, int i6, String str, byte[] bArr) {
        this.f9343b = arrayList;
        this.f9344c = sparseArray;
        this.f9345d = map;
        this.f = str;
        this.f9342a = i3;
        this.f9346e = i6;
        this.f9347g = bArr;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Code duplicated, block: B:38:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:6:0x000f, B:8:0x0012, B:11:0x001e, B:17:0x0034, B:45:0x00c0, B:19:0x003a, B:20:0x003e, B:22:0x004d, B:23:0x0052, B:25:0x005a, B:26:0x005f, B:28:0x0066, B:29:0x006b, B:30:0x006f, B:32:0x0079, B:34:0x0090, B:35:0x0095, B:41:0x00a3, B:43:0x00b8, B:44:0x00bd, B:46:0x00c5), top: B:50:0x000f }] */
    public static l a(byte[] bArr) {
        ArrayList arrayList = null;
        if (bArr == null) {
            return null;
        }
        String str = null;
        int i3 = -1;
        byte b3 = -2147483648;
        int i6 = 0;
        SparseArray sparseArray = null;
        HashMap map = null;
        while (i6 < bArr.length) {
            try {
                int i7 = i6 + 1;
                int i8 = bArr[i6] & 255;
                if (i8 == 0) {
                    return new l(arrayList, sparseArray, map, i3, b3, str, bArr);
                }
                int i9 = i8 - 1;
                int i10 = i6 + 2;
                int i11 = bArr[i7] & 255;
                int i12 = 2;
                if (i11 == 22) {
                    if (i11 == 32) {
                        i12 = 4;
                    } else if (i11 == 33) {
                        i12 = 16;
                    }
                    byte[] bArr2 = new byte[i12];
                    System.arraycopy(bArr, i10, bArr2, 0, i12);
                    ParcelUuid parcelUuidA = h.a(bArr2);
                    int i13 = i9 - i12;
                    byte[] bArr3 = new byte[i13];
                    System.arraycopy(bArr, i10 + i12, bArr3, 0, i13);
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(parcelUuidA, bArr3);
                } else if (i11 == 255) {
                    int i14 = ((bArr[i6 + 3] & 255) << 8) + (bArr[i10] & 255);
                    int i15 = i8 - 3;
                    byte[] bArr4 = new byte[i15];
                    System.arraycopy(bArr, i6 + 4, bArr4, 0, i15);
                    if (sparseArray == null) {
                        sparseArray = new SparseArray();
                    }
                    sparseArray.put(i14, bArr4);
                } else if (i11 != 32 && i11 != 33) {
                    switch (i11) {
                        case 1:
                            i3 = bArr[i10] & 255;
                            break;
                        case 2:
                        case 3:
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            b(bArr, i10, i9, 2, arrayList);
                            break;
                        case 4:
                        case 5:
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            b(bArr, i10, i9, 4, arrayList);
                            break;
                        case 6:
                        case 7:
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            b(bArr, i10, i9, 16, arrayList);
                            break;
                        case 8:
                        case 9:
                            byte[] bArr5 = new byte[i9];
                            System.arraycopy(bArr, i10, bArr5, 0, i9);
                            str = new String(bArr5);
                            break;
                        case 10:
                            b3 = bArr[i10];
                            break;
                    }
                } else {
                    if (i11 == 32) {
                        i12 = 4;
                    } else if (i11 == 33) {
                        i12 = 16;
                    }
                    byte[] bArr6 = new byte[i12];
                    System.arraycopy(bArr, i10, bArr6, 0, i12);
                    ParcelUuid parcelUuidA2 = h.a(bArr6);
                    int i16 = i9 - i12;
                    byte[] bArr7 = new byte[i16];
                    System.arraycopy(bArr, i10 + i12, bArr7, 0, i16);
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(parcelUuidA2, bArr7);
                }
                i6 = i10 + i9;
            } catch (Exception unused) {
                Log.e("ScanRecord", "unable to parse scan record: " + Arrays.toString(bArr));
                return new l(null, null, null, -1, Integer.MIN_VALUE, null, bArr);
            }
        }
        return new l(arrayList, sparseArray, map, i3, b3, str, bArr);
    }

    public static void b(byte[] bArr, int i3, int i6, int i7, ArrayList arrayList) {
        while (i6 > 0) {
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArr, i3, bArr2, 0, i7);
            arrayList.add(h.a(bArr2));
            i6 -= i7;
            i3 += i7;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f9347g, ((l) obj).f9347g);
    }

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder("ScanRecord [advertiseFlags=");
        sb.append(this.f9342a);
        sb.append(", serviceUuids=");
        sb.append(this.f9343b);
        sb.append(", manufacturerSpecificData=");
        String string2 = "{}";
        SparseArray sparseArray = this.f9344c;
        if (sparseArray == null) {
            string = "null";
        } else if (sparseArray.size() == 0) {
            string = "{}";
        } else {
            StringBuilder sb2 = new StringBuilder("{");
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                sb2.append(sparseArray.keyAt(i3));
                sb2.append("=");
                sb2.append(Arrays.toString((byte[]) sparseArray.valueAt(i3)));
            }
            sb2.append('}');
            string = sb2.toString();
        }
        sb.append(string);
        sb.append(", serviceData=");
        Map map = this.f9345d;
        if (map == null) {
            string2 = "null";
        } else if (!map.isEmpty()) {
            StringBuilder sb3 = new StringBuilder("{");
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Object key = ((Map.Entry) it.next()).getKey();
                sb3.append(key);
                sb3.append("=");
                sb3.append(Arrays.toString((byte[]) map.get(key)));
                if (it.hasNext()) {
                    sb3.append(", ");
                }
            }
            sb3.append('}');
            string2 = sb3.toString();
        }
        sb.append(string2);
        sb.append(", txPowerLevel=");
        sb.append(this.f9346e);
        sb.append(", deviceName=");
        return n.m(sb, this.f, "]");
    }
}
