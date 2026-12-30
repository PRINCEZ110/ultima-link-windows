package p4;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2.c f9829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FloatingActionButton f9830b;

    public g(FloatingActionButton floatingActionButton, a2.c cVar) {
        this.f9830b = floatingActionButton;
        this.f9829a = cVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof g) && ((g) obj).f9829a.equals(this.f9829a);
    }

    public final int hashCode() {
        return this.f9829a.hashCode();
    }
}
