package androidx.viewpager2.widget;

import android.view.View;
import com.google.android.gms.location.ActivityTransition;
import java.util.Comparator;
import java.util.WeakHashMap;
import n0.a1;
import n0.o0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2551a;

    public /* synthetic */ a(int i3) {
        this.f2551a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int top;
        int top2;
        switch (this.f2551a) {
            case 0:
                top = ((int[]) obj)[0];
                top2 = ((int[]) obj2)[0];
                break;
            case 1:
                top = ((View) obj).getTop();
                top2 = ((View) obj2).getTop();
                break;
            case 2:
                top = ((q1.g) obj).f9906a;
                top2 = ((q1.g) obj2).f9906a;
                break;
            case 3:
                if (obj != null) {
                    throw new ClassCastException();
                }
                obj2.getClass();
                throw new ClassCastException();
            case 4:
                ActivityTransition activityTransition = (ActivityTransition) obj;
                ActivityTransition activityTransition2 = (ActivityTransition) obj2;
                c3.m.d(activityTransition);
                c3.m.d(activityTransition2);
                int i3 = activityTransition.f3653a;
                int i6 = activityTransition2.f3653a;
                if (i3 == i6) {
                    int i7 = activityTransition.f3654b;
                    int i8 = activityTransition2.f3654b;
                    if (i7 == i8) {
                        return 0;
                    }
                    if (i7 >= i8) {
                        return 1;
                    }
                } else if (i3 >= i6) {
                    return 1;
                }
                return -1;
            case 5:
                top = ((t.i) obj).f10180b;
                top2 = ((t.i) obj2).f10180b;
                break;
            default:
                WeakHashMap weakHashMap = a1.f9068a;
                float fM = o0.m((View) obj);
                float fM2 = o0.m((View) obj2);
                if (fM > fM2) {
                    return -1;
                }
                return fM < fM2 ? 1 : 0;
        }
        return top - top2;
    }
}
