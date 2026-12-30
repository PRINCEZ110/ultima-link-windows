package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SparseIntArray f1350h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f1353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1355e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1356g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1350h = sparseIntArray;
        sparseIntArray.append(2, 1);
        sparseIntArray.append(4, 2);
        sparseIntArray.append(5, 3);
        sparseIntArray.append(1, 4);
        sparseIntArray.append(0, 5);
        sparseIntArray.append(3, 6);
    }

    public final void a(j jVar) {
        this.f1351a = jVar.f1351a;
        this.f1352b = jVar.f1352b;
        this.f1353c = jVar.f1353c;
        this.f1354d = jVar.f1354d;
        this.f1355e = jVar.f1355e;
        this.f1356g = jVar.f1356g;
        this.f = jVar.f;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f1398i);
        this.f1351a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            switch (f1350h.get(index)) {
                case 1:
                    this.f1356g = typedArrayObtainStyledAttributes.getFloat(index, this.f1356g);
                    break;
                case 2:
                    this.f1354d = typedArrayObtainStyledAttributes.getInt(index, this.f1354d);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f1353c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f1353c = r.e.f9944c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    this.f1355e = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f1352b = m.l(typedArrayObtainStyledAttributes, index, this.f1352b);
                    break;
                case 6:
                    this.f = typedArrayObtainStyledAttributes.getFloat(index, this.f);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
