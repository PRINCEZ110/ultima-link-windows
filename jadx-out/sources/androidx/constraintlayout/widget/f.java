package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1305e;
    public final m f;

    public f(Context context, XmlResourceParser xmlResourceParser) {
        this.f1301a = Float.NaN;
        this.f1302b = Float.NaN;
        this.f1303c = Float.NaN;
        this.f1304d = Float.NaN;
        this.f1305e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), q.f1409u);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1305e);
                this.f1305e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    m mVar = new m();
                    this.f = mVar;
                    mVar.e((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f1304d = typedArrayObtainStyledAttributes.getDimension(index, this.f1304d);
            } else if (index == 2) {
                this.f1302b = typedArrayObtainStyledAttributes.getDimension(index, this.f1302b);
            } else if (index == 3) {
                this.f1303c = typedArrayObtainStyledAttributes.getDimension(index, this.f1303c);
            } else if (index == 4) {
                this.f1301a = typedArrayObtainStyledAttributes.getDimension(index, this.f1301a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a(float f, float f3) {
        float f7 = this.f1301a;
        if (!Float.isNaN(f7) && f < f7) {
            return false;
        }
        float f8 = this.f1302b;
        if (!Float.isNaN(f8) && f3 < f8) {
            return false;
        }
        float f9 = this.f1303c;
        if (!Float.isNaN(f9) && f > f9) {
            return false;
        }
        float f10 = this.f1304d;
        return Float.isNaN(f10) || f3 <= f10;
    }
}
