package com.github.gzuliyujiang.wheelpicker.entity;

import a3.n;
import java.io.Serializable;
import java.util.Locale;
import java.util.Objects;
import v2.b;

/* JADX INFO: loaded from: classes.dex */
public class SexEntity implements b, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f3281a = Locale.getDefault().getDisplayLanguage().contains("中文");
    private String english;
    private String id;
    private String name;

    @Override // v2.b
    public final String a() {
        return f3281a ? this.name : this.english;
    }

    public final String b() {
        return this.id;
    }

    public final void c(String str) {
        this.english = str;
    }

    public final void d(String str) {
        this.id = str;
    }

    public final void e(String str) {
        this.name = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SexEntity sexEntity = (SexEntity) obj;
        return Objects.equals(this.id, sexEntity.id) || Objects.equals(this.name, sexEntity.name) || Objects.equals(this.english, sexEntity.english);
    }

    public final int hashCode() {
        return Objects.hash(this.id, this.name, this.english);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SexEntity{id='");
        sb.append(this.id);
        sb.append("', name='");
        sb.append(this.name);
        sb.append("', english");
        return n.m(sb, this.english, "'}");
    }
}
