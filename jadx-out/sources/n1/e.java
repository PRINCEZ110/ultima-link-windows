package n1;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9179a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9180b;

    public e(p4.b bVar) {
        this.f9180b = bVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.f9179a) {
            case 0:
                return ((Drawable.ConstantState) this.f9180b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f9179a) {
            case 0:
                return ((Drawable.ConstantState) this.f9180b).getChangingConfigurations();
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        switch (this.f9179a) {
            case 0:
                f fVar = new f(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f9180b).newDrawable();
                fVar.f9185a = drawableNewDrawable;
                drawableNewDrawable.setCallback(fVar.f);
                return fVar;
            default:
                return (p4.b) this.f9180b;
        }
    }

    public e(Drawable.ConstantState constantState) {
        this.f9180b = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        switch (this.f9179a) {
            case 0:
                f fVar = new f(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f9180b).newDrawable(resources);
                fVar.f9185a = drawableNewDrawable;
                drawableNewDrawable.setCallback(fVar.f);
                return fVar;
            default:
                return super.newDrawable(resources);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f9179a) {
            case 0:
                f fVar = new f(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f9180b).newDrawable(resources, theme);
                fVar.f9185a = drawableNewDrawable;
                drawableNewDrawable.setCallback(fVar.f);
                return fVar;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
