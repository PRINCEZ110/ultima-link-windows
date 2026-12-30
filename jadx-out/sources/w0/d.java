package w0;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import java.util.ArrayList;
import u4.i;
import u4.j;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f10676n = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f10677o = new b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f10678p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f10679q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f10680r = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b f10681s = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f10685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f10686e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f10688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f10689i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f10690j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f10691k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10692l;
    public boolean m;

    public d(j jVar) {
        i iVar = j.f10562q;
        this.f10682a = 0.0f;
        this.f10683b = Float.MAX_VALUE;
        this.f10684c = false;
        this.f = false;
        this.f10687g = 0L;
        this.f10689i = new ArrayList();
        this.f10690j = new ArrayList();
        this.f10685d = jVar;
        this.f10686e = iVar;
        if (iVar == f10678p || iVar == f10679q || iVar == f10680r) {
            this.f10688h = 0.1f;
        } else if (iVar == f10681s || iVar == f10676n || iVar == f10677o) {
            this.f10688h = 0.00390625f;
        } else {
            this.f10688h = 1.0f;
        }
        this.f10691k = null;
        this.f10692l = Float.MAX_VALUE;
        this.m = false;
    }

    public final void a(float f) {
        this.f10686e.getClass();
        j jVar = this.f10685d;
        jVar.f10565o = f / 10000.0f;
        jVar.invalidateSelf();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f10690j;
            if (i3 >= arrayList.size()) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (arrayList.get(size) == null) {
                        arrayList.remove(size);
                    }
                }
                return;
            }
            if (arrayList.get(i3) != null) {
                arrayList.get(i3).getClass();
                throw new ClassCastException();
            }
            i3++;
        }
    }

    public final void b() {
        if (this.f10691k.f10694b <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f) {
            this.m = true;
        }
    }
}
