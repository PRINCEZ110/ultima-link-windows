package androidx.viewpager2.widget;

import androidx.emoji2.text.u;
import androidx.recyclerview.widget.v0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2571b;

    public /* synthetic */ g(int i3, Object obj) {
        this.f2570a = i3;
        this.f2571b = obj;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void a() {
        switch (this.f2570a) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.f2571b;
                viewPager2.f2534e = true;
                viewPager2.f2540l.f2569l = true;
                break;
            default:
                ((u) this.f2571b).o();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void b(int i3, int i6, Object obj) {
        a();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void c(int i3, int i6) {
        a();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void d(int i3, int i6) {
        a();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void e(int i3, int i6) {
        a();
    }
}
