package androidx.activity;

import android.os.Bundle;
import androidx.lifecycle.h0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements h1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f224b;

    public /* synthetic */ b(int i3, Object obj) {
        this.f223a = i3;
        this.f224b = obj;
    }

    @Override // h1.c
    public final Bundle saveState() {
        switch (this.f223a) {
            case 0:
                return ComponentActivity.b((ComponentActivity) this.f224b);
            default:
                return h0.a((h0) this.f224b);
        }
    }
}
