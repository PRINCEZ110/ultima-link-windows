package com.umeng.analytics.pro;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<al> f6976b = new ArrayList<>();

    public ak(String str) {
        this.f6975a = "";
        this.f6975a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a();
    }

    private void a() {
        try {
            if (!this.f6975a.contains(",")) {
                String str = this.f6975a;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                String strTrim = str.trim();
                if (this.f6976b != null) {
                    this.f6976b.add(new al(strTrim));
                    return;
                }
                return;
            }
            for (String str2 : this.f6975a.split(",")) {
                if (!TextUtils.isEmpty(str2)) {
                    String strTrim2 = str2.trim();
                    if (this.f6976b != null) {
                        this.f6976b.add(new al(strTrim2));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i3) {
        try {
            ArrayList<al> arrayList = this.f6976b;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    al alVar = this.f6976b.get(i6);
                    if (alVar != null && alVar.a(i3)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
