package androidx.viewpager2.adapter;

import androidx.viewpager2.widget.k;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2523b;

    public c() {
        this.f2522a = 1;
        this.f2523b = new ArrayList(3);
    }

    @Override // androidx.viewpager2.widget.k
    public final void onPageScrollStateChanged(int i3) {
        switch (this.f2522a) {
            case 0:
                ((d) this.f2523b).b(false);
                return;
            default:
                try {
                    ArrayList arrayList = (ArrayList) this.f2523b;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        ((k) obj).onPageScrollStateChanged(i3);
                    }
                    return;
                } catch (ConcurrentModificationException e7) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e7);
                }
        }
    }

    @Override // androidx.viewpager2.widget.k
    public void onPageScrolled(int i3, float f, int i6) {
        switch (this.f2522a) {
            case 1:
                try {
                    ArrayList arrayList = (ArrayList) this.f2523b;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        ((k) obj).onPageScrolled(i3, f, i6);
                    }
                    return;
                } catch (ConcurrentModificationException e7) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e7);
                }
            default:
                super.onPageScrolled(i3, f, i6);
                return;
        }
    }

    @Override // androidx.viewpager2.widget.k
    public final void onPageSelected(int i3) {
        switch (this.f2522a) {
            case 0:
                ((d) this.f2523b).b(false);
                return;
            default:
                try {
                    ArrayList arrayList = (ArrayList) this.f2523b;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        ((k) obj).onPageSelected(i3);
                    }
                    return;
                } catch (ConcurrentModificationException e7) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e7);
                }
        }
    }

    public c(d dVar) {
        this.f2522a = 0;
        this.f2523b = dVar;
    }
}
