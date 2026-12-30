package h4;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public final class i extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8573b;

    public /* synthetic */ i(int i3, Object obj) {
        this.f8572a = i3;
        this.f8573b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f8572a) {
            case 0:
                j jVar = (j) this.f8573b;
                if (jVar.f8569b != null && !jVar.f8570c.isEmpty()) {
                    RectF rectF = jVar.f8570c;
                    int i3 = (int) rectF.left;
                    int i6 = (int) rectF.top;
                    int i7 = (int) rectF.right;
                    int i8 = (int) rectF.bottom;
                    p pVar = jVar.f8569b;
                    jVar.getClass();
                    outline.setRoundRect(i3, i6, i7, i8, pVar.f.a(rectF));
                    break;
                }
                break;
            default:
                i4.d dVar = ((Chip) this.f8573b).f4203e;
                if (dVar == null) {
                    outline.setAlpha(0.0f);
                } else {
                    dVar.getOutline(outline);
                }
                break;
        }
    }
}
