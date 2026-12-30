package b2;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2611e;
    public Object f;

    public /* synthetic */ i(boolean z4) {
        this.f2607a = 4;
    }

    public okhttp3.x a() {
        if (((okhttp3.q) this.f2608b) != null) {
            return new okhttp3.x(this);
        }
        throw new IllegalStateException("url == null");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.ViewGroup, j4.e] */
    public void b(Canvas canvas) {
        Canvas canvas2;
        Paint paint = (Paint) this.f2610d;
        ?? r3 = (ViewGroup) this.f2608b;
        ViewGroup viewGroup = (ViewGroup) this.f2609c;
        j4.d dVar = (j4.d) this.f2611e;
        if (dVar == null || dVar.f8852c == Float.MAX_VALUE) {
            r3.e(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                float width = viewGroup.getWidth();
                float height = viewGroup.getHeight();
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, width, height, paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            r3.e(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                float width2 = viewGroup.getWidth();
                float height2 = viewGroup.getHeight();
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, width2, height2, paint);
            } else {
                canvas2 = canvas;
            }
        }
        Drawable drawable = (Drawable) this.f;
        if (drawable == null || ((j4.d) this.f2611e) == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = ((j4.d) this.f2611e).f8850a - (bounds.width() / 2.0f);
        float fHeight = ((j4.d) this.f2611e).f8851b - (bounds.height() / 2.0f);
        canvas2.translate(fWidth, fHeight);
        ((Drawable) this.f).draw(canvas2);
        canvas2.translate(-fWidth, -fHeight);
    }

    public j4.d c() {
        j4.d dVar = (j4.d) this.f2611e;
        if (dVar == null) {
            return null;
        }
        j4.d dVar2 = new j4.d(dVar);
        if (dVar2.f8852c == Float.MAX_VALUE) {
            float f = dVar2.f8850a;
            float f3 = dVar2.f8851b;
            ViewGroup viewGroup = (ViewGroup) this.f2609c;
            dVar2.f8852c = m2.a.q(f, f3, viewGroup.getWidth(), viewGroup.getHeight());
        }
        return dVar2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewGroup, j4.e] */
    public boolean d() {
        if (((ViewGroup) this.f2608b).h()) {
            j4.d dVar = (j4.d) this.f2611e;
            if (dVar == null || dVar.f8852c == Float.MAX_VALUE) {
                return true;
            }
        }
        return false;
    }

    public void e(String str, no.nordicsemi.android.support.v18.scanner.b bVar) {
        if (str == null) {
            throw new NullPointerException("method == null");
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException("method.length() == 0");
        }
        if (bVar != null && !o3.e.y(str)) {
            throw new IllegalArgumentException(a3.n.i("method ", str, " must not have a request body."));
        }
        if (bVar == null && (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT"))) {
            throw new IllegalArgumentException(a3.n.i("method ", str, " must have a request body."));
        }
        this.f2609c = str;
        this.f2611e = bVar;
    }

    public void f(String str) {
        ((a2.c) this.f2610d).A(str);
    }

    public void g(Drawable drawable) {
        this.f = drawable;
        ((ViewGroup) this.f2609c).invalidate();
    }

    public void h(int i3) {
        ((Paint) this.f2610d).setColor(i3);
        ((ViewGroup) this.f2609c).invalidate();
    }

    public void i(j4.d dVar) {
        ViewGroup viewGroup = (ViewGroup) this.f2609c;
        if (dVar == null) {
            this.f2611e = null;
        } else {
            j4.d dVar2 = (j4.d) this.f2611e;
            if (dVar2 == null) {
                this.f2611e = new j4.d(dVar);
            } else {
                float f = dVar.f8850a;
                float f3 = dVar.f8851b;
                float f7 = dVar.f8852c;
                dVar2.f8850a = f;
                dVar2.f8851b = f3;
                dVar2.f8852c = f7;
            }
            if (dVar.f8852c + 1.0E-4f >= m2.a.q(dVar.f8850a, dVar.f8851b, viewGroup.getWidth(), viewGroup.getHeight())) {
                ((j4.d) this.f2611e).f8852c = Float.MAX_VALUE;
            }
        }
        viewGroup.invalidate();
    }

    public void j(String str) {
        String str2;
        if (str == null) {
            throw new NullPointerException("url == null");
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str2 = "http:" + str.substring(3);
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            str2 = "https:" + str.substring(4);
        } else {
            str2 = str;
        }
        okhttp3.p pVar = new okhttp3.p();
        pVar.b(null, str2);
        this.f2608b = pVar.a();
    }

    public String toString() {
        switch (this.f2607a) {
            case 3:
                List list = (List) this.f2611e;
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.f2608b) + ", mProviderPackage: " + ((String) this.f2609c) + ", mQuery: " + ((String) this.f2610d) + ", mCertificates:");
                for (int i3 = 0; i3 < list.size(); i3++) {
                    sb.append(" [");
                    List list2 = (List) list.get(i3);
                    for (int i6 = 0; i6 < list2.size(); i6++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i6), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                }
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public i(x1.a aVar, x1.b bVar, x1.b bVar2, x1.b bVar3, x1.b bVar4) {
        this.f2607a = 0;
        this.f2608b = aVar;
        this.f2609c = bVar;
        this.f2610d = bVar2;
        this.f2611e = bVar3;
        this.f = bVar4;
    }

    public i(int i3) {
        this.f2607a = i3;
        switch (i3) {
            case 4:
                this.f = Collections.EMPTY_MAP;
                this.f2609c = "GET";
                this.f2610d = new a2.c(22);
                break;
            default:
                this.f2609c = new ArrayList();
                this.f2611e = new ArrayList();
                this.f = new ArrayList();
                break;
        }
    }

    public i(Drawable.Callback callback) {
        this.f2607a = 5;
        this.f2608b = new com.blankj.utilcode.util.k(1);
        this.f2609c = new HashMap();
        this.f2610d = new HashMap();
        this.f = ".ttf";
        if (!(callback instanceof View)) {
            d2.c.b("LottieDrawable must be inside of a view for images to work.");
            this.f2611e = null;
        } else {
            this.f2611e = ((View) callback).getContext().getAssets();
        }
    }

    public i(String str, String str2, String str3, List list) {
        this.f2607a = 3;
        str.getClass();
        this.f2608b = str;
        str2.getClass();
        this.f2609c = str2;
        this.f2610d = str3;
        list.getClass();
        this.f2611e = list;
        this.f = str + "-" + str2 + "-" + str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(j4.e eVar) {
        this.f2607a = 2;
        this.f2608b = (ViewGroup) eVar;
        View view = (View) eVar;
        this.f2609c = (ViewGroup) view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.f2610d = paint;
        paint.setColor(0);
    }
}
