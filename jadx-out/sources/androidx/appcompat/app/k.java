package androidx.appcompat.app;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class k implements h1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f378b;

    public k(h1.d dVar) {
        this.f377a = 1;
        this.f378b = new LinkedHashSet();
        dVar.c("androidx.savedstate.Restarter", this);
    }

    @Override // h1.c
    public final Bundle saveState() {
        switch (this.f377a) {
            case 0:
                Bundle bundle = new Bundle();
                ((AppCompatActivity) this.f378b).getDelegate().getClass();
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                bundle2.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) this.f378b));
                return bundle2;
        }
    }

    public k(AppCompatActivity appCompatActivity) {
        this.f377a = 0;
        this.f378b = appCompatActivity;
    }
}
