package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Xml;
import android.widget.ImageView;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import okhttp3.Protocol;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f756d;

    public d0(Protocol protocol, int i3, String str) {
        this.f753a = 2;
        this.f755c = protocol;
        this.f754b = i3;
        this.f756d = str;
    }

    public static d0 b(Resources resources, int i3, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        float f;
        float f3;
        Shader.TileMode tileMode;
        Shader radialGradient;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i3);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = d0.c.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new d0((Shader) null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayF = d0.b.f(resources, theme, attributeSetAsAttributeSet, z.a.f11079d);
        float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayF.getFloat(8, 0.0f) : 0.0f;
        float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayF.getFloat(9, 0.0f) : 0.0f;
        float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayF.getFloat(10, 0.0f) : 0.0f;
        float f10 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayF.getFloat(11, 0.0f) : 0.0f;
        float f11 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayF.getFloat(3, 0.0f) : 0.0f;
        float f12 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayF.getFloat(4, 0.0f) : 0.0f;
        int i6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", com.umeng.analytics.pro.f.f7349y) != null ? typedArrayF.getInt(2, 0) : 0;
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayF.getColor(0, 0) : 0;
        boolean z4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayF.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayF.getColor(1, 0) : 0;
        int i7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayF.getInt(6, 0) : 0;
        float f13 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayF.getFloat(5, 0.0f) : 0.0f;
        typedArrayF.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f14 = f13;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f9;
            if (next2 == 1) {
                f3 = f10;
                break;
            }
            int depth2 = xml.getDepth();
            f3 = f10;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayF2 = d0.b.f(resources, theme, attributeSetAsAttributeSet, z.a.f11080e);
                boolean zHasValue = typedArrayF2.hasValue(0);
                boolean zHasValue2 = typedArrayF2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayF2.getColor(0, 0);
                float f15 = typedArrayF2.getFloat(1, 0.0f);
                typedArrayF2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f15));
            }
            f9 = f;
            f10 = f3;
        }
        a0.u uVar = arrayList2.size() > 0 ? new a0.u(arrayList2, arrayList) : null;
        if (uVar == null) {
            uVar = z4 ? new a0.u(color, color2, color3) : new a0.u(color, color3);
        }
        if (i6 != 1) {
            if (i6 != 2) {
                int[] iArr = (int[]) uVar.f38b;
                float[] fArr = (float[]) uVar.f39c;
                if (i7 != 1) {
                    tileMode2 = i7 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(f7, f8, f, f3, iArr, fArr, tileMode2);
            } else {
                radialGradient = new SweepGradient(f11, f12, (int[]) uVar.f38b, (float[]) uVar.f39c);
            }
        } else {
            if (f14 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr2 = (int[]) uVar.f38b;
            float[] fArr2 = (float[]) uVar.f39c;
            if (i7 != 1) {
                tileMode = i7 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f11, f12, f14, iArr2, fArr2, tileMode);
        }
        return new d0(radialGradient, (ColorStateList) null, 0);
    }

    public static d0 e(String str) throws ProtocolException {
        int i3;
        String strSubstring;
        boolean zStartsWith = str.startsWith("HTTP/1.");
        Protocol protocol = Protocol.HTTP_1_0;
        if (zStartsWith) {
            i3 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                protocol = Protocol.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i3 = 4;
        }
        int i6 = i3 + 3;
        if (str.length() < i6) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i7 = Integer.parseInt(str.substring(i3, i6));
            if (str.length() <= i6) {
                strSubstring = "";
            } else {
                if (str.charAt(i6) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i3 + 4);
            }
            return new d0(protocol, i7, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public void a() {
        p3 p3Var;
        ImageView imageView = (ImageView) this.f755c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            o1.a(drawable);
        }
        if (drawable == null || (p3Var = (p3) this.f756d) == null) {
            return;
        }
        a0.e(drawable, p3Var, imageView.getDrawableState());
    }

    public boolean c() {
        ColorStateList colorStateList;
        return ((Shader) this.f755c) == null && (colorStateList = (ColorStateList) this.f756d) != null && colorStateList.isStateful();
    }

    public void d(AttributeSet attributeSet, int i3) {
        int resourceId;
        ImageView imageView = (ImageView) this.f755c;
        Context context = imageView.getContext();
        int[] iArr = e.a.f8352g;
        androidx.appcompat.app.u0 u0VarJ = androidx.appcompat.app.u0.J(context, attributeSet, iArr, i3);
        TypedArray typedArray = (TypedArray) u0VarJ.f423c;
        n0.a1.o(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) u0VarJ.f423c, i3);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = u3.f.t(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                o1.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                androidx.core.widget.g.c(imageView, u0VarJ.x(2));
            }
            if (typedArray.hasValue(3)) {
                androidx.core.widget.g.d(imageView, o1.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            u0VarJ.L();
        }
    }

    public void f(int i3) {
        ImageView imageView = (ImageView) this.f755c;
        if (i3 != 0) {
            Drawable drawableT = u3.f.t(imageView.getContext(), i3);
            if (drawableT != null) {
                o1.a(drawableT);
            }
            imageView.setImageDrawable(drawableT);
        } else {
            imageView.setImageDrawable(null);
        }
        a();
    }

    public String toString() {
        switch (this.f753a) {
            case 2:
                String str = (String) this.f756d;
                StringBuilder sb = new StringBuilder();
                sb.append(((Protocol) this.f755c) == Protocol.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
                sb.append(' ');
                sb.append(this.f754b);
                if (str != null) {
                    sb.append(' ');
                    sb.append(str);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public d0(ImageView imageView) {
        this.f753a = 0;
        this.f754b = 0;
        this.f755c = imageView;
    }

    public d0(Shader shader, ColorStateList colorStateList, int i3) {
        this.f753a = 1;
        this.f755c = shader;
        this.f756d = colorStateList;
        this.f754b = i3;
    }
}
