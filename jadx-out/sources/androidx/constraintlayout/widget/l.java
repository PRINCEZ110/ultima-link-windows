package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final SparseIntArray f1362n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1367e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1372k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1373l;
    public float m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1362n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
    }

    public final void a(l lVar) {
        this.f1363a = lVar.f1363a;
        this.f1364b = lVar.f1364b;
        this.f1365c = lVar.f1365c;
        this.f1366d = lVar.f1366d;
        this.f1367e = lVar.f1367e;
        this.f = lVar.f;
        this.f1368g = lVar.f1368g;
        this.f1369h = lVar.f1369h;
        this.f1370i = lVar.f1370i;
        this.f1371j = lVar.f1371j;
        this.f1372k = lVar.f1372k;
        this.f1373l = lVar.f1373l;
        this.m = lVar.m;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f1407s);
        this.f1363a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            switch (f1362n.get(index)) {
                case 1:
                    this.f1364b = typedArrayObtainStyledAttributes.getFloat(index, this.f1364b);
                    break;
                case 2:
                    this.f1365c = typedArrayObtainStyledAttributes.getFloat(index, this.f1365c);
                    break;
                case 3:
                    this.f1366d = typedArrayObtainStyledAttributes.getFloat(index, this.f1366d);
                    break;
                case 4:
                    this.f1367e = typedArrayObtainStyledAttributes.getFloat(index, this.f1367e);
                    break;
                case 5:
                    this.f = typedArrayObtainStyledAttributes.getFloat(index, this.f);
                    break;
                case 6:
                    this.f1368g = typedArrayObtainStyledAttributes.getDimension(index, this.f1368g);
                    break;
                case 7:
                    this.f1369h = typedArrayObtainStyledAttributes.getDimension(index, this.f1369h);
                    break;
                case 8:
                    this.f1370i = typedArrayObtainStyledAttributes.getDimension(index, this.f1370i);
                    break;
                case 9:
                    this.f1371j = typedArrayObtainStyledAttributes.getDimension(index, this.f1371j);
                    break;
                case 10:
                    this.f1372k = typedArrayObtainStyledAttributes.getDimension(index, this.f1372k);
                    break;
                case 11:
                    this.f1373l = true;
                    this.m = typedArrayObtainStyledAttributes.getDimension(index, this.m);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
