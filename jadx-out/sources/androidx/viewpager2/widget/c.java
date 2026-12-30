package androidx.viewpager2.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2553a = new ArrayList();

    public final void a(View view, float f) {
        ArrayList arrayList = this.f2553a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((c) ((l) obj)).a(view, f);
        }
    }
}
