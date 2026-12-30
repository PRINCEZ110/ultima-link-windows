package y;

import a3.n;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f10786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10790e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10794j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f10795k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f10796l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10798o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f10799p;

    public e() {
        super(-2, -2);
        this.f10787b = false;
        this.f10788c = 0;
        this.f10789d = 0;
        this.f10790e = -1;
        this.f = -1;
        this.f10791g = 0;
        this.f10792h = 0;
        this.f10799p = new Rect();
    }

    public final boolean a(int i3) {
        if (i3 == 0) {
            return this.m;
        }
        if (i3 != 1) {
            return false;
        }
        return this.f10797n;
    }

    public e(Context context, AttributeSet attributeSet) {
        b bVar;
        super(context, attributeSet);
        this.f10787b = false;
        this.f10788c = 0;
        this.f10789d = 0;
        this.f10790e = -1;
        this.f = -1;
        this.f10791g = 0;
        this.f10792h = 0;
        this.f10799p = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x.a.f10754b);
        this.f10788c = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f10789d = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f10790e = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.f10791g = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f10792h = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.f10787b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f1418t;
            if (TextUtils.isEmpty(string)) {
                bVar = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f1418t;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f1420v;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f1419u);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    bVar = (b) constructor.newInstance(context, attributeSet);
                } catch (Exception e7) {
                    throw new RuntimeException(n.h("Could not inflate Behavior subclass ", string), e7);
                }
            }
            this.f10786a = bVar;
        }
        typedArrayObtainStyledAttributes.recycle();
        b bVar2 = this.f10786a;
        if (bVar2 != null) {
            bVar2.c(this);
        }
    }

    public e(e eVar) {
        super((ViewGroup.MarginLayoutParams) eVar);
        this.f10787b = false;
        this.f10788c = 0;
        this.f10789d = 0;
        this.f10790e = -1;
        this.f = -1;
        this.f10791g = 0;
        this.f10792h = 0;
        this.f10799p = new Rect();
    }

    public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f10787b = false;
        this.f10788c = 0;
        this.f10789d = 0;
        this.f10790e = -1;
        this.f = -1;
        this.f10791g = 0;
        this.f10792h = 0;
        this.f10799p = new Rect();
    }

    public e(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f10787b = false;
        this.f10788c = 0;
        this.f10789d = 0;
        this.f10790e = -1;
        this.f = -1;
        this.f10791g = 0;
        this.f10792h = 0;
        this.f10799p = new Rect();
    }
}
