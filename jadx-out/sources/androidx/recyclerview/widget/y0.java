package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2318b;

    public void a(s1 s1Var) {
        View view = s1Var.itemView;
        this.f2317a = view.getLeft();
        this.f2318b = view.getTop();
        view.getRight();
        view.getBottom();
    }
}
