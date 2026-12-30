package l2;

import a3.n;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class a implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LayoutInflater.Factory2 f8929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutInflater.Factory f8930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f8931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f8932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f8933e;
    public int[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f8934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f8935h;

    public static void a(LayoutInflater layoutInflater) {
        LayoutInflater.Factory2 factory2 = layoutInflater.getFactory2();
        if (factory2 instanceof a) {
            return;
        }
        LayoutInflater.Factory factory = layoutInflater.getFactory();
        a aVar = new a();
        aVar.f8931c = null;
        aVar.f8932d = null;
        aVar.f8933e = null;
        aVar.f = null;
        aVar.f8929a = factory2;
        aVar.f8930b = factory;
        if (factory2 == null) {
            layoutInflater.setFactory2(aVar);
            return;
        }
        try {
            com.bytedance.tools.codelocator.utils.a.a(LayoutInflater.class, "mFactory2").set(layoutInflater, aVar);
        } catch (Throwable th) {
            n.w(th, new StringBuilder("hookInflaterFactory error, stackTrace: "), "CodeLocator");
        }
    }

    public final void b(Context context, View view, String str, AttributeSet attributeSet) {
        int resourceId;
        if (context == null || attributeSet == null) {
            return;
        }
        if (str.contains("ImageView") || str.contains("SimpleDraweeView")) {
            String strReplace = null;
            try {
                if (this.f8932d == null) {
                    Class<?> cls = Class.forName("com.android.internal.R$styleable");
                    this.f8932d = (int[]) com.bytedance.tools.codelocator.utils.a.a(cls, "ImageView").get(null);
                    this.f8931c = (Integer) com.bytedance.tools.codelocator.utils.a.a(cls, "ImageView_src").get(null);
                }
            } catch (Throwable th) {
                Log.e("CodeLocator", "Hook view background error, " + Log.getStackTraceString(th));
            }
            try {
                int[] iArr = this.f8932d;
                if (iArr != null && this.f8931c != null && (resourceId = context.obtainStyledAttributes(attributeSet, iArr, 0, 0).getResourceId(this.f8931c.intValue(), 0)) != 0) {
                    strReplace = context.getResources().getResourceName(resourceId).replace(context.getPackageName(), "");
                }
            } catch (Throwable th2) {
                n.w(th2, new StringBuilder("get view background name error, "), "CodeLocator");
            }
            if (strReplace != null) {
                if (view == null) {
                    this.f8934g = strReplace;
                    return;
                }
                if (!(view instanceof ViewGroup)) {
                    view.setTag(2131204498, strReplace);
                    return;
                }
                Object tag = view.getTag(2131204499);
                if (tag != null) {
                    ((SparseArray) tag).put(((ViewGroup) view).getChildCount(), strReplace);
                    return;
                }
                SparseArray sparseArray = new SparseArray();
                sparseArray.put(((ViewGroup) view).getChildCount(), strReplace);
                view.setTag(2131204499, sparseArray);
            }
        }
    }

    public final void c(Context context, View view, AttributeSet attributeSet) {
        int resourceId;
        if (context == null || attributeSet == null) {
            return;
        }
        String str = null;
        try {
            if (this.f == null) {
                Class<?> cls = Class.forName("com.android.internal.R$styleable");
                this.f = (int[]) com.bytedance.tools.codelocator.utils.a.a(cls, "View").get(null);
                this.f8933e = (Integer) com.bytedance.tools.codelocator.utils.a.a(cls, "View_background").get(null);
            }
        } catch (Throwable th) {
            n.w(th, new StringBuilder("Hook view background error, "), "CodeLocator");
        }
        try {
            int[] iArr = this.f;
            if (iArr != null && this.f8933e != null && (resourceId = context.obtainStyledAttributes(attributeSet, iArr, 0, 0).getResourceId(this.f8933e.intValue(), 0)) != 0) {
                String strReplace = context.getResources().getResourceName(resourceId).replace(context.getPackageName(), "");
                try {
                    if (strReplace.contains("drawable/")) {
                        str = strReplace;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str = strReplace;
                    n.w(th, new StringBuilder("get view background name error, "), "CodeLocator");
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if (str != null) {
            if (view == null) {
                this.f8935h = str;
                return;
            }
            if (!(view instanceof ViewGroup)) {
                view.setTag(2131204496, str);
                return;
            }
            Object tag = view.getTag(2131204497);
            if (tag != null) {
                ((SparseArray) tag).put(((ViewGroup) view).getChildCount(), str);
                return;
            }
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(((ViewGroup) view).getChildCount(), str);
            view.setTag(2131204497, sparseArray);
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        try {
            b(context, view, str, attributeSet);
            c(context, view, attributeSet);
        } catch (Throwable th) {
            Log.e("CodeLocator", "hook onCreateView error, " + Log.getStackTraceString(th));
        }
        LayoutInflater.Factory2 factory2 = this.f8929a;
        if (factory2 != null) {
            return factory2.onCreateView(view, str, context, attributeSet);
        }
        LayoutInflater.Factory factory = this.f8930b;
        if (factory != null) {
            return factory.onCreateView(str, context, attributeSet);
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        LayoutInflater.Factory2 factory2 = this.f8929a;
        if (factory2 == null) {
            LayoutInflater.Factory factory = this.f8930b;
            if (factory != null) {
                return factory.onCreateView(str, context, attributeSet);
            }
            return null;
        }
        return factory2.onCreateView(str, context, attributeSet);
    }
}
