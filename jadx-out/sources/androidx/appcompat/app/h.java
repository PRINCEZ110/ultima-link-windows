package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.yscoco.kanha.R;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AlertController$RecycleListView f343e;
    public Button f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Button f344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Button f345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public NestedScrollView f346i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f347j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f348k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f349l;
    public TextView m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f350n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ListAdapter f351o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f353q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f354r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f355s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f356t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f357u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final f f358v;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f352p = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c f359w = new c(0, this);

    public h(Context context, j jVar, Window window) {
        this.f339a = context;
        this.f340b = jVar;
        this.f341c = window;
        f fVar = new f();
        fVar.f297b = new WeakReference(jVar);
        this.f358v = fVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, e.a.f, R.attr.alertDialogStyle, 0);
        this.f353q = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f354r = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f355s = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.f356t = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.f357u = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        jVar.b().g(1);
    }

    public static ViewGroup a(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }
}
