package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import o1.a;
import o1.b;
import o1.c;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarG = remoteActionCompat.f1446a;
        boolean z4 = true;
        if (aVar.e(1)) {
            cVarG = aVar.g();
        }
        remoteActionCompat.f1446a = (IconCompat) cVarG;
        CharSequence charSequence = remoteActionCompat.f1447b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f9385e);
        }
        remoteActionCompat.f1447b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f1448c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f9385e);
        }
        remoteActionCompat.f1448c = charSequence2;
        remoteActionCompat.f1449d = (PendingIntent) aVar.f(remoteActionCompat.f1449d, 4);
        boolean z6 = remoteActionCompat.f1450e;
        if (aVar.e(5)) {
            z6 = ((b) aVar).f9385e.readInt() != 0;
        }
        remoteActionCompat.f1450e = z6;
        boolean z7 = remoteActionCompat.f;
        if (!aVar.e(6)) {
            z4 = z7;
        } else if (((b) aVar).f9385e.readInt() == 0) {
            z4 = false;
        }
        remoteActionCompat.f = z4;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f1446a;
        aVar.h(1);
        aVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f1447b;
        aVar.h(2);
        Parcel parcel = ((b) aVar).f9385e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f1448c;
        aVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f1449d;
        aVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z4 = remoteActionCompat.f1450e;
        aVar.h(5);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z6 = remoteActionCompat.f;
        aVar.h(6);
        parcel.writeInt(z6 ? 1 : 0);
    }
}
