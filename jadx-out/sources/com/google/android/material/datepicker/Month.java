package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new u(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f4259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4263e;
    public final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4264g;

    public Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarC = e0.c(calendar);
        this.f4259a = calendarC;
        this.f4260b = calendarC.get(2);
        this.f4261c = calendarC.get(1);
        this.f4262d = calendarC.getMaximum(7);
        this.f4263e = calendarC.getActualMaximum(5);
        this.f = calendarC.getTimeInMillis();
    }

    public static Month a(int i3, int i6) {
        Calendar calendarG = e0.g(null);
        calendarG.set(1, i3);
        calendarG.set(2, i6);
        return new Month(calendarG);
    }

    public static Month c(long j2) {
        Calendar calendarG = e0.g(null);
        calendarG.setTimeInMillis(j2);
        return new Month(calendarG);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Month month) {
        return this.f4259a.compareTo(month.f4259a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        if (this.f4264g == null) {
            this.f4264g = e0.b("yMMMM", Locale.getDefault()).format(new Date(this.f4259a.getTimeInMillis()));
        }
        return this.f4264g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f4260b == month.f4260b && this.f4261c == month.f4261c;
    }

    public final int f(Month month) {
        if (!(this.f4259a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (month.f4260b - this.f4260b) + ((month.f4261c - this.f4261c) * 12);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4260b), Integer.valueOf(this.f4261c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f4261c);
        parcel.writeInt(this.f4260b);
    }
}
