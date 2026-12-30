package o0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f9361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9362c;

    public a(int i3, h hVar, int i6) {
        this.f9360a = i3;
        this.f9361b = hVar;
        this.f9362c = i6;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f9360a);
        this.f9361b.f9378a.performAction(this.f9362c, bundle);
    }
}
