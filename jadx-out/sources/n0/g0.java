package n0;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f9094d;

    public g0() {
        if (z2.e.f11143c == null) {
            z2.e.f11143c = new z2.e(23);
        }
    }

    public int a(int i3) {
        if (i3 < this.f9093c) {
            return ((ByteBuffer) this.f9094d).getShort(this.f9092b + i3);
        }
        return 0;
    }

    public abstract Object b(View view);

    public abstract void c(View view, Object obj);

    public void d(View view, Object obj) {
        Object tag;
        c cVar;
        if (Build.VERSION.SDK_INT >= this.f9092b) {
            c(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f9092b) {
            tag = b(view);
        } else {
            tag = view.getTag(this.f9091a);
            if (!((Class) this.f9094d).isInstance(tag)) {
                tag = null;
            }
        }
        if (e(tag, obj)) {
            View.AccessibilityDelegate accessibilityDelegateD = a1.d(view);
            if (accessibilityDelegateD == null) {
                cVar = null;
            } else {
                cVar = accessibilityDelegateD instanceof a ? ((a) accessibilityDelegateD).f9067a : new c(accessibilityDelegateD);
            }
            if (cVar == null) {
                cVar = new c();
            }
            a1.p(view, cVar);
            view.setTag(this.f9091a, obj);
            a1.i(view, this.f9093c);
        }
    }

    public abstract boolean e(Object obj, Object obj2);
}
