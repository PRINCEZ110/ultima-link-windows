package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f1906b;

    public c(Method method, int i3) {
        this.f1905a = i3;
        this.f1906b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f1905a == cVar.f1905a && this.f1906b.getName().equals(cVar.f1906b.getName());
    }

    public final int hashCode() {
        return this.f1906b.getName().hashCode() + (this.f1905a * 31);
    }
}
