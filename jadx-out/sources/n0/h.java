package n0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class h implements g, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f9101e;
    public Cloneable f;

    public /* synthetic */ h() {
        this.f9097a = 0;
    }

    @Override // n0.i
    public ClipData a() {
        return (ClipData) this.f9098b;
    }

    @Override // n0.i
    public int b() {
        return this.f9100d;
    }

    @Override // n0.g
    public j build() {
        return new j(new h(this));
    }

    @Override // n0.i
    public ContentInfo c() {
        return null;
    }

    @Override // n0.g
    public void d(Uri uri) {
        this.f9101e = uri;
    }

    @Override // n0.i
    public int e() {
        return this.f9099c;
    }

    @Override // n0.g
    public void f(int i3) {
        this.f9100d = i3;
    }

    public void g(g2 g2Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s1 s1Var = (s1) it.next();
            if ((s1Var.f9136a.c() & 8) != 0) {
                ((View) this.f9101e).setTranslationY(a4.a.c(this.f9100d, s1Var.f9136a.b(), 0));
                return;
            }
        }
    }

    @Override // n0.g
    public void setExtras(Bundle bundle) {
        this.f = bundle;
    }

    public String toString() {
        String strValueOf;
        String str;
        switch (this.f9097a) {
            case 1:
                Uri uri = (Uri) this.f9101e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.f9098b).getDescription());
                sb.append(", source=");
                int i3 = this.f9099c;
                if (i3 == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (i3 == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (i3 == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (i3 == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (i3 != 4) {
                    strValueOf = i3 != 5 ? String.valueOf(i3) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i6 = this.f9100d;
                sb.append((i6 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i6));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return a3.n.m(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [int[], java.lang.Cloneable] */
    public h(View view) {
        this.f9097a = 2;
        this.f = new int[2];
        this.f9101e = view;
    }

    public h(h hVar) {
        this.f9097a = 1;
        ClipData clipData = (ClipData) hVar.f9098b;
        clipData.getClass();
        this.f9098b = clipData;
        int i3 = hVar.f9099c;
        if (i3 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        }
        if (i3 <= 5) {
            this.f9099c = i3;
            int i6 = hVar.f9100d;
            if ((i6 & 1) == i6) {
                this.f9100d = i6;
                this.f9101e = (Uri) hVar.f9101e;
                this.f = (Bundle) hVar.f;
                return;
            } else {
                throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i6) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
            }
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
    }
}
