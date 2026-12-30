package n1;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import androidx.appcompat.widget.d0;

/* JADX INFO: loaded from: classes.dex */
public final class i extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d0 f9186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9187e;
    public d0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9190i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9191j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9192k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint.Cap f9193l;
    public Paint.Join m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f9194n;

    @Override // n1.k
    public final boolean a() {
        return this.f.c() || this.f9186d.c();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // n1.k
    public final boolean b(int[] iArr) {
        boolean z4;
        d0 d0Var = this.f;
        boolean z6 = true;
        if (d0Var.c()) {
            ColorStateList colorStateList = (ColorStateList) d0Var.f756d;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != d0Var.f754b) {
                d0Var.f754b = colorForState;
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        d0 d0Var2 = this.f9186d;
        if (d0Var2.c()) {
            ColorStateList colorStateList2 = (ColorStateList) d0Var2.f756d;
            int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
            if (colorForState2 != d0Var2.f754b) {
                d0Var2.f754b = colorForState2;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        return z4 | z6;
    }

    public float getFillAlpha() {
        return this.f9189h;
    }

    public int getFillColor() {
        return this.f.f754b;
    }

    public float getStrokeAlpha() {
        return this.f9188g;
    }

    public int getStrokeColor() {
        return this.f9186d.f754b;
    }

    public float getStrokeWidth() {
        return this.f9187e;
    }

    public float getTrimPathEnd() {
        return this.f9191j;
    }

    public float getTrimPathOffset() {
        return this.f9192k;
    }

    public float getTrimPathStart() {
        return this.f9190i;
    }

    public void setFillAlpha(float f) {
        this.f9189h = f;
    }

    public void setFillColor(int i3) {
        this.f.f754b = i3;
    }

    public void setStrokeAlpha(float f) {
        this.f9188g = f;
    }

    public void setStrokeColor(int i3) {
        this.f9186d.f754b = i3;
    }

    public void setStrokeWidth(float f) {
        this.f9187e = f;
    }

    public void setTrimPathEnd(float f) {
        this.f9191j = f;
    }

    public void setTrimPathOffset(float f) {
        this.f9192k = f;
    }

    public void setTrimPathStart(float f) {
        this.f9190i = f;
    }
}
