package androidx.lifecycle;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements h1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1.d f1929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f1931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k5.a f1932d;

    public j0(h1.d dVar, final ComponentActivity componentActivity) {
        s5.d.e(dVar, "savedStateRegistry");
        this.f1929a = dVar;
        this.f1932d = kotlin.a.a(new r5.a() { // from class: androidx.lifecycle.SavedStateHandlesProvider$viewModel$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // r5.a
            public final Object a() {
                return i0.d(componentActivity);
            }
        });
    }

    public final void a() {
        if (this.f1930b) {
            return;
        }
        this.f1931c = this.f1929a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        this.f1930b = true;
    }

    @Override // h1.c
    public final Bundle saveState() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1931c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((k0) this.f1932d.getValue()).f1933a.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleSaveState = ((h0) entry.getValue()).f1925e.saveState();
            if (!s5.d.a(bundleSaveState, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleSaveState);
            }
        }
        this.f1930b = false;
        return bundle;
    }
}
