package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Objects;
import n3.d;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class PinConfig extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PinConfig> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Glyph f3843c;

    public static class Glyph extends AbstractSafeParcelable {
        public static final Parcelable.Creator<Glyph> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public t4.b f3845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3847d;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Glyph)) {
                return false;
            }
            Glyph glyph = (Glyph) obj;
            t4.b bVar = glyph.f3845b;
            if (this.f3846c != glyph.f3846c || !Objects.equals(this.f3844a, glyph.f3844a) || this.f3847d != glyph.f3847d) {
                return false;
            }
            t4.b bVar2 = this.f3845b;
            if ((bVar2 == null && bVar != null) || (bVar2 != null && bVar == null)) {
                return false;
            }
            if (bVar2 == null || bVar == null) {
                return true;
            }
            return Objects.equals(d.h((n3.b) bVar2.f10355a), d.h((n3.b) bVar.f10355a));
        }

        public final int hashCode() {
            return Objects.hash(this.f3844a, this.f3845b, Integer.valueOf(this.f3846c));
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            int iT = e.T(parcel, 20293);
            e.P(parcel, 2, this.f3844a);
            t4.b bVar = this.f3845b;
            e.L(parcel, 3, bVar == null ? null : ((n3.b) bVar.f10355a).asBinder());
            int i6 = this.f3846c;
            e.X(parcel, 4, 4);
            parcel.writeInt(i6);
            int i7 = this.f3847d;
            e.X(parcel, 5, 4);
            parcel.writeInt(i7);
            e.V(parcel, iT);
        }
    }

    public PinConfig(int i3, int i6, Glyph glyph) {
        this.f3841a = i3;
        this.f3842b = i6;
        this.f3843c = glyph;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        e.X(parcel, 2, 4);
        parcel.writeInt(this.f3841a);
        e.X(parcel, 3, 4);
        parcel.writeInt(this.f3842b);
        e.O(parcel, 4, this.f3843c, i3);
        e.V(parcel, iT);
    }
}
