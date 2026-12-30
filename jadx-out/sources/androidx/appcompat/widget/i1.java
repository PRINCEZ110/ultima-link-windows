package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final RectF f819l = new RectF();
    public static final ConcurrentHashMap m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f820a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f821b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f822c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f823d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f824e = -1.0f;
    public int[] f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f825g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextPaint f826h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f827i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f828j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f1 f829k;

    static {
        new ConcurrentHashMap();
    }

    public i1(TextView textView) {
        this.f827i = textView;
        this.f828j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f829k = new g1();
        } else {
            this.f829k = new f1();
        }
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i3 : iArr) {
                if (i3 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i3)) < 0) {
                    arrayList.add(Integer.valueOf(i3));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i6 = 0; i6 < size; i6++) {
                    iArr2[i6] = ((Integer) arrayList.get(i6)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = m;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            concurrentHashMap.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e7) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e7);
            return null;
        }
    }

    public static Object e(Object obj, String str, Object obj2) {
        try {
            return d(str).invoke(obj, null);
        } catch (Exception e7) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e7);
            return obj2;
        }
    }

    public final void a() {
        if (f()) {
            if (this.f821b) {
                if (this.f827i.getMeasuredHeight() <= 0 || this.f827i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f829k.b(this.f827i) ? 1048576 : (this.f827i.getMeasuredWidth() - this.f827i.getTotalPaddingLeft()) - this.f827i.getTotalPaddingRight();
                int height = (this.f827i.getHeight() - this.f827i.getCompoundPaddingBottom()) - this.f827i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f819l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fC = c(rectF);
                        if (fC != this.f827i.getTextSize()) {
                            g(0, fC);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f821b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i3 = length - 1;
        int i6 = 0;
        int i7 = 1;
        while (i7 <= i3) {
            int i8 = (i7 + i3) / 2;
            int i9 = this.f[i8];
            TextView textView = this.f827i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int iB = c1.b(textView);
            TextPaint textPaint = this.f826h;
            if (textPaint == null) {
                this.f826h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f826h.set(textView.getPaint());
            this.f826h.setTextSize(i9);
            StaticLayout staticLayoutA = e1.a(text, (Layout.Alignment) e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), iB, textView, this.f826h, this.f829k);
            if ((iB == -1 || (staticLayoutA.getLineCount() <= iB && staticLayoutA.getLineEnd(staticLayoutA.getLineCount() - 1) == text.length())) && staticLayoutA.getHeight() <= rectF.bottom) {
                int i10 = i8 + 1;
                i6 = i7;
                i7 = i10;
            } else {
                i6 = i8 - 1;
                i3 = i6;
            }
        }
        return this.f[i6];
    }

    public final boolean f() {
        return j() && this.f820a != 0;
    }

    public final void g(int i3, float f) {
        Context context = this.f828j;
        float fApplyDimension = TypedValue.applyDimension(i3, f, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f827i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zA = d1.a(textView);
            if (textView.getLayout() != null) {
                this.f821b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(textView, null);
                    }
                } catch (Exception e7) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e7);
                }
                if (zA) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean h() {
        if (j() && this.f820a == 1) {
            if (!this.f825g || this.f.length == 0) {
                int iFloor = ((int) Math.floor((this.f824e - this.f823d) / this.f822c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i3 = 0; i3 < iFloor; i3++) {
                    iArr[i3] = Math.round((i3 * this.f822c) + this.f823d);
                }
                this.f = b(iArr);
            }
            this.f821b = true;
        } else {
            this.f821b = false;
        }
        return this.f821b;
    }

    public final boolean i() {
        int[] iArr = this.f;
        int length = iArr.length;
        boolean z4 = length > 0;
        this.f825g = z4;
        if (z4) {
            this.f820a = 1;
            this.f823d = iArr[0];
            this.f824e = iArr[length - 1];
            this.f822c = -1.0f;
        }
        return z4;
    }

    public final boolean j() {
        return !(this.f827i instanceof AppCompatEditText);
    }

    public final void k(float f, float f3, float f7) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        }
        if (f3 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f3 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        }
        if (f7 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f7 + "px) is less or equal to (0px)");
        }
        this.f820a = 1;
        this.f823d = f;
        this.f824e = f3;
        this.f822c = f7;
        this.f825g = false;
    }
}
