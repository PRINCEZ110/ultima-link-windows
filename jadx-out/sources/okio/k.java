package okio;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class k extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteString[] f9647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f9648b;

    public k(ByteString[] byteStringArr, int[] iArr) {
        this.f9647a = byteStringArr;
        this.f9648b = iArr;
    }

    public static void a(long j2, d dVar, int i3, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        int i8;
        int i9;
        int i10;
        ArrayList arrayList3;
        long j5;
        int i11;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i6 >= i7) {
            throw new AssertionError();
        }
        for (int i12 = i6; i12 < i7; i12++) {
            if (((ByteString) arrayList4.get(i12)).l() < i3) {
                throw new AssertionError();
            }
        }
        ByteString byteString = (ByteString) arrayList.get(i6);
        ByteString byteString2 = (ByteString) arrayList4.get(i7 - 1);
        if (i3 == byteString.l()) {
            int iIntValue = ((Integer) arrayList5.get(i6)).intValue();
            int i13 = i6 + 1;
            ByteString byteString3 = (ByteString) arrayList4.get(i13);
            i8 = i13;
            i9 = iIntValue;
            byteString = byteString3;
        } else {
            i8 = i6;
            i9 = -1;
        }
        if (byteString.f(i3) == byteString2.f(i3)) {
            int iMin = Math.min(byteString.l(), byteString2.l());
            int i14 = 0;
            for (int i15 = i3; i15 < iMin && byteString.f(i15) == byteString2.f(i15); i15++) {
                i14++;
            }
            long j6 = j2 + ((long) ((int) (dVar.f9635b / 4))) + 2 + ((long) i14) + 1;
            dVar.T(-i14);
            dVar.T(i9);
            int i16 = i3;
            while (true) {
                i10 = i3 + i14;
                if (i16 >= i10) {
                    break;
                }
                dVar.T(byteString.f(i16) & 255);
                i16++;
            }
            if (i8 + 1 == i7) {
                if (i10 != ((ByteString) arrayList4.get(i8)).l()) {
                    throw new AssertionError();
                }
                dVar.T(((Integer) arrayList5.get(i8)).intValue());
                return;
            } else {
                d dVar2 = new d();
                dVar.T((int) ((((long) ((int) (dVar2.f9635b / 4))) + j6) * (-1)));
                a(j6, dVar2, i10, arrayList4, i8, i7, arrayList5);
                dVar.f(dVar2.f9635b, dVar2);
                return;
            }
        }
        int i17 = 1;
        for (int i18 = i8 + 1; i18 < i7; i18++) {
            if (((ByteString) arrayList4.get(i18 - 1)).f(i3) != ((ByteString) arrayList4.get(i18)).f(i3)) {
                i17++;
            }
        }
        long j7 = j2 + ((long) ((int) (dVar.f9635b / 4))) + 2 + ((long) (i17 * 2));
        dVar.T(i17);
        dVar.T(i9);
        for (int i19 = i8; i19 < i7; i19++) {
            byte bF = ((ByteString) arrayList4.get(i19)).f(i3);
            if (i19 == i8 || bF != ((ByteString) arrayList4.get(i19 - 1)).f(i3)) {
                dVar.T(bF & 255);
            }
        }
        d dVar3 = new d();
        int i20 = i8;
        while (i20 < i7) {
            byte bF2 = ((ByteString) arrayList4.get(i20)).f(i3);
            int i21 = i20 + 1;
            int i22 = i21;
            while (true) {
                if (i22 >= i7) {
                    i22 = i7;
                    break;
                } else if (bF2 != ((ByteString) arrayList4.get(i22)).f(i3)) {
                    break;
                } else {
                    i22++;
                }
            }
            if (i21 == i22 && i3 + 1 == ((ByteString) arrayList4.get(i20)).l()) {
                dVar.T(((Integer) arrayList5.get(i20)).intValue());
                arrayList3 = arrayList5;
                j5 = j7;
                i11 = i22;
            } else {
                dVar.T((int) ((((long) ((int) (dVar3.f9635b / 4))) + j7) * (-1)));
                arrayList3 = arrayList5;
                j5 = j7;
                i11 = i22;
                a(j5, dVar3, i3 + 1, arrayList, i20, i11, arrayList3);
                arrayList4 = arrayList;
            }
            j7 = j5;
            i20 = i11;
            arrayList5 = arrayList3;
        }
        dVar.f(dVar3.f9635b, dVar3);
    }

    public static k b(ByteString... byteStringArr) {
        if (byteStringArr.length == 0) {
            return new k(new ByteString[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(byteStringArr));
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(-1);
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            arrayList2.set(Collections.binarySearch(arrayList, byteStringArr[i6]), Integer.valueOf(i6));
        }
        if (((ByteString) arrayList.get(0)).l() == 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i7 = 0;
        while (i7 < arrayList.size()) {
            ByteString byteString = (ByteString) arrayList.get(i7);
            int i8 = i7 + 1;
            int i9 = i8;
            while (i9 < arrayList.size()) {
                ByteString byteString2 = (ByteString) arrayList.get(i9);
                byteString2.getClass();
                if (!byteString2.k(byteString, byteString.l())) {
                    break;
                }
                if (byteString2.l() == byteString.l()) {
                    throw new IllegalArgumentException("duplicate option: " + byteString2);
                }
                if (((Integer) arrayList2.get(i9)).intValue() > ((Integer) arrayList2.get(i7)).intValue()) {
                    arrayList.remove(i9);
                    arrayList2.remove(i9);
                } else {
                    i9++;
                }
            }
            i7 = i8;
        }
        d dVar = new d();
        a(0L, dVar, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i10 = (int) (dVar.f9635b / 4);
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = dVar.readInt();
        }
        if (dVar.m()) {
            return new k((ByteString[]) byteStringArr.clone(), iArr);
        }
        throw new AssertionError();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        return this.f9647a[i3];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9647a.length;
    }
}
