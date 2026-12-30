package l2;

import a3.n;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import i2.c;
import o3.e;
import org.xmlpull.v1.XmlPullParser;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public final class b extends LayoutInflater {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f8936b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LayoutInflater f8937a;

    public b(Context context, LayoutInflater layoutInflater) {
        super(layoutInflater, context);
        this.f8937a = layoutInflater;
        a.a(layoutInflater);
        if (f8936b == null) {
            try {
                Class.forName("com.bytedance.tools.codelocator.lancet.xml.XmlLancet");
                f8936b = Boolean.TRUE;
            } catch (Throwable unused) {
                f8936b = Boolean.FALSE;
            }
        }
    }

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context context) {
        return new b(context, this.f8937a.cloneInContext(context));
    }

    @Override // android.view.LayoutInflater
    public final View inflate(XmlPullParser xmlPullParser, ViewGroup viewGroup) {
        return this.f8937a.inflate(xmlPullParser, viewGroup);
    }

    @Override // android.view.LayoutInflater
    public final View onCreateView(Context context, View view, String str, AttributeSet attributeSet) {
        return this.f8937a.onCreateView(context, view, str, attributeSet);
    }

    @Override // android.view.LayoutInflater
    public final void setFactory(LayoutInflater.Factory factory) {
        LayoutInflater layoutInflater = this.f8937a;
        if (layoutInflater != null && (layoutInflater.getFactory2() instanceof a) && ((a) layoutInflater.getFactory2()).f8930b == null) {
            ((a) layoutInflater.getFactory2()).f8930b = factory;
        } else {
            super.setFactory(factory);
            layoutInflater.setFactory(factory);
        }
    }

    @Override // android.view.LayoutInflater
    public final void setFactory2(LayoutInflater.Factory2 factory2) {
        LayoutInflater layoutInflater = this.f8937a;
        if (layoutInflater != null && (layoutInflater.getFactory2() instanceof a) && ((a) layoutInflater.getFactory2()).f8929a == null) {
            ((a) layoutInflater.getFactory2()).getClass();
            return;
        }
        super.setFactory2(factory2);
        layoutInflater.setFactory2(factory2);
        a.a(layoutInflater);
    }

    @Override // android.view.LayoutInflater
    public final void setFilter(LayoutInflater.Filter filter) {
        super.setFilter(filter);
        LayoutInflater layoutInflater = this.f8937a;
        if (layoutInflater != null) {
            layoutInflater.setFilter(filter);
        }
    }

    @Override // android.view.LayoutInflater
    public final View inflate(XmlPullParser xmlPullParser, ViewGroup viewGroup, boolean z4) {
        return this.f8937a.inflate(xmlPullParser, viewGroup, z4);
    }

    @Override // android.view.LayoutInflater
    public final View inflate(int i3, ViewGroup viewGroup, boolean z4) {
        com.bytedance.tools.codelocator.config.a aVar;
        String str;
        LayoutInflater layoutInflater = this.f8937a;
        View viewInflate = layoutInflater.inflate(i3, viewGroup, z4);
        if ((layoutInflater.getFactory2() instanceof a) && viewInflate != null) {
            viewInflate.setTag(2131204498, ((a) layoutInflater.getFactory2()).f8934g);
            viewInflate.setTag(2131204496, ((a) layoutInflater.getFactory2()).f8935h);
        }
        Boolean bool = f8936b;
        if (bool != null && !bool.booleanValue() && (((aVar = c.f8641e) == null || aVar.k()) && viewInflate != null && i3 != 0)) {
            try {
                str = viewInflate.getResources().getResourceName(i3) + ".xml";
                String[] strArrSplit = str.split("/");
                if (strArrSplit.length == 2) {
                    str = strArrSplit[1];
                }
            } catch (Throwable unused) {
                str = "404";
            }
            try {
                f.V(viewInflate, str);
            } catch (Throwable th) {
                n.w(th, new StringBuilder("analysisAndAppendInfoToView Error "), "CodeLocator");
            }
            com.bytedance.tools.codelocator.config.a aVar2 = c.f8641e;
            if (aVar2 != null && aVar2.j()) {
                try {
                    e.I(viewInflate);
                } catch (Throwable th2) {
                    n.w(th2, new StringBuilder("analysisAndAppendInfoToView Error "), "CodeLocator");
                }
            }
        }
        return viewInflate;
    }
}
