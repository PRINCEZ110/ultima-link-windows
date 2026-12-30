package u3;

import a3.n;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.u0;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.n2;
import androidx.core.widget.q;
import androidx.core.widget.r;
import androidx.core.widget.s;
import androidx.core.widget.t;
import androidx.core.widget.u;
import androidx.room.p;
import c3.m;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.collections.builders.ListBuilder;
import n0.a1;
import n0.h0;
import n0.i0;
import n0.i1;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f10522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f10523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f10524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f10525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f10526e;
    public static boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Field f10527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f10528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f10529i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile a2.c f10530j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile a2.b f10531k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f10532l;
    public static boolean m;

    public static l0.d B(AppCompatTextView appCompatTextView) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            return new l0.d(t.b(appCompatTextView));
        }
        TextPaint textPaint = new TextPaint(appCompatTextView.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int iA = r.a(appCompatTextView);
        int iD = r.d(appCompatTextView);
        if (appCompatTextView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i3 < 28 || (appCompatTextView.getInputType() & 15) != 3) {
            boolean z4 = q.b(appCompatTextView) == 1;
            switch (q.c(appCompatTextView)) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z4) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(t.a(s.a(q.d(appCompatTextView)))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new l0.d(textPaint, textDirectionHeuristic, iA, iD);
    }

    public static String D(String str, String str2) {
        s5.d.e(str, "tableName");
        s5.d.e(str2, "triggerType");
        return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
    }

    public static boolean E(int i3, Rect rect, Rect rect2) {
        if (i3 == 17) {
            int i6 = rect.right;
            int i7 = rect2.right;
            return (i6 > i7 || rect.left >= i7) && rect.left > rect2.left;
        }
        if (i3 == 33) {
            int i8 = rect.bottom;
            int i9 = rect2.bottom;
            return (i8 > i9 || rect.top >= i9) && rect.top > rect2.top;
        }
        if (i3 == 66) {
            int i10 = rect.left;
            int i11 = rect2.left;
            return (i10 < i11 || rect.right <= i11) && rect.right < rect2.right;
        }
        if (i3 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i12 = rect.top;
        int i13 = rect2.top;
        return (i12 < i13 || rect.bottom <= i13) && rect.bottom < rect2.bottom;
    }

    public static boolean G(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static int H(int i3, float f3, int i6) {
        return e0.a.c(e0.a.e(i6, Math.round(Color.alpha(i6) * f3)), i3);
    }

    public static int I(int i3, Rect rect, Rect rect2) {
        int i6;
        int i7;
        if (i3 == 17) {
            i6 = rect.left;
            i7 = rect2.right;
        } else if (i3 == 33) {
            i6 = rect.top;
            i7 = rect2.bottom;
        } else if (i3 == 66) {
            i6 = rect2.left;
            i7 = rect.right;
        } else {
            if (i3 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i6 = rect2.top;
            i7 = rect.bottom;
        }
        return Math.max(0, i6 - i7);
    }

    public static int J(int i3, Rect rect, Rect rect2) {
        if (i3 != 17) {
            if (i3 != 33) {
                if (i3 != 66) {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static void M(String str) {
        IBinder iBinder;
        if (!"command_update_activity".equals(str) || (iBinder = (IBinder) com.bytedance.tools.codelocator.utils.a.b(Class.forName("android.os.ServiceManager"), "getService", String.class).invoke(null, "activity")) == null) {
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            iBinder.transact(1599295570, parcelObtain, null, 0);
        } catch (Throwable unused) {
        }
        parcelObtain.recycle();
    }

    public static final Cursor N(p pVar, i1.d dVar) {
        s5.d.e(pVar, "db");
        s5.d.e(dVar, "sqLiteQuery");
        return pVar.query(dVar, (CancellationSignal) null);
    }

    public static void O(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        f0.b.h(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static void R(TextView textView, int i3) {
        no.nordicsemi.android.support.v18.scanner.b.g(i3);
        if (Build.VERSION.SDK_INT >= 28) {
            t.c(textView, i3);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i6 = androidx.core.widget.p.a(textView) ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i3 > Math.abs(i6)) {
            textView.setPadding(textView.getPaddingLeft(), i3 + i6, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void S(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = a1.f9068a;
        boolean zA = h0.a(checkableImageButton);
        boolean z4 = onLongClickListener != null;
        boolean z6 = zA || z4;
        checkableImageButton.setFocusable(z6);
        checkableImageButton.setClickable(zA);
        checkableImageButton.setPressable(zA);
        checkableImageButton.setLongClickable(z4);
        i0.s(checkableImageButton, z6 ? 1 : 2);
    }

    public static void T(TextView textView, int i3) {
        no.nordicsemi.android.support.v18.scanner.b.g(i3);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i6 = androidx.core.widget.p.a(textView) ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i3 > Math.abs(i6)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i3 - i6);
        }
    }

    public static void V(View view, String str) {
        if (view.getTag(2131204507) == null) {
            view.setTag(2131204507, str);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                V(viewGroup.getChildAt(i3), str);
            }
        }
    }

    public static ActionMode.Callback W(ActionMode.Callback callback) {
        return (!(callback instanceof u) || Build.VERSION.SDK_INT < 26) ? callback : ((u) callback).f1521a;
    }

    public static ActionMode.Callback X(ActionMode.Callback callback, TextView textView) {
        int i3 = Build.VERSION.SDK_INT;
        return (i3 < 26 || i3 > 27 || (callback instanceof u) || callback == null) ? callback : new u(callback, textView);
    }

    public static byte Z(Boolean bool) {
        if (bool != null) {
            return !bool.booleanValue() ? (byte) 0 : (byte) 1;
        }
        return (byte) -1;
    }

    public static Parcelable a0(String str, Bundle bundle) {
        ClassLoader classLoader = f.class.getClassLoader();
        m.d(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            return null;
        }
        bundle2.setClassLoader(classLoader);
        return bundle2.getParcelable(str);
    }

    public static String b0(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String string;
        int i3 = 0;
        int i6 = 0;
        while (true) {
            length = objArr.length;
            if (i6 >= length) {
                break;
            }
            Object obj = objArr[i6];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e7) {
                    String name = obj.getClass().getName();
                    String hexString = Integer.toHexString(System.identityHashCode(obj));
                    StringBuilder sb = new StringBuilder(name.length() + 1 + String.valueOf(hexString).length());
                    sb.append(name);
                    sb.append("@");
                    sb.append(hexString);
                    String string2 = sb.toString();
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(string2), (Throwable) e7);
                    String name2 = e7.getClass().getName();
                    StringBuilder sb2 = new StringBuilder(name2.length() + string2.length() + 8 + 1);
                    sb2.append("<");
                    sb2.append(string2);
                    sb2.append(" threw ");
                    sb2.append(name2);
                    sb2.append(">");
                    string = sb2.toString();
                }
            }
            objArr[i6] = string;
            i6++;
        }
        StringBuilder sb3 = new StringBuilder(str.length() + (length * 16));
        int i7 = 0;
        while (true) {
            length2 = objArr.length;
            if (i3 >= length2 || (iIndexOf = str.indexOf("%s", i7)) == -1) {
                break;
            }
            sb3.append((CharSequence) str, i7, iIndexOf);
            sb3.append(objArr[i3]);
            i3++;
            i7 = iIndexOf + 2;
        }
        sb3.append((CharSequence) str, i7, str.length());
        if (i3 < length2) {
            sb3.append(" [");
            sb3.append(objArr[i3]);
            for (int i8 = i3 + 1; i8 < objArr.length; i8++) {
                sb3.append(", ");
                sb3.append(objArr[i8]);
            }
            sb3.append(']');
        }
        return sb3.toString();
    }

    public static Boolean c0(byte b3) {
        if (b3 == 0) {
            return Boolean.FALSE;
        }
        if (b3 != 1) {
            return null;
        }
        return Boolean.TRUE;
    }

    public static void d(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                f0.b.h(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                f0.b.h(drawable, ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                f0.b.i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static void d0(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        Parcelable parcelableA0 = a0("MapOptions", bundle);
        if (parcelableA0 != null) {
            e0(bundle2, "MapOptions", parcelableA0);
        }
        Parcelable parcelableA1 = a0("StreetViewPanoramaOptions", bundle);
        if (parcelableA1 != null) {
            e0(bundle2, "StreetViewPanoramaOptions", parcelableA1);
        }
        Parcelable parcelableA2 = a0("camera", bundle);
        if (parcelableA2 != null) {
            e0(bundle2, "camera", parcelableA2);
        }
        if (bundle.containsKey("position")) {
            bundle2.putString("position", bundle.getString("position"));
        }
        if (bundle.containsKey("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT")) {
            bundle2.putBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", bundle.getBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", false));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static boolean e(int i3, Rect rect, Rect rect2, Rect rect3) {
        int I;
        int i6;
        int i7;
        boolean zF = f(i3, rect, rect2);
        if (f(i3, rect, rect3) || !zF) {
            return false;
        }
        if (i3 != 17) {
            if (i3 != 33) {
                if (i3 != 66) {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    if (rect.bottom <= rect3.top) {
                        if (i3 != 17 && i3 != 66) {
                            I = I(i3, rect, rect2);
                            if (i3 != 17) {
                                i6 = rect.left;
                                i7 = rect3.left;
                            } else if (i3 != 33) {
                                i6 = rect.top;
                                i7 = rect3.top;
                            } else if (i3 != 66) {
                                i6 = rect3.right;
                                i7 = rect.right;
                            } else {
                                if (i3 == 130) {
                                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                }
                                i6 = rect3.bottom;
                                i7 = rect.bottom;
                            }
                            if (I < Math.max(1, i6 - i7)) {
                                return false;
                            }
                        }
                    }
                } else if (rect.right <= rect3.left) {
                    if (i3 != 17) {
                        I = I(i3, rect, rect2);
                        if (i3 != 17) {
                            i6 = rect.left;
                            i7 = rect3.left;
                        } else if (i3 != 33) {
                            i6 = rect.top;
                            i7 = rect3.top;
                        } else if (i3 != 66) {
                            i6 = rect3.right;
                            i7 = rect.right;
                        } else {
                            if (i3 == 130) {
                                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            }
                            i6 = rect3.bottom;
                            i7 = rect.bottom;
                        }
                        if (I < Math.max(1, i6 - i7)) {
                            return false;
                        }
                    }
                }
            } else if (rect.top >= rect3.bottom) {
                if (i3 != 17) {
                    I = I(i3, rect, rect2);
                    if (i3 != 17) {
                        i6 = rect.left;
                        i7 = rect3.left;
                    } else if (i3 != 33) {
                        i6 = rect.top;
                        i7 = rect3.top;
                    } else if (i3 != 66) {
                        i6 = rect3.right;
                        i7 = rect.right;
                    } else {
                        if (i3 == 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        i6 = rect3.bottom;
                        i7 = rect.bottom;
                    }
                    if (I < Math.max(1, i6 - i7)) {
                        return false;
                    }
                }
            }
        } else if (rect.left >= rect3.right) {
            if (i3 != 17) {
                I = I(i3, rect, rect2);
                if (i3 != 17) {
                    i6 = rect.left;
                    i7 = rect3.left;
                } else if (i3 != 33) {
                    i6 = rect.top;
                    i7 = rect3.top;
                } else if (i3 != 66) {
                    i6 = rect3.right;
                    i7 = rect.right;
                } else {
                    if (i3 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i6 = rect3.bottom;
                    i7 = rect.bottom;
                }
                if (I < Math.max(1, i6 - i7)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void e0(Bundle bundle, String str, Parcelable parcelable) {
        ClassLoader classLoader = f.class.getClassLoader();
        m.d(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.setClassLoader(classLoader);
        bundle2.putParcelable(str, parcelable);
        bundle.putBundle("map_state", bundle2);
    }

    public static boolean f(int i3, Rect rect, Rect rect2) {
        if (i3 != 17) {
            if (i3 != 33) {
                if (i3 != 66) {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static int g(int i3, int i6) {
        return e0.a.e(i3, (Color.alpha(i3) * i6) / 255);
    }

    public static ImageView.ScaleType h(int i3) {
        if (i3 == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i3 == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i3 == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i3 == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i3 != 5) {
            return i3 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    public static float[] i(float[] fArr, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i3, length);
        float[] fArr2 = new float[i3];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:45:0x0095  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a0 A[Catch: NumberFormatException -> 0x00ae, TryCatch #0 {NumberFormatException -> 0x00ae, blocks: (B:26:0x0058, B:29:0x006c, B:31:0x0072, B:35:0x007e, B:48:0x009a, B:50:0x00a0, B:56:0x00b5, B:57:0x00b8), top: B:71:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5 A[Catch: NumberFormatException -> 0x00ae, TryCatch #0 {NumberFormatException -> 0x00ae, blocks: (B:26:0x0058, B:29:0x006c, B:31:0x0072, B:35:0x007e, B:48:0x009a, B:50:0x00a0, B:56:0x00b5, B:57:0x00b8), top: B:71:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00df A[SYNTHETIC] */
    public static e0.f[] j(String str) {
        String strTrim;
        float[] fArrI;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i6 = 0;
        int i7 = 1;
        while (i7 < str.length()) {
            while (i7 < str.length()) {
                char cCharAt = str.charAt(i7);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i6, i7).trim();
                        if (strTrim.length() <= 0) {
                            if (strTrim.charAt(i3) != 'z' || strTrim.charAt(i3) == 'Z') {
                                fArrI = new float[i3];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i8 = i3;
                                    int i9 = 1;
                                    while (i9 < length) {
                                        int i10 = i3;
                                        int i11 = i10;
                                        int i12 = i11;
                                        int i13 = i12;
                                        for (int i14 = i9; i14 < strTrim.length(); i14++) {
                                            char cCharAt2 = strTrim.charAt(i14);
                                            if (cCharAt2 == ' ') {
                                                i10 = 0;
                                                i12 = 1;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        i10 = 0;
                                                        i12 = 1;
                                                        break;
                                                    case '-':
                                                        if (i14 == i9 || i10 != 0) {
                                                            i10 = 0;
                                                        } else {
                                                            i10 = 0;
                                                            i12 = 1;
                                                            i13 = 1;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i11 == 0) {
                                                            i10 = 0;
                                                            i11 = 1;
                                                        } else {
                                                            i10 = 0;
                                                            i12 = 1;
                                                            i13 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        i10 = 0;
                                                        break;
                                                }
                                            } else {
                                                i10 = 1;
                                            }
                                            if (i12 != 0) {
                                                if (i9 < i14) {
                                                    fArr[i8] = Float.parseFloat(strTrim.substring(i9, i14));
                                                    i8++;
                                                }
                                                if (i13 != 0) {
                                                    i9 = i14;
                                                } else {
                                                    i9 = i14 + 1;
                                                }
                                                i3 = 0;
                                            }
                                        }
                                        if (i9 < i14) {
                                            fArr[i8] = Float.parseFloat(strTrim.substring(i9, i14));
                                            i8++;
                                        }
                                        if (i13 != 0) {
                                            i9 = i14;
                                        } else {
                                            i9 = i14 + 1;
                                        }
                                        i3 = 0;
                                    }
                                    fArrI = i(fArr, i8);
                                    i3 = 0;
                                } catch (NumberFormatException e7) {
                                    throw new RuntimeException(n.i("error in parsing \"", strTrim, "\""), e7);
                                }
                            }
                            char cCharAt3 = strTrim.charAt(i3);
                            e0.f fVar = new e0.f();
                            fVar.f8378a = cCharAt3;
                            fVar.f8379b = fArrI;
                            arrayList.add(fVar);
                        }
                        i6 = i7;
                        i7++;
                        i3 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i7++;
            }
            strTrim = str.substring(i6, i7).trim();
            if (strTrim.length() <= 0) {
                if (strTrim.charAt(i3) != 'z') {
                    fArrI = new float[i3];
                } else {
                    fArrI = new float[i3];
                }
                char cCharAt4 = strTrim.charAt(i3);
                e0.f fVar2 = new e0.f();
                fVar2.f8378a = cCharAt4;
                fVar2.f8379b = fArrI;
                arrayList.add(fVar2);
            }
            i6 = i7;
            i7++;
            i3 = 0;
        }
        if (i7 - i6 == 1 && i6 < str.length()) {
            char cCharAt5 = str.charAt(i6);
            e0.f fVar3 = new e0.f();
            fVar3.f8378a = cCharAt5;
            fVar3.f8379b = new float[0];
            arrayList.add(fVar3);
        }
        return (e0.f[]) arrayList.toArray(new e0.f[arrayList.size()]);
    }

    public static e0.f[] k(e0.f[] fVarArr) {
        if (fVarArr == null) {
            return null;
        }
        e0.f[] fVarArr2 = new e0.f[fVarArr.length];
        for (int i3 = 0; i3 < fVarArr.length; i3++) {
            e0.f fVar = fVarArr[i3];
            e0.f fVar2 = new e0.f();
            fVar2.f8378a = fVar.f8378a;
            float[] fArr = fVar.f8379b;
            fVar2.f8379b = i(fArr, fArr.length);
            fVarArr2[i3] = fVar2;
        }
        return fVarArr2;
    }

    public static final void l(i1.a aVar) throws IOException {
        s5.d.e(aVar, "db");
        ListBuilder listBuilder = new ListBuilder();
        Cursor cursorM = aVar.M("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursorM.moveToNext()) {
            try {
                listBuilder.add(cursorM.getString(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    m2.a.g(cursorM, th);
                    throw th2;
                }
            }
        }
        cursorM.close();
        Iterator it = listBuilder.h().iterator();
        while (true) {
            m5.a aVar2 = (m5.a) it;
            if (!aVar2.hasNext()) {
                return;
            }
            String str = (String) aVar2.next();
            s5.d.d(str, "triggerName");
            if (v5.g.y0(str, "room_fts_content_sync_")) {
                aVar.l("DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static void m() {
        int i3 = f10529i;
        if (i3 > 0) {
            f10529i = i3 - 1;
        }
    }

    public static f n(int i3, double[] dArr, double[][] dArr2) {
        int i6 = dArr.length == 1 ? 2 : i3;
        double d3 = 0.0d;
        if (i6 != 0) {
            if (i6 == 2) {
                double d7 = dArr[0];
                double[] dArr3 = dArr2[0];
                r.c cVar = new r.c();
                cVar.f9938n = d7;
                cVar.f9939o = dArr3;
                return cVar;
            }
            r.b bVar = new r.b();
            int length = dArr2[0].length;
            bVar.f9936o = dArr;
            bVar.f9937p = dArr2;
            if (length > 2) {
                double d8 = 0.0d;
                int i7 = 0;
                while (i7 < dArr.length) {
                    double d9 = dArr2[i7][0];
                    if (i7 > 0) {
                        Math.hypot(d9 - d3, d9 - d8);
                    }
                    i7++;
                    d8 = d9;
                    d3 = d8;
                }
            }
            return bVar;
        }
        r.f fVar = new r.f();
        int length2 = dArr.length;
        int length3 = dArr2[0].length;
        int i8 = length2 - 1;
        Class cls = Double.TYPE;
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, i8, length3);
        double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, length2, length3);
        for (int i9 = 0; i9 < length3; i9++) {
            int i10 = 0;
            while (i10 < i8) {
                int i11 = i10 + 1;
                double d10 = dArr[i11] - dArr[i10];
                double[] dArr6 = dArr4[i10];
                double d11 = (dArr2[i11][i9] - dArr2[i10][i9]) / d10;
                dArr6[i9] = d11;
                if (i10 == 0) {
                    dArr5[i10][i9] = d11;
                } else {
                    dArr5[i10][i9] = (dArr4[i10 - 1][i9] + d11) * 0.5d;
                }
                i10 = i11;
            }
            dArr5[i8][i9] = dArr4[length2 - 2][i9];
        }
        int i12 = 0;
        while (i12 < i8) {
            int i13 = 0;
            while (i13 < length3) {
                double d12 = dArr4[i12][i13];
                if (d12 == d3) {
                    dArr5[i12][i13] = d3;
                    dArr5[i12 + 1][i13] = d3;
                } else {
                    double d13 = dArr5[i12][i13] / d12;
                    int i14 = i12 + 1;
                    double d14 = dArr5[i14][i13] / d12;
                    double dHypot = Math.hypot(d13, d14);
                    if (dHypot > 9.0d) {
                        double d15 = 3.0d / dHypot;
                        double[] dArr7 = dArr5[i12];
                        double[] dArr8 = dArr4[i12];
                        dArr7[i13] = d13 * d15 * dArr8[i13];
                        dArr5[i14][i13] = d15 * d14 * dArr8[i13];
                    }
                }
                i13++;
                d3 = 0.0d;
            }
            i12++;
            d3 = 0.0d;
        }
        fVar.f9946n = dArr;
        fVar.f9947o = dArr2;
        fVar.f9948p = dArr5;
        return fVar;
    }

    public static int o(Context context, int i3, int i6) {
        TypedValue typedValueC = o3.e.C(context, i3);
        if (typedValueC == null) {
            return i6;
        }
        int i7 = typedValueC.resourceId;
        return i7 != 0 ? c0.d.a(context, i7) : typedValueC.data;
    }

    public static int p(View view, int i3) {
        Context context = view.getContext();
        TypedValue typedValueE = o3.e.E(view.getContext(), i3, view.getClass().getCanonicalName());
        int i6 = typedValueE.resourceId;
        return i6 != 0 ? c0.d.a(context, i6) : typedValueE.data;
    }

    public static ColorStateList q(Context context, TypedArray typedArray, int i3) {
        int resourceId;
        ColorStateList colorStateListC;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0 || (colorStateListC = c0.e.c(context, resourceId)) == null) ? typedArray.getColorStateList(i3) : colorStateListC;
    }

    public static ColorStateList r(Context context, u0 u0Var, int i3) {
        int resourceId;
        ColorStateList colorStateListC;
        TypedArray typedArray = (TypedArray) u0Var.f423c;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0 || (colorStateListC = c0.e.c(context, resourceId)) == null) ? u0Var.x(i3) : colorStateListC;
    }

    public static int s(Context context, TypedArray typedArray, int i3, int i6) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i3, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i3, i6);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i6);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static Drawable t(Context context, int i3) {
        return n2.b().c(context, i3);
    }

    public static Drawable u(Context context, TypedArray typedArray, int i3) {
        int resourceId;
        Drawable drawableT;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0 || (drawableT = t(context, resourceId)) == null) ? typedArray.getDrawable(i3) : drawableT;
    }

    public abstract void A(double d3, double[] dArr);

    public abstract double[] C();

    public abstract boolean F();

    public abstract void P(boolean z4);

    public abstract void Q(boolean z4);

    public void U(View view, int i3) {
        if (!m) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f10532l = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            m = true;
        }
        Field field = f10532l;
        if (field != null) {
            try {
                f10532l.setInt(view, i3 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public abstract TransformationMethod Y(TransformationMethod transformationMethod);

    public abstract InputFilter[] v(InputFilter[] inputFilterArr);

    public abstract double w(double d3);

    public abstract void x(double d3, double[] dArr);

    public abstract void y(double d3, float[] fArr);

    public abstract double z(double d3);

    public void L() {
    }

    @Override // n0.i1
    public void c() {
    }

    public void K(FloatingActionButton floatingActionButton) {
    }

    @Override // n0.i1
    public void b(View view) {
    }
}
