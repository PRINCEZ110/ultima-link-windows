package com.github.gzuliyujiang.wheelpicker.entity;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class DateEntity implements Serializable {
    private int day;
    private int month;
    private int year;

    public static DateEntity d(int i3, int i6, int i7) {
        DateEntity dateEntity = new DateEntity();
        dateEntity.year = i3;
        dateEntity.month = i6;
        dateEntity.day = i7;
        return dateEntity;
    }

    public final int a() {
        return this.day;
    }

    public final int b() {
        return this.month;
    }

    public final int c() {
        return this.year;
    }

    public final long e() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, this.year);
        calendar.set(2, this.month - 1);
        calendar.set(5, this.day);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            DateEntity dateEntity = (DateEntity) obj;
            if (this.year == dateEntity.year && this.month == dateEntity.month && this.day == dateEntity.day) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.year), Integer.valueOf(this.month), Integer.valueOf(this.day));
    }

    public final String toString() {
        return this.year + "-" + this.month + "-" + this.day;
    }
}
