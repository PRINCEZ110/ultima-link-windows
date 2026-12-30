package s;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends i0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f9977g;

    @Override // s.i0
    public final boolean b(float f, long j2, View view, t tVar) {
        switch (this.f9977g) {
            case 0:
                view.setAlpha(a(f, j2, view, tVar));
                break;
            case 1:
                view.setElevation(a(f, j2, view, tVar));
                break;
            case 2:
                view.setRotation(a(f, j2, view, tVar));
                break;
            case 3:
                view.setRotationX(a(f, j2, view, tVar));
                break;
            case 4:
                view.setRotationY(a(f, j2, view, tVar));
                break;
            case 5:
                view.setScaleX(a(f, j2, view, tVar));
                break;
            case 6:
                view.setScaleY(a(f, j2, view, tVar));
                break;
            case 7:
                view.setTranslationX(a(f, j2, view, tVar));
                break;
            case 8:
                view.setTranslationY(a(f, j2, view, tVar));
                break;
            default:
                view.setTranslationZ(a(f, j2, view, tVar));
                break;
        }
        return this.f9992d;
    }
}
