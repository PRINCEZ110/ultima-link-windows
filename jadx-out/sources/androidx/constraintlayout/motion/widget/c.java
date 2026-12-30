package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final float[][] f1122v = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final float[][] f1123w = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1128e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1132j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1133k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float[] f1134l = new float[2];
    public float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1135n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MotionLayout f1136o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f1137p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f1138q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f1139r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f1140s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1141t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f1142u;

    public c(Context context, MotionLayout motionLayout, XmlResourceParser xmlResourceParser) {
        this.f1124a = 0;
        this.f1125b = 0;
        this.f1126c = 0;
        this.f1127d = -1;
        this.f1128e = -1;
        this.f = -1;
        this.f1129g = 0.5f;
        this.f1130h = 0.5f;
        this.f1131i = 0.0f;
        this.f1132j = 1.0f;
        this.f1137p = 4.0f;
        this.f1138q = 1.2f;
        this.f1139r = true;
        this.f1140s = 1.0f;
        this.f1141t = 0;
        this.f1142u = 10.0f;
        this.f1136o = motionLayout;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), q.f1403o);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 9) {
                this.f1127d = typedArrayObtainStyledAttributes.getResourceId(index, this.f1127d);
            } else if (index == 10) {
                int i6 = typedArrayObtainStyledAttributes.getInt(index, this.f1124a);
                this.f1124a = i6;
                float[] fArr = f1122v[i6];
                this.f1130h = fArr[0];
                this.f1129g = fArr[1];
            } else if (index == 0) {
                int i7 = typedArrayObtainStyledAttributes.getInt(index, this.f1125b);
                this.f1125b = i7;
                float[] fArr2 = f1123w[i7];
                this.f1131i = fArr2[0];
                this.f1132j = fArr2[1];
            } else if (index == 5) {
                this.f1137p = typedArrayObtainStyledAttributes.getFloat(index, this.f1137p);
            } else if (index == 4) {
                this.f1138q = typedArrayObtainStyledAttributes.getFloat(index, this.f1138q);
            } else if (index == 6) {
                this.f1139r = typedArrayObtainStyledAttributes.getBoolean(index, this.f1139r);
            } else if (index == 1) {
                this.f1140s = typedArrayObtainStyledAttributes.getFloat(index, this.f1140s);
            } else if (index == 2) {
                this.f1142u = typedArrayObtainStyledAttributes.getFloat(index, this.f1142u);
            } else if (index == 11) {
                this.f1128e = typedArrayObtainStyledAttributes.getResourceId(index, this.f1128e);
            } else if (index == 8) {
                this.f1126c = typedArrayObtainStyledAttributes.getInt(index, this.f1126c);
            } else if (index == 7) {
                this.f1141t = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == 3) {
                this.f = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final RectF a(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i3 = this.f1128e;
        if (i3 == -1 || (viewFindViewById = viewGroup.findViewById(i3)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public final void b(boolean z4) {
        float[][] fArr = f1122v;
        float[][] fArr2 = f1123w;
        if (z4) {
            fArr2[4] = fArr2[3];
            fArr2[5] = fArr2[2];
            fArr[5] = fArr[2];
            fArr[6] = fArr[1];
        } else {
            fArr2[4] = fArr2[2];
            fArr2[5] = fArr2[3];
            fArr[5] = fArr[1];
            fArr[6] = fArr[2];
        }
        float[] fArr3 = fArr[this.f1124a];
        this.f1130h = fArr3[0];
        this.f1129g = fArr3[1];
        float[] fArr4 = fArr2[this.f1125b];
        this.f1131i = fArr4[0];
        this.f1132j = fArr4[1];
    }

    public final String toString() {
        return this.f1131i + " , " + this.f1132j;
    }
}
