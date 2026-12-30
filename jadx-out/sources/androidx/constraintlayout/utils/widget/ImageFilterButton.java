package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.q;
import w.a;
import w.c;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f1195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1196e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Path f1198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ViewOutlineProvider f1199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RectF f1200j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable[] f1201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LayerDrawable f1202l;
    public boolean m;

    public ImageFilterButton(Context context) {
        super(context);
        this.f1195d = new c();
        this.f1196e = 0.0f;
        this.f = 0.0f;
        this.f1197g = Float.NaN;
        this.m = true;
        setPadding(0, 0, 0, 0);
    }

    private void setOverlay(boolean z4) {
        this.m = z4;
    }

    public final void a(AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 3) {
                    this.f1196e = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == 8) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 7) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 2) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 5) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 6) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 4) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.m));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.f1201k = drawableArr;
                drawableArr[0] = getDrawable();
                this.f1201k[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.f1201k);
                this.f1202l = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.f1196e * 255.0f));
                super.setImageDrawable(this.f1202l);
            }
        }
    }

    public float getContrast() {
        return this.f1195d.f;
    }

    public float getCrossfade() {
        return this.f1196e;
    }

    public float getRound() {
        return this.f1197g;
    }

    public float getRoundPercent() {
        return this.f;
    }

    public float getSaturation() {
        return this.f1195d.f10667e;
    }

    public float getWarmth() {
        return this.f1195d.f10668g;
    }

    public void setBrightness(float f) {
        c cVar = this.f1195d;
        cVar.f10666d = f;
        cVar.a(this);
    }

    public void setContrast(float f) {
        c cVar = this.f1195d;
        cVar.f = f;
        cVar.a(this);
    }

    public void setCrossfade(float f) {
        this.f1196e = f;
        if (this.f1201k != null) {
            if (!this.m) {
                this.f1202l.getDrawable(0).setAlpha((int) ((1.0f - this.f1196e) * 255.0f));
            }
            this.f1202l.getDrawable(1).setAlpha((int) (this.f1196e * 255.0f));
            super.setImageDrawable(this.f1202l);
        }
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f1197g = f;
            float f3 = this.f;
            this.f = -1.0f;
            setRoundPercent(f3);
            return;
        }
        boolean z4 = this.f1197g != f;
        this.f1197g = f;
        if (f != 0.0f) {
            if (this.f1198h == null) {
                this.f1198h = new Path();
            }
            if (this.f1200j == null) {
                this.f1200j = new RectF();
            }
            if (this.f1199i == null) {
                a aVar = new a(this, 1);
                this.f1199i = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            this.f1200j.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1198h.reset();
            Path path = this.f1198h;
            RectF rectF = this.f1200j;
            float f7 = this.f1197g;
            path.addRoundRect(rectF, f7, f7, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z4) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z4 = this.f != f;
        this.f = f;
        if (f != 0.0f) {
            if (this.f1198h == null) {
                this.f1198h = new Path();
            }
            if (this.f1200j == null) {
                this.f1200j = new RectF();
            }
            if (this.f1199i == null) {
                a aVar = new a(this, 0);
                this.f1199i = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f) / 2.0f;
            this.f1200j.set(0.0f, 0.0f, width, height);
            this.f1198h.reset();
            this.f1198h.addRoundRect(this.f1200j, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z4) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        c cVar = this.f1195d;
        cVar.f10667e = f;
        cVar.a(this);
    }

    public void setWarmth(float f) {
        c cVar = this.f1195d;
        cVar.f10668g = f;
        cVar.a(this);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1195d = new c();
        this.f1196e = 0.0f;
        this.f = 0.0f;
        this.f1197g = Float.NaN;
        this.m = true;
        a(attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f1195d = new c();
        this.f1196e = 0.0f;
        this.f = 0.0f;
        this.f1197g = Float.NaN;
        this.m = true;
        a(attributeSet);
    }
}
