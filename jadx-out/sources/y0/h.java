package y0;

import android.widget.TextView;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10817a;

    public int a() {
        SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f10817a;
        return Math.max(0, (sideSheetBehavior.m - sideSheetBehavior.f4756l) - sideSheetBehavior.f4757n);
    }

    public h(TextView textView) {
        this.f10817a = new g(textView);
    }
}
