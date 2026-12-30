package com.umeng.analytics.pro;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6977a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6981e = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6980d = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6979c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6978b = -1;

    public al(String str) {
        this.f6977a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a();
    }

    private void a() {
        try {
            if (!this.f6977a.contains("-")) {
                this.f6980d = Integer.valueOf(this.f6977a).intValue();
                this.f6981e = false;
                return;
            }
            String[] strArrSplit = this.f6977a.split("-");
            if (strArrSplit.length == 2) {
                this.f6978b = Integer.valueOf(strArrSplit[0]).intValue();
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
                this.f6979c = iIntValue;
                if (this.f6978b < 1) {
                    this.f6978b = 1;
                }
                if (iIntValue > 24) {
                    this.f6979c = 24;
                }
            }
            this.f6981e = true;
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i3) {
        int i6;
        if (this.f6981e) {
            int i7 = this.f6978b;
            return i7 != -1 && (i6 = this.f6979c) != -1 && i3 >= i7 && i3 <= i6;
        }
        int i8 = this.f6980d;
        return i8 != -1 && i3 == i8;
    }
}
