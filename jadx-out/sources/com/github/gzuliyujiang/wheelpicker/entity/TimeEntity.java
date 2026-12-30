package com.github.gzuliyujiang.wheelpicker.entity;

import java.io.Serializable;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class TimeEntity implements Serializable {
    private int hour;
    private int minute;
    private int second;

    public static TimeEntity d(int i3, int i6, int i7) {
        TimeEntity timeEntity = new TimeEntity();
        timeEntity.hour = i3;
        timeEntity.minute = i6;
        timeEntity.second = i7;
        return timeEntity;
    }

    public final int a() {
        return this.hour;
    }

    public final int b() {
        return this.minute;
    }

    public final int c() {
        return this.second;
    }

    public final long e() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, this.hour);
        calendar.set(12, this.minute);
        calendar.set(13, this.second);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public final String toString() {
        return this.hour + ":" + this.minute + ":" + this.second;
    }
}
