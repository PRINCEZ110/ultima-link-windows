package s;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10077e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f10080i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.constraintlayout.motion.widget.b f10081j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f10082k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.constraintlayout.motion.widget.c f10083l;
    public final ArrayList m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f10084n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f10085o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f10086p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f10087q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f10088r;

    public y(androidx.constraintlayout.motion.widget.b bVar, y yVar) {
        this.f10073a = -1;
        this.f10074b = false;
        this.f10075c = -1;
        this.f10076d = -1;
        this.f10077e = 0;
        this.f = null;
        this.f10078g = -1;
        this.f10079h = 400;
        this.f10080i = 0.0f;
        this.f10082k = new ArrayList();
        this.f10083l = null;
        this.m = new ArrayList();
        this.f10084n = 0;
        this.f10085o = false;
        this.f10086p = -1;
        this.f10087q = 0;
        this.f10088r = 0;
        this.f10081j = bVar;
        if (yVar != null) {
            this.f10086p = yVar.f10086p;
            this.f10077e = yVar.f10077e;
            this.f = yVar.f;
            this.f10078g = yVar.f10078g;
            this.f10079h = yVar.f10079h;
            this.f10082k = yVar.f10082k;
            this.f10080i = yVar.f10080i;
            this.f10087q = yVar.f10087q;
        }
    }

    public y(androidx.constraintlayout.motion.widget.b bVar, Context context, XmlResourceParser xmlResourceParser) {
        this.f10073a = -1;
        this.f10074b = false;
        this.f10075c = -1;
        this.f10076d = -1;
        this.f10077e = 0;
        this.f = null;
        this.f10078g = -1;
        this.f10079h = 400;
        this.f10080i = 0.0f;
        this.f10082k = new ArrayList();
        this.f10083l = null;
        this.m = new ArrayList();
        this.f10084n = 0;
        this.f10085o = false;
        this.f10086p = -1;
        this.f10088r = 0;
        int i3 = bVar.f1115j;
        SparseArray sparseArray = bVar.f1112g;
        this.f10079h = i3;
        this.f10087q = bVar.f1116k;
        this.f10081j = bVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.q.f1408t);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i6);
            if (index == 2) {
                this.f10075c = typedArrayObtainStyledAttributes.getResourceId(index, this.f10075c);
                if ("layout".equals(context.getResources().getResourceTypeName(this.f10075c))) {
                    androidx.constraintlayout.widget.m mVar = new androidx.constraintlayout.widget.m();
                    mVar.j(context, this.f10075c);
                    sparseArray.append(this.f10075c, mVar);
                }
            } else if (index == 3) {
                this.f10076d = typedArrayObtainStyledAttributes.getResourceId(index, this.f10076d);
                if ("layout".equals(context.getResources().getResourceTypeName(this.f10076d))) {
                    androidx.constraintlayout.widget.m mVar2 = new androidx.constraintlayout.widget.m();
                    mVar2.j(context, this.f10076d);
                    sparseArray.append(this.f10076d, mVar2);
                }
            } else if (index == 6) {
                int i7 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i7 == 1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f10078g = resourceId;
                    if (resourceId != -1) {
                        this.f10077e = -2;
                    }
                } else if (i7 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f = string;
                    if (string.indexOf("/") > 0) {
                        this.f10078g = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f10077e = -2;
                    } else {
                        this.f10077e = -1;
                    }
                } else {
                    this.f10077e = typedArrayObtainStyledAttributes.getInteger(index, this.f10077e);
                }
            } else if (index == 4) {
                this.f10079h = typedArrayObtainStyledAttributes.getInt(index, this.f10079h);
            } else if (index == 8) {
                this.f10080i = typedArrayObtainStyledAttributes.getFloat(index, this.f10080i);
            } else if (index == 1) {
                this.f10084n = typedArrayObtainStyledAttributes.getInteger(index, this.f10084n);
            } else if (index == 0) {
                this.f10073a = typedArrayObtainStyledAttributes.getResourceId(index, this.f10073a);
            } else if (index == 9) {
                this.f10085o = typedArrayObtainStyledAttributes.getBoolean(index, this.f10085o);
            } else if (index == 7) {
                this.f10086p = typedArrayObtainStyledAttributes.getInteger(index, -1);
            } else if (index == 5) {
                this.f10087q = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == 10) {
                this.f10088r = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        if (this.f10076d == -1) {
            this.f10074b = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
