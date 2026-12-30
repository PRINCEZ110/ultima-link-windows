package com.github.gzuliyujiang.wheelpicker.entity;

import java.io.Serializable;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class DatimeEntity implements Serializable {
    private DateEntity date;
    private TimeEntity time;

    public static DatimeEntity c() {
        DatimeEntity datimeEntity = new DatimeEntity();
        Calendar calendar = Calendar.getInstance();
        datimeEntity.date = DateEntity.d(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
        Calendar calendar2 = Calendar.getInstance();
        datimeEntity.time = TimeEntity.d(calendar2.get(11), calendar2.get(12), calendar2.get(13));
        return datimeEntity;
    }

    public static DatimeEntity d(int i3) {
        DatimeEntity datimeEntityC = c();
        Calendar calendar = Calendar.getInstance();
        calendar.add(1, i3);
        datimeEntityC.date = DateEntity.d(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
        return datimeEntityC;
    }

    public final DateEntity a() {
        return this.date;
    }

    public final TimeEntity b() {
        return this.time;
    }

    public final String toString() {
        return this.date.toString() + " " + this.time.toString();
    }
}
