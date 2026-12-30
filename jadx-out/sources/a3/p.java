package a3;

import com.google.android.gms.common.Feature;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Feature f136b;

    public /* synthetic */ p(a aVar, Feature feature) {
        this.f135a = aVar;
        this.f136b = feature;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof p)) {
            p pVar = (p) obj;
            if (c3.m.g(this.f135a, pVar.f135a) && c3.m.g(this.f136b, pVar.f136b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f135a, this.f136b});
    }

    public final String toString() {
        a0.u uVar = new a0.u(this);
        uVar.l(this.f135a, "key");
        uVar.l(this.f136b, "feature");
        return uVar.toString();
    }
}
