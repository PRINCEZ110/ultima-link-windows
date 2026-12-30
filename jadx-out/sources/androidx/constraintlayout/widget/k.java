package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1361e;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f1404p);
        this.f1357a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 1) {
                this.f1360d = typedArrayObtainStyledAttributes.getFloat(index, this.f1360d);
            } else if (index == 0) {
                int i6 = typedArrayObtainStyledAttributes.getInt(index, this.f1358b);
                this.f1358b = i6;
                this.f1358b = m.f1374d[i6];
            } else if (index == 4) {
                this.f1359c = typedArrayObtainStyledAttributes.getInt(index, this.f1359c);
            } else if (index == 3) {
                this.f1361e = typedArrayObtainStyledAttributes.getFloat(index, this.f1361e);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
