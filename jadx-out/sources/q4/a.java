package q4;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.imageview.ShapeableImageView;
import y4.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f9916a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShapeableImageView f9917b;

    public a(ShapeableImageView shapeableImageView) {
        this.f9917b = shapeableImageView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        ShapeableImageView shapeableImageView = this.f9917b;
        if (shapeableImageView.f4407l == null) {
            return;
        }
        if (shapeableImageView.f4406k == null) {
            shapeableImageView.f4406k = new j(shapeableImageView.f4407l);
        }
        RectF rectF = shapeableImageView.f4401e;
        Rect rect = this.f9916a;
        rectF.round(rect);
        shapeableImageView.f4406k.setBounds(rect);
        shapeableImageView.f4406k.getOutline(outline);
    }
}
