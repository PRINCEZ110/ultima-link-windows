package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class k extends AppCompatImageView implements n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f853d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f853d = mVar;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        no.nordicsemi.android.support.v18.scanner.b.m0(this, getContentDescription());
        setOnTouchListener(new j(this, this, 0));
    }

    @Override // androidx.appcompat.widget.n
    public final boolean a() {
        return false;
    }

    @Override // androidx.appcompat.widget.n
    public final boolean c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f853d.n();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i3, int i6, int i7, int i8) {
        boolean frame = super.setFrame(i3, i6, i7, i8);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            f0.b.f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
