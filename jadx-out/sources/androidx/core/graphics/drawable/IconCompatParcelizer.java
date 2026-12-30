package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import o1.a;
import o1.b;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i3 = iconCompat.f1457a;
        if (aVar.e(1)) {
            i3 = ((b) aVar).f9385e.readInt();
        }
        iconCompat.f1457a = i3;
        byte[] bArr = iconCompat.f1459c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f9385e;
            int i6 = parcel.readInt();
            if (i6 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i6];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f1459c = bArr;
        iconCompat.f1460d = aVar.f(iconCompat.f1460d, 3);
        int i7 = iconCompat.f1461e;
        if (aVar.e(4)) {
            i7 = ((b) aVar).f9385e.readInt();
        }
        iconCompat.f1461e = i7;
        int i8 = iconCompat.f;
        if (aVar.e(5)) {
            i8 = ((b) aVar).f9385e.readInt();
        }
        iconCompat.f = i8;
        iconCompat.f1462g = (ColorStateList) aVar.f(iconCompat.f1462g, 6);
        String string = iconCompat.f1464i;
        if (aVar.e(7)) {
            string = ((b) aVar).f9385e.readString();
        }
        iconCompat.f1464i = string;
        String string2 = iconCompat.f1465j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).f9385e.readString();
        }
        iconCompat.f1465j = string2;
        iconCompat.f1463h = PorterDuff.Mode.valueOf(iconCompat.f1464i);
        switch (iconCompat.f1457a) {
            case -1:
                Parcelable parcelable = iconCompat.f1460d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f1458b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f1460d;
                if (parcelable2 != null) {
                    iconCompat.f1458b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f1459c;
                iconCompat.f1458b = bArr3;
                iconCompat.f1457a = 3;
                iconCompat.f1461e = 0;
                iconCompat.f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f1459c, Charset.forName("UTF-16"));
                iconCompat.f1458b = str;
                if (iconCompat.f1457a == 2 && iconCompat.f1465j == null) {
                    iconCompat.f1465j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f1458b = iconCompat.f1459c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f1464i = iconCompat.f1463h.name();
        switch (iconCompat.f1457a) {
            case -1:
                iconCompat.f1460d = (Parcelable) iconCompat.f1458b;
                break;
            case 1:
            case 5:
                iconCompat.f1460d = (Parcelable) iconCompat.f1458b;
                break;
            case 2:
                iconCompat.f1459c = ((String) iconCompat.f1458b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f1459c = (byte[]) iconCompat.f1458b;
                break;
            case 4:
            case 6:
                iconCompat.f1459c = iconCompat.f1458b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i3 = iconCompat.f1457a;
        if (-1 != i3) {
            aVar.h(1);
            ((b) aVar).f9385e.writeInt(i3);
        }
        byte[] bArr = iconCompat.f1459c;
        if (bArr != null) {
            aVar.h(2);
            Parcel parcel = ((b) aVar).f9385e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f1460d;
        if (parcelable != null) {
            aVar.h(3);
            ((b) aVar).f9385e.writeParcelable(parcelable, 0);
        }
        int i6 = iconCompat.f1461e;
        if (i6 != 0) {
            aVar.h(4);
            ((b) aVar).f9385e.writeInt(i6);
        }
        int i7 = iconCompat.f;
        if (i7 != 0) {
            aVar.h(5);
            ((b) aVar).f9385e.writeInt(i7);
        }
        ColorStateList colorStateList = iconCompat.f1462g;
        if (colorStateList != null) {
            aVar.h(6);
            ((b) aVar).f9385e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f1464i;
        if (str != null) {
            aVar.h(7);
            ((b) aVar).f9385e.writeString(str);
        }
        String str2 = iconCompat.f1465j;
        if (str2 != null) {
            aVar.h(8);
            ((b) aVar).f9385e.writeString(str2);
        }
    }
}
