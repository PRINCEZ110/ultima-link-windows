package com.github.gzuliyujiang.wheelpicker;

import com.github.gzuliyujiang.wheelpicker.entity.DateEntity;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class BirthdayPicker extends DatePicker {
    @Override // com.github.gzuliyujiang.dialog.BaseDialog
    public final void d() {
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1);
        int i6 = calendar.get(2) + 1;
        int i7 = calendar.get(5);
        DateEntity.d(i3 - 100, 1, 1);
        DateEntity.d(i3, i6, i7);
        throw null;
    }
}
