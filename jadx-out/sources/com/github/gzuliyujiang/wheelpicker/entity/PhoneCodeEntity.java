package com.github.gzuliyujiang.wheelpicker.entity;

import a3.n;
import java.io.Serializable;
import java.util.Locale;
import java.util.Objects;
import v2.b;

/* JADX INFO: loaded from: classes.dex */
public class PhoneCodeEntity implements b, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f3280a = Locale.getDefault().getDisplayLanguage().contains("中文");
    private String code;
    private String english;
    private String name;

    @Override // v2.b
    public final String a() {
        return f3280a ? this.name : this.english;
    }

    public final void b(String str) {
        this.code = str;
    }

    public final void c(String str) {
        this.english = str;
    }

    public final void d(String str) {
        this.name = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PhoneCodeEntity phoneCodeEntity = (PhoneCodeEntity) obj;
        return Objects.equals(this.code, phoneCodeEntity.code) || Objects.equals(this.name, phoneCodeEntity.name) || Objects.equals(this.english, phoneCodeEntity.english);
    }

    public final int hashCode() {
        return Objects.hash(this.code, this.name, this.english);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhoneCodeEntity{code='");
        sb.append(this.code);
        sb.append("', name='");
        sb.append(this.name);
        sb.append("', english");
        return n.m(sb, this.english, "'}");
    }
}
