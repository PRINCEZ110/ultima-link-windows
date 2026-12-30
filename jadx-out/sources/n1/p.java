package n1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class p extends g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final PorterDuff.Mode f9234j = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f9235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f9236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorFilter f9237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9238e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f9239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f9240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f9241i;

    public p() {
        this.f = true;
        this.f9239g = new float[9];
        this.f9240h = new Matrix();
        this.f9241i = new Rect();
        n nVar = new n();
        nVar.f9224c = null;
        nVar.f9225d = f9234j;
        nVar.f9223b = new m();
        this.f9235b = nVar;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f9185a;
        if (drawable == null) {
            return false;
        }
        f0.b.b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f9241i;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f9237d;
        if (colorFilter == null) {
            colorFilter = this.f9236c;
        }
        Matrix matrix = this.f9240h;
        canvas.getMatrix(matrix);
        float[] fArr = this.f9239g;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && f0.c.a(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        n nVar = this.f9235b;
        Bitmap bitmap = nVar.f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != nVar.f.getHeight()) {
            nVar.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            nVar.f9231k = true;
        }
        if (this.f) {
            n nVar2 = this.f9235b;
            if (nVar2.f9231k || nVar2.f9227g != nVar2.f9224c || nVar2.f9228h != nVar2.f9225d || nVar2.f9230j != nVar2.f9226e || nVar2.f9229i != nVar2.f9223b.getRootAlpha()) {
                n nVar3 = this.f9235b;
                nVar3.f.eraseColor(0);
                Canvas canvas2 = new Canvas(nVar3.f);
                m mVar = nVar3.f9223b;
                mVar.a(mVar.f9214g, m.f9208p, canvas2, iMin, iMin2);
                n nVar4 = this.f9235b;
                nVar4.f9227g = nVar4.f9224c;
                nVar4.f9228h = nVar4.f9225d;
                nVar4.f9229i = nVar4.f9223b.getRootAlpha();
                nVar4.f9230j = nVar4.f9226e;
                nVar4.f9231k = false;
            }
        } else {
            n nVar5 = this.f9235b;
            nVar5.f.eraseColor(0);
            Canvas canvas3 = new Canvas(nVar5.f);
            m mVar2 = nVar5.f9223b;
            mVar2.a(mVar2.f9214g, m.f9208p, canvas3, iMin, iMin2);
        }
        n nVar6 = this.f9235b;
        if (nVar6.f9223b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (nVar6.f9232l == null) {
                Paint paint2 = new Paint();
                nVar6.f9232l = paint2;
                paint2.setFilterBitmap(true);
            }
            nVar6.f9232l.setAlpha(nVar6.f9223b.getRootAlpha());
            nVar6.f9232l.setColorFilter(colorFilter);
            paint = nVar6.f9232l;
        }
        canvas.drawBitmap(nVar6.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f9185a;
        return drawable != null ? f0.a.a(drawable) : this.f9235b.f9223b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f9185a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f9235b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f9185a;
        return drawable != null ? f0.b.c(drawable) : this.f9237d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f9185a != null) {
            return new o(this.f9185a.getConstantState());
        }
        this.f9235b.f9222a = getChangingConfigurations();
        return this.f9235b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f9185a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f9235b.f9223b.f9216i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f9185a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f9235b.f9223b.f9215h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f9185a;
        return drawable != null ? f0.a.d(drawable) : this.f9235b.f9226e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        n nVar = this.f9235b;
        if (nVar == null) {
            return false;
        }
        m mVar = nVar.f9223b;
        if (mVar.f9220n == null) {
            mVar.f9220n = Boolean.valueOf(mVar.f9214g.a());
        }
        if (mVar.f9220n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f9235b.f9224c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f9238e && super.mutate() == this) {
            n nVar = this.f9235b;
            n nVar2 = new n();
            nVar2.f9224c = null;
            nVar2.f9225d = f9234j;
            if (nVar != null) {
                nVar2.f9222a = nVar.f9222a;
                m mVar = new m(nVar.f9223b);
                nVar2.f9223b = mVar;
                if (nVar.f9223b.f9213e != null) {
                    mVar.f9213e = new Paint(nVar.f9223b.f9213e);
                }
                if (nVar.f9223b.f9212d != null) {
                    nVar2.f9223b.f9212d = new Paint(nVar.f9223b.f9212d);
                }
                nVar2.f9224c = nVar.f9224c;
                nVar2.f9225d = nVar.f9225d;
                nVar2.f9226e = nVar.f9226e;
            }
            this.f9235b = nVar2;
            this.f9238e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z4;
        PorterDuff.Mode mode;
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        n nVar = this.f9235b;
        ColorStateList colorStateList = nVar.f9224c;
        if (colorStateList == null || (mode = nVar.f9225d) == null) {
            z4 = false;
        } else {
            this.f9236c = a(colorStateList, mode);
            invalidateSelf();
            z4 = true;
        }
        m mVar = nVar.f9223b;
        if (mVar.f9220n == null) {
            mVar.f9220n = Boolean.valueOf(mVar.f9214g.a());
        }
        if (mVar.f9220n.booleanValue()) {
            boolean zB = nVar.f9223b.f9214g.b(iArr);
            nVar.f9231k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z4;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j2) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j2);
        } else {
            super.scheduleSelf(runnable, j2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.setAlpha(i3);
        } else if (this.f9235b.f9223b.getRootAlpha() != i3) {
            this.f9235b.f9223b.setRootAlpha(i3);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z4) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            f0.a.e(drawable, z4);
        } else {
            this.f9235b.f9226e = z4;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f9237d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i3) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            m2.a.P(drawable, i3);
        } else {
            setTintList(ColorStateList.valueOf(i3));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            f0.b.h(drawable, colorStateList);
            return;
        }
        n nVar = this.f9235b;
        if (nVar.f9224c != colorStateList) {
            nVar.f9224c = colorStateList;
            this.f9236c = a(colorStateList, nVar.f9225d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            f0.b.i(drawable, mode);
            return;
        }
        n nVar = this.f9235b;
        if (nVar.f9225d != mode) {
            nVar.f9225d = mode;
            this.f9236c = a(nVar.f9224c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z4, boolean z6) {
        Drawable drawable = this.f9185a;
        return drawable != null ? drawable.setVisible(z4, z6) : super.setVisible(z4, z6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i3;
        char c2;
        int i6;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            f0.b.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        n nVar = this.f9235b;
        nVar.f9223b = new m();
        TypedArray typedArrayF = d0.b.f(resources, theme, attributeSet, a.f9168a);
        n nVar2 = this.f9235b;
        m mVar = nVar2.f9223b;
        int i7 = !d0.b.c(xmlPullParser, "tintMode") ? -1 : typedArrayF.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i7 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i7 != 5) {
            if (i7 != 9) {
                switch (i7) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        nVar2.f9225d = mode;
        ColorStateList colorStateListA = null;
        int i8 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            typedArrayF.getValue(1, typedValue);
            int i9 = typedValue.type;
            if (i9 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i9 >= 28 && i9 <= 31) {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = typedArrayF.getResources();
                int resourceId = typedArrayF.getResourceId(1, 0);
                ThreadLocal threadLocal = d0.c.f8261a;
                try {
                    colorStateListA = d0.c.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e7) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e7);
                }
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            nVar2.f9224c = colorStateList;
        }
        boolean z4 = nVar2.f9226e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z4 = typedArrayF.getBoolean(5, z4);
        }
        nVar2.f9226e = z4;
        float f = mVar.f9217j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayF.getFloat(7, f);
        }
        mVar.f9217j = f;
        float f3 = mVar.f9218k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f3 = typedArrayF.getFloat(8, f3);
        }
        mVar.f9218k = f3;
        if (mVar.f9217j <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f3 > 0.0f) {
            mVar.f9215h = typedArrayF.getDimension(3, mVar.f9215h);
            float dimension = typedArrayF.getDimension(2, mVar.f9216i);
            mVar.f9216i = dimension;
            if (mVar.f9215h <= 0.0f) {
                throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = mVar.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = typedArrayF.getFloat(4, alpha);
                }
                mVar.setAlpha(alpha);
                String string = typedArrayF.getString(0);
                if (string != null) {
                    mVar.m = string;
                    mVar.f9221o.put(string, mVar);
                }
                typedArrayF.recycle();
                nVar.f9222a = getChangingConfigurations();
                nVar.f9231k = true;
                n nVar3 = this.f9235b;
                m mVar2 = nVar3.f9223b;
                ArrayDeque arrayDeque = new ArrayDeque();
                j jVar = mVar2.f9214g;
                p.b bVar = mVar2.f9221o;
                arrayDeque.push(jVar);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z6 = true;
                while (eventType != i8 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        j jVar2 = (j) arrayDeque.peek();
                        i3 = depth;
                        if ("path".equals(name)) {
                            i iVar = new i();
                            iVar.f9187e = 0.0f;
                            iVar.f9188g = 1.0f;
                            iVar.f9189h = 1.0f;
                            iVar.f9190i = 0.0f;
                            iVar.f9191j = 1.0f;
                            iVar.f9192k = 0.0f;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            iVar.f9193l = cap2;
                            Paint.Join join2 = Paint.Join.MITER;
                            iVar.m = join2;
                            iVar.f9194n = 4.0f;
                            TypedArray typedArrayF2 = d0.b.f(resources, theme, attributeSet, a.f9170c);
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                String string2 = typedArrayF2.getString(0);
                                if (string2 != null) {
                                    iVar.f9206b = string2;
                                }
                                String string3 = typedArrayF2.getString(2);
                                if (string3 != null) {
                                    iVar.f9205a = u3.f.j(string3);
                                }
                                iVar.f = d0.b.b(typedArrayF2, xmlPullParser, theme, "fillColor", 1);
                                float f7 = iVar.f9189h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                    f7 = typedArrayF2.getFloat(12, f7);
                                }
                                iVar.f9189h = f7;
                                int i10 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayF2.getInt(8, -1) : -1;
                                Paint.Cap cap3 = iVar.f9193l;
                                if (i10 == 0) {
                                    cap = cap2;
                                } else if (i10 != 1) {
                                    cap = i10 != 2 ? cap3 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                iVar.f9193l = cap;
                                int i11 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayF2.getInt(9, -1) : -1;
                                Paint.Join join3 = iVar.m;
                                if (i11 == 0) {
                                    join = join2;
                                } else if (i11 != 1) {
                                    join = i11 != 2 ? join3 : Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.ROUND;
                                }
                                iVar.m = join;
                                float f8 = iVar.f9194n;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                    f8 = typedArrayF2.getFloat(10, f8);
                                }
                                iVar.f9194n = f8;
                                iVar.f9186d = d0.b.b(typedArrayF2, xmlPullParser, theme, "strokeColor", 3);
                                float f9 = iVar.f9188g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                    f9 = typedArrayF2.getFloat(11, f9);
                                }
                                iVar.f9188g = f9;
                                float f10 = iVar.f9187e;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                    f10 = typedArrayF2.getFloat(4, f10);
                                }
                                iVar.f9187e = f10;
                                float f11 = iVar.f9191j;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                    f11 = typedArrayF2.getFloat(6, f11);
                                }
                                iVar.f9191j = f11;
                                float f12 = iVar.f9192k;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                    f12 = typedArrayF2.getFloat(7, f12);
                                }
                                iVar.f9192k = f12;
                                float f13 = iVar.f9190i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                    f13 = typedArrayF2.getFloat(5, f13);
                                }
                                iVar.f9190i = f13;
                                int i12 = iVar.f9207c;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                    i12 = typedArrayF2.getInt(13, i12);
                                }
                                iVar.f9207c = i12;
                            }
                            typedArrayF2.recycle();
                            jVar2.f9196b.add(iVar);
                            if (iVar.getPathName() != null) {
                                bVar.put(iVar.getPathName(), iVar);
                            }
                            nVar3.f9222a = nVar3.f9222a;
                            z6 = false;
                            c2 = '\b';
                        } else {
                            c2 = '\b';
                            if ("clip-path".equals(name)) {
                                h hVar = new h();
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    TypedArray typedArrayF3 = d0.b.f(resources, theme, attributeSet, a.f9171d);
                                    String string4 = typedArrayF3.getString(0);
                                    if (string4 != null) {
                                        hVar.f9206b = string4;
                                    }
                                    String string5 = typedArrayF3.getString(1);
                                    if (string5 != null) {
                                        hVar.f9205a = u3.f.j(string5);
                                    }
                                    hVar.f9207c = !d0.b.c(xmlPullParser, "fillType") ? 0 : typedArrayF3.getInt(2, 0);
                                    typedArrayF3.recycle();
                                }
                                jVar2.f9196b.add(hVar);
                                if (hVar.getPathName() != null) {
                                    bVar.put(hVar.getPathName(), hVar);
                                }
                                nVar3.f9222a = nVar3.f9222a;
                            } else if ("group".equals(name)) {
                                j jVar3 = new j();
                                TypedArray typedArrayF4 = d0.b.f(resources, theme, attributeSet, a.f9169b);
                                float f14 = jVar3.f9197c;
                                if (d0.b.c(xmlPullParser, "rotation")) {
                                    f14 = typedArrayF4.getFloat(5, f14);
                                }
                                jVar3.f9197c = f14;
                                jVar3.f9198d = typedArrayF4.getFloat(1, jVar3.f9198d);
                                jVar3.f9199e = typedArrayF4.getFloat(2, jVar3.f9199e);
                                float f15 = jVar3.f;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                    f15 = typedArrayF4.getFloat(3, f15);
                                }
                                jVar3.f = f15;
                                float f16 = jVar3.f9200g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                    f16 = typedArrayF4.getFloat(4, f16);
                                }
                                jVar3.f9200g = f16;
                                float f17 = jVar3.f9201h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                    f17 = typedArrayF4.getFloat(6, f17);
                                }
                                jVar3.f9201h = f17;
                                float f18 = jVar3.f9202i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                    f18 = typedArrayF4.getFloat(7, f18);
                                }
                                jVar3.f9202i = f18;
                                String string6 = typedArrayF4.getString(0);
                                if (string6 != null) {
                                    jVar3.f9204k = string6;
                                }
                                jVar3.c();
                                typedArrayF4.recycle();
                                jVar2.f9196b.add(jVar3);
                                arrayDeque.push(jVar3);
                                if (jVar3.getGroupName() != null) {
                                    bVar.put(jVar3.getGroupName(), jVar3);
                                }
                                nVar3.f9222a = nVar3.f9222a;
                            }
                        }
                        i6 = 1;
                    } else {
                        i3 = depth;
                        c2 = '\b';
                        i6 = 1;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i8 = i6;
                    depth = i3;
                }
                if (!z6) {
                    this.f9236c = a(nVar.f9224c, nVar.f9225d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public p(n nVar) {
        this.f = true;
        this.f9239g = new float[9];
        this.f9240h = new Matrix();
        this.f9241i = new Rect();
        this.f9235b = nVar;
        this.f9236c = a(nVar.f9224c, nVar.f9225d);
    }
}
