package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1417e;

    public s(Context context, XmlResourceParser xmlResourceParser) {
        this.f1413a = Float.NaN;
        this.f1414b = Float.NaN;
        this.f1415c = Float.NaN;
        this.f1416d = Float.NaN;
        this.f1417e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), q.f1409u);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1417e);
                this.f1417e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                "layout".equals(resourceTypeName);
            } else if (index == 1) {
                this.f1416d = typedArrayObtainStyledAttributes.getDimension(index, this.f1416d);
            } else if (index == 2) {
                this.f1414b = typedArrayObtainStyledAttributes.getDimension(index, this.f1414b);
            } else if (index == 3) {
                this.f1415c = typedArrayObtainStyledAttributes.getDimension(index, this.f1415c);
            } else if (index == 4) {
                this.f1413a = typedArrayObtainStyledAttributes.getDimension(index, this.f1413a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a(float f, float f3) {
        float f7 = this.f1413a;
        if (!Float.isNaN(f7) && f < f7) {
            return false;
        }
        float f8 = this.f1414b;
        if (!Float.isNaN(f8) && f3 < f8) {
            return false;
        }
        float f9 = this.f1415c;
        if (!Float.isNaN(f9) && f > f9) {
            return false;
        }
        float f10 = this.f1416d;
        return Float.isNaN(f10) || f3 <= f10;
    }
}
