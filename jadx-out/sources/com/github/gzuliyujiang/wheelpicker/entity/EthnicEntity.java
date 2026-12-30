package com.github.gzuliyujiang.wheelpicker.entity;

import a3.n;
import java.io.Serializable;
import java.util.Locale;
import java.util.Objects;
import v2.b;

/* JADX INFO: loaded from: classes.dex */
public class EthnicEntity implements b, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f3279a = Locale.getDefault().getDisplayLanguage().contains("中文");
    private String code;
    private String name;
    private String spelling;

    @Override // v2.b
    public final String a() {
        return f3279a ? this.name : this.spelling;
    }

    public final void b(String str) {
        this.code = str;
    }

    public final void c(String str) {
        this.name = str;
    }

    public final void d(String str) {
        this.spelling = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EthnicEntity ethnicEntity = (EthnicEntity) obj;
        return Objects.equals(this.code, ethnicEntity.code) || Objects.equals(this.name, ethnicEntity.name) || Objects.equals(this.spelling, ethnicEntity.spelling);
    }

    public final int hashCode() {
        return Objects.hash(this.code, this.name, this.spelling);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EthnicEntity{code='");
        sb.append(this.code);
        sb.append("', name='");
        sb.append(this.name);
        sb.append("', spelling='");
        return n.m(sb, this.spelling, "'}");
    }
}
