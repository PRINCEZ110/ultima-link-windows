package v4;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class d extends m2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f10643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextPaint f10644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ m2.a f10645j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f10646k;

    public d(e eVar, Context context, TextPaint textPaint, m2.a aVar) {
        this.f10646k = eVar;
        this.f10643h = context;
        this.f10644i = textPaint;
        this.f10645j = aVar;
    }

    @Override // m2.a
    public final void H(int i3) {
        this.f10645j.H(i3);
    }

    @Override // m2.a
    public final void I(Typeface typeface, boolean z4) {
        this.f10646k.g(this.f10643h, this.f10644i, typeface);
        this.f10645j.I(typeface, z4);
    }
}
