package com.tencent.bugly.proguard;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements Serializable {
    public abstract void a(h hVar);

    public abstract void a(i iVar);

    public abstract void a(StringBuilder sb, int i3);

    public String toString() {
        StringBuilder sb = new StringBuilder();
        a(sb, 0);
        return sb.toString();
    }
}
