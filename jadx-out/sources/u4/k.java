package u4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f10568b;

    public /* synthetic */ k(l lVar, int i3) {
        this.f10567a = i3;
        this.f10568b = lVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f10567a) {
            case 1:
                super.onAnimationEnd(animator);
                l lVar = this.f10568b;
                super/*android.graphics.drawable.Drawable*/.setVisible(false, false);
                ArrayList arrayList = lVar.f;
                if (arrayList != null && !lVar.f10575g) {
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        ((c) obj).a(lVar);
                    }
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f10567a) {
            case 0:
                super.onAnimationStart(animator);
                l lVar = this.f10568b;
                ArrayList arrayList = lVar.f;
                if (arrayList != null && !lVar.f10575g) {
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        ((c) obj).b(lVar);
                    }
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
