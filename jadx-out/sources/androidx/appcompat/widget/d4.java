package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WindowManager.LayoutParams f762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f763e;
    public final int[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f764g;

    public d4(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f762d = layoutParams;
        this.f763e = new Rect();
        this.f = new int[2];
        this.f764g = new int[2];
        this.f759a = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f760b = viewInflate;
        this.f761c = (TextView) viewInflate.findViewById(R.id.message);
        layoutParams.setTitle(d4.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }
}
