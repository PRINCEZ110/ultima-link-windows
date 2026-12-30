package u4;

import android.os.SystemClock;
import com.google.android.material.progressindicator.BaseProgressIndicator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseProgressIndicator f10534b;

    public /* synthetic */ b(BaseProgressIndicator baseProgressIndicator, int i3) {
        this.f10533a = i3;
        this.f10534b = baseProgressIndicator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f10533a;
        BaseProgressIndicator baseProgressIndicator = this.f10534b;
        switch (i3) {
            case 0:
                int i6 = BaseProgressIndicator.f4654l;
                if (baseProgressIndicator.f4658d > 0) {
                    SystemClock.uptimeMillis();
                }
                baseProgressIndicator.setVisibility(0);
                break;
            default:
                int i7 = BaseProgressIndicator.f4654l;
                ((l) baseProgressIndicator.getCurrentDrawable()).e(false, false, true);
                if ((baseProgressIndicator.getProgressDrawable() == null || !baseProgressIndicator.getProgressDrawable().isVisible()) && (baseProgressIndicator.getIndeterminateDrawable() == null || !baseProgressIndicator.getIndeterminateDrawable().isVisible())) {
                    baseProgressIndicator.setVisibility(4);
                }
                baseProgressIndicator.getClass();
                break;
        }
    }
}
