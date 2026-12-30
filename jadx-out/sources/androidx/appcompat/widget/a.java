package androidx.appcompat.widget;

import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class a implements n0.i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f725c;

    public a(FloatingActionButton floatingActionButton) {
        this.f723a = false;
        this.f724b = 0;
        this.f725c = floatingActionButton;
    }

    @Override // n0.i1
    public void a() {
        if (this.f723a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f725c;
        actionBarContextView.f = null;
        super/*android.view.View*/.setVisibility(this.f724b);
    }

    @Override // n0.i1
    public void b(View view) {
        this.f723a = true;
    }

    @Override // n0.i1
    public void c() {
        super/*android.view.View*/.setVisibility(0);
        this.f723a = false;
    }

    public a(ActionBarContextView actionBarContextView) {
        this.f725c = actionBarContextView;
        this.f723a = false;
    }
}
