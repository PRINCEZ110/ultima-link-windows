package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.q;
import w.b;
import w.c;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f1203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1204e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Path f1207i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ViewOutlineProvider f1208j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RectF f1209k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable[] f1210l;
    public LayerDrawable m;

    public ImageFilterView(Context context) {
        super(context);
        this.f1203d = new c();
        this.f1204e = true;
        this.f = 0.0f;
        this.f1205g = 0.0f;
        this.f1206h = Float.NaN;
    }

    private void setOverlay(boolean z4) {
        this.f1204e = z4;
    }

    public final void b(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 3) {
                    this.f = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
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
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f1204e));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.f1210l = drawableArr;
                drawableArr[0] = getDrawable();
                this.f1210l[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.f1210l);
                this.m = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.f * 255.0f));
                super.setImageDrawable(this.m);
            }
        }
    }

    public float getBrightness() {
        return this.f1203d.f10666d;
    }

    public float getContrast() {
        return this.f1203d.f;
    }

    public float getCrossfade() {
        return this.f;
    }

    public float getRound() {
        return this.f1206h;
    }

    public float getRoundPercent() {
        return this.f1205g;
    }

    public float getSaturation() {
        return this.f1203d.f10667e;
    }

    public float getWarmth() {
        return this.f1203d.f10668g;
    }

    public void setBrightness(float f) {
        c cVar = this.f1203d;
        cVar.f10666d = f;
        cVar.a(this);
    }

    public void setContrast(float f) {
        c cVar = this.f1203d;
        cVar.f = f;
        cVar.a(this);
    }

    public void setCrossfade(float f) {
        this.f = f;
        if (this.f1210l != null) {
            if (!this.f1204e) {
                this.m.getDrawable(0).setAlpha((int) ((1.0f - this.f) * 255.0f));
            }
            this.m.getDrawable(1).setAlpha((int) (this.f * 255.0f));
            super.setImageDrawable(this.m);
        }
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f1206h = f;
            float f3 = this.f1205g;
            this.f1205g = -1.0f;
            setRoundPercent(f3);
            return;
        }
        boolean z4 = this.f1206h != f;
        this.f1206h = f;
        if (f != 0.0f) {
            if (this.f1207i == null) {
                this.f1207i = new Path();
            }
            if (this.f1209k == null) {
                this.f1209k = new RectF();
            }
            if (this.f1208j == null) {
                b bVar = new b(this, 1);
                this.f1208j = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f1209k.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1207i.reset();
            Path path = this.f1207i;
            RectF rectF = this.f1209k;
            float f7 = this.f1206h;
            path.addRoundRect(rectF, f7, f7, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z4) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z4 = this.f1205g != f;
        this.f1205g = f;
        if (f != 0.0f) {
            if (this.f1207i == null) {
                this.f1207i = new Path();
            }
            if (this.f1209k == null) {
                this.f1209k = new RectF();
            }
            if (this.f1208j == null) {
                b bVar = new b(this, 0);
                this.f1208j = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f1205g) / 2.0f;
            this.f1209k.set(0.0f, 0.0f, width, height);
            this.f1207i.reset();
            this.f1207i.addRoundRect(this.f1209k, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z4) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        c cVar = this.f1203d;
        cVar.f10667e = f;
        cVar.a(this);
    }

    public void setWarmth(float f) {
        c cVar = this.f1203d;
        cVar.f10668g = f;
        cVar.a(this);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1203d = new c();
        this.f1204e = true;
        this.f = 0.0f;
        this.f1205g = 0.0f;
        this.f1206h = Float.NaN;
        b(attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f1203d = new c();
        this.f1204e = true;
        this.f = 0.0f;
        this.f1205g = 0.0f;
        this.f1206h = Float.NaN;
        b(attributeSet);
    }
}
