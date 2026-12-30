package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CompositeDateValidator implements CalendarConstraints.DateValidator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f4239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f4237c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f4238d = new e();
    public static final Parcelable.Creator<CompositeDateValidator> CREATOR = new f();

    public CompositeDateValidator(ArrayList arrayList, g gVar) {
        this.f4240b = arrayList;
        this.f4239a = gVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompositeDateValidator)) {
            return false;
        }
        CompositeDateValidator compositeDateValidator = (CompositeDateValidator) obj;
        return this.f4240b.equals(compositeDateValidator.f4240b) && this.f4239a.getId() == compositeDateValidator.f4239a.getId();
    }

    public final int hashCode() {
        return this.f4240b.hashCode();
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    public final boolean q(long j2) {
        return this.f4239a.a(this.f4240b, j2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeList(this.f4240b);
        parcel.writeInt(this.f4239a.getId());
    }
}
