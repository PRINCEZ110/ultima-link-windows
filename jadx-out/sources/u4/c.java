package u4;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.progressindicator.BaseProgressIndicator;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n1.b f10535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f10537c;

    public /* synthetic */ c(View view, int i3) {
        this.f10536b = i3;
        this.f10537c = view;
    }

    public final void a(Drawable drawable) {
        switch (this.f10536b) {
            case 0:
                BaseProgressIndicator baseProgressIndicator = (BaseProgressIndicator) this.f10537c;
                baseProgressIndicator.setIndeterminate(false);
                baseProgressIndicator.b(baseProgressIndicator.f4656b);
                break;
            case 1:
                BaseProgressIndicator baseProgressIndicator2 = (BaseProgressIndicator) this.f10537c;
                if (!baseProgressIndicator2.f) {
                    baseProgressIndicator2.setVisibility(baseProgressIndicator2.f4660g);
                }
                break;
            default:
                ColorStateList colorStateList = ((MaterialCheckBox) this.f10537c).f4189o;
                if (colorStateList != null) {
                    f0.b.h(drawable, colorStateList);
                }
                break;
        }
    }

    public void b(Drawable drawable) {
        switch (this.f10536b) {
            case 2:
                MaterialCheckBox materialCheckBox = (MaterialCheckBox) this.f10537c;
                ColorStateList colorStateList = materialCheckBox.f4189o;
                if (colorStateList != null) {
                    f0.b.g(drawable, colorStateList.getColorForState(materialCheckBox.f4193s, colorStateList.getDefaultColor()));
                }
                break;
        }
    }

    public final void c(Drawable drawable) {
    }
}
