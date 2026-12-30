package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.databinding.n;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.yscoco.lib.util.LicenseUtil;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new n(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f3420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f3421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CursorWindow[] f3422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3423e;
    public final Bundle f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f3424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3425h = false;

    static {
        new ArrayList();
        new HashMap();
    }

    public DataHolder(int i3, String[] strArr, CursorWindow[] cursorWindowArr, int i6, Bundle bundle) {
        this.f3419a = i3;
        this.f3420b = strArr;
        this.f3422d = cursorWindowArr;
        this.f3423e = i6;
        this.f = bundle;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            try {
                if (!this.f3425h) {
                    this.f3425h = true;
                    int i3 = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.f3422d;
                        if (i3 >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i3].close();
                        i3++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void finalize() throws Throwable {
        boolean z4;
        try {
            if (this.f3422d.length > 0) {
                synchronized (this) {
                    z4 = this.f3425h;
                }
                if (!z4) {
                    close();
                    Log.e("DataBuffer", "Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: " + toString() + ")");
                }
            }
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        String[] strArr = this.f3420b;
        if (strArr != null) {
            int iT2 = e.T(parcel, 1);
            parcel.writeStringArray(strArr);
            e.V(parcel, iT2);
        }
        e.R(parcel, 2, this.f3422d, i3);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3423e);
        e.J(parcel, 4, this.f);
        e.X(parcel, LicenseUtil.VALIDATE_LINE, 4);
        parcel.writeInt(this.f3419a);
        e.V(parcel, iT);
        if ((i3 & 1) != 0) {
            close();
        }
    }
}
