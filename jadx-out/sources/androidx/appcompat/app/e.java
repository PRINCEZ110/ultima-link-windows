package androidx.appcompat.app;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContextThemeWrapper f287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LayoutInflater f288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f291e;
    public j.l f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public DialogInterface.OnClickListener f293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f295j = -1;

    public e(ContextThemeWrapper contextThemeWrapper) {
        this.f287a = contextThemeWrapper;
        this.f288b = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
    }
}
