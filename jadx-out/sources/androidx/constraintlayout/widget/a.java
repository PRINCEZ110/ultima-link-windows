package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConstraintAttribute$AttributeType f1250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1253e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1254g;

    public a(a aVar, Object obj) {
        this.f1249a = aVar.f1249a;
        this.f1250b = aVar.f1250b;
        h(obj);
    }

    public static int a(int i3) {
        int i6 = (i3 & (~(i3 >> 31))) - 255;
        return (i6 & (i6 >> 31)) + 255;
    }

    public static void e(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), q.f1395e);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object string2 = null;
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType = null;
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 1) {
                string2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.f;
            } else if (index == 3) {
                string2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.f1232c;
            } else if (index == 2) {
                string2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.f1233d;
            } else {
                ConstraintAttribute$AttributeType constraintAttribute$AttributeType2 = ConstraintAttribute$AttributeType.f1235g;
                if (index == 7) {
                    string2 = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == 4) {
                    string2 = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 5) {
                    string2 = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.f1231b;
                } else if (index == 6) {
                    string2 = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.f1230a;
                } else if (index == 8) {
                    string2 = typedArrayObtainStyledAttributes.getString(index);
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.f1234e;
                }
                constraintAttribute$AttributeType = constraintAttribute$AttributeType2;
            }
        }
        if (string != null && string2 != null) {
            a aVar = new a();
            aVar.f1249a = string;
            aVar.f1250b = constraintAttribute$AttributeType;
            aVar.h(string2);
            map.put(string, aVar);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void f(View view, HashMap map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            a aVar = (a) map.get(str);
            String strH = a3.n.h("set", str);
            try {
                int iOrdinal = aVar.f1250b.ordinal();
                Class cls2 = Integer.TYPE;
                Class cls3 = Float.TYPE;
                switch (iOrdinal) {
                    case 0:
                        cls.getMethod(strH, cls2).invoke(view, Integer.valueOf(aVar.f1251c));
                        break;
                    case 1:
                        cls.getMethod(strH, cls3).invoke(view, Float.valueOf(aVar.f1252d));
                        break;
                    case 2:
                        cls.getMethod(strH, cls2).invoke(view, Integer.valueOf(aVar.f1254g));
                        break;
                    case 3:
                        Method method = cls.getMethod(strH, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(aVar.f1254g);
                        method.invoke(view, colorDrawable);
                        break;
                    case 4:
                        cls.getMethod(strH, CharSequence.class).invoke(view, aVar.f1253e);
                        break;
                    case 5:
                        cls.getMethod(strH, Boolean.TYPE).invoke(view, Boolean.valueOf(aVar.f));
                        break;
                    case 6:
                        cls.getMethod(strH, cls3).invoke(view, Float.valueOf(aVar.f1252d));
                        break;
                }
            } catch (IllegalAccessException e7) {
                StringBuilder sbR = a3.n.r(" Custom Attribute \"", str, "\" not found on ");
                sbR.append(cls.getName());
                Log.e("TransitionLayout", sbR.toString());
                e7.printStackTrace();
            } catch (NoSuchMethodException e8) {
                Log.e("TransitionLayout", e8.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                Log.e("TransitionLayout", cls.getName() + " must have a method " + strH);
            } catch (InvocationTargetException e9) {
                StringBuilder sbR2 = a3.n.r(" Custom Attribute \"", str, "\" not found on ");
                sbR2.append(cls.getName());
                Log.e("TransitionLayout", sbR2.toString());
                e9.printStackTrace();
            }
        }
    }

    public final float b() {
        switch (this.f1250b.ordinal()) {
            case 0:
                return this.f1251c;
            case 1:
                return this.f1252d;
            case 2:
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
                throw new RuntimeException("Cannot interpolate String");
            case 5:
                return this.f ? 0.0f : 1.0f;
            case 6:
                return this.f1252d;
            default:
                return Float.NaN;
        }
    }

    public final void c(float[] fArr) {
        switch (this.f1250b.ordinal()) {
            case 0:
                fArr[0] = this.f1251c;
                return;
            case 1:
                fArr[0] = this.f1252d;
                return;
            case 2:
            case 3:
                int i3 = this.f1254g;
                int i6 = (i3 >> 24) & 255;
                float fPow = (float) Math.pow(((i3 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i3 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i3 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i6 / 255.0f;
                return;
            case 4:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 5:
                fArr[0] = this.f ? 0.0f : 1.0f;
                return;
            case 6:
                fArr[0] = this.f1252d;
                return;
            default:
                return;
        }
    }

    public final int d() {
        int iOrdinal = this.f1250b.ordinal();
        return (iOrdinal == 2 || iOrdinal == 3) ? 4 : 1;
    }

    public final void g(View view, float[] fArr) {
        Class<?> cls = view.getClass();
        StringBuilder sb = new StringBuilder("set");
        String str = this.f1249a;
        sb.append(str);
        String string = sb.toString();
        try {
            int iOrdinal = this.f1250b.ordinal();
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            boolean z4 = true;
            switch (iOrdinal) {
                case 0:
                    cls.getMethod(string, cls2).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 1:
                    cls.getMethod(string, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 2:
                    cls.getMethod(string, cls2).invoke(view, Integer.valueOf((a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (a((int) (fArr[3] * 255.0f)) << 24) | (a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 3:
                    Method method = cls.getMethod(string, Drawable.class);
                    int iA = (a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (a((int) (fArr[3] * 255.0f)) << 24) | (a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(iA);
                    method.invoke(view, colorDrawable);
                    return;
                case 4:
                    throw new RuntimeException("unable to interpolate strings " + str);
                case 5:
                    Method method2 = cls.getMethod(string, Boolean.TYPE);
                    if (fArr[0] <= 0.5f) {
                        z4 = false;
                    }
                    method2.invoke(view, Boolean.valueOf(z4));
                    return;
                case 6:
                    cls.getMethod(string, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e7) {
            StringBuilder sbR = a3.n.r("cannot access method ", string, "on View \"");
            sbR.append(no.nordicsemi.android.support.v18.scanner.b.G(view));
            sbR.append("\"");
            Log.e("TransitionLayout", sbR.toString());
            e7.printStackTrace();
        } catch (NoSuchMethodException e8) {
            StringBuilder sbR2 = a3.n.r("no method ", string, "on View \"");
            sbR2.append(no.nordicsemi.android.support.v18.scanner.b.G(view));
            sbR2.append("\"");
            Log.e("TransitionLayout", sbR2.toString());
            e8.printStackTrace();
        } catch (InvocationTargetException e9) {
            e9.printStackTrace();
        }
    }

    public final void h(Object obj) {
        switch (this.f1250b.ordinal()) {
            case 0:
                this.f1251c = ((Integer) obj).intValue();
                break;
            case 1:
                this.f1252d = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.f1254g = ((Integer) obj).intValue();
                break;
            case 4:
                this.f1253e = (String) obj;
                break;
            case 5:
                this.f = ((Boolean) obj).booleanValue();
                break;
            case 6:
                this.f1252d = ((Float) obj).floatValue();
                break;
        }
    }
}
