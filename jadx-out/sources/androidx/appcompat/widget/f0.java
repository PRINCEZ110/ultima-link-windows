package androidx.appcompat.widget;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class f0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f770d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f771a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f773c;

    public /* synthetic */ f0() {
    }

    public KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((a0.u) ((t4.b) this.f773c).f10355a).getClass();
        if (keyListener instanceof y0.e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new y0.e(keyListener);
    }

    public void b(AttributeSet attributeSet, int i3) {
        switch (this.f771a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f772b;
                androidx.appcompat.app.u0 u0VarJ = androidx.appcompat.app.u0.J(absSeekBar.getContext(), attributeSet, f770d, i3);
                Drawable drawableZ = u0VarJ.z(0);
                if (drawableZ != null) {
                    if (drawableZ instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableZ;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i6 = 0; i6 < numberOfFrames; i6++) {
                            Drawable drawableE = e(animationDrawable.getFrame(i6), true);
                            drawableE.setLevel(10000);
                            animationDrawable2.addFrame(drawableE, animationDrawable.getDuration(i6));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableZ = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableZ);
                }
                Drawable drawableZ2 = u0VarJ.z(1);
                if (drawableZ2 != null) {
                    absSeekBar.setProgressDrawable(e(drawableZ2, false));
                }
                u0VarJ.L();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f772b).getContext().obtainStyledAttributes(attributeSet, e.a.f8355j, i3, 0);
                try {
                    boolean z4 = true;
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z4 = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    d(z4);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public y0.b c(InputConnection inputConnection, EditorInfo editorInfo) {
        t4.b bVar = (t4.b) this.f773c;
        if (inputConnection == null) {
            bVar.getClass();
            inputConnection = null;
        } else {
            a0.u uVar = (a0.u) bVar.f10355a;
            uVar.getClass();
            if (!(inputConnection instanceof y0.b)) {
                inputConnection = new y0.b((EditText) uVar.f38b, inputConnection, editorInfo);
            }
        }
        return (y0.b) inputConnection;
    }

    public void d(boolean z4) {
        y0.i iVar = (y0.i) ((a0.u) ((t4.b) this.f773c).f10355a).f39c;
        if (iVar.f10820c != z4) {
            if (iVar.f10819b != null) {
                androidx.emoji2.text.k kVarA = androidx.emoji2.text.k.a();
                m3 m3Var = iVar.f10819b;
                kVarA.getClass();
                no.nordicsemi.android.support.v18.scanner.b.h(m3Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = kVarA.f1590a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    kVarA.f1591b.remove(m3Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            iVar.f10820c = z4;
            if (z4) {
                y0.i.a(iVar.f10818a, androidx.emoji2.text.k.a().b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable e(Drawable drawable, boolean z4) {
        if (drawable instanceof f0.h) {
            ((f0.i) ((f0.h) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i3 = 0; i3 < numberOfLayers; i3++) {
                    int id = layerDrawable.getId(i3);
                    drawableArr[i3] = e(layerDrawable.getDrawable(i3), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i6 = 0; i6 < numberOfLayers; i6++) {
                    layerDrawable2.setId(i6, layerDrawable.getId(i6));
                    layerDrawable2.setLayerGravity(i6, layerDrawable.getLayerGravity(i6));
                    layerDrawable2.setLayerWidth(i6, layerDrawable.getLayerWidth(i6));
                    layerDrawable2.setLayerHeight(i6, layerDrawable.getLayerHeight(i6));
                    layerDrawable2.setLayerInsetLeft(i6, layerDrawable.getLayerInsetLeft(i6));
                    layerDrawable2.setLayerInsetRight(i6, layerDrawable.getLayerInsetRight(i6));
                    layerDrawable2.setLayerInsetTop(i6, layerDrawable.getLayerInsetTop(i6));
                    layerDrawable2.setLayerInsetBottom(i6, layerDrawable.getLayerInsetBottom(i6));
                    layerDrawable2.setLayerInsetStart(i6, layerDrawable.getLayerInsetStart(i6));
                    layerDrawable2.setLayerInsetEnd(i6, layerDrawable.getLayerInsetEnd(i6));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.f773c) == null) {
                    this.f773c = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z4 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    public f0(AbsSeekBar absSeekBar) {
        this.f772b = absSeekBar;
    }

    public f0(EditText editText) {
        this.f772b = editText;
        this.f773c = new t4.b(editText);
    }
}
