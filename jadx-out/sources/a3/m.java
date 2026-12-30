package a3;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.navigation.NavigationBarItemView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f123c;

    public /* synthetic */ m(int i3, int i6, Object obj) {
        this.f121a = i6;
        this.f123c = obj;
        this.f122b = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f121a;
        Object obj = this.f123c;
        switch (i3) {
            case 0:
                ((o) obj).h(this.f122b);
                return;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i6 = 0;
                if (this.f122b != 1) {
                    while (i6 < size) {
                        ((androidx.emoji2.text.i) arrayList.get(i6)).a();
                        i6++;
                    }
                    return;
                } else {
                    while (i6 < size) {
                        ((androidx.emoji2.text.i) arrayList.get(i6)).b();
                        i6++;
                    }
                    return;
                }
            case 2:
                ((RecyclerView) obj).d0(this.f122b);
                return;
            case 3:
                ((MaterialCalendar) obj).f4250j.d0(this.f122b);
                return;
            case 4:
                int i7 = this.f122b;
                int[] iArr = NavigationBarItemView.E;
                ((NavigationBarItemView) obj).h(i7);
                return;
            case 5:
                ((com.google.android.material.slider.c) obj).f4788g.x(this.f122b, 4);
                return;
            case 6:
                int i8 = this.f122b;
                d0.b bVar = (d0.b) ((a2.b) obj).f65b;
                if (bVar != null) {
                    bVar.g(i8);
                    return;
                }
                return;
            default:
                throw null;
        }
    }

    public m(int i3, androidx.viewpager2.widget.n nVar) {
        this.f121a = 2;
        this.f122b = i3;
        this.f123c = nVar;
    }

    public m(List list, int i3, Throwable th) {
        this.f121a = 1;
        no.nordicsemi.android.support.v18.scanner.b.h(list, "initCallbacks cannot be null");
        this.f123c = new ArrayList(list);
        this.f122b = i3;
    }

    public m(com.google.android.material.slider.c cVar) {
        this.f121a = 5;
        this.f123c = cVar;
        this.f122b = -1;
    }
}
