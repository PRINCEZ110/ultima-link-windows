package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import s.u;

/* JADX INFO: loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements u {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View[] f1062k;

    public MotionHelper(Context context) {
        super(context);
        this.f1059h = false;
        this.f1060i = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f1399j);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 1) {
                    this.f1059h = typedArrayObtainStyledAttributes.getBoolean(index, this.f1059h);
                } else if (index == 0) {
                    this.f1060i = typedArrayObtainStyledAttributes.getBoolean(index, this.f1060i);
                }
            }
        }
    }

    public float getProgress() {
        return this.f1061j;
    }

    public void setProgress(float f) {
        this.f1061j = f;
        int i3 = 0;
        if (this.f1238b > 0) {
            this.f1062k = f((ConstraintLayout) getParent());
            while (i3 < this.f1238b) {
                View view = this.f1062k[i3];
                i3++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i3 < childCount) {
            viewGroup.getChildAt(i3);
            i3++;
        }
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1059h = false;
        this.f1060i = false;
        g(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f1059h = false;
        this.f1060i = false;
        g(attributeSet);
    }
}
