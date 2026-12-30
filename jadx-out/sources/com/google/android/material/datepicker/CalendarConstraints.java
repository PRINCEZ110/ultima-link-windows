package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Month f4231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Month f4232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DateValidator f4233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Month f4234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4235e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4236g;

    public interface DateValidator extends Parcelable {
        boolean q(long j2);
    }

    public CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i3) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.f4231a = month;
        this.f4232b = month2;
        this.f4234d = month3;
        this.f4235e = i3;
        this.f4233c = dateValidator;
        if (month3 != null && month.f4259a.compareTo(month3.f4259a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.f4259a.compareTo(month2.f4259a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i3 < 0 || i3 > e0.g(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f4236g = month.f(month2) + 1;
        this.f = (month2.f4261c - month.f4261c) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f4231a.equals(calendarConstraints.f4231a) && this.f4232b.equals(calendarConstraints.f4232b) && m0.b.a(this.f4234d, calendarConstraints.f4234d) && this.f4235e == calendarConstraints.f4235e && this.f4233c.equals(calendarConstraints.f4233c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4231a, this.f4232b, this.f4234d, Integer.valueOf(this.f4235e), this.f4233c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f4231a, 0);
        parcel.writeParcelable(this.f4232b, 0);
        parcel.writeParcelable(this.f4234d, 0);
        parcel.writeParcelable(this.f4233c, 0);
        parcel.writeInt(this.f4235e);
    }
}
